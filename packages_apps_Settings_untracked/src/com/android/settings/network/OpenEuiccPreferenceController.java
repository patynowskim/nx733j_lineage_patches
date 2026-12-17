package com.android.settings.network;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

import androidx.preference.Preference;

import com.android.settings.core.BasePreferenceController;

/** Exposes OpenEUICC eSIM manager inside Settings -> Network & internet without cluttering the launcher. */
public class OpenEuiccPreferenceController extends BasePreferenceController {
    private static final String OPENEUI_PKG = "im.angry.openeuicc";
    private static final String OPENEUI_ACT = "im.angry.openeuicc.ui.PrivilegedMainActivity";

    public OpenEuiccPreferenceController(Context context, String preferenceKey) {
        super(context, preferenceKey);
    }

    @Override
    public int getAvailabilityStatus() {
        try {
            mContext.getPackageManager().getPackageInfo(OPENEUI_PKG, 0);
            return AVAILABLE;
        } catch (PackageManager.NameNotFoundException e) {
            return UNSUPPORTED_ON_DEVICE;
        }
    }

    @Override
    public boolean handlePreferenceTreeClick(Preference preference) {
        if (getPreferenceKey().equals(preference.getKey())) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(OPENEUI_PKG, OPENEUI_ACT));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            mContext.startActivity(intent);
            return true;
        }
        return super.handlePreferenceTreeClick(preference);
    }
}
