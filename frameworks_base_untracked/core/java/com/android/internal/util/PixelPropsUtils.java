/*
 * Copyright (C) 2020 The Pixel Experience Project
 *               2022-2026 The LineageOS Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.internal.util;

import android.app.ActivityThread;
import android.app.Application;
import android.os.Build;
import android.os.SystemProperties;
import android.ravenwood.annotation.RavenwoodKeepWholeClass;
import android.text.TextUtils;
import android.util.Log;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Per-app Build property spoofing mirroring Pixelify-Next's dynamic spoof table,
 * keeping hardware/vendor apps (NubiaCamera, Recorder, Play Integrity gms.unstable, etc.) untouched.
 */
@RavenwoodKeepWholeClass
public final class PixelPropsUtils {

    private static final String TAG = "PixelPropsUtils";
    private static final boolean DEBUG = false;

    private static final class DeviceProfile {
        final String model;
        final String product;
        final String fingerprint;
        final int initialSdkInt;
        final String hardware;
        final String securityPatch;

        DeviceProfile(String model, String product, String fingerprint,
                int initialSdkInt, String hardware) {
            this(model, product, fingerprint, initialSdkInt, hardware, null);
        }

        DeviceProfile(String model, String product, String fingerprint,
                int initialSdkInt, String hardware, String securityPatch) {
            this.model = model;
            this.product = product;
            this.fingerprint = fingerprint;
            this.initialSdkInt = initialSdkInt;
            this.hardware = hardware;
            this.securityPatch = securityPatch;
        }
    }

    private static final DeviceProfile PIXEL_XL = new DeviceProfile(
            "Pixel XL", "marlin",
            "google/marlin/marlin:10/QP1A.191005.007.A3/5972272:user/release-keys",
            34, null);

    private static final DeviceProfile PIXEL_5 = new DeviceProfile(
            "Pixel 5", "redfin",
            "google/redfin/redfin:14/AP2A.240805.005/12025142:user/release-keys",
            -1, null);

    private static final DeviceProfile PIXEL_6_PRO = new DeviceProfile(
            "Pixel 6 Pro", "raven",
            "google/raven/raven:14/AP2A.240805.005/12025142:user/release-keys",
            -1, null);

    private static final DeviceProfile PIXEL_FOLD = new DeviceProfile(
            "Pixel Fold", "felix",
            "google/felix/felix:14/AP2A.240805.005/12025142:user/release-keys",
            -1, "felix");

    private static final DeviceProfile PIXEL_8_PRO = new DeviceProfile(
            "Pixel 8 Pro", "husky",
            "google/husky/husky:14/AP2A.240805.005/12025142:user/release-keys",
            -1, null);

    private static final DeviceProfile PIXEL_10_PRO = new DeviceProfile(
            "Pixel 10 Pro", "blazer",
            "google/blazer/blazer:16/BP41.250916.015.A1/14331773:user/release-keys",
            -1, null);

    private static final String[] EXCLUDED_SUBSTRINGS = {
            "com.google.android.apps.recorder",
            "com.google.android.GoogleCamera",
            "com.google.android.apps.cameralite",
            "com.google.android.apps.motionsense.bridge",
            "com.google.android.gms.chimera",
            "com.google.android.gms.update",
            "com.google.android.gms.unstable",
            "com.android.camera",
            "com.android.vending",
            "com.google.android.xx",
            "com.google.android.googlequicksearchbox:HotwordDetectionService",
            "com.google.android.googlequicksearchbox:trusted:",
            "com.google.android.apps.messaging:rcs",
    };

    private static final Set<String> PIXEL_10_PRO_PACKAGES = Set.of(
            "com.google.android.aicore",
            "com.google.android.apps.aicore",
            "com.google.android.apps.aiwallpapers",
            "com.google.android.apps.bard",
            "com.google.android.apps.customization.pixel",
            "com.google.android.apps.emojiwallpaper",
            "com.google.android.apps.magicportrait",
            "com.google.android.apps.nexuslauncher",
            "com.google.android.apps.pixel.agent",
            "com.google.android.apps.pixel.creativeassistant",
            "com.google.android.apps.safetyhub",
            "com.google.android.apps.turbo",
            "com.google.android.apps.wallpaper",
            "com.google.android.apps.weather",
            "com.google.android.as",
            "com.google.android.deskclock",
            "com.google.android.dialer",
            "com.google.android.inputmethod.latin",
            "com.google.android.settings.intelligence",
            "com.google.android.soundpicker",
            "com.google.android.wallpaper.effects"
    );

    private static final Set<String> PIXEL_8_PRO_PROCESSES = Set.of(
            "com.adobe.lrmobile",
            "com.breel.wallpaper",
            "com.google.android.gms",
            "com.google.pixel.livewallpaper",
            "com.google.process.gapps",
            "com.google.process.gservices",
            "com.snapchat.android"
    );

    private static final Set<String> PIXEL_5_PACKAGES = Set.of(
            "com.google.android.apps.wearables.maestro.companion",
            "com.google.android.tts",
            "com.google.ar.core",
            "com.google.vr.apps.ornament",
            "com.netflix.mediaclient",
            "com.nothing.smartcenter"
    );

    private PixelPropsUtils() {
    }

    public static void setProps(Application app) {
        if (app == null) return;
        if (!SystemProperties.getBoolean("persist.sys.pixelprops.enabled", true)) return;

        final String packageName = app.getPackageName();
        String processName = ActivityThread.currentProcessName();
        if (TextUtils.isEmpty(processName)) {
            processName = packageName;
        }
        if (TextUtils.isEmpty(packageName) && TextUtils.isEmpty(processName)) return;

        final String target = !TextUtils.isEmpty(processName) ? processName : packageName;
        if ("com.google.android.gms.unstable".equals(target)
                && SystemProperties.getBoolean("persist.sys.pif.enabled", true)) {
            applyProfile(target, resolvePlayIntegrityProfile());
            return;
        }
        for (String excluded : EXCLUDED_SUBSTRINGS) {
            if (target.contains(excluded)
                    || (packageName != null && packageName.contains(excluded))) {
                return;
            }
        }

        final DeviceProfile profile = resolveProfile(packageName, target);
        if (profile == null) return;

        applyProfile(target, profile);
    }

    private static DeviceProfile resolveProfile(String packageName, String processName) {
        if (packageName != null && packageName.contains("com.google.android.apps.photos")) {
            return SystemProperties.getBoolean("persist.sys.pixelprops.photos_unlimited", true)
                    ? PIXEL_XL : PIXEL_10_PRO;
        }
        if (packageName != null && PIXEL_10_PRO_PACKAGES.contains(packageName)) {
            return PIXEL_10_PRO;
        }
        if (PIXEL_8_PRO_PROCESSES.contains(processName)
                || (packageName != null && PIXEL_8_PRO_PROCESSES.contains(packageName)
                    && !"com.google.android.gms".equals(packageName))
                || processName.startsWith("com.google.android.googlequicksearchbox")) {
            return PIXEL_8_PRO;
        }
        if ("com.google.android.apps.subscriptions.red".equals(packageName)) {
            return PIXEL_FOLD;
        }
        if (packageName != null && PIXEL_5_PACKAGES.contains(packageName)) {
            return PIXEL_5;
        }
        if ((packageName != null && packageName.startsWith("com.google.")
                && !"com.google.android.gms".equals(packageName))
                || processName.startsWith("com.google.")) {
            return PIXEL_6_PRO;
        }
        return null;
    }

    private static DeviceProfile resolvePlayIntegrityProfile() {
        String model = SystemProperties.get("persist.sys.pif.model", PIXEL_8_PRO.model);
        String product = SystemProperties.get("persist.sys.pif.product", PIXEL_8_PRO.product);
        String fingerprint = SystemProperties.get(
                "persist.sys.pif.fingerprint", PIXEL_8_PRO.fingerprint);
        String patch = SystemProperties.get("persist.sys.pif.security_patch", "2024-08-05");
        int firstApi = SystemProperties.getInt("persist.sys.pif.first_api_level", 32);
        return new DeviceProfile(model, product, fingerprint, firstApi, null, patch);
    }

    private static void applyProfile(String target, DeviceProfile profile) {
        if (DEBUG) {
            Log.d(TAG, "Spoofing " + target + " -> " + profile.model + " (" + profile.product + ")");
        }
        final Map<String, Object> fields = new HashMap<>(10);
        fields.put("BRAND", "google");
        fields.put("MANUFACTURER", "Google");
        fields.put("PRODUCT", profile.product);
        fields.put("DEVICE", profile.product);
        fields.put("MODEL", profile.model);
        fields.put("TAGS", "release-keys");
        fields.put("TYPE", "user");
        fields.put("FINGERPRINT", profile.fingerprint);
        if (profile.hardware != null) {
            fields.put("HARDWARE", profile.hardware);
        }
        for (Map.Entry<String, Object> entry : fields.entrySet()) {
            setPropValue(Build.class, entry.getKey(), entry.getValue());
        }
        if (profile.initialSdkInt != -1) {
            setPropValue(Build.VERSION.class, "DEVICE_INITIAL_SDK_INT", profile.initialSdkInt);
        }
        if (!TextUtils.isEmpty(profile.securityPatch)) {
            setPropValue(Build.VERSION.class, "SECURITY_PATCH", profile.securityPatch);
        }
    }

    private static void setPropValue(Class<?> clazz, String key, Object value) {
        try {
            Field field = clazz.getDeclaredField(key);
            field.setAccessible(true);
            field.set(null, value);
            field.setAccessible(false);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            Log.e(TAG, "Failed to set " + clazz.getSimpleName() + "." + key, e);
        }
    }
}
