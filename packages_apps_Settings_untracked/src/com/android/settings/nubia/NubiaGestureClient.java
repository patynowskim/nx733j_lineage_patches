/*
 * SPDX-License-Identifier: Apache-2.0
 */
package com.android.settings.nubia;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/**
 * Talks to the headless ZTE gesture engine (com.zte.zgesture.GestureService) through its
 * ISettingProvider binder interface (setBoolen = 1, getBoolen = 2), so that gestures are
 * configured from the regular Settings UI instead of the stock ZTE screens.
 */
public final class NubiaGestureClient {
    private static final String TAG = "NubiaGestureClient";
    private static final String PKG = "com.zte.zgesture";
    private static final String CLS = "com.zte.zgesture.GestureService";
    private static final String DESCRIPTOR = "com.zte.zgesture.provider.ISettingProvider";
    private static final int TX_SET_BOOLEAN = 1;
    private static final int TX_GET_BOOLEAN = 2;

    public interface Callback {
        void onValue(boolean value);
    }

    private interface BinderTask {
        void run(IBinder binder) throws Exception;
    }

    private NubiaGestureClient() {}

    public static boolean isAvailable(Context context) {
        try {
            ApplicationInfo info = context.getPackageManager().getApplicationInfo(PKG, 0);
            return info.enabled;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    public static void get(Context context, String key, Callback callback) {
        withBinder(context, binder -> {
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(key);
                binder.transact(TX_GET_BOOLEAN, data, reply, 0);
                reply.readException();
                callback.onValue(reply.readInt() != 0);
            } finally {
                data.recycle();
                reply.recycle();
            }
        });
    }

    public static void set(Context context, String key, boolean value) {
        withBinder(context, binder -> {
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(key);
                data.writeInt(value ? 1 : 0);
                binder.transact(TX_SET_BOOLEAN, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        });
    }

    private static void withBinder(Context context, BinderTask task) {
        final Context app = context.getApplicationContext();
        Intent intent = new Intent(CLS).setComponent(new ComponentName(PKG, CLS));
        ServiceConnection connection = new ServiceConnection() {
            @Override
            public void onServiceConnected(ComponentName name, IBinder service) {
                try {
                    task.run(service);
                } catch (Exception e) {
                    Log.w(TAG, "gesture service call failed", e);
                } finally {
                    app.unbindService(this);
                }
            }

            @Override
            public void onServiceDisconnected(ComponentName name) {}
        };
        if (!app.bindService(intent, connection, Context.BIND_AUTO_CREATE)) {
            Log.w(TAG, "cannot bind " + CLS);
        }
    }
}
