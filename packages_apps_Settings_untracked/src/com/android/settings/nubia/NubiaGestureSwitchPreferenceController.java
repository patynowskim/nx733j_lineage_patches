/*
 * SPDX-License-Identifier: Apache-2.0
 */
package com.android.settings.nubia;

import android.content.Context;

import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.preference.TwoStatePreference;

import com.android.settings.core.BasePreferenceController;

/** Switch whose preference key is a ZTE gesture setting key (see NubiaGestureClient). */
public class NubiaGestureSwitchPreferenceController extends BasePreferenceController
        implements Preference.OnPreferenceChangeListener {
    private TwoStatePreference mPreference;

    public NubiaGestureSwitchPreferenceController(Context context, String key) {
        super(context, key);
    }

    @Override
    public int getAvailabilityStatus() {
        return NubiaGestureClient.isAvailable(mContext) ? AVAILABLE : UNSUPPORTED_ON_DEVICE;
    }

    @Override
    public void displayPreference(PreferenceScreen screen) {
        super.displayPreference(screen);
        mPreference = screen.findPreference(getPreferenceKey());
        if (mPreference == null || getAvailabilityStatus() != AVAILABLE) return;
        mPreference.setOnPreferenceChangeListener(this);
        NubiaGestureClient.get(mContext, getPreferenceKey(), value -> mPreference.setChecked(value));
    }

    @Override
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        NubiaGestureClient.set(mContext, getPreferenceKey(), (Boolean) newValue);
        return true;
    }
}
