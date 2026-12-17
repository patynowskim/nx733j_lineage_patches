package com.android.settings.display;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.UserHandle;

import com.android.settings.R;
import com.android.settings.core.TogglePreferenceController;

import lineageos.providers.LineageSettings;

/** Exposes Lineage's OLED pure black dark-theme toggle directly under Display -> Appearance. */
public class PureBlackPreferenceController extends TogglePreferenceController {
    private static final String BLACK_THEME_PKG = "org.lineageos.overlay.customization.blacktheme";

    public PureBlackPreferenceController(Context context, String key) {
        super(context, key);
    }

    @Override
    public boolean isChecked() {
        return LineageSettings.Secure.getIntForUser(
                mContext.getContentResolver(),
                LineageSettings.Secure.BERRY_BLACK_THEME,
                0,
                UserHandle.myUserId()) == 1;
    }

    @Override
    public boolean setChecked(boolean isChecked) {
        return LineageSettings.Secure.putIntForUser(
                mContext.getContentResolver(),
                LineageSettings.Secure.BERRY_BLACK_THEME,
                isChecked ? 1 : 0,
                UserHandle.myUserId());
    }

    @Override
    public int getAvailabilityStatus() {
        try {
            mContext.getPackageManager().getPackageInfo(BLACK_THEME_PKG, 0);
            return AVAILABLE;
        } catch (PackageManager.NameNotFoundException e) {
            return UNSUPPORTED_ON_DEVICE;
        }
    }

    @Override
    public int getSliceHighlightMenuRes() {
        return R.string.menu_key_display;
    }
}
