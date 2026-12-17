/*
 * Nubia/RedMagic device features ported in a minimal form from the stock ZTE services:
 * turbo charging, charge separation (bypass), a charge limit and the automatic switching rules
 * (ZteBatteryService), and the touchscreen double-tap-to-wake node. The nodes are group "system"
 * writable (stock init.vendor.rc), exactly as the stock service used them from system_server.
 */
package com.android.server;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.os.BatteryManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemProperties;
import android.net.wifi.WifiManager;
import android.provider.DeviceConfig;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Slog;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class NubiaDeviceService extends SystemService {
    private static final String TAG = "NubiaDeviceService";

    static final String KEY_TURBO = "nubia_turbo_charge";
    static final String KEY_SEPARATION = "nubia_charge_separation";
    static final String KEY_SEPARATION_AUTO_OFF = "nubia_separation_auto_off";
    static final String KEY_SEPARATION_AUTO_ON_LEVEL = "nubia_separation_auto_on_level";
    static final String KEY_CHARGE_LIMIT = "nubia_charge_limit";
    static final String KEY_OUTDOOR_HBM = "nubia_outdoor_hbm";
    static final String KEY_COLOR_GAMUT = "nubia_color_gamut";
    static final String KEY_FP_TOUCH = "nubia_fp_touch";
    static final String KEY_VIBRATOR_GAIN = "nubia_vibrator_gain";

    private static final String BYPASS_NODE = "/sys/class/qcom-battery/battery_charging_enabled";
    private static final String TURBO_NODE = "/sys/class/qcom-battery/charge_mode";
    private static final String NODE = "/sys/class/qcom-battery/battery_charging_enabled";
    private static final String WAKE_NODE = "/proc/touchscreen/wake_gesture";
    private static final String SINGLE_AOD_NODE = "/proc/touchscreen/single_aod";
    private static final String SINGLE_TAP_NODE = "/proc/touchscreen/single_tap";
    private static final String HBM_NODE = "/proc/driver/lcd_hbm";
    private static final String GAMUT_NODE = "/proc/driver/lcd_color_gamut";
    private static final long AUTO_OFF_DELAY_MS = 5 * 60 * 1000L;
    private static final int LIMIT_HYSTERESIS = 3;

    private final Context mContext;
    private final NubiaVendorConfigService mVendorConfig = new NubiaVendorConfigService();
    private final NubiaActivityEventsService mActivityEvents;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private int mLevel = -1;
    private boolean mPlugged;
    private boolean mScreenOn = true;
    private boolean mLimitReached;

    private final Runnable mAutoOff = () -> {
        if (getInt(KEY_SEPARATION, 0) == 1 && getInt(KEY_SEPARATION_AUTO_OFF, 0) == 1 && !mScreenOn) {
            Slog.i(TAG, "Screen locked for 5 min: turning charge separation off");
            putInt(KEY_SEPARATION, 0);
        }
    };

    private final ContentObserver mObserver = new ContentObserver(mHandler) {
        @Override
        public void onChange(boolean selfChange) {
            evaluate();
        }
    };

    private final BroadcastReceiver mReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (Intent.ACTION_BATTERY_CHANGED.equals(action)) {
                mLevel = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
                mPlugged = intent.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0) != 0;
            } else if (Intent.ACTION_SCREEN_OFF.equals(action)) {
                mScreenOn = false;
                // The touch controller can reset its wake gesture while suspending.
                if (new File(WAKE_NODE).exists()) applyWake();
                applyTouchAod();
                scheduleAutoOff();
            } else if (Intent.ACTION_SCREEN_ON.equals(action)) {
                mScreenOn = true;
                mHandler.removeCallbacks(mAutoOff);
            }
            evaluate();
        }
    };

    public NubiaDeviceService(Context context) {
        super(context);
        mContext = context;
        mActivityEvents = new NubiaActivityEventsService(context);
    }

    @Override
    public void onStart() {
        publishBinderService("vendorconfig", mVendorConfig);
        publishBinderService("activityevent", mActivityEvents);
    }

    @Override
    public void onBootPhase(int phase) {
        if (phase != PHASE_BOOT_COMPLETED) return;
        mVendorConfig.onBootCompleted();
        mActivityEvents.onBootCompleted();
        setupWifiCountry();
        setupDisplayNodes();
        setupVibratorGain();
        new Thread(this::applyPixelDeviceConfigs, "nx733j-pixel-cfg").start();
        if (new File(WAKE_NODE).exists()) {
            mContext.getContentResolver().registerContentObserver(
                    Settings.Secure.getUriFor(Settings.Secure.DOUBLE_TAP_TO_WAKE), false,
                    new ContentObserver(mHandler) {
                        @Override
                        public void onChange(boolean selfChange) {
                            applyWake();
                        }
                    });
            applyWake();
        }
        setupTouchAodNodes();
        if (!new File(NODE).exists()) {
            Slog.i(TAG, "No Nubia charging node, charging features idle");
            return;
        }
        for (String key : new String[] {KEY_TURBO, KEY_SEPARATION, KEY_SEPARATION_AUTO_OFF,
                KEY_SEPARATION_AUTO_ON_LEVEL, KEY_CHARGE_LIMIT}) {
            mContext.getContentResolver().registerContentObserver(
                    Settings.Global.getUriFor(key), false, mObserver);
        }
        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_BATTERY_CHANGED);
        filter.addAction(Intent.ACTION_SCREEN_OFF);
        filter.addAction(Intent.ACTION_SCREEN_ON);
        Intent sticky = mContext.registerReceiver(mReceiver, filter, null, mHandler);
        if (sticky != null) {
            mLevel = sticky.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
            mPlugged = sticky.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0) != 0;
        }
        evaluate();
    }

    /**
     * Without a SIM the Wi-Fi stack has no country and the chip stays in the restrictive world
     * domain (no 5 GHz / 6 GHz hotspot). Use the time zone's region as the default; telephony and
     * the driver still override it when they know better.
     */
    private void setupWifiCountry() {
        applyWifiCountry();
        mContext.registerReceiver(new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                applyWifiCountry();
            }
        }, new IntentFilter(Intent.ACTION_TIMEZONE_CHANGED), null, mHandler);
    }

    private void applyWifiCountry() {
        try {
            String region = android.icu.util.TimeZone.getRegion(
                    java.util.TimeZone.getDefault().getID());
            if (TextUtils.isEmpty(region) || region.length() != 2 || region.equals("001")) {
                region = java.util.Locale.getDefault().getCountry();
            }
            WifiManager wifi = mContext.getSystemService(WifiManager.class);
            if (wifi != null && region != null && region.length() == 2) {
                wifi.setDefaultCountryCode(region);
                Slog.i(TAG, "Default Wi-Fi country " + region);
            }
        } catch (RuntimeException e) {
            Slog.w(TAG, "Cannot set default Wi-Fi country: " + e);
        }
    }

    private void applyWake() {
        boolean on = Settings.Secure.getInt(mContext.getContentResolver(),
                Settings.Secure.DOUBLE_TAP_TO_WAKE, 0) == 1;
        writeNode(WAKE_NODE, on ? "1" : "0");
    }

    private void setupTouchAodNodes() {
        if (!new File(SINGLE_AOD_NODE).exists() && !new File(SINGLE_TAP_NODE).exists()) return;
        ContentObserver obs = new ContentObserver(mHandler) {
            @Override
            public void onChange(boolean selfChange) {
                applyTouchAod();
            }
        };
        mContext.getContentResolver().registerContentObserver(
                Settings.Secure.getUriFor(Settings.Secure.DOZE_ALWAYS_ON), false, obs);
        mContext.getContentResolver().registerContentObserver(
                Settings.Secure.getUriFor(Settings.Secure.SCREEN_OFF_UNLOCK_UDFPS_ENABLED),
                false, obs);
        applyTouchAod();
    }

    private void applyTouchAod() {
        boolean aodDef = mContext.getResources().getBoolean(
                com.android.internal.R.bool.config_dozeAlwaysOnEnabled);
        boolean fpDef = mContext.getResources().getBoolean(
                com.android.internal.R.bool.config_screen_off_udfps_default_on);
        boolean aodOn = Settings.Secure.getInt(mContext.getContentResolver(),
                Settings.Secure.DOZE_ALWAYS_ON, aodDef ? 1 : 0) == 1;
        boolean fpOffOn = Settings.Secure.getInt(mContext.getContentResolver(),
                Settings.Secure.SCREEN_OFF_UNLOCK_UDFPS_ENABLED, fpDef ? 1 : 0) == 1;
        if (new File(SINGLE_AOD_NODE).exists()) {
            writeNode(SINGLE_AOD_NODE, (aodOn || fpOffOn) ? "1" : "0");
        }
        if (new File(SINGLE_TAP_NODE).exists()) {
            writeNode(SINGLE_TAP_NODE, fpOffOn ? "1" : "0");
        }
    }

    private void setupDisplayNodes() {
        if (new File(HBM_NODE).exists()) {
            mContext.getContentResolver().registerContentObserver(
                    Settings.Global.getUriFor(KEY_OUTDOOR_HBM), false,
                    new ContentObserver(mHandler) {
                        @Override
                        public void onChange(boolean selfChange) {
                            applyHbm();
                        }
                    });
        }
        if (new File(GAMUT_NODE).exists()) {
            mContext.getContentResolver().registerContentObserver(
                    Settings.Global.getUriFor(KEY_COLOR_GAMUT), false,
                    new ContentObserver(mHandler) {
                        @Override
                        public void onChange(boolean selfChange) {
                            applyGamut();
                        }
                    });
            applyGamut();
        }
    }

    private void applyHbm() {
        // Avoid clobbering active under-display fingerprint illumination.
        if (getInt(KEY_FP_TOUCH, 0) == 1) return;
        writeNode(HBM_NODE, getInt(KEY_OUTDOOR_HBM, 0) == 1 ? "1" : "0");
    }

    private void applyGamut() {
        writeNode(GAMUT_NODE, getInt(KEY_COLOR_GAMUT, 0) == 1 ? "1" : "0");
    }

    private void setupVibratorGain() {
        mContext.getContentResolver().registerContentObserver(
                Settings.Global.getUriFor(KEY_VIBRATOR_GAIN), false,
                new ContentObserver(mHandler) {
                    @Override
                    public void onChange(boolean selfChange) {
                        applyVibratorGain();
                    }
                });
        applyVibratorGain();
    }

    private void applyVibratorGain() {
        // Default 0xD4 (212): measured +3.2 dB LRA peak punch over 0x80 without 0xFF saturation.
        int gain = Math.max(0x40, Math.min(0xFF, getInt(KEY_VIBRATOR_GAIN, 0xD4)));
        SystemProperties.set("persist.sys.nubia.vibrator_gain",
                String.format(java.util.Locale.US, "0x%02X", gain));
    }

    private void applyPixelDeviceConfigs() {
        for (String[] entry : PIXEL_DEVICE_CONFIGS) {
            try {
                DeviceConfig.setProperty(entry[0], entry[1], entry[2], false);
            } catch (RuntimeException e) {
                Slog.w(TAG, "DeviceConfig set failed " + entry[0] + "/" + entry[1] + ": " + e);
                return;
            }
        }
        Slog.i(TAG, "Applied " + PIXEL_DEVICE_CONFIGS.length + " Pixel DeviceConfig flags");
    }

    private static final String[][] PIXEL_DEVICE_CONFIGS = {
        {"adaptive_charging", "adaptive_charging_enabled", "true"},
        {"adaptive_charging", "adaptive_charging_notification", "true"},
        {"adaptive_charging", "AdaptiveCharging__enabled", "true"},
        {"adaptive_charging", "AdaptiveCharging__enable_for_auto", "true"},
        {"adaptive_charging", "AdaptiveCharging__sessions_model_enabled", "true"},
        {"adaptive_charging", "AdaptiveCharging__v1_enabled", "true"},
        {"device_personalization_services", "AdaptiveAudio__enable_adaptive_audio", "true"},
        {"device_personalization_services", "AdaptiveAudio__show_promo_notification", "false"},
        {"device_personalization_services", "AdaptiveAudio__use_silence_detector_state_bug_fix", "true"},
        {"device_personalization_services", "Captions__enable_augmented_modality", "true"},
        {"device_personalization_services", "Captions__enable_augmented_modality_input", "true"},
        {"device_personalization_services", "Captions__enable_augmented_modality_language_detection", "true"},
        {"device_personalization_services", "Captions__enable_augmented_music", "false"},
        {"device_personalization_services", "Captions__enable_language_detection", "true"},
        {"device_personalization_services", "Captions__enable_punctuations", "true"},
        {"device_personalization_services", "Echo__smartspace_dedupe_fast_pair_notification", "true"},
        {"device_personalization_services", "Echo__smartspace_doorbell_aiai_loading_screen", "true"},
        {"device_personalization_services", "Echo__smartspace_doorbell_loading_screen_state", "2"},
        {"device_personalization_services", "Echo__smartspace_enable_async_icon", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_battery_notification_parser", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_bedtime_active_predictor", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_bedtime_reminder_predictor", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_bluetooth_metadata_parser", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_cross_device_timer", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_dark_launch_outlook_events", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_doorbell", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_doorbell_context_wrapper", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_doorbell_extras", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_dwb_bedtime_predictor", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_earthquake_alert_predictor", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_echo_settings", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_echo_unified_settings", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_eta_doordash", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_eta_lyft", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_food_delivery_eta", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_grocery", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_media_wake_lock_acquire", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_nap", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_nudge", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_outlook_events", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_package_delivery", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_paired_device_connections", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_paired_device_predictor", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_ridesharing_eta", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_safety_check_predictor", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_score_ranker", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_sensitive_notification_twiddler", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_step_predictor", "true"},
        {"device_personalization_services", "Echo__smartspace_enable_subcard_logging", "true"},
        {"device_personalization_services", "Echo__smartspace_gaia_twiddler", "true"},
        {"device_personalization_services", "Echo__smartspace_show_cross_device_timer_label", "true"},
        {"device_personalization_services", "Echo__smartspace_use_flashlight_action_chip", "true"},
        {"device_personalization_services", "Echo_smartspace__enable_flight_landing_smartspace_aiai", "true"},
        {"device_personalization_services", "Echo_smartspace__enable_hotel_smartspace_aiai", "true"},
        {"device_personalization_services", "Echo_smartspace__smartspace_enable_daily_forecast", "true"},
        {"device_personalization_services", "Echo_smartspace__smartspace_enable_timely_reminder", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_agsa_settings_read", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_cross_feature_rank_dedup_twiddler", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_encode_subcard_into_smartspace_target_id", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_fitbit_notifications", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_flight_landing_smartspace_aiai", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_hotel_smartspace_aiai", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_media_recs_for_driving", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_optin_bedtime_adjustment_provider", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_predictor_expiration", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_ring_channels_regex", "true"},
        {"device_personalization_services", "EchoSmartspace__enable_weather_data_extras", "true"},
        {"device_personalization_services", "EchoSmartspace__runtastic_check_pause_action", "true"},
        {"device_personalization_services", "EchoSmartspace__smartspace_enable_cross_device_alarm", "true"},
        {"device_personalization_services", "EchoSmartspace__smartspace_enable_daily_forecast", "true"},
        {"device_personalization_services", "EchoSmartspace__smartspace_enable_timely_reminder", "true"},
        {"device_personalization_services", "EchoSmartspace__smartspace_enable_tomorrow_forecast", "true"},
        {"device_personalization_services", "EchoSmartspace__strava_check_stop_action", "true"},
        {"device_personalization_services", "NotificationAssistant__enable_service", "true"},
        {"device_personalization_services", "NotificationAssistant__enable_upgrade_importance", "true"},
        {"device_personalization_services", "NotificationAssistant__importance_model_download_url",
                "https://www.gstatic.com/android/notifications/importance/v1/manifest.json"},
        {"device_personalization_services", "NotificationAssistant__importance_model_type", "channel_stats"},
        {"device_personalization_services", "NotificationAssistant__importance_model_version", "1"},
        {"device_personalization_services", "NotificationAssistant__max_importance_variance", "0.5"},
        {"device_personalization_services", "SimpleStorage__disable_live_translate_dao_provider", "false"},
        {"device_personalization_services", "Translate__app_blocklist", "com.google.android.talk"},
        {"device_personalization_services", "Translate__beta_audio_to_text_languages_in_live_caption", "ja"},
        {"device_personalization_services", "Translate__blue_chip_translate_enabled", "true"},
        {"device_personalization_services", "Translate__characterset_lang_detection_enabled", "true"},
        {"device_personalization_services", "Translate__copy_to_translate_enabled", "true"},
        {"device_personalization_services", "Translate__differentiate_simplified_and_traditional_chinese", "true"},
        {"device_personalization_services", "Translate__disable_session_state", "false"},
        {"device_personalization_services", "Translate__disable_translate_without_system_animation", "true"},
        {"device_personalization_services", "Translate__translation_service_enabled", "true"},
        {"device_personalization_services", "Translate__translator_expiration_enabled", "true"},
        {"device_personalization_services", "SmartRecPixelSearch__enable_gboard_suggestion", "true"},
        {"device_personalization_services", "SmartRecPixelSearch__enable_spelling_correction", "true"},
        {"device_personalization_services", "SmartRecCompose__enable_compose_action_filter", "true"},
        {"device_personalization_services", "SmartRecCompose__enable_deep_clu_model", "true"},
        {"device_personalization_services", "SmartDictation__enable_alternatives_from_past_corrections", "true"},
        {"device_personalization_services", "SmartDictation__enable_alternatives_from_speech_hypotheses", "true"},
        {"device_personalization_services", "SmartDictation__enable_biasing_for_commands", "true"},
        {"device_personalization_services", "SmartDictation__enable_biasing_for_contacts", "true"},
        {"device_personalization_services", "SmartDictation__enable_biasing_for_contacts_learned_from_past_corrections", "true"},
        {"device_personalization_services", "SmartDictation__enable_biasing_for_interests_model", "true"},
        {"device_personalization_services", "SmartDictation__enable_biasing_for_past_correction", "true"},
        {"device_personalization_services", "SmartDictation__enable_biasing_for_screen_context", "true"},
        {"device_personalization_services", "SmartDictation__enable_selection_filtering", "true"},
        {"device_personalization_services", "Overview__enable_lens_r_overview_long_press", "true"},
        {"device_personalization_services", "Overview__enable_lens_r_overview_select_mode", "true"},
        {"device_personalization_services", "Overview__enable_lens_r_overview_translate_action", "true"},
        {"device_personalization_services", "WallpaperEffects__enable_cinematic_effect", "true"},
        {"device_personalization_services", "WallpaperEffects__enable_cinematic_mdd", "true"},
        {"device_personalization_services", "WallpaperEffects__return_texturedmesh_with_error_status", "true"},
        {"device_personalization_services", "WallpaperEffects__use_gpu", "true"},
        {"device_personalization_services", "WallpaperEffects__enable_cinematic_assets_model", "true"},
        {"device_personalization_services", "NowPlaying__youtube_export_enabled", "true"},
        // Keep DSP SoundTrigger off: QCOM STHAL crashes on Pixel UUID 9f6ad62a (-22), restarting audioserver.
        {"device_personalization_services", "NowPlaying__now_playing_allowed", "false"},
        {"device_personalization_services", "NowPlaying__capture_own_speaker_allowed", "false"},
        {"device_personalization_services", "NowPlaying__ambient_music_on_demand_enabled", "true"},
        {"device_personalization_services", "NowPlaying__ambient_music_handle_results_with_search", "true"},
        {"device_personalization_services", "NowPlaying__handle_ambient_music_results_with_history", "true"},
        {"device_personalization_services", "NowPlaying__favorites_enabled", "true"},
        {"device_personalization_services", "NowPlaying__history_summary_enabled", "true"},
        {"device_personalization_services", "NowPlaying__ambient_music_notification_show_assistant_text", "true"},
        {"device_personalization_services", "NowPlaying__handle_ambient_music_results_with_assistant", "true"},
        {"device_personalization_services", "NowPlaying__fast_recognition_ui_cleanup_enabled", "true"},
        {"device_personalization_services", "NowPlaying__labs_personalized_shard_allowed", "true"},
        {"device_personalization_services", "Screenshot__enable_quick_share_smart_action", "true"},
        {"device_personalization_services", "Screenshot__enable_screenshot_notification_smart_actions", "true"},
        {"device_personalization_services", "Screenshot__enable_lens_screenshots_search_action", "true"},
        {"device_personalization_services", "Screenshot__enable_lens_screenshots_translate_action", "true"},
        {"launcher", "enable_one_search", "true"},
        {"launcher", "ENABLE_LOCAL_RECOMMENDED_WIDGETS_FILTER", "true"},
        {"launcher", "ENABLE_SMARTSPACE_ENHANCED", "true"},
        {"launcher", "ENABLE_WIDGETS_PICKER_AIAI_SEARCH", "true"},
        {"launcher", "ENABLE_QUICK_LAUNCH_V2", "true"},
        {"launcher", "GBOARD_UPDATE_ENTER_KEY", "true"},
        {"launcher", "enable_quick_launch_v2", "true"},
        {"systemui", "quick_access_wallet_enabled", "true"},
        {"systemui", "enable_screenshot_corner_flow", "true"},
        {"systemui", "enable_screenshot_notification_smart_actions", "true"},
        {"systemui", "enable_screenshot_scrolling", "true"},
        {"notification_assistant", "generate_actions", "true"},
        {"notification_assistant", "generate_replies", "true"},
        {"privacy", "location_accuracy_enabled", "true"},
        {"privacy", "permissions_hub_enabled", "true"},
        {"privacy", "permissions_hub_2_enabled", "true"},
        {"privacy", "privacy_dashboard_7_day_toggle", "true"},
        {"privacy", "warning_banner_enabled", "true"},
        {"privacy", "safety_protection_enabled", "true"},
    };

    private void scheduleAutoOff() {
        mHandler.removeCallbacks(mAutoOff);
        if (getInt(KEY_SEPARATION, 0) == 1 && getInt(KEY_SEPARATION_AUTO_OFF, 0) == 1) {
            mHandler.postDelayed(mAutoOff, AUTO_OFF_DELAY_MS);
        }
    }

    private void evaluate() {
        boolean separation = getInt(KEY_SEPARATION, 0) == 1;

        // Automatic switch-on once the battery reached the configured level while charging.
        int autoOn = getInt(KEY_SEPARATION_AUTO_ON_LEVEL, 0);
        if (!separation && autoOn > 0 && mPlugged && mLevel >= autoOn) {
            Slog.i(TAG, "Level " + mLevel + " >= " + autoOn + ": turning charge separation on");
            putInt(KEY_SEPARATION, 1);
            return; // the settings change re-enters evaluate()
        }
        if (separation && !mScreenOn) {
            scheduleAutoOff();
        }

        // Charge limit with a small hysteresis; only meaningful while plugged in.
        int limit = getInt(KEY_CHARGE_LIMIT, 100);
        if (limit >= 100 || !mPlugged) {
            mLimitReached = false;
        } else if (mLevel >= limit) {
            mLimitReached = true;
        } else if (mLevel >= 0 && mLevel <= limit - LIMIT_HYSTERESIS) {
            mLimitReached = false;
        }

        // battery_charging_enabled: 0 = the charger powers the phone only (separation / limit)
        writeNode(BYPASS_NODE, separation || mLimitReached ? "0" : "1");
        writeNode(TURBO_NODE, getInt(KEY_TURBO, 0) == 1 ? "1" : "0");
    }

    private int getInt(String key, int def) {
        return Settings.Global.getInt(mContext.getContentResolver(), key, def);
    }

    private void putInt(String key, int value) {
        Settings.Global.putInt(mContext.getContentResolver(), key, value);
    }

    private static void writeNode(String path, String value) {
        try (FileOutputStream out = new FileOutputStream(path)) {
            out.write(value.getBytes());
        } catch (IOException e) {
            Slog.w(TAG, "Cannot write " + value + " to " + path + ": " + e.getMessage());
        }
    }
}
