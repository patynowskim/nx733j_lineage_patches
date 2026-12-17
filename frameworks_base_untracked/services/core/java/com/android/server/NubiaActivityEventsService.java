/*
 * Compatibility implementation of ZTE/Nubia's "activityevent" binder service
 * (com.zte.activityevent.IActivityEventsServer) inside system_server. Uses TaskStackListener
 * to notify registered Nubia/GameSpace clients about foreground activity/task changes.
 */
package com.android.server;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.TaskStackListener;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Slog;
import android.view.Display;

import com.android.internal.os.BackgroundThread;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class NubiaActivityEventsService extends Binder {
    private static final String TAG = "NubiaActivityEvents";
    private static final String DESCRIPTOR = "com.zte.activityevent.IActivityEventsServer";
    private static final String CB_DESCRIPTOR = "com.zte.activityevent.IActivityEventsCallback";
    private static final String CB_NUBIA_DESCRIPTOR =
            "com.zte.activityevent.IActivityEventsCallbackNubia";
    private static final String CB_INNER_DESCRIPTOR =
            "com.zte.activityevent.IActivityInnerListenerCallback";
    private static final Uri GAME_ADD_URI =
            Uri.parse("content://cn.nubia.gamelauncher.db.AppAddProvider/appadd?notify=false");

    private static final int EVENT_RESUME_ACTIVITY = 1;
    private static final int EVENT_COMPLETE_RESUME = 128;
    private static final int EVENT_MOVE_TASK_TO_FRONT = 256;
    private static final int EVENT_TOP_RESUMED_GAINED = 4096;
    private static final int EVENT_TASK_REMOVED = 16384;
    private static final int FOREGROUND_MASK =
            EVENT_RESUME_ACTIVITY | EVENT_COMPLETE_RESUME
                    | EVENT_MOVE_TASK_TO_FRONT | EVENT_TOP_RESUMED_GAINED;

    private static final int TX_ADD_INNER_CB = FIRST_CALL_TRANSACTION;         // 1
    private static final int TX_ADD_CB = FIRST_CALL_TRANSACTION + 1;           // 2
    private static final int TX_ADD_NUBIA_CB = FIRST_CALL_TRANSACTION + 2;     // 3
    private static final int TX_DEL_CB = FIRST_CALL_TRANSACTION + 3;           // 4
    private static final int TX_DEL_INNER_CB = FIRST_CALL_TRANSACTION + 4;     // 5
    private static final int TX_DEL_NUBIA_CB = FIRST_CALL_TRANSACTION + 5;     // 6
    private static final int TX_COLLECT = FIRST_CALL_TRANSACTION + 6;          // 7
    private static final int TX_VISIBLE_PKGS = FIRST_CALL_TRANSACTION + 7;     // 8
    private static final int TX_FIRST_INSTALL = FIRST_CALL_TRANSACTION + 8;    // 9
    private static final int TX_HAS_GAME_FG = FIRST_CALL_TRANSACTION + 9;      // 10

    private static final class CallbackEntry {
        final IBinder binder;
        final int mask;
        final DeathRecipient death;

        CallbackEntry(IBinder binder, int mask, DeathRecipient death) {
            this.binder = binder;
            this.mask = mask;
            this.death = death;
        }
    }

    private final Context mContext;
    private final Handler mBgHandler = BackgroundThread.getHandler();
    private final Object mLock = new Object();
    private final Map<String, CallbackEntry> mCallbacks = new HashMap<>();
    private final Map<String, CallbackEntry> mNubiaCallbacks = new HashMap<>();
    private final Map<String, CallbackEntry> mInnerCallbacks = new HashMap<>();
    private final Map<Integer, String> mTaskPackages = new HashMap<>();

    private String mTopPkg = "";
    private String mTopCls = "";
    private int mTopTaskId = -1;

    NubiaActivityEventsService(Context context) {
        mContext = context;
        attachInterface(null, DESCRIPTOR);
    }

    void onBootCompleted() {
        try {
            IActivityTaskManager atm = ActivityTaskManager.getService();
            atm.registerTaskStackListener(new TaskStackListener() {
                @Override
                public void onTaskMovedToFront(ActivityManager.RunningTaskInfo taskInfo) {
                    mBgHandler.post(() -> handleTopTask(taskInfo));
                }

                @Override
                public void onTaskStackChanged() {
                    mBgHandler.post(() -> pollTopTask());
                }

                @Override
                public void onTaskRemoved(int taskId) {
                    mBgHandler.post(() -> handleTaskRemoved(taskId));
                }
            });
            mBgHandler.post(this::pollTopTask);
        } catch (RemoteException e) {
            Slog.w(TAG, "Failed to register TaskStackListener", e);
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
            case TX_ADD_INNER_CB:
                return handleAdd(data, reply, mInnerCallbacks);
            case TX_ADD_CB:
                return handleAdd(data, reply, mCallbacks);
            case TX_ADD_NUBIA_CB:
                return handleAdd(data, reply, mNubiaCallbacks);
            case TX_DEL_CB:
                return handleDel(data, reply, mCallbacks);
            case TX_DEL_INNER_CB:
                return handleDel(data, reply, mInnerCallbacks);
            case TX_DEL_NUBIA_CB:
                return handleDel(data, reply, mNubiaCallbacks);
            case TX_COLLECT: {
                data.enforceInterface(DESCRIPTOR);
                int eventType = data.readInt();
                String pkg = data.readString();
                String cls = data.readString();
                String winTitle = data.readString();
                int uid = data.readInt();
                int pid = data.readInt();
                int taskId = data.readInt();
                data.readString(); // customList
                dispatchEvent(eventType, pkg, cls, winTitle, uid, pid, taskId);
                reply.writeNoException();
                return true;
            }
            case TX_VISIBLE_PKGS: {
                data.enforceInterface(DESCRIPTOR);
                List<Bundle> list = getVisiblePackageDates();
                reply.writeNoException();
                reply.writeTypedList(list,
                        android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                return true;
            }
            case TX_FIRST_INSTALL: {
                data.enforceInterface(DESCRIPTOR);
                String pkg = data.readString();
                long ts = getFirstInstallTime(pkg);
                reply.writeNoException();
                reply.writeLong(ts);
                return true;
            }
            case TX_HAS_GAME_FG: {
                data.enforceInterface(DESCRIPTOR);
                boolean hasGame = hasGameAppForeground();
                reply.writeNoException();
                reply.writeBoolean(hasGame);
                return true;
            }
            default:
                return super.onTransact(code, data, reply, flags);
        }
    }

    private boolean handleAdd(Parcel data, Parcel reply, Map<String, CallbackEntry> map) {
        data.enforceInterface(DESCRIPTOR);
        String pkg = data.readString();
        IBinder cb = data.readStrongBinder();
        int mask = data.readInt();
        boolean ok = false;
        if (pkg != null && cb != null) {
            DeathRecipient death = () -> removeByBinder(map, pkg, cb);
            try {
                cb.linkToDeath(death, 0);
                synchronized (mLock) {
                    CallbackEntry prev = map.put(pkg, new CallbackEntry(cb, mask, death));
                    if (prev != null) prev.binder.unlinkToDeath(prev.death, 0);
                }
                ok = true;
            } catch (RemoteException e) {
                Slog.w(TAG, "Callback already dead for " + pkg);
            }
        }
        reply.writeNoException();
        reply.writeBoolean(ok);
        return true;
    }

    private boolean handleDel(Parcel data, Parcel reply, Map<String, CallbackEntry> map) {
        data.enforceInterface(DESCRIPTOR);
        String pkg = data.readString();
        boolean removed = false;
        if (pkg != null) {
            synchronized (mLock) {
                CallbackEntry prev = map.remove(pkg);
                if (prev != null) {
                    prev.binder.unlinkToDeath(prev.death, 0);
                    removed = true;
                }
            }
        }
        reply.writeNoException();
        reply.writeBoolean(removed);
        return true;
    }

    private void removeByBinder(Map<String, CallbackEntry> map, String pkg, IBinder cb) {
        synchronized (mLock) {
            CallbackEntry cur = map.get(pkg);
            if (cur != null && cur.binder == cb) {
                map.remove(pkg);
            }
        }
    }

    private void pollTopTask() {
        try {
            List<ActivityManager.RunningTaskInfo> tasks = ActivityTaskManager.getService()
                    .getTasks(1, false, false, Display.DEFAULT_DISPLAY);
            if (tasks != null && !tasks.isEmpty()) {
                handleTopTask(tasks.get(0));
            }
        } catch (RemoteException e) {
            Slog.w(TAG, "getTasks failed", e);
        }
    }

    private void handleTopTask(ActivityManager.RunningTaskInfo info) {
        if (info == null || info.topActivity == null) return;
        ComponentName top = info.topActivity;
        String pkg = top.getPackageName();
        String cls = top.getClassName();
        if (pkg == null) return;

        boolean changed;
        synchronized (mLock) {
            mTaskPackages.put(info.taskId, pkg);
            changed = !pkg.equals(mTopPkg) || !cls.equals(mTopCls) || info.taskId != mTopTaskId;
            mTopPkg = pkg;
            mTopCls = cls;
            mTopTaskId = info.taskId;
        }
        if (changed) {
            dispatchEvent(EVENT_MOVE_TASK_TO_FRONT, pkg, cls, pkg, 0, 0, info.taskId);
            dispatchEvent(EVENT_RESUME_ACTIVITY, pkg, cls, pkg, 0, 0, info.taskId);
        }
    }

    private void handleTaskRemoved(int taskId) {
        String pkg;
        synchronized (mLock) {
            pkg = mTaskPackages.remove(taskId);
        }
        if (pkg != null) {
            dispatchEvent(EVENT_TASK_REMOVED, pkg, "", pkg, 0, 0, taskId);
        }
    }

    private void dispatchEvent(int eventType, String pkg, String cls, String winTitle,
            int uid, int pid, int taskId) {
        List<CallbackEntry> stdList;
        List<CallbackEntry> nubiaList;
        List<CallbackEntry> innerList;
        synchronized (mLock) {
            stdList = collectMatchingLocked(mCallbacks, eventType);
            nubiaList = collectMatchingLocked(mNubiaCallbacks, eventType);
            innerList = collectMatchingLocked(mInnerCallbacks, eventType);
        }
        for (CallbackEntry e : stdList) {
            notifyStandard(e.binder, eventType, pkg, cls, winTitle);
        }
        if ((eventType & FOREGROUND_MASK) != 0 && pkg != null) {
            for (CallbackEntry e : nubiaList) {
                notifyNubia(e.binder, pkg);
            }
        }
        for (CallbackEntry e : innerList) {
            notifyInner(e.binder, eventType, pkg, cls, winTitle, uid, pid, taskId);
        }
    }

    private static List<CallbackEntry> collectMatchingLocked(
            Map<String, CallbackEntry> map, int eventType) {
        List<CallbackEntry> out = new ArrayList<>();
        Iterator<CallbackEntry> it = map.values().iterator();
        while (it.hasNext()) {
            CallbackEntry e = it.next();
            if (!e.binder.isBinderAlive()) {
                it.remove();
                continue;
            }
            if ((e.mask & eventType) != 0) {
                out.add(e);
            }
        }
        return out;
    }

    private static void notifyStandard(IBinder cb, int eventType, String pkg, String cls,
            String winTitle) {
        Parcel data = Parcel.obtain();
        try {
            data.writeInterfaceToken(CB_DESCRIPTOR);
            data.writeInt(eventType);
            data.writeString(pkg);
            data.writeString(cls);
            data.writeString(winTitle);
            cb.transact(FIRST_CALL_TRANSACTION, data, null, IBinder.FLAG_ONEWAY);
        } catch (RemoteException ignored) {
        } finally {
            data.recycle();
        }
    }

    private static void notifyNubia(IBinder cb, String pkg) {
        Parcel data = Parcel.obtain();
        try {
            data.writeInterfaceToken(CB_NUBIA_DESCRIPTOR);
            data.writeString(pkg);
            cb.transact(FIRST_CALL_TRANSACTION, data, null, IBinder.FLAG_ONEWAY);
        } catch (RemoteException ignored) {
        } finally {
            data.recycle();
        }
    }

    private static void notifyInner(IBinder cb, int eventType, String pkg, String cls,
            String winTitle, int uid, int pid, int taskId) {
        Parcel data = Parcel.obtain();
        try {
            data.writeInterfaceToken(CB_INNER_DESCRIPTOR);
            data.writeInt(eventType);
            data.writeString(pkg);
            data.writeString(cls);
            data.writeString(winTitle);
            data.writeInt(uid);
            data.writeInt(pid);
            data.writeInt(taskId);
            cb.transact(FIRST_CALL_TRANSACTION, data, null, IBinder.FLAG_ONEWAY);
        } catch (RemoteException ignored) {
        } finally {
            data.recycle();
        }
    }

    private List<Bundle> getVisiblePackageDates() {
        List<Bundle> list = new ArrayList<>(1);
        synchronized (mLock) {
            if (mTopPkg.isEmpty()) {
                list.add(null);
            } else {
                Bundle b = new Bundle();
                b.putString("packageName", mTopPkg);
                b.putString("topActivity", mTopCls);
                b.putString("reserved", "0");
                b.putInt("windowMode", 1);
                list.add(b);
            }
        }
        return list;
    }

    private long getFirstInstallTime(String pkg) {
        if (pkg == null) return 0L;
        try {
            PackageInfo info = mContext.getPackageManager().getPackageInfo(pkg, 0);
            return info.firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            return 0L;
        }
    }

    private boolean hasGameAppForeground() {
        String pkg;
        synchronized (mLock) {
            pkg = mTopPkg;
        }
        if (pkg.isEmpty()) return false;
        try (Cursor c = mContext.getContentResolver().query(
                GAME_ADD_URI, new String[] {"component"}, null, null, null)) {
            if (c == null) return false;
            int idx = c.getColumnIndex("component");
            if (idx < 0) return false;
            while (c.moveToNext()) {
                String comp = c.getString(idx);
                if (pkg.equals(comp) || (comp != null && comp.startsWith(pkg + "/"))) {
                    return true;
                }
            }
        } catch (Exception ignored) {
        }
        return false;
    }
}
