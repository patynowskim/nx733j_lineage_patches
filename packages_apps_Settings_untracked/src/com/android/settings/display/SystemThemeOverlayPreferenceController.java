package com.android.settings.display;

import android.content.Context;
import android.content.om.IOverlayManager;
import android.content.om.OverlayInfo;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;

import androidx.preference.ListPreference;
import androidx.preference.Preference;

import com.android.settings.R;
import com.android.settings.core.BasePreferenceController;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;

/**
 * Exposes system-wide RRO category selectors (fonts, icon shapes) in Display -> Appearance
 * backed by {@link android.provider.Settings.Secure#THEME_CUSTOMIZATION_OVERLAY_PACKAGES}.
 */
public class SystemThemeOverlayPreferenceController extends BasePreferenceController
        implements Preference.OnPreferenceChangeListener {
    private static final String TAG = "SystemThemeOverlayPC";
    private static final String KEY_SYSTEM_FONT = "system_font";
    private static final String KEY_SYSTEM_ICON_SHAPE = "system_icon_shape";
    private static final String CATEGORY_FONT = "android.theme.customization.font";
    private static final String CATEGORY_SHAPE = "android.theme.customization.adaptive_icon_shape";
    private static final String PACKAGE_DEFAULT = "__default__";

    private final String mCategory;
    private final IOverlayManager mOverlayManager;
    private final PackageManager mPackageManager;

    public SystemThemeOverlayPreferenceController(Context context, String preferenceKey) {
        super(context, preferenceKey);
        mCategory = KEY_SYSTEM_FONT.equals(preferenceKey) ? CATEGORY_FONT
                : KEY_SYSTEM_ICON_SHAPE.equals(preferenceKey) ? CATEGORY_SHAPE : "";
        mOverlayManager = IOverlayManager.Stub.asInterface(
                ServiceManager.getService(Context.OVERLAY_SERVICE));
        mPackageManager = context.getPackageManager();
    }

    @Override
    public int getAvailabilityStatus() {
        if (TextUtils.isEmpty(mCategory) || mOverlayManager == null) {
            return UNSUPPORTED_ON_DEVICE;
        }
        return getCategoryOverlays().isEmpty() ? UNSUPPORTED_ON_DEVICE : AVAILABLE;
    }

    @Override
    public void updateState(Preference preference) {
        if (!(preference instanceof ListPreference)) return;
        final ListPreference listPref = (ListPreference) preference;
        final List<OverlayInfo> infos = getCategoryOverlays();

        final Collator collator = Collator.getInstance();
        infos.sort((a, b) -> collator.compare(
                loadOverlayLabel(a).toString(), loadOverlayLabel(b).toString()));

        final List<CharSequence> entries = new ArrayList<>();
        final List<CharSequence> values = new ArrayList<>();
        entries.add(mContext.getString(R.string.overlay_option_device_default));
        values.add(PACKAGE_DEFAULT);

        String active = resolveActivePackage(infos);
        for (OverlayInfo info : infos) {
            entries.add(loadOverlayLabel(info));
            values.add(info.packageName);
        }

        listPref.setEntries(entries.toArray(new CharSequence[0]));
        listPref.setEntryValues(values.toArray(new CharSequence[0]));
        listPref.setValue(TextUtils.isEmpty(active) ? PACKAGE_DEFAULT : active);
        listPref.setSummary(listPref.getEntry());
    }

    @Override
    public CharSequence getSummary() {
        final List<OverlayInfo> infos = getCategoryOverlays();
        final String active = resolveActivePackage(infos);
        if (!TextUtils.isEmpty(active)) {
            for (OverlayInfo info : infos) {
                if (active.equals(info.packageName)) {
                    return loadOverlayLabel(info);
                }
            }
        }
        return mContext.getString(R.string.overlay_option_device_default);
    }

    @Override
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        final String value = (String) newValue;
        final String target = PACKAGE_DEFAULT.equals(value) ? null : value;
        if (ThemeCustomizationHelper.putCategory(mContext, mCategory, target)) {
            updateState(preference);
            return true;
        }
        return false;
    }

    private String resolveActivePackage(List<OverlayInfo> infos) {
        final String stored = ThemeCustomizationHelper.getCategory(mContext, mCategory);
        if (!TextUtils.isEmpty(stored)) {
            for (OverlayInfo info : infos) {
                if (stored.equals(info.packageName)) {
                    return stored;
                }
            }
        }
        for (OverlayInfo info : infos) {
            if (info.isEnabled()) {
                return info.packageName;
            }
        }
        return null;
    }

    private List<OverlayInfo> getCategoryOverlays() {
        final List<OverlayInfo> result = new ArrayList<>();
        if (mOverlayManager == null || TextUtils.isEmpty(mCategory)) return result;
        try {
            final List<OverlayInfo> all = mOverlayManager.getOverlayInfosForTarget(
                    "android", UserHandle.myUserId());
            if (all != null) {
                for (OverlayInfo info : all) {
                    if (mCategory.equals(info.category)) {
                        result.add(info);
                    }
                }
            }
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to query overlays for " + mCategory, e);
        }
        return result;
    }

    private CharSequence loadOverlayLabel(OverlayInfo info) {
        try {
            return mPackageManager.getApplicationInfo(info.packageName, 0)
                    .loadLabel(mPackageManager);
        } catch (PackageManager.NameNotFoundException e) {
            return info.packageName;
        }
    }
}
