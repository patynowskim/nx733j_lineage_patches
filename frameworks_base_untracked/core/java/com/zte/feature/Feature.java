/*
 * Compatibility shim for the ZTE/Nubia "Feature" framework class that the ported
 * stock ZTE apps expect on the boot classpath. Re-implemented from the stock
 * semantics: every lookup reads the vendor property "ro.vendor.feature.<lowercase key>".
 */
package com.zte.feature;

import android.os.Bundle;
import android.os.SystemProperties;

import java.io.PrintWriter;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/** @hide */
public class Feature {
    private static final String PREFIX = "ro.vendor.feature.";
    public static final String UNKNOWN = "unknown";
    public static final String TESTJAVAFEATURE = get("testjavafeature");
    public static final int ZygotePid = -1;

    private static String key(String feature) {
        return PREFIX + feature.toLowerCase(Locale.ENGLISH);
    }

    public static String get(String feature) {
        return SystemProperties.get(key(feature), "");
    }

    public static String get(String feature, String def) {
        return SystemProperties.get(key(feature), def);
    }

    public static boolean getBoolean(String feature, boolean def) {
        return SystemProperties.getBoolean(key(feature), def);
    }

    public static int getInt(String feature, int def) {
        return SystemProperties.getInt(key(feature), def);
    }

    public static long getLong(String feature, long def) {
        return SystemProperties.getLong(key(feature), def);
    }

    public static boolean getCtsRunningStatus() {
        return SystemProperties.getBoolean("persist.sys.stc", false);
    }

    public static void setCtsRunningStatus(boolean status) {
        SystemProperties.set("persist.sys.stc", String.valueOf(status));
    }

    public static int getZygotPid() {
        return -1;
    }

    public static Map<String, Bundle> getAllCachedFeatures() {
        return new TreeMap<>();
    }

    public static Bundle getSingleCachedFeature(Bundle params) {
        return null;
    }

    public static void preCacheFeatures(Map<String, Bundle> features) {
    }

    public static void dump(PrintWriter pw) {
    }
}
