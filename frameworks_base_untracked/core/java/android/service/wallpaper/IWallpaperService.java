/*
 * This file is auto-generated.  DO NOT MODIFY.
 * Using: out/host/linux-x86/bin/aidl -dout/soong/.intermediates/frameworks/base/framework-minus-apex/android_common/gen/aidl/frameworks/base/core/java/android/service/wallpaper/IWallpaperService.aidl.d -Iframeworks/base/core/java -Iframeworks/base/drm/java -Iframeworks/base/graphics/java -Iframeworks/base/identity/java -Iframeworks/base/keystore/java -Iframeworks/base/media/java -Iframeworks/base/media/mca/effect/java -Iframeworks/base/media/mca/filterfw/java -Iframeworks/base/media/mca/filterpacks/java -Iframeworks/base/mms/java -Iframeworks/base/opengl/java -Iframeworks/base/rs/java -Iframeworks/base/sax/java -Iframeworks/base/telephony/java -Iframeworks/base/media/aidl -Iframeworks/base/core/java -Iframeworks/base/drm/java -Iframeworks/base/graphics/java -Iframeworks/base/identity/java -Iframeworks/base/keystore/java -Iframeworks/base/media/java -Iframeworks/base/media/mca/effect/java -Iframeworks/base/media/mca/filterfw/java -Iframeworks/base/media/mca/filterpacks/java -Iframeworks/base/mms/java -Iframeworks/base/opengl/java -Iframeworks/base/rs/java -Iframeworks/base/sax/java -Iframeworks/base/telephony/java -Iframeworks/av/media/aidl -Iframeworks/native/libs/permission/aidl -Iframeworks/base/telecomm/framework/aidl-export -Ipackages/modules/Bluetooth/framework/aidl-export -Ipackages/modules/Connectivity/framework/aidl-export -Ipackages/modules/Media/apex/aidl/stable -Ihardware/interfaces/biometrics/common/aidl -Ihardware/interfaces/biometrics/fingerprint/aidl -Ihardware/interfaces/common/aidl -Ihardware/interfaces/common/fmq/aidl -Ihardware/interfaces/contexthub/aidl -Ihardware/interfaces/graphics/common/aidl -Ihardware/interfaces/keymaster/aidl -Ihardware/interfaces/power/aidl -Isystem/hardware/interfaces/media/aidl -Iframeworks/base -Iframeworks/base/apex/blobstore/framework/java -Iframeworks/base/nfc-non-updatable/java -Iframeworks/base/apex/jobscheduler/framework/java -Iframeworks/base/wifi/java/src -Isystem/connectivity/wificond/aidl -Iframeworks/base/packages/services/PacProcessor/src -Iframeworks/base/packages/services/Proxy/src -Iframeworks/base/native/android/aidl -Isystem/security/identity/binder -Iframeworks/native/cmds/dumpstate/binder -Iframeworks/native/aidl/binder -Iframeworks/native/aidl/gui -Isystem/core/gatekeeperd/binder -Isystem/gsid/aidl -Iframeworks/native/libs/gui -Iframeworks/base/cmds/idmap2/idmap2d/aidl/services -Iframeworks/base/cmds/idmap2/idmap2d/aidl/core -Iframeworks/native/libs/incidentcompanion/binder -Iframeworks/native/libs/input -Iframeworks/native/cmds/installd/binder -Iframeworks/av/media/libaudioclient/aidl -Iframeworks/native/libs/binder/aidl -Iframeworks/av/camera/aidl -Isystem/update_engine/binder_bindings -Isystem/logging/logd/binder -Iframeworks/av/services/mediaresourcemanager/aidl -Isystem/core/storaged/binder -Isystem/vold/binder -Iframeworks/native/aidl -Ipackages/modules/adb -t --transaction_names --min_sdk_version=current frameworks/base/core/java/android/service/wallpaper/IWallpaperService.aidl out/soong/.intermediates/frameworks/base/framework-minus-apex/android_common/gen/aidl/aidl25.tmp/frameworks/base/core/java/android/service/wallpaper/IWallpaperService.java
 *
 * DO NOT CHECK THIS FILE INTO A CODE TREE (e.g. git, etc..).
 * ALWAYS GENERATE THIS FILE FROM UPDATED AIDL COMPILER
 * AS A BUILD INTERMEDIATE ONLY. THIS IS NOT SOURCE CODE.
 */
package android.service.wallpaper;
/** @hide */
public interface IWallpaperService extends android.os.IInterface
{
  /** Default implementation for IWallpaperService. */
  public static class Default implements android.service.wallpaper.IWallpaperService
  {
    @Override public void attach(android.service.wallpaper.IWallpaperConnection connection, android.os.IBinder windowToken, int windowType, boolean isPreview, int reqWidth, int reqHeight, android.graphics.Rect padding, int displayId, int which, android.app.WallpaperInfo info, android.app.wallpaper.WallpaperDescription description) throws android.os.RemoteException
    {
    }
    @Override public void detach(android.os.IBinder windowToken) throws android.os.RemoteException
    {
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements android.service.wallpaper.IWallpaperService
  {
    /** Construct the stub and attach it to the interface. */
    @SuppressWarnings("this-escape")
    public Stub()
    {
      this.attachInterface(this, DESCRIPTOR);
    }
    /**
     * Cast an IBinder object into an android.service.wallpaper.IWallpaperService interface,
     * generating a proxy if needed.
     */
    public static android.service.wallpaper.IWallpaperService asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof android.service.wallpaper.IWallpaperService))) {
        return ((android.service.wallpaper.IWallpaperService)iin);
      }
      return new android.service.wallpaper.IWallpaperService.Stub.Proxy(obj);
    }
    @Override public android.os.IBinder asBinder()
    {
      return this;
    }
    /** @hide */
    public static java.lang.String getDefaultTransactionName(int transactionCode)
    {
      switch (transactionCode)
      {
        case TRANSACTION_attach:
        {
          return "attach";
        }
        case TRANSACTION_detach:
        {
          return "detach";
        }
        default:
        {
          return null;
        }
      }
    }
    /** @hide */
    public java.lang.String getTransactionName(int transactionCode)
    {
      return this.getDefaultTransactionName(transactionCode);
    }
    @Override public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException
    {
      if (code >= android.os.IBinder.FIRST_CALL_TRANSACTION && code <= android.os.IBinder.LAST_CALL_TRANSACTION) {
        data.enforceInterface(DESCRIPTOR);
      }
      switch (code)
      {
        case TRANSACTION_attach:
        {
          android.service.wallpaper.IWallpaperConnection _arg0;
          _arg0 = android.service.wallpaper.IWallpaperConnection.Stub.asInterface(data.readStrongBinder());
          android.os.IBinder _arg1;
          _arg1 = data.readStrongBinder();
          int _arg2;
          _arg2 = data.readInt();
          boolean _arg3;
          _arg3 = data.readBoolean();
          int _arg4;
          _arg4 = data.readInt();
          int _arg5;
          _arg5 = data.readInt();
          android.graphics.Rect _arg6;
          _arg6 = data.readTypedObject(android.graphics.Rect.CREATOR);
          int _arg7;
          _arg7 = data.readInt();
          int _arg8;
          _arg8 = data.readInt();
          android.app.WallpaperInfo _arg9;
          _arg9 = data.readTypedObject(android.app.WallpaperInfo.CREATOR);
          android.app.wallpaper.WallpaperDescription _arg10;
          _arg10 = data.readTypedObject(android.app.wallpaper.WallpaperDescription.CREATOR);
          data.enforceNoDataAvail();
          this.attach(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9, _arg10);
          break;
        }
        case TRANSACTION_detach:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          data.enforceNoDataAvail();
          this.detach(_arg0);
          break;
        }
        default:
        {
          return super.onTransact(code, data, reply, flags);
        }
      }
      return true;
    }
    private static final class Proxy implements android.service.wallpaper.IWallpaperService
    {
      private android.os.IBinder mRemote;
      Proxy(android.os.IBinder remote)
      {
        mRemote = remote;
      }
      @Override public android.os.IBinder asBinder()
      {
        return mRemote;
      }
      public final java.lang.String getInterfaceDescriptor()
      {
        return DESCRIPTOR;
      }
      @Override public void attach(android.service.wallpaper.IWallpaperConnection connection, android.os.IBinder windowToken, int windowType, boolean isPreview, int reqWidth, int reqHeight, android.graphics.Rect padding, int displayId, int which, android.app.WallpaperInfo info, android.app.wallpaper.WallpaperDescription description) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(connection);
          _data.writeStrongBinder(windowToken);
          _data.writeInt(windowType);
          _data.writeBoolean(isPreview);
          _data.writeInt(reqWidth);
          _data.writeInt(reqHeight);
          _data.writeTypedObject(padding, 0);
          _data.writeInt(displayId);
          _data.writeInt(which);
          _data.writeTypedObject(info, 0);
          _data.writeTypedObject(description, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_attach, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      @Override public void detach(android.os.IBinder windowToken) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(windowToken);
          boolean _status = mRemote.transact(Stub.TRANSACTION_detach, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
    }
    /** @hide */
    public static final java.lang.String DESCRIPTOR = "android.service.wallpaper.IWallpaperService";
    static final int TRANSACTION_attach = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_detach = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
  }
  public void attach(android.service.wallpaper.IWallpaperConnection connection, android.os.IBinder windowToken, int windowType, boolean isPreview, int reqWidth, int reqHeight, android.graphics.Rect padding, int displayId, int which, android.app.WallpaperInfo info, android.app.wallpaper.WallpaperDescription description) throws android.os.RemoteException;
  public void detach(android.os.IBinder windowToken) throws android.os.RemoteException;
}
