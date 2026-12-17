package com.android.settings.display;

import android.content.Context;
import android.text.TextUtils;

import androidx.preference.ListPreference;
import androidx.preference.Preference;

import com.android.settings.R;
import com.android.settings.core.BasePreferenceController;

/** Allows picking the Material You / Monet palette style directly in Display -> Appearance. */
public class MonetStylePreferenceController extends BasePreferenceController
        implements Preference.OnPreferenceChangeListener {
    private static final String CATEGORY_THEME_STYLE = "android.theme.customization.theme_style";
    private static final String DEFAULT_STYLE = "TONAL_SPOT";

    public MonetStylePreferenceController(Context context, String preferenceKey) {
        super(context, preferenceKey);
    }

    @Override
    public int getAvailabilityStatus() {
        return AVAILABLE;
    }

    @Override
    public void updateState(Preference preference) {
        if (!(preference instanceof ListPreference)) return;
        final ListPreference listPref = (ListPreference) preference;
        final String current = ThemeCustomizationHelper.getCategory(
                mContext, CATEGORY_THEME_STYLE);
        final String resolved = TextUtils.isEmpty(current) ? DEFAULT_STYLE : current;
        if (listPref.findIndexOfValue(resolved) >= 0) {
            listPref.setValue(resolved);
        } else {
            listPref.setValue(DEFAULT_STYLE);
        }
        listPref.setSummary(listPref.getEntry());
    }

    @Override
    public CharSequence getSummary() {
        final String current = ThemeCustomizationHelper.getCategory(
                mContext, CATEGORY_THEME_STYLE);
        final String resolved = TextUtils.isEmpty(current) ? DEFAULT_STYLE : current;
        final CharSequence[] values = mContext.getResources().getTextArray(
                R.array.theme_style_values);
        final CharSequence[] entries = mContext.getResources().getTextArray(
                R.array.theme_style_entries);
        for (int i = 0; i < values.length && i < entries.length; i++) {
            if (TextUtils.equals(values[i], resolved)) {
                return entries[i];
            }
        }
        return super.getSummary();
    }

    @Override
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        if (ThemeCustomizationHelper.putCategory(
                mContext, CATEGORY_THEME_STYLE, (String) newValue)) {
            updateState(preference);
            return true;
        }
        return false;
    }
}
