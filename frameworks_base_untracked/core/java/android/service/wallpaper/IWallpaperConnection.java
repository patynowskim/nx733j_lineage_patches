/*
 * This file is auto-generated.  DO NOT MODIFY.
 * Using: out/host/linux-x86/bin/aidl -dout/soong/.intermediates/frameworks/base/framework-minus-apex/android_common/gen/aidl/frameworks/base/core/java/android/service/wallpaper/IWallpaperConnection.aidl.d -Iframeworks/base/core/java -Iframeworks/base/drm/java -Iframeworks/base/graphics/java -Iframeworks/base/identity/java -Iframeworks/base/keystore/java -Iframeworks/base/media/java -Iframeworks/base/media/mca/effect/java -Iframeworks/base/media/mca/filterfw/java -Iframeworks/base/media/mca/filterpacks/java -Iframeworks/base/mms/java -Iframeworks/base/opengl/java -Iframeworks/base/rs/java -Iframeworks/base/sax/java -Iframeworks/base/telephony/java -Iframeworks/base/media/aidl -Iframeworks/base/core/java -Iframeworks/base/drm/java -Iframeworks/base/graphics/java -Iframeworks/base/identity/java -Iframeworks/base/keystore/java -Iframeworks/base/media/java -Iframeworks/base/media/mca/effect/java -Iframeworks/base/media/mca/filterfw/java -Iframeworks/base/media/mca/filterpacks/java -Iframeworks/base/mms/java -Iframeworks/base/opengl/java -Iframeworks/base/rs/java -Iframeworks/base/sax/java -Iframeworks/base/telephony/java -Iframeworks/av/media/aidl -Iframeworks/native/libs/permission/aidl -Iframeworks/base/telecomm/framework/aidl-export -Ipackages/modules/Bluetooth/framework/aidl-export -Ipackages/modules/Connectivity/framework/aidl-export -Ipackages/modules/Media/apex/aidl/stable -Ihardware/interfaces/biometrics/common/aidl -Ihardware/interfaces/biometrics/fingerprint/aidl -Ihardware/interfaces/common/aidl -Ihardware/interfaces/common/fmq/aidl -Ihardware/interfaces/contexthub/aidl -Ihardware/interfaces/graphics/common/aidl -Ihardware/interfaces/keymaster/aidl -Ihardware/interfaces/power/aidl -Isystem/hardware/interfaces/media/aidl -Iframeworks/base -Iframeworks/base/apex/blobstore/framework/java -Iframeworks/base/nfc-non-updatable/java -Iframeworks/base/apex/jobscheduler/framework/java -Iframeworks/base/wifi/java/src -Isystem/connectivity/wificond/aidl -Iframeworks/base/packages/services/PacProcessor/src -Iframeworks/base/packages/services/Proxy/src -Iframeworks/base/native/android/aidl -Isystem/security/identity/binder -Iframeworks/native/cmds/dumpstate/binder -Iframeworks/native/aidl/binder -Iframeworks/native/aidl/gui -Isystem/core/gatekeeperd/binder -Isystem/gsid/aidl -Iframeworks/native/libs/gui -Iframeworks/base/cmds/idmap2/idmap2d/aidl/services -Iframeworks/base/cmds/idmap2/idmap2d/aidl/core -Iframeworks/native/libs/incidentcompanion/binder -Iframeworks/native/libs/input -Iframeworks/native/cmds/installd/binder -Iframeworks/av/media/libaudioclient/aidl -Iframeworks/native/libs/binder/aidl -Iframeworks/av/camera/aidl -Isystem/update_engine/binder_bindings -Isystem/logging/logd/binder -Iframeworks/av/services/mediaresourcemanager/aidl -Isystem/core/storaged/binder -Isystem/vold/binder -Iframeworks/native/aidl -Ipackages/modules/adb -t --transaction_names --min_sdk_version=current frameworks/base/core/java/android/service/wallpaper/IWallpaperConnection.aidl out/soong/.intermediates/frameworks/base/framework-minus-apex/android_common/gen/aidl/aidl25.tmp/frameworks/base/core/java/android/service/wallpaper/IWallpaperConnection.java
 *
 * DO NOT CHECK THIS FILE INTO A CODE TREE (e.g. git, etc..).
 * ALWAYS GENERATE THIS FILE FROM UPDATED AIDL COMPILER
 * AS A BUILD INTERMEDIATE ONLY. THIS IS NOT SOURCE CODE.
 */
package android.service.wallpaper;
/** @hide */
public interface IWallpaperConnection extends android.os.IInterface
{
  /** Default implementation for IWallpaperConnection. */
  public static class Default implements android.service.wallpaper.IWallpaperConnection
  {
    @Override public void attachEngine(android.service.wallpaper.IWallpaperEngine engine, int displayId) throws android.os.RemoteException
    {
    }
    @Override public void engineShown(android.service.wallpaper.IWallpaperEngine engine) throws android.os.RemoteException
    {
    }
    @Override public android.os.ParcelFileDescriptor setWallpaper(java.lang.String name) throws android.os.RemoteException
    {
      return null;
    }
    @Override public void onWallpaperColorsChanged(android.app.WallpaperColors colors, int displayId, android.app.WallpaperColors persistedColors) throws android.os.RemoteException
    {
    }
    @Override public void onLocalWallpaperColorsChanged(android.graphics.RectF area, android.app.WallpaperColors colors, int displayId) throws android.os.RemoteException
    {
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements android.service.wallpaper.IWallpaperConnection
  {
    /** Construct the stub and attach it to the interface. */
    @SuppressWarnings("this-escape")
    public Stub()
    {
      this.attachInterface(this, DESCRIPTOR);
    }
    /**
     * Cast an IBinder object into an android.service.wallpaper.IWallpaperConnection interface,
     * generating a proxy if needed.
     */
    public static android.service.wallpaper.IWallpaperConnection asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof android.service.wallpaper.IWallpaperConnection))) {
        return ((android.service.wallpaper.IWallpaperConnection)iin);
      }
      return new android.service.wallpaper.IWallpaperConnection.Stub.Proxy(obj);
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
        case TRANSACTION_attachEngine:
        {
          return "attachEngine";
        }
        case TRANSACTION_engineShown:
        {
          return "engineShown";
        }
        case TRANSACTION_setWallpaper:
        {
          return "setWallpaper";
        }
        case TRANSACTION_onWallpaperColorsChanged:
        {
          return "onWallpaperColorsChanged";
        }
        case TRANSACTION_onLocalWallpaperColorsChanged:
        {
          return "onLocalWallpaperColorsChanged";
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
        case TRANSACTION_attachEngine:
        {
          android.service.wallpaper.IWallpaperEngine _arg0;
          _arg0 = android.service.wallpaper.IWallpaperEngine.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.attachEngine(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_engineShown:
        {
          android.service.wallpaper.IWallpaperEngine _arg0;
          _arg0 = android.service.wallpaper.IWallpaperEngine.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.engineShown(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setWallpaper:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          data.enforceNoDataAvail();
          android.os.ParcelFileDescriptor _result = this.setWallpaper(_arg0);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_onWallpaperColorsChanged:
        {
          android.app.WallpaperColors _arg0;
          _arg0 = data.readTypedObject(android.app.WallpaperColors.CREATOR);
          int _arg1;
          _arg1 = data.readInt();
          android.app.WallpaperColors _arg2;
          _arg2 = data.readTypedObject(android.app.WallpaperColors.CREATOR);
          data.enforceNoDataAvail();
          this.onWallpaperColorsChanged(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_onLocalWallpaperColorsChanged:
        {
          android.graphics.RectF _arg0;
          _arg0 = data.readTypedObject(android.graphics.RectF.CREATOR);
          android.app.WallpaperColors _arg1;
          _arg1 = data.readTypedObject(android.app.WallpaperColors.CREATOR);
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          this.onLocalWallpaperColorsChanged(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        default:
        {
          return super.onTransact(code, data, reply, flags);
        }
      }
      return true;
    }
    private static final class Proxy implements android.service.wallpaper.IWallpaperConnection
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
      @Override public void attachEngine(android.service.wallpaper.IWallpaperEngine engine, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(engine);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_attachEngine, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void engineShown(android.service.wallpaper.IWallpaperEngine engine) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(engine);
          boolean _status = mRemote.transact(Stub.TRANSACTION_engineShown, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public android.os.ParcelFileDescriptor setWallpaper(java.lang.String name) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.os.ParcelFileDescriptor _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(name);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setWallpaper, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.os.ParcelFileDescriptor.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public void onWallpaperColorsChanged(android.app.WallpaperColors colors, int displayId, android.app.WallpaperColors persistedColors) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeTypedObject(colors, 0);
          _data.writeInt(displayId);
          _data.writeTypedObject(persistedColors, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onWallpaperColorsChanged, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void onLocalWallpaperColorsChanged(android.graphics.RectF area, android.app.WallpaperColors colors, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeTypedObject(area, 0);
          _data.writeTypedObject(colors, 0);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onLocalWallpaperColorsChanged, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
    }
    /** @hide */
    public static final java.lang.String DESCRIPTOR = "android.service.wallpaper.IWallpaperConnection";
    static final int TRANSACTION_attachEngine = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_engineShown = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
    static final int TRANSACTION_setWallpaper = (android.os.IBinder.FIRST_CALL_TRANSACTION + 2);
    static final int TRANSACTION_onWallpaperColorsChanged = (android.os.IBinder.FIRST_CALL_TRANSACTION + 3);
    static final int TRANSACTION_onLocalWallpaperColorsChanged = (android.os.IBinder.FIRST_CALL_TRANSACTION + 4);
  }
  public void attachEngine(android.service.wallpaper.IWallpaperEngine engine, int displayId) throws android.os.RemoteException;
  public void engineShown(android.service.wallpaper.IWallpaperEngine engine) throws android.os.RemoteException;
  public android.os.ParcelFileDescriptor setWallpaper(java.lang.String name) throws android.os.RemoteException;
  /* A16 prebuilt WallpaperPicker compat: bridge 3-arg call to 2-arg override when client only implements A16 signature */
  default public void onWallpaperColorsChanged(android.app.WallpaperColors colors, int displayId) throws android.os.RemoteException {}
  default public void onWallpaperColorsChanged(android.app.WallpaperColors colors, int displayId, android.app.WallpaperColors persistedColors) throws android.os.RemoteException {
    onWallpaperColorsChanged(colors, displayId);
  }
  public void onLocalWallpaperColorsChanged(android.graphics.RectF area, android.app.WallpaperColors colors, int displayId) throws android.os.RemoteException;
}
