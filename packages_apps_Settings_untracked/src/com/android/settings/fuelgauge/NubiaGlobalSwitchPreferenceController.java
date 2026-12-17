/*
 * SPDX-License-Identifier: Apache-2.0
 */
package com.android.settings.fuelgauge;

import android.content.Context;
import android.provider.Settings;

import com.android.settings.core.TogglePreferenceController;

import java.io.File;

/**
 * Switch bound to a Settings.Global integer named after the preference key. Used for the Nubia
 * charging features, which are implemented by NubiaBatteryService in system_server.
 */
public class NubiaGlobalSwitchPreferenceController extends TogglePreferenceController {
    private static final String NODE = "/sys/class/qcom-battery/battery_charging_enabled";

    public NubiaGlobalSwitchPreferenceController(Context context, String key) {
        super(context, key);
    }

    @Override
    public int getAvailabilityStatus() {
        return new File(NODE).exists() ? AVAILABLE : UNSUPPORTED_ON_DEVICE;
    }

    @Override
    public boolean isChecked() {
        return Settings.Global.getInt(mContext.getContentResolver(), getPreferenceKey(), 0) == 1;
    }

    @Override
    public boolean setChecked(boolean isChecked) {
        return Settings.Global.putInt(mContext.getContentResolver(), getPreferenceKey(),
                isChecked ? 1 : 0);
    }

    @Override
    public int getSliceHighlightMenuRes() {
        return 0;
    }
}
