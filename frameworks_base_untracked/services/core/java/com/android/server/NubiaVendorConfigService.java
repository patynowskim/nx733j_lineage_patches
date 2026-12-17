/*
 * Compatibility implementation of ZTE/Nubia's "vendorconfig" binder service
 * (com.zte.vendorconfig.IVendorConfig) inside system_server. Persists key-value pairs to
 * /data/system/nubia_vendorconfig.xml instead of touching the raw ztecfg block partition.
 */
package com.android.server;

import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.AtomicFile;
import android.util.Slog;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

final class NubiaVendorConfigService extends Binder {
    private static final String TAG = "NubiaVendorConfig";
    private static final String DESCRIPTOR = "com.zte.vendorconfig.IVendorConfig";
    private static final String STORE_PATH = "/data/system/nubia_vendorconfig.xml";

    private static final int CFGSUCCESS = 1;
    private static final int CFGFAILED = -1;

    private static final int TX_CFG_SET_INT = FIRST_CALL_TRANSACTION;      // 1
    private static final int TX_CFG_SET = FIRST_CALL_TRANSACTION + 1;      // 2
    private static final int TX_CFG_GET_INT = FIRST_CALL_TRANSACTION + 2;  // 3
    private static final int TX_CFG_GET = FIRST_CALL_TRANSACTION + 3;      // 4
    private static final int TX_UNSET = FIRST_CALL_TRANSACTION + 4;        // 5

    private final Object mLock = new Object();
    private final Map<String, String> mValues = new HashMap<>();
    private final AtomicFile mStore = new AtomicFile(new File(STORE_PATH));
    private boolean mStorageReady;
    private boolean mDirty;

    NubiaVendorConfigService() {
        attachInterface(null, DESCRIPTOR);
    }

    void onBootCompleted() {
        synchronized (mLock) {
            mStorageReady = true;
            if (mStore.exists()) {
                Properties props = new Properties();
                try (FileInputStream in = mStore.openRead()) {
                    props.loadFromXML(in);
                    for (String k : props.stringPropertyNames()) {
                        mValues.putIfAbsent(k, props.getProperty(k));
                    }
                } catch (IOException e) {
                    Slog.w(TAG, "Failed to load vendorconfig store", e);
                }
            }
            if (mDirty) {
                saveLocked();
            }
        }
    }

    @Override
    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags)
            throws RemoteException {
        if (code == INTERFACE_TRANSACTION) {
            reply.writeString(DESCRIPTOR);
            return true;
        }
        switch (code) {
            case TX_CFG_SET_INT: {
                data.enforceInterface(DESCRIPTOR);
                String key = data.readString();
                int value = data.readInt();
                int rc = setValue(key, Integer.toString(value));
                reply.writeNoException();
                reply.writeInt(rc);
                return true;
            }
            case TX_CFG_SET: {
                data.enforceInterface(DESCRIPTOR);
                String key = data.readString();
                String value = data.readString();
                int rc = setValue(key, value);
                reply.writeNoException();
                reply.writeInt(rc);
                return true;
            }
            case TX_CFG_GET_INT: {
                data.enforceInterface(DESCRIPTOR);
                String key = data.readString();
                int def = data.readInt();
                int res = getInt(key, def);
                reply.writeNoException();
                reply.writeInt(res);
                return true;
            }
            case TX_CFG_GET: {
                data.enforceInterface(DESCRIPTOR);
                String key = data.readString();
                String def = data.readString();
                String res = getString(key, def);
                reply.writeNoException();
                reply.writeString(res);
                return true;
            }
            case TX_UNSET: {
                data.enforceInterface(DESCRIPTOR);
                String key = data.readString();
                int rc = unset(key);
                reply.writeNoException();
                reply.writeInt(rc);
                return true;
            }
            default:
                return super.onTransact(code, data, reply, flags);
        }
    }

    private int setValue(String key, String value) {
        if (key == null || value == null) return CFGFAILED;
        synchronized (mLock) {
            mValues.put(key, value);
            mDirty = true;
            if (mStorageReady) saveLocked();
        }
        return CFGSUCCESS;
    }

    private int getInt(String key, int def) {
        if (key == null) return def;
        synchronized (mLock) {
            String v = mValues.get(key);
            if (v == null) return def;
            try {
                return Integer.parseInt(v);
            } catch (NumberFormatException e) {
                return def;
            }
        }
    }

    private String getString(String key, String def) {
        if (key == null) return def;
        synchronized (mLock) {
            String v = mValues.get(key);
            return v != null ? v : def;
        }
    }

    private int unset(String key) {
        if (key == null) return CFGFAILED;
        synchronized (mLock) {
            if (mValues.remove(key) != null) {
                mDirty = true;
                if (mStorageReady) saveLocked();
            }
        }
        return CFGSUCCESS;
    }

    private void saveLocked() {
        Properties props = new Properties();
        props.putAll(mValues);
        FileOutputStream out = null;
        try {
            out = mStore.startWrite();
            props.storeToXML(out, "Nubia vendorconfig store");
            mStore.finishWrite(out);
            mDirty = false;
        } catch (IOException e) {
            Slog.w(TAG, "Failed to save vendorconfig store", e);
            if (out != null) mStore.failWrite(out);
        }
    }
}
