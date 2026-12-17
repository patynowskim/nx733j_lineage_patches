package com.android.settings.display;

import android.content.Context;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

/** Reads and updates {@link Settings.Secure#THEME_CUSTOMIZATION_OVERLAY_PACKAGES} JSON safely. */
final class ThemeCustomizationHelper {
    private static final String TAG = "ThemeCustomizationHelper";
    private static final String TIMESTAMP_FIELD = "_applied_timestamp";

    private ThemeCustomizationHelper() {}

    static JSONObject readJson(Context context) {
        final String raw = Settings.Secure.getStringForUser(
                context.getContentResolver(),
                Settings.Secure.THEME_CUSTOMIZATION_OVERLAY_PACKAGES,
                UserHandle.myUserId());
        if (TextUtils.isEmpty(raw)) {
            return new JSONObject();
        }
        try {
            return new JSONObject(raw);
        } catch (JSONException e) {
            Log.w(TAG, "Invalid theme customization JSON, resetting", e);
            return new JSONObject();
        }
    }

    static String getCategory(Context context, String category) {
        return readJson(context).optString(category, null);
    }

    static boolean putCategory(Context context, String category, String valueOrNull) {
        try {
            JSONObject obj = readJson(context);
            if (TextUtils.isEmpty(valueOrNull)) {
                obj.remove(category);
            } else {
                obj.put(category, valueOrNull);
            }
            obj.put(TIMESTAMP_FIELD, System.currentTimeMillis());
            return Settings.Secure.putStringForUser(
                    context.getContentResolver(),
                    Settings.Secure.THEME_CUSTOMIZATION_OVERLAY_PACKAGES,
                    obj.toString(),
                    UserHandle.myUserId());
        } catch (JSONException e) {
            Log.w(TAG, "Failed to update theme customization JSON for " + category, e);
            return false;
        }
    }
}
