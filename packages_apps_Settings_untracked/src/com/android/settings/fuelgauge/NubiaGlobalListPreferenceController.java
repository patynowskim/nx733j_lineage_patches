/*
 * SPDX-License-Identifier: Apache-2.0
 */
package com.android.settings.fuelgauge;

import android.content.Context;
import android.provider.Settings;

import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;

import com.android.settings.core.BasePreferenceController;

import java.io.File;

/** List preference bound to a Settings.Global integer named after the preference key. */
public class NubiaGlobalListPreferenceController extends BasePreferenceController
        implements Preference.OnPreferenceChangeListener {
    private static final String NODE = "/sys/class/qcom-battery/battery_charging_enabled";
    private ListPreference mPreference;

    public NubiaGlobalListPreferenceController(Context context, String key) {
        super(context, key);
    }

    @Override
    public int getAvailabilityStatus() {
        return new File(NODE).exists() ? AVAILABLE : UNSUPPORTED_ON_DEVICE;
    }

    @Override
    public void displayPreference(PreferenceScreen screen) {
        super.displayPreference(screen);
        mPreference = screen.findPreference(getPreferenceKey());
        if (mPreference != null) mPreference.setOnPreferenceChangeListener(this);
    }

    @Override
    public void updateState(Preference preference) {
        int def = "nubia_charge_limit".equals(getPreferenceKey()) ? 100 : 0;
        ((ListPreference) preference).setValue(Integer.toString(
                Settings.Global.getInt(mContext.getContentResolver(), getPreferenceKey(), def)));
    }

    @Override
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        Settings.Global.putInt(mContext.getContentResolver(), getPreferenceKey(),
                Integer.parseInt((String) newValue));
        return true;
    }
}
