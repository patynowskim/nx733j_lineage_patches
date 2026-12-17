/*
 * SPDX-License-Identifier: Apache-2.0
 */
package com.android.settings.nubia;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.provider.Settings;

import com.android.settings.core.TogglePreferenceController;

/**
 * DTS:X Ultra on/off. Uses the broadcast API of the ported DTS app; the last requested state is
 * mirrored in Settings.Global so the switch has a state to show.
 */
public class NubiaDtsSwitchPreferenceController extends TogglePreferenceController {
    private static final String PKG = "com.dts.dtsxultra";
    private static final String KEY = "nubia_dts_enabled";

    public NubiaDtsSwitchPreferenceController(Context context, String key) {
        super(context, key);
    }

    @Override
    public int getAvailabilityStatus() {
        try {
            mContext.getPackageManager().getPackageInfo(PKG, 0);
            return AVAILABLE;
        } catch (PackageManager.NameNotFoundException e) {
            return UNSUPPORTED_ON_DEVICE;
        }
    }

    @Override
    public boolean isChecked() {
        return Settings.Global.getInt(mContext.getContentResolver(), KEY, 1) == 1;
    }

    @Override
    public boolean setChecked(boolean isChecked) {
        Intent intent = new Intent(isChecked ? "dts.dtssdk.intent.action.SET_DTS_ENABLED"
                : "dts.dtssdk.intent.action.SET_DTS_DISABLED").setPackage(PKG);
        mContext.sendBroadcast(intent);
        return Settings.Global.putInt(mContext.getContentResolver(), KEY, isChecked ? 1 : 0);
    }

    @Override
    public int getSliceHighlightMenuRes() {
        return 0;
    }
}
