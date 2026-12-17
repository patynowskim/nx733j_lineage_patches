/*
 * This file is auto-generated.  DO NOT MODIFY.
 * Using: out/host/linux-x86/bin/aidl -dout/soong/.intermediates/frameworks/base/framework-minus-apex/android_common/gen/aidl/frameworks/base/core/java/android/view/IWindowManager.aidl.d -Iframeworks/base/core/java -Iframeworks/base/drm/java -Iframeworks/base/graphics/java -Iframeworks/base/identity/java -Iframeworks/base/keystore/java -Iframeworks/base/media/java -Iframeworks/base/media/mca/effect/java -Iframeworks/base/media/mca/filterfw/java -Iframeworks/base/media/mca/filterpacks/java -Iframeworks/base/mms/java -Iframeworks/base/opengl/java -Iframeworks/base/rs/java -Iframeworks/base/sax/java -Iframeworks/base/telephony/java -Iframeworks/base/media/aidl -Iframeworks/base/core/java -Iframeworks/base/drm/java -Iframeworks/base/graphics/java -Iframeworks/base/identity/java -Iframeworks/base/keystore/java -Iframeworks/base/media/java -Iframeworks/base/media/mca/effect/java -Iframeworks/base/media/mca/filterfw/java -Iframeworks/base/media/mca/filterpacks/java -Iframeworks/base/mms/java -Iframeworks/base/opengl/java -Iframeworks/base/rs/java -Iframeworks/base/sax/java -Iframeworks/base/telephony/java -Iframeworks/av/media/aidl -Iframeworks/native/libs/permission/aidl -Iframeworks/base/telecomm/framework/aidl-export -Ipackages/modules/Bluetooth/framework/aidl-export -Ipackages/modules/Connectivity/framework/aidl-export -Ipackages/modules/Media/apex/aidl/stable -Ihardware/interfaces/biometrics/common/aidl -Ihardware/interfaces/biometrics/fingerprint/aidl -Ihardware/interfaces/common/aidl -Ihardware/interfaces/common/fmq/aidl -Ihardware/interfaces/contexthub/aidl -Ihardware/interfaces/graphics/common/aidl -Ihardware/interfaces/keymaster/aidl -Ihardware/interfaces/power/aidl -Isystem/hardware/interfaces/media/aidl -Iframeworks/base -Iframeworks/base/apex/blobstore/framework/java -Iframeworks/base/nfc-non-updatable/java -Iframeworks/base/apex/jobscheduler/framework/java -Iframeworks/base/wifi/java/src -Isystem/connectivity/wificond/aidl -Iframeworks/base/packages/services/PacProcessor/src -Iframeworks/base/packages/services/Proxy/src -Iframeworks/base/native/android/aidl -Isystem/security/identity/binder -Iframeworks/native/cmds/dumpstate/binder -Iframeworks/native/aidl/binder -Iframeworks/native/aidl/gui -Isystem/core/gatekeeperd/binder -Isystem/gsid/aidl -Iframeworks/native/libs/gui -Iframeworks/base/cmds/idmap2/idmap2d/aidl/services -Iframeworks/base/cmds/idmap2/idmap2d/aidl/core -Iframeworks/native/libs/incidentcompanion/binder -Iframeworks/native/libs/input -Iframeworks/native/cmds/installd/binder -Iframeworks/av/media/libaudioclient/aidl -Iframeworks/native/libs/binder/aidl -Iframeworks/av/camera/aidl -Isystem/update_engine/binder_bindings -Isystem/logging/logd/binder -Iframeworks/av/services/mediaresourcemanager/aidl -Isystem/core/storaged/binder -Isystem/vold/binder -Iframeworks/native/aidl -Ipackages/modules/adb -t --transaction_names --min_sdk_version=current frameworks/base/core/java/android/view/IWindowManager.aidl out/soong/.intermediates/frameworks/base/framework-minus-apex/android_common/gen/aidl/aidl26.tmp/frameworks/base/core/java/android/view/IWindowManager.java
 *
 * DO NOT CHECK THIS FILE INTO A CODE TREE (e.g. git, etc..).
 * ALWAYS GENERATE THIS FILE FROM UPDATED AIDL COMPILER
 * AS A BUILD INTERMEDIATE ONLY. THIS IS NOT SOURCE CODE.
 */
package android.view;
/**
 * System private interface to the window manager.
 * 
 * @hide
 */
public interface IWindowManager extends android.os.IInterface
{
  /** Default implementation for IWindowManager. */
  public static class Default implements android.view.IWindowManager
  {
    /**
     * ===== NOTICE =====
     * The first three methods must remain the first three methods. Scripts
     * and tools rely on their transaction number to work properly.
     */
    // This is used for debugging
    @Override public boolean startViewServer(int port) throws android.os.RemoteException
    {
      return false;
    }
    // Transaction #1
    @Override public boolean stopViewServer() throws android.os.RemoteException
    {
      return false;
    }
    // Transaction #2
    @Override public boolean isViewServerRunning() throws android.os.RemoteException
    {
      return false;
    }
    // Transaction #3
    @Override public android.view.IWindowSession openSession(android.view.IWindowSessionCallback callback) throws android.os.RemoteException
    {
      return null;
    }
    @Override public void getInitialDisplaySize(int displayId, android.graphics.Point size) throws android.os.RemoteException
    {
    }
    @Override public void getBaseDisplaySize(int displayId, android.graphics.Point size) throws android.os.RemoteException
    {
    }
    @Override public void setForcedDisplaySize(int displayId, int width, int height) throws android.os.RemoteException
    {
    }
    @Override public void clearForcedDisplaySize(int displayId) throws android.os.RemoteException
    {
    }
    @Override public int getInitialDisplayDensity(int displayId) throws android.os.RemoteException
    {
      return 0;
    }
    @Override public int getBaseDisplayDensity(int displayId) throws android.os.RemoteException
    {
      return 0;
    }
    @Override public int getDisplayIdByUniqueId(java.lang.String uniqueId) throws android.os.RemoteException
    {
      return 0;
    }
    @Override public void setForcedDisplayDensityForUser(int displayId, int density, int userId) throws android.os.RemoteException
    {
    }
    /**
     * Clears forced density and forced density ratio in DisplayWindowSettings for the given
     * displayId.
     * 
     * @param displayId Id of the display.
     * @param userId Id of the user.
     */
    @Override public void clearForcedDisplayDensityForUser(int displayId, int userId) throws android.os.RemoteException
    {
    }
    /**
     * Sets display forced density ratio and forced density in DisplayWindowSettings for
     * the given displayId. Ratio is used to update forced density to persist display size when
     * resolution change happens. Use {@link #setForcedDisplayDensityForUser} when there is no need
     * to handle resolution changes for the display. If setForcedDisplayDensityForUser is used after
     * this, the ratio will be reset. Use {@link #clearForcedDisplayDensityForUser} to reset.
     * 
     * @param displayId Id of the display.
     * @param ratio The ratio of forced density to the default density.
     * @param userId Id of the user.
     */
    @Override public void setForcedDisplayDensityRatio(int displayId, float ratio, int userId) throws android.os.RemoteException
    {
    }
    /**
     * Sets settings for a specific user in a batch to minimize configuration updates.
     * 
     * <p>This method allows for applying multiple settings changes as a batch, which can
     * help avoid multiple configuration updates.
     * 
     * @param settings list of {@link android.window.ConfigurationChangeSetting} objects
     *                 representing the settings to be applied.
     * @param userId   the ID of the user whose settings should be applied.
     * @throws SecurityException if the caller does not have the {@link WRITE_SECURE_SETTINGS}
     *                           permission.
     * @hide
     */
    @Override public void setConfigurationChangeSettingsForUser(java.util.List<android.window.ConfigurationChangeSetting> settings, int userId) throws android.os.RemoteException
    {
    }
    @Override public void setForcedDisplayScalingMode(int displayId, int mode) throws android.os.RemoteException
    {
    }
    // 0 = auto, 1 = disable
    // These can only be called when holding the MANAGE_APP_TOKENS permission.
    @Override public void setEventDispatching(boolean enabled) throws android.os.RemoteException
    {
    }
    /** Returns {@code true} if this binder is a registered window token. */
    @Override public boolean isWindowToken(android.os.IBinder binder) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Adds window token for a given type.
     * 
     * @param token Token to be registered.
     * @param type Window type to be used with this token.
     * @param displayId The ID of the display where this token should be added.
     * @param options A bundle used to pass window-related options.
     */
    @Override public void addWindowToken(android.os.IBinder token, int type, int displayId, android.os.Bundle options) throws android.os.RemoteException
    {
    }
    /**
     * Remove window token on a specific display.
     * 
     * @param token Token to be removed
     * @displayId The ID of the display where this token should be removed.
     */
    @Override public void removeWindowToken(android.os.IBinder token, int displayId) throws android.os.RemoteException
    {
    }
    /**
     * Sets a singular remote controller of display rotations. There can only be one. The
     * controller is called after the display has "frozen" for a rotation and display rotation will
     * only continue once the controller has finished calculating associated configurations.
     */
    @Override public void setDisplayChangeWindowController(android.view.IDisplayChangeWindowController controller) throws android.os.RemoteException
    {
    }
    /**
     * Adds a root container that a client shell can populate with its own windows (usually via
     * WindowlessWindowManager).
     * 
     * @param client an IWindow used for window-level communication (ime, finish draw, etc.).
     * @param shellRootLayer The container's layer. See WindowManager#ShellRootLayer.
     * @return a SurfaceControl to add things to.
     */
    @Override public android.view.SurfaceControl addShellRoot(int displayId, android.view.IWindow client, int shellRootLayer) throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Sets the window token sent to accessibility for a particular shell root. The
     * displayId and windowType identify which shell-root to update.
     * 
     * @param target The IWindow that accessibility service interfaces with.
     */
    @Override public void setShellRootAccessibilityWindow(int displayId, int shellRootLayer, android.view.IWindow target) throws android.os.RemoteException
    {
    }
    /**
     * Like overridePendingAppTransitionMultiThumb, but uses a future to supply the specs. This is
     * used for recents, where generating the thumbnails of the specs takes a non-trivial amount of
     * time, so we want to move that off the critical path for starting the new activity.
     */
    @Override public void overridePendingAppTransitionMultiThumbFuture(android.view.IAppTransitionAnimationSpecsFuture specsFuture, android.os.IRemoteCallback startedCallback, boolean scaleUp, int displayId) throws android.os.RemoteException
    {
    }
    @Override public void overridePendingAppTransitionRemote(android.view.RemoteAnimationAdapter remoteAnimationAdapter, int displayId) throws android.os.RemoteException
    {
    }
    /**
     * Used by system ui to report that recents has shown itself.
     * @deprecated to be removed once prebuilts are updated
     */
    @Deprecated
    @Override public void endProlongedAnimations() throws android.os.RemoteException
    {
    }
    // these require DISABLE_KEYGUARD permission
    /** @deprecated use Activity.setShowWhenLocked instead. */
    @Deprecated
    @Override public void disableKeyguard(android.os.IBinder token, java.lang.String tag, int userId) throws android.os.RemoteException
    {
    }
    /** @deprecated use Activity.setShowWhenLocked instead. */
    @Deprecated
    @Override public void reenableKeyguard(android.os.IBinder token, int userId) throws android.os.RemoteException
    {
    }
    @Override public void exitKeyguardSecurely(android.view.IOnKeyguardExitResult callback) throws android.os.RemoteException
    {
    }
    @Override public boolean isKeyguardLocked() throws android.os.RemoteException
    {
      return false;
    }
    @Override public boolean isKeyguardSecure(int userId) throws android.os.RemoteException
    {
      return false;
    }
    @Override public void dismissKeyguard(com.android.internal.policy.IKeyguardDismissCallback callback, java.lang.CharSequence message) throws android.os.RemoteException
    {
    }
    @Override public void addKeyguardLockedStateListener(com.android.internal.policy.IKeyguardLockedStateListener listener) throws android.os.RemoteException
    {
    }
    @Override public void removeKeyguardLockedStateListener(com.android.internal.policy.IKeyguardLockedStateListener listener) throws android.os.RemoteException
    {
    }
    // Requires INTERACT_ACROSS_USERS_FULL permission
    @Override public void setSwitchingUser(boolean switching) throws android.os.RemoteException
    {
    }
    @Override public void closeSystemDialogs(java.lang.String reason) throws android.os.RemoteException
    {
    }
    // These can only be called with the SET_ANIMATON_SCALE permission.
    @Override public float getAnimationScale(int which) throws android.os.RemoteException
    {
      return 0.0f;
    }
    @Override public float[] getAnimationScales() throws android.os.RemoteException
    {
      return null;
    }
    @Override public void setAnimationScale(int which, float scale) throws android.os.RemoteException
    {
    }
    @Override public void setAnimationScales(float[] scales) throws android.os.RemoteException
    {
    }
    @Override public float getCurrentAnimatorScale() throws android.os.RemoteException
    {
      return 0.0f;
    }
    // Request to change the touch mode on the display represented by the displayId parameter.
    //
    // If com.android.internal.R.bool.config_perDisplayFocusEnabled is false, then it will request
    // to change the touch mode on all displays (disregarding displayId parameter).
    @Override public void setInTouchMode(boolean inTouch, int displayId) throws android.os.RemoteException
    {
    }
    // Request to change the touch mode on all displays (disregarding the value
    // com.android.internal.R.bool.config_perDisplayFocusEnabled).
    @Override public void setInTouchModeOnAllDisplays(boolean inTouch) throws android.os.RemoteException
    {
    }
    // Returns the touch mode state for the display represented by the displayId parameter.
    @Override public boolean isInTouchMode(int displayId) throws android.os.RemoteException
    {
      return false;
    }
    // For StrictMode flashing a red border on violations from the UI
    // thread.  The uid/pid is implicit from the Binder call, and the Window
    // Manager uses that to determine whether or not the red border should
    // actually be shown.  (it will be ignored that pid doesn't have windows
    // on screen)
    @Override public void showStrictModeViolation(boolean on) throws android.os.RemoteException
    {
    }
    // Proxy to set the system property for whether the flashing
    // should be enabled.  The 'enabled' value is null or blank for
    // the system default (differs per build variant) or any valid
    // boolean string as parsed by SystemProperties.getBoolean().
    @Override public void setStrictModeVisualIndicatorPreference(java.lang.String enabled) throws android.os.RemoteException
    {
    }
    /**
     * Set whether screen capture is disabled for all windows of a specific user from
     * the device policy cache.
     */
    @Override public void refreshScreenCaptureDisabled() throws android.os.RemoteException
    {
    }
    /**
     * Retrieve the current orientation of the primary screen.
     * @return Constant as per {@link android.view.Surface.Rotation}.
     * 
     * @see android.view.Display#DEFAULT_DISPLAY
     */
    @Override public int getDefaultDisplayRotation() throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Retrieve the default rotation of the primary screen.
     * @return Constant as per {@link android.view.Surface.Rotation}.
     * 
     * @see android.view.Display#DEFAULT_DISPLAY
     */
    @Override public int getDefaultDisplayDefaultRotation() throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Retrieve the display user rotation.
     * @param displayId Id of the display
     * @return Rotation one of {@link android.view.Surface#ROTATION_0},
     *        {@link android.view.Surface#ROTATION_90}, {@link android.view.Surface#ROTATION_180},
     *        {@link android.view.Surface#ROTATION_270} or -1 if display is not found.
     */
    @Override public int getDisplayUserRotation(int displayId) throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Watch the rotation of the specified screen.  Returns the current rotation,
     * calls back when it changes.
     */
    @Override public int watchRotation(android.view.IRotationWatcher watcher, int displayId) throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Remove a rotation watcher set using watchRotation.
     * @hide
     */
    @Override public void removeRotationWatcher(android.view.IRotationWatcher watcher) throws android.os.RemoteException
    {
    }
    /** Registers the listener to the context token and returns the current proposed rotation. */
    @Override public int registerProposedRotationListener(android.os.IBinder contextToken, android.view.IRotationWatcher listener) throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Determine the preferred edge of the screen to pin the compact options menu against.
     * 
     * @param displayId Id of the display where the menu window currently resides.
     * @return a Gravity value for the options menu panel.
     * @hide
     */
    @Override public int getPreferredOptionsPanelGravity(int displayId) throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Requests to update value of setting key {@link Settings.Secure#DEVICE_STATE_ROTATION_LOCK} to
     * {@link autoRotate} for {@link deviceState}.
     */
    @Override public void setDeviceStateAutoRotateSetting(int deviceState, boolean autoRotate) throws android.os.RemoteException
    {
    }
    /**
     * Equivalent to calling {@link #freezeDisplayRotation(int, int)} with {@link
     * android.view.Display#DEFAULT_DISPLAY} and given rotation.
     */
    @Override public void freezeRotation(int rotation, java.lang.String caller) throws android.os.RemoteException
    {
    }
    /**
     * Equivalent to calling {@link #thawDisplayRotation(int)} with {@link
     * android.view.Display#DEFAULT_DISPLAY}.
     */
    @Override public void thawRotation(java.lang.String caller) throws android.os.RemoteException
    {
    }
    /**
     * Equivelant to call {@link #isDisplayRotationFrozen(int)} with {@link
     * android.view.Display#DEFAULT_DISPLAY}.
     */
    @Override public boolean isRotationFrozen() throws android.os.RemoteException
    {
      return false;
    }
    /** Sets display rotation to {@link rotation} if auto-rotate is OFF. */
    @Override public void setRotationAtAngleIfAllowed(int rotation, java.lang.String caller) throws android.os.RemoteException
    {
    }
    /**
     * Lock the display orientation to the specified rotation, or to the current
     * rotation if -1. Sensor input will be ignored until thawRotation() is called.
     * 
     * @param displayId the ID of display which rotation should be frozen.
     * @param rotation one of {@link android.view.Surface#ROTATION_0},
     *        {@link android.view.Surface#ROTATION_90}, {@link android.view.Surface#ROTATION_180},
     *        {@link android.view.Surface#ROTATION_270} or -1 to freeze it to current rotation.
     * @hide
     */
    @Override public void freezeDisplayRotation(int displayId, int rotation, java.lang.String caller) throws android.os.RemoteException
    {
    }
    /**
     * Release the orientation lock imposed by freezeRotation() on the display.
     * 
     * @param displayId the ID of display which rotation should be thawed.
     * @hide
     */
    @Override public void thawDisplayRotation(int displayId, java.lang.String caller) throws android.os.RemoteException
    {
    }
    /**
     * Gets whether the rotation is frozen on the display.
     * 
     * @param displayId the ID of display which frozen is needed.
     * @return Whether the rotation is frozen.
     */
    @Override public boolean isDisplayRotationFrozen(int displayId) throws android.os.RemoteException
    {
      return false;
    }
    /**  Sets if display rotation is fixed to user specified value for given displayId. */
    @Override public void setFixedToUserRotation(int displayId, int fixedToUserRotation) throws android.os.RemoteException
    {
    }
    /**  Sets if all requested fixed orientation should be ignored for given displayId. */
    @Override public void setIgnoreOrientationRequest(int displayId, boolean ignoreOrientationRequest) throws android.os.RemoteException
    {
    }
    /** Screenshot the current wallpaper layer, including the whole screen. */
    @Override public android.graphics.Bitmap screenshotWallpaper() throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Mirrors the wallpaper for the given display.
     * 
     * @param displayId ID of the display for the wallpaper.
     * @return A SurfaceControl for the parent of the mirrored wallpaper.
     */
    @Override public android.view.SurfaceControl mirrorWallpaperSurface(int displayId) throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Registers a wallpaper visibility listener.
     * @return Current visibility.
     */
    @Override public boolean registerWallpaperVisibilityListener(android.view.IWallpaperVisibilityListener listener, int displayId) throws android.os.RemoteException
    {
      return false;
    }
    /** Remove a visibility watcher that was added using registerWallpaperVisibilityListener. */
    @Override public void unregisterWallpaperVisibilityListener(android.view.IWallpaperVisibilityListener listener, int displayId) throws android.os.RemoteException
    {
    }
    /** Registers a system gesture exclusion listener for a given display. */
    @Override public void registerSystemGestureExclusionListener(android.view.ISystemGestureExclusionListener listener, int displayId) throws android.os.RemoteException
    {
    }
    /** Unregisters a system gesture exclusion listener for a given display. */
    @Override public void unregisterSystemGestureExclusionListener(android.view.ISystemGestureExclusionListener listener, int displayId) throws android.os.RemoteException
    {
    }
    /** Called by System UI to notify Window Manager to hide transient bars. */
    @Override public void hideTransientBars(int displayId) throws android.os.RemoteException
    {
    }
    /** Called by System UI to notify of changes to the visibility of Recents. */
    @Override public void setRecentsVisibility(boolean visible) throws android.os.RemoteException
    {
    }
    /**
     * Called by System UI to indicate the maximum bounds of the system Privacy Indicator, for the
     * current orientation, whether the indicator is showing or not. Should be an array of length
     * 4, with the bounds for ROTATION_0, 90, 180, and 270, in that order.
     */
    @Override public void updateStaticPrivacyIndicatorBounds(int displayId, android.graphics.Rect[] staticBounds) throws android.os.RemoteException
    {
    }
    /** Called by System UI to enable or disable haptic feedback on the navigation bar buttons. */
    @Override public void setNavBarVirtualKeyHapticFeedbackEnabled(boolean enabled) throws android.os.RemoteException
    {
    }
    /**
     * Device has a software navigation bar (separate from the status bar) on specific display.
     * 
     * @param displayId the id of display to check if there is a software navigation bar.
     */
    @Override public boolean hasNavigationBar(int displayId) throws android.os.RemoteException
    {
      return false;
    }
    /** Lock the device immediately with the specified options (can be null). */
    @Override public void lockNow(android.os.Bundle options) throws android.os.RemoteException
    {
    }
    /** Device is in safe mode. */
    @Override public boolean isSafeModeEnabled() throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Clears the frame statistics for a given window.
     * 
     * @param token The window token.
     * @return Whether the frame statistics were cleared.
     */
    @Override public boolean clearWindowContentFrameStats(android.os.IBinder token) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Gets the content frame statistics for a given window.
     * 
     * @param token The window token.
     * @return The frame statistics or null if the window does not exist.
     */
    @Override public android.view.WindowContentFrameStats getWindowContentFrameStats(android.os.IBinder token) throws android.os.RemoteException
    {
      return null;
    }
    /** This is a no-op. */
    @Override public int getDockedStackSide() throws android.os.RemoteException
    {
      return 0;
    }
    /** Registers a listener that will be called when the pinned task state changes. */
    @Override public void registerPinnedTaskListener(int displayId, android.view.IPinnedTaskListener listener) throws android.os.RemoteException
    {
    }
    /**
     * Requests Keyboard Shortcuts from the displayed window.
     * 
     * @param receiver The receiver to deliver the results to.
     * @param deviceId The deviceId of KeyEvent by which this request is triggered, or -1 if it's
     *                 not triggered by a KeyEvent.
     * @see #requestImeKeyboardShortcuts(IResultReceiver, int)
     */
    @Override public void requestAppKeyboardShortcuts(com.android.internal.os.IResultReceiver receiver, int deviceId) throws android.os.RemoteException
    {
    }
    /**
     * Requests Keyboard Shortcuts from currently selected IME.
     * 
     * @param receiver The receiver to deliver the results to.
     * @param deviceId The deviceId of KeyEvent by which this request is triggered, or -1 if it's
     *                 not triggered by a KeyEvent.
     * @see #requestAppKeyboardShortcuts(IResultReceiver, int)
     */
    @Override public void requestImeKeyboardShortcuts(com.android.internal.os.IResultReceiver receiver, int deviceId) throws android.os.RemoteException
    {
    }
    /** Retrieves the current stable insets from the primary display. */
    @Override public void getStableInsets(int displayId, android.graphics.Rect outInsets) throws android.os.RemoteException
    {
    }
    /**
     * Register shortcut key. Shortcut code is packed as:
     * (MetaState << Integer.SIZE) | KeyCode
     * @hide
     */
    @Override public void registerShortcutKey(long shortcutCode, com.android.internal.policy.IShortcutService keySubscriber) throws android.os.RemoteException
    {
    }
    /** Create an input consumer by name and display id. */
    @Override public android.view.InputChannel createInputConsumer(android.os.IBinder token, java.lang.String name, int displayId) throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Destroy an input consumer by token and display id.
     * This method will also dispose the input channels associated with that InputConsumer.
     */
    @Override public boolean destroyInputConsumer(android.os.IBinder token, int displayId) throws android.os.RemoteException
    {
      return false;
    }
    /** Return the touch region for the current IME window, or an empty region if there is none. */
    @Override public android.graphics.Region getCurrentImeTouchRegion() throws android.os.RemoteException
    {
      return null;
    }
    /** Registers an IDisplayFoldListener. */
    @Override public void registerDisplayFoldListener(android.view.IDisplayFoldListener listener) throws android.os.RemoteException
    {
    }
    /** Unregisters an IDisplayFoldListener. */
    @Override public void unregisterDisplayFoldListener(android.view.IDisplayFoldListener listener) throws android.os.RemoteException
    {
    }
    /**
     * Registers an IDisplayContainerListener, and returns the set of existing display ids. The
     * listener's onDisplayAdded() will not be called for the displays returned.
     */
    @Override public int[] registerDisplayWindowListener(android.view.IDisplayWindowListener listener) throws android.os.RemoteException
    {
      return null;
    }
    /** Unregisters an IDisplayContainerListener. */
    @Override public void unregisterDisplayWindowListener(android.view.IDisplayWindowListener listener) throws android.os.RemoteException
    {
    }
    /** Starts a window trace. */
    @Override public void startWindowTrace() throws android.os.RemoteException
    {
    }
    /** Stops a window trace. */
    @Override public void stopWindowTrace() throws android.os.RemoteException
    {
    }
    /** If window tracing is active, saves the window trace to file, otherwise does nothing */
    @Override public void saveWindowTraceToFile() throws android.os.RemoteException
    {
    }
    /** Returns true if window trace is enabled. */
    @Override public boolean isWindowTraceEnabled() throws android.os.RemoteException
    {
      return false;
    }
    /** Starts a transition trace. */
    @Override public void startTransitionTrace() throws android.os.RemoteException
    {
    }
    /** Stops a transition trace. */
    @Override public void stopTransitionTrace() throws android.os.RemoteException
    {
    }
    /** Returns true if transition trace is enabled. */
    @Override public boolean isTransitionTraceEnabled() throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Gets the windowing mode of the display.
     * 
     * @param displayId The id of the display.
     * @return {@link WindowConfiguration.WindowingMode}
     */
    @Override public int getWindowingMode(int displayId) throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Sets the windowing mode of the display.
     * 
     * @param displayId The id of the display.
     * @param mode {@link WindowConfiguration.WindowingMode}
     */
    @Override public void setWindowingMode(int displayId, int mode) throws android.os.RemoteException
    {
    }
    /**
     * Gets current remove content mode of the display.
     * <p>
     * What actions should be performed with the display's content when it is removed. Default
     * behavior for public displays in this case is to move all activities to the primary display
     * and make it focused. For private display is to destroy all activities.
     * </p>
     * 
     * @param displayId The id of the display.
     * @return The remove content mode of the display.
     * @see WindowManager#REMOVE_CONTENT_MODE_MOVE_TO_PRIMARY
     * @see WindowManager#REMOVE_CONTENT_MODE_DESTROY
     */
    @Override public int getRemoveContentMode(int displayId) throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Sets the remove content mode of the display.
     * <p>
     * This mode indicates what actions should be performed with the display's content when it is
     * removed.
     * </p>
     * 
     * @param displayId The id of the display.
     * @param mode Remove content mode.
     * @see WindowManager#REMOVE_CONTENT_MODE_MOVE_TO_PRIMARY
     * @see WindowManager#REMOVE_CONTENT_MODE_DESTROY
     */
    @Override public void setRemoveContentMode(int displayId, int mode) throws android.os.RemoteException
    {
    }
    /**
     * Indicates that the display should show its content when non-secure keyguard is shown.
     * <p>
     * This flag identifies secondary displays that will continue showing content if keyguard can be
     * dismissed without entering credentials.
     * </p><p>
     * An example of usage is a virtual display which content is displayed on external hardware
     * display that is not visible to the system directly.
     * </p>
     * 
     * @param displayId The id of the display.
     * @return {@code true} if the display should show its content when non-secure keyguard is
     *         shown.
     * @see KeyguardManager#isDeviceSecure()
     * @see KeyguardManager#isDeviceLocked()
     */
    @Override public boolean shouldShowWithInsecureKeyguard(int displayId) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Sets that the display should show its content when non-secure keyguard is shown.
     * 
     * @param displayId The id of the display.
     * @param shouldShow Indicates that the display should show its content when non-secure keyguard
     *                  is shown.
     * @see KeyguardManager#isDeviceSecure()
     * @see KeyguardManager#isDeviceLocked()
     */
    @Override public void setShouldShowWithInsecureKeyguard(int displayId, boolean shouldShow) throws android.os.RemoteException
    {
    }
    /**
     * Indicates the display should show system decors.
     * <p>
     * System decors include status bar, navigation bar, launcher, and wallpaper.
     * </p>
     * 
     * @param displayId The id of the display.
     * @return {@code true} if the display should show system decors.
     */
    @Override public boolean shouldShowSystemDecors(int displayId) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Indicates that the display is eligible for the desktop mode from WindowManager's perspective.
     * This includes:
     * - The default display;
     * - Any display that is allowed to switch the content mode between extended and mirroring
     * (which means it can dynamically add or remove system decors), and it is now in extended mode
     * (should currently show system decors).
     * <p>
     * System decors include status bar, navigation bar, launcher, and wallpaper.
     * </p>
     * 
     * @param displayId The id of the display.
     * @return {@code true} if the display is eligible for the desktop mode from WindowManager's
     * perspective.
     */
    @Override public boolean isEligibleForDesktopMode(int displayId) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Indicates the policy for how the display should show IME.
     * 
     * @param displayId The id of the display.
     * @return The policy for how the display should show IME.
     * @see KeyguardManager#isDeviceSecure()
     * @see KeyguardManager#isDeviceLocked()
     */
    @Override public int getDisplayImePolicy(int displayId) throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Sets the policy for how the display should show IME.
     * 
     * @param displayId The id of the display.
     * @param imePolicy Indicates the policy for how the display should show IME.
     * @see KeyguardManager#isDeviceSecure()
     * @see KeyguardManager#isDeviceLocked()
     */
    @Override public void setDisplayImePolicy(int displayId, int imePolicy) throws android.os.RemoteException
    {
    }
    /** Called when the expanded state of notification shade is changed. */
    @Override public void onNotificationShadeExpanded(android.os.IBinder token, boolean expanded) throws android.os.RemoteException
    {
    }
    /**
     * Waits until input information has been sent from WindowManager to native InputManager,
     * optionally waiting for animations to complete.
     * 
     * This is needed for testing since we need to ensure input information has been propagated to
     * native InputManager before proceeding with tests.
     */
    @Override public void syncInputTransactions(boolean waitForAnimations) throws android.os.RemoteException
    {
    }
    /** Returns whether SurfaceFlinger layer tracing is enabled. */
    @Override public boolean isLayerTracing() throws android.os.RemoteException
    {
      return false;
    }
    /** Enables/disables SurfaceFlinger layer tracing. */
    @Override public void setLayerTracing(boolean enabled) throws android.os.RemoteException
    {
    }
    /**
     * Mirrors a specified display. The root of the mirrored hierarchy will be stored in
     * outSurfaceControl.
     * Requires the ACCESS_SURFACE_FLINGER permission.
     * 
     * @param displayId The id of the display to mirror
     * @param outSurfaceControl The SurfaceControl for the root of the mirrored hierarchy.
     * 
     * @return true if the display was successfully mirrored.
     */
    @Override public boolean mirrorDisplay(int displayId, android.view.SurfaceControl outSurfaceControl) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * When in multi-window mode, the provided displayWindowInsetsController will control insets
     * animations.
     */
    @Override public void setDisplayWindowInsetsController(int displayId, android.view.IDisplayWindowInsetsController displayWindowInsetsController) throws android.os.RemoteException
    {
    }
    /**
     * Called when a remote process updates the requested visibilities of insets on a display window
     * container.
     */
    @Override public void updateDisplayWindowRequestedVisibleTypes(int displayId, int visibleTypes, int mask, android.view.inputmethod.ImeTracker.Token statsToken) throws android.os.RemoteException
    {
    }
    /** Updates the currently animating insets types of a remote process. */
    @Override public void updateDisplayWindowAnimatingTypes(int displayId, int animatingTypes, android.view.inputmethod.ImeTracker.Token statsToken) throws android.os.RemoteException
    {
    }
    /** Called to get the expected window insets. */
    @Override public void getWindowInsets(int displayId, android.os.IBinder token, android.view.InsetsState outInsetsState) throws android.os.RemoteException
    {
    }
    /**
     * Returns a list of {@link android.view.DisplayInfo} for the logical display. This is not
     * guaranteed to include all possible device states. The list items are unique.
     * 
     * If invoked through a package other than a launcher app, returns an empty list.
     * 
     * @param displayId the id of the logical display
     */
    @Override public java.util.List<android.view.DisplayInfo> getPossibleDisplayInfo(int displayId) throws android.os.RemoteException
    {
      return null;
    }
    /** Called to show global actions. */
    @Override public void showGlobalActions() throws android.os.RemoteException
    {
    }
    /**
     * Sets layer tracing flags for SurfaceFlingerTrace.
     * 
     * @param flags see definition in SurfaceTracing.cpp
     */
    @Override public void setLayerTracingFlags(int flags) throws android.os.RemoteException
    {
    }
    /** Toggle active SurfaceFlinger transaction tracing. */
    @Override public void setActiveTransactionTracing(boolean active) throws android.os.RemoteException
    {
    }
    /**
     * Forwards a scroll capture request to the appropriate window, if available.
     * 
     * @param displayId the id of the display to target
     * @param behindClient token for a window, used to filter the search to windows behind it, or
     *                     {@code null} to accept a window at any zOrder
     * @param taskId specifies the id of a task the result must belong to, or -1 to ignore task ids
     * @param listener the object to receive the response
     */
    @Override public void requestScrollCapture(int displayId, android.os.IBinder behindClient, int taskId, android.view.IScrollCaptureResponseListener listener) throws android.os.RemoteException
    {
    }
    /**
     * Dispatches a scroll to top command to the appropriate window on the given display.
     * 
     * @param displayId The ID of the display.
     * @param x The x-coordinate of the command in the display's coordinate space.
     * @param targetTaskId The ID of the task that should receive the event, or -1 to use default
     *                     focus logic.
     */
    @Override public void dispatchScrollToTop(int displayId, int x, int targetTaskId) throws android.os.RemoteException
    {
    }
    /**
     * Holds the WM lock for the specified amount of milliseconds.
     * Intended for use by the tests that need to imitate lock contention.
     * The token should be obtained by
     * {@link android.content.pm.PackageManager#getHoldLockToken()}.
     */
    @Override public void holdLock(android.os.IBinder token, int durationMs) throws android.os.RemoteException
    {
    }
    /**
     * Gets an array of support hash algorithms that can be used to generate a DisplayHash. The
     * String value of one algorithm should be used when requesting to generate
     * the DisplayHash.
     * 
     * @return a String array of supported hash algorithms.
     */
    @Override public java.lang.String[] getSupportedDisplayHashAlgorithms() throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Validate the DisplayHash was generated by the system. The DisplayHash passed in should be
     * the object generated when calling {@link IWindowSession#generateDisplayHash}
     * 
     * @param DisplayHash The hash to verify that it was generated by the system.
     * @return a {@link VerifiedDisplayHash} if the hash was generated by the system or null
     * if the token cannot be verified.
     */
    @Override public android.view.displayhash.VerifiedDisplayHash verifyDisplayHash(android.view.displayhash.DisplayHash displayHash) throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Call to enable or disable the throttling when generating a display hash. This should only be
     * used for testing. Throttling is enabled by default.
     * 
     * Must be called from a process that has {@link android.Manifest.permission#READ_FRAME_BUFFER}
     * permission.
     */
    @Override public void setDisplayHashThrottlingEnabled(boolean enable) throws android.os.RemoteException
    {
    }
    /**
     * Attaches a {@link android.window.WindowContext} to the DisplayArea specified by {@code type},
     * {@code displayId} and {@code options}.
     * <p>
     * Note that this API should be invoked after calling
     * {@link android.window.WindowTokenClient#attachContext(Context)}
     * </p><p>
     * Generally, this API is used for initializing a {@link android.window.WindowContext}
     * before obtaining a valid {@link com.android.server.wm.WindowToken}. A WindowToken is usually
     * generated when calling {@link android.view.WindowManager#addView(View, LayoutParams)}, or
     * obtained from {@link android.view.WindowManager.LayoutParams#token}.
     * </p><p>
     * In some cases, the WindowToken is passed from the server side because it is managed by the
     * system server. {@link #attachWindowContextToWindowToken(IBinder, IBinder)} could be used in
     * this case to attach the WindowContext to the WindowToken.</p>
     * 
     * @param appThread the process that the window context is on.
     * @param clientToken {@link android.window.WindowContext#getWindowContextToken()
     * the WindowContext's token}
     * @param type Window type of the window context
     * @param displayId The display associated with the window context
     * @param options A bundle used to pass window-related options and choose the right DisplayArea
     * 
     * @return the {@link WindowContextInfo} of the DisplayArea if the WindowContext is attached to
     * the DisplayArea successfully. {@code null}, otherwise.
     */
    @Override public android.window.WindowContextInfo attachWindowContextToDisplayArea(android.app.IApplicationThread appThread, android.os.IBinder clientToken, int type, int displayId, android.os.Bundle options) throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Attaches a {@link android.window.WindowContext} to a {@code WindowToken}.
     * <p>
     * This API is used when we hold a valid WindowToken and want to associate with the token and
     * receive its configuration updates.
     * </p><p>
     * Note that this API should be invoked after calling
     * {@link android.window.WindowTokenClient#attachContext(Context)}
     * </p>
     * 
     * @param appThread the process that the window context is on.
     * @param clientToken {@link android.window.WindowContext#getWindowContextToken()
     * the WindowContext's token}
     * @param token the WindowToken to attach
     * 
     * @return the {@link WindowContextInfo} of the WindowToken if the WindowContext is attached to
     * the WindowToken successfully. {@code null}, otherwise.
     * @throws IllegalArgumentException if the {@code clientToken} have not been attached to
     * the server or the WindowContext's type doesn't match WindowToken {@code token}'s type.
     * 
     * @see #attachWindowContextToDisplayArea(IBinder, int, int, Bundle)
     */
    @Override public android.window.WindowContextInfo attachWindowContextToWindowToken(android.app.IApplicationThread appThread, android.os.IBinder clientToken, android.os.IBinder token) throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Attaches a {@code clientToken} to associate with DisplayContent.
     * <p>
     * Note that this API should be invoked after calling
     * {@link android.window.WindowTokenClient#attachContext(Context)}
     * </p>
     * 
     * @param appThread the process that the window context is on.
     * @param clientToken {@link android.window.WindowContext#getWindowContextToken()
     * the WindowContext's token}
     * @param displayId The display associated with the window context
     * 
     * @return the {@link WindowContextInfo} of the DisplayContent if the WindowContext is attached
     * to the DisplayContent successfully. {@code null}, otherwise.
     * @throws android.view.WindowManager.InvalidDisplayException if the display ID is invalid
     */
    @Override public android.window.WindowContextInfo attachWindowContextToDisplayContent(android.app.IApplicationThread appThread, android.os.IBinder clientToken, int displayId) throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Detaches {@link android.window.WindowContext} from the window manager node it's currently
     * attached to. It is no-op if the WindowContext is not attached to a window manager node.
     * 
     * @param clientToken the window context's token
     */
    @Override public void detachWindowContext(android.os.IBinder clientToken) throws android.os.RemoteException
    {
    }
    /**
     * Reparents the {@link android.window.WindowContext} to the
     * {@link com.android.server.wm.DisplayArea} on another display.
     * This method also reparent the WindowContext associated WindowToken to another display if
     * necessary.
     * <p>
     * {@code type} and {@code options} must be the same as the previous call of
     * {@link #attachWindowContextToDisplayArea} on the same Context otherwise this will fail
     * silently.
     * 
     * @param appThread the process that the window context is on.
     * @param clientToken the window context's token
     * @param type The window type of the WindowContext
     * @param displayId The new display id this context windows should be parented to
     * @param options Bundle the context was created with
     * 
     * @return True if the operation was successful, False otherwise.
     */
    @Override public boolean reparentWindowContextToDisplayArea(android.app.IApplicationThread appThread, android.os.IBinder clientToken, int displayId) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Registers a listener, which is to be called whenever cross-window blur is enabled/disabled.
     * 
     * @param listener the listener to be registered
     * @return true if cross-window blur is currently enabled; false otherwise
     */
    @Override public boolean registerCrossWindowBlurEnabledListener(android.view.ICrossWindowBlurEnabledListener listener) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Unregisters a listener which was registered with
     * {@link #registerCrossWindowBlurEnabledListener()}.
     * 
     * @param listener the listener to be unregistered
     */
    @Override public void unregisterCrossWindowBlurEnabledListener(android.view.ICrossWindowBlurEnabledListener listener) throws android.os.RemoteException
    {
    }
    @Override public boolean isTaskSnapshotSupported() throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Returns the preferred display ID to show software keyboard.
     * 
     * @see android.window.WindowProviderService#getLaunchedDisplayId
     */
    @Override public int getImeDisplayId() throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Control if we should enable task snapshot features on this device.
     * @hide
     */
    @Override public void setTaskSnapshotEnabled(boolean enabled) throws android.os.RemoteException
    {
    }
    /**
     * Registers the frame rate per second count callback for one given task ID.
     * Each callback can only register for receiving FPS callback for one task id until unregister
     * is called. If there's no task associated with the given task id,
     * {@link IllegalArgumentException} will be thrown. If a task id destroyed after a callback is
     * registered, the registered callback will not be unregistered until
     * {@link unregisterTaskFpsCallback()} is called
     * @param taskId task id of the task.
     * @param callback callback to be registered.
     * 
     * @hide
     */
    @Override public void registerTaskFpsCallback(int taskId, android.window.ITaskFpsCallback callback) throws android.os.RemoteException
    {
    }
    /**
     * Unregisters the frame rate per second count callback which was registered with
     * {@link #registerTaskFpsCallback(int,TaskFpsCallback)}.
     * 
     * @param callback callback to be unregistered.
     * 
     * @hide
     */
    @Override public void unregisterTaskFpsCallback(android.window.ITaskFpsCallback listener) throws android.os.RemoteException
    {
    }
    /**
     * Take a snapshot using the same path that's used for Recents. This is used for Testing only.
     * 
     * @param taskId to take the snapshot of
     * 
     * Returns a bitmap of the screenshot or {@code null} if it was unable to screenshot.
     * @hide
     */
    @Override public android.graphics.Bitmap snapshotTaskForRecents(int taskId) throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Informs the system whether the recents app is currently behind the system bars. If so,
     * means the recents app can control the SystemUI flags, and vice-versa.
     */
    @Override public void setRecentsAppBehindSystemBars(boolean behindSystemBars) throws android.os.RemoteException
    {
    }
    /**
     * Gets the background color of the letterbox. Considered invalid if the background has
     * multiple colors {@link #isLetterboxBackgroundMultiColored}. Should be called by SystemUI when
     * computing the letterbox appearance for status bar treatment.
     */
    @Override public int getLetterboxBackgroundColorInArgb() throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Whether the outer area of the letterbox has multiple colors (e.g. blurred background).
     * Should be called by SystemUI when computing the letterbox appearance for status bar
     * treatment.
     */
    @Override public boolean isLetterboxBackgroundMultiColored() throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Captures the entire display specified by the displayId using the args provided. If the args
     * are null or if the sourceCrop is invalid or null, the entire display bounds will be captured.
     */
    @Override public void captureDisplay(int displayId, android.window.ScreenCaptureInternal.CaptureArgs captureArgs, android.window.ScreenCaptureInternal.ScreenCaptureListener listener) throws android.os.RemoteException
    {
    }
    /** Implements the ScreenCapture system API. */
    @Override public void screenCapture(android.window.ScreenCapture.ScreenCaptureParams params, android.window.IScreenCaptureCallback callback) throws android.os.RemoteException
    {
    }
    /**
     * Returns {@code true} if the key will be handled globally and not forwarded to all apps.
     * 
     * @param keyCode the key code to check
     * @return {@code true} if the key will be handled globally.
     */
    @Override public boolean isGlobalKey(int keyCode) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Create or add to a SurfaceSyncGroup in WindowManager. WindowManager maintains some
     * SurfaceSyncGroups to ensure multiple processes can sync with each other without sharing
     * SurfaceControls
     */
    @Override public boolean addToSurfaceSyncGroup(android.os.IBinder syncGroupToken, boolean parentSyncGroupMerge, android.window.ISurfaceSyncGroupCompletedListener completedListener, android.window.AddToSurfaceSyncGroupResult addToSurfaceSyncGroupResult) throws android.os.RemoteException
    {
      return false;
    }
    /** Mark a SurfaceSyncGroup stored in WindowManager as ready. */
    @Override public void markSurfaceSyncGroupReady(android.os.IBinder syncGroupToken) throws android.os.RemoteException
    {
    }
    /**
     * Invoked when a screenshot is taken of the default display to notify registered listeners.
     * 
     * Should be invoked only by SysUI.
     * 
     * @param displayId id of the display screenshot.
     * @return List of ComponentNames corresponding to the activities that were notified.
     */
    @Override public java.util.List<android.content.ComponentName> notifyScreenshotListeners(int displayId) throws android.os.RemoteException
    {
      return null;
    }
    /**
     * Replace the content of the displayId with the SurfaceControl passed in. This can be used for
     * tests when creating a VirtualDisplay, but only want to capture specific content and not
     * mirror the entire display.
     */
    @Override public boolean replaceContentOnDisplay(int displayId, android.view.SurfaceControl sc) throws android.os.RemoteException
    {
      return false;
    }
    /** Registers a DecorView gesture listener for a given display. */
    @Override public void registerDecorViewGestureListener(android.view.IDecorViewGestureListener listener, int displayId) throws android.os.RemoteException
    {
    }
    /** Unregisters a DecorView gesture listener for a given display. */
    @Override public void unregisterDecorViewGestureListener(android.view.IDecorViewGestureListener listener, int displayId) throws android.os.RemoteException
    {
    }
    @Override public void registerTrustedPresentationListener(android.os.IBinder window, android.window.ITrustedPresentationListener listener, android.window.TrustedPresentationThresholds thresholds, int id) throws android.os.RemoteException
    {
    }
    @Override public void unregisterTrustedPresentationListener(android.window.ITrustedPresentationListener listener, int id) throws android.os.RemoteException
    {
    }
    @Override public boolean registerScreenRecordingCallback(android.window.IScreenRecordingCallback callback) throws android.os.RemoteException
    {
      return false;
    }
    @Override public void unregisterScreenRecordingCallback(android.window.IScreenRecordingCallback callback) throws android.os.RemoteException
    {
    }
    /**
     * Sets the user engagement mode for a specific display.
     * @see android.view.WindowManager#setDisplayEngagementMode
     */
    @Override public void setDisplayEngagementMode(int displayId, int engagementModeFlags) throws android.os.RemoteException
    {
    }
    /**
     * Gets the user engagement mode for a specific display.
     * @see android.view.WindowManager#getDisplayEngagementMode
     */
    @Override public int getDisplayEngagementMode(int displayId) throws android.os.RemoteException
    {
      return 0;
    }
    /**
     * Registers a callback for display engagement mode changes.
     * @see android.view.WindowManager#registerDisplayEngagementModeCallback
     */
    @Override public void registerDisplayEngagementModeCallback(android.window.IDisplayEngagementModeCallback callback) throws android.os.RemoteException
    {
    }
    /**
     * Unregisters a callback for display engagement mode changes.
     * @see android.view.WindowManager#unregisterDisplayEngagementModeCallback
     */
    @Override public void unregisterDisplayEngagementModeCallback(android.window.IDisplayEngagementModeCallback callback) throws android.os.RemoteException
    {
    }
    /**
     * Requests an engagement state.
     * 
     * @param windowToken The IBinder token identifying the window making the request.
     * @param engagementControlFlags A bitmask of requested engagement states.
     *                               Pass 0 to clear all requests.
     */
    @Override public void requestEngagementControlState(android.os.IBinder windowToken, int engagementControlFlags) throws android.os.RemoteException
    {
    }
    /** Registers a consumer for engagement control requests. */
    @Override public void registerEngagementControlRequestConsumer(android.window.IEngagementControlRequestConsumer callback) throws android.os.RemoteException
    {
    }
    /** Unregisters a previously registered engagement control request consumer. */
    @Override public void unregisterEngagementControlRequestConsumer(android.window.IEngagementControlRequestConsumer callback) throws android.os.RemoteException
    {
    }
    /** Sets the listener to be called back when a cross-window drag and drop operation happens. */
    @Override public void setGlobalDragListener(android.window.IGlobalDragListener listener) throws android.os.RemoteException
    {
    }
    @Override public boolean transferTouchGesture(android.window.InputTransferToken transferFromToken, android.window.InputTransferToken transferToToken) throws android.os.RemoteException
    {
      return false;
    }
    /**
     * Request the application launch keyboard shortcuts the system has defined.
     * 
     * @param deviceId The id of the {@link InputDevice} that will handle the shortcut.
     */
    @Override public android.view.KeyboardShortcutGroup getApplicationLaunchKeyboardShortcuts(int deviceId) throws android.os.RemoteException
    {
      return null;
    }
    /** Returns whether the display with {@code displayId} ignores orientation request. */
    @Override public boolean getIgnoreOrientationRequest(int displayId) throws android.os.RemoteException
    {
      return false;
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements android.view.IWindowManager
  {
    private final android.os.PermissionEnforcer mEnforcer;
    /** Construct the stub using the Enforcer provided. */
    public Stub(android.os.PermissionEnforcer enforcer)
    {
      this.attachInterface(this, DESCRIPTOR);
      if (enforcer == null) {
        throw new IllegalArgumentException("enforcer cannot be null");
      }
      mEnforcer = enforcer;
    }
    /** Default constructor. */
    @Deprecated
    public Stub() {
      this(android.os.PermissionEnforcer.fromContext(
         android.app.ActivityThread.currentSystemContext()));
    }
    /**
     * Cast an IBinder object into an android.view.IWindowManager interface,
     * generating a proxy if needed.
     */
    public static android.view.IWindowManager asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof android.view.IWindowManager))) {
        return ((android.view.IWindowManager)iin);
      }
      return new android.view.IWindowManager.Stub.Proxy(obj);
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
        case TRANSACTION_startViewServer:
        {
          return "startViewServer";
        }
        case TRANSACTION_stopViewServer:
        {
          return "stopViewServer";
        }
        case TRANSACTION_isViewServerRunning:
        {
          return "isViewServerRunning";
        }
        case TRANSACTION_openSession:
        {
          return "openSession";
        }
        case TRANSACTION_getInitialDisplaySize:
        {
          return "getInitialDisplaySize";
        }
        case TRANSACTION_getBaseDisplaySize:
        {
          return "getBaseDisplaySize";
        }
        case TRANSACTION_setForcedDisplaySize:
        {
          return "setForcedDisplaySize";
        }
        case TRANSACTION_clearForcedDisplaySize:
        {
          return "clearForcedDisplaySize";
        }
        case TRANSACTION_getInitialDisplayDensity:
        {
          return "getInitialDisplayDensity";
        }
        case TRANSACTION_getBaseDisplayDensity:
        {
          return "getBaseDisplayDensity";
        }
        case TRANSACTION_getDisplayIdByUniqueId:
        {
          return "getDisplayIdByUniqueId";
        }
        case TRANSACTION_setForcedDisplayDensityForUser:
        {
          return "setForcedDisplayDensityForUser";
        }
        case TRANSACTION_clearForcedDisplayDensityForUser:
        {
          return "clearForcedDisplayDensityForUser";
        }
        case TRANSACTION_setForcedDisplayDensityRatio:
        {
          return "setForcedDisplayDensityRatio";
        }
        case TRANSACTION_setConfigurationChangeSettingsForUser:
        {
          return "setConfigurationChangeSettingsForUser";
        }
        case TRANSACTION_setForcedDisplayScalingMode:
        {
          return "setForcedDisplayScalingMode";
        }
        case TRANSACTION_setEventDispatching:
        {
          return "setEventDispatching";
        }
        case TRANSACTION_isWindowToken:
        {
          return "isWindowToken";
        }
        case TRANSACTION_addWindowToken:
        {
          return "addWindowToken";
        }
        case TRANSACTION_removeWindowToken:
        {
          return "removeWindowToken";
        }
        case TRANSACTION_setDisplayChangeWindowController:
        {
          return "setDisplayChangeWindowController";
        }
        case TRANSACTION_addShellRoot:
        {
          return "addShellRoot";
        }
        case TRANSACTION_setShellRootAccessibilityWindow:
        {
          return "setShellRootAccessibilityWindow";
        }
        case TRANSACTION_overridePendingAppTransitionMultiThumbFuture:
        {
          return "overridePendingAppTransitionMultiThumbFuture";
        }
        case TRANSACTION_overridePendingAppTransitionRemote:
        {
          return "overridePendingAppTransitionRemote";
        }
        case TRANSACTION_endProlongedAnimations:
        {
          return "endProlongedAnimations";
        }
        case TRANSACTION_disableKeyguard:
        {
          return "disableKeyguard";
        }
        case TRANSACTION_reenableKeyguard:
        {
          return "reenableKeyguard";
        }
        case TRANSACTION_exitKeyguardSecurely:
        {
          return "exitKeyguardSecurely";
        }
        case TRANSACTION_isKeyguardLocked:
        {
          return "isKeyguardLocked";
        }
        case TRANSACTION_isKeyguardSecure:
        {
          return "isKeyguardSecure";
        }
        case TRANSACTION_dismissKeyguard:
        {
          return "dismissKeyguard";
        }
        case TRANSACTION_addKeyguardLockedStateListener:
        {
          return "addKeyguardLockedStateListener";
        }
        case TRANSACTION_removeKeyguardLockedStateListener:
        {
          return "removeKeyguardLockedStateListener";
        }
        case TRANSACTION_setSwitchingUser:
        {
          return "setSwitchingUser";
        }
        case TRANSACTION_closeSystemDialogs:
        {
          return "closeSystemDialogs";
        }
        case TRANSACTION_getAnimationScale:
        {
          return "getAnimationScale";
        }
        case TRANSACTION_getAnimationScales:
        {
          return "getAnimationScales";
        }
        case TRANSACTION_setAnimationScale:
        {
          return "setAnimationScale";
        }
        case TRANSACTION_setAnimationScales:
        {
          return "setAnimationScales";
        }
        case TRANSACTION_getCurrentAnimatorScale:
        {
          return "getCurrentAnimatorScale";
        }
        case TRANSACTION_setInTouchMode:
        {
          return "setInTouchMode";
        }
        case TRANSACTION_setInTouchModeOnAllDisplays:
        {
          return "setInTouchModeOnAllDisplays";
        }
        case TRANSACTION_isInTouchMode:
        {
          return "isInTouchMode";
        }
        case TRANSACTION_showStrictModeViolation:
        {
          return "showStrictModeViolation";
        }
        case TRANSACTION_setStrictModeVisualIndicatorPreference:
        {
          return "setStrictModeVisualIndicatorPreference";
        }
        case TRANSACTION_refreshScreenCaptureDisabled:
        {
          return "refreshScreenCaptureDisabled";
        }
        case TRANSACTION_getDefaultDisplayRotation:
        {
          return "getDefaultDisplayRotation";
        }
        case TRANSACTION_getDefaultDisplayDefaultRotation:
        {
          return "getDefaultDisplayDefaultRotation";
        }
        case TRANSACTION_getDisplayUserRotation:
        {
          return "getDisplayUserRotation";
        }
        case TRANSACTION_watchRotation:
        {
          return "watchRotation";
        }
        case TRANSACTION_removeRotationWatcher:
        {
          return "removeRotationWatcher";
        }
        case TRANSACTION_registerProposedRotationListener:
        {
          return "registerProposedRotationListener";
        }
        case TRANSACTION_getPreferredOptionsPanelGravity:
        {
          return "getPreferredOptionsPanelGravity";
        }
        case TRANSACTION_setDeviceStateAutoRotateSetting:
        {
          return "setDeviceStateAutoRotateSetting";
        }
        case TRANSACTION_freezeRotation:
        {
          return "freezeRotation";
        }
        case TRANSACTION_thawRotation:
        {
          return "thawRotation";
        }
        case TRANSACTION_isRotationFrozen:
        {
          return "isRotationFrozen";
        }
        case TRANSACTION_setRotationAtAngleIfAllowed:
        {
          return "setRotationAtAngleIfAllowed";
        }
        case TRANSACTION_freezeDisplayRotation:
        {
          return "freezeDisplayRotation";
        }
        case TRANSACTION_thawDisplayRotation:
        {
          return "thawDisplayRotation";
        }
        case TRANSACTION_isDisplayRotationFrozen:
        {
          return "isDisplayRotationFrozen";
        }
        case TRANSACTION_setFixedToUserRotation:
        {
          return "setFixedToUserRotation";
        }
        case TRANSACTION_setIgnoreOrientationRequest:
        {
          return "setIgnoreOrientationRequest";
        }
        case TRANSACTION_screenshotWallpaper:
        {
          return "screenshotWallpaper";
        }
        case TRANSACTION_mirrorWallpaperSurface:
        {
          return "mirrorWallpaperSurface";
        }
        case TRANSACTION_registerWallpaperVisibilityListener:
        {
          return "registerWallpaperVisibilityListener";
        }
        case TRANSACTION_unregisterWallpaperVisibilityListener:
        {
          return "unregisterWallpaperVisibilityListener";
        }
        case TRANSACTION_registerSystemGestureExclusionListener:
        {
          return "registerSystemGestureExclusionListener";
        }
        case TRANSACTION_unregisterSystemGestureExclusionListener:
        {
          return "unregisterSystemGestureExclusionListener";
        }
        case TRANSACTION_hideTransientBars:
        {
          return "hideTransientBars";
        }
        case TRANSACTION_setRecentsVisibility:
        {
          return "setRecentsVisibility";
        }
        case TRANSACTION_updateStaticPrivacyIndicatorBounds:
        {
          return "updateStaticPrivacyIndicatorBounds";
        }
        case TRANSACTION_setNavBarVirtualKeyHapticFeedbackEnabled:
        {
          return "setNavBarVirtualKeyHapticFeedbackEnabled";
        }
        case TRANSACTION_hasNavigationBar:
        {
          return "hasNavigationBar";
        }
        case TRANSACTION_lockNow:
        {
          return "lockNow";
        }
        case TRANSACTION_isSafeModeEnabled:
        {
          return "isSafeModeEnabled";
        }
        case TRANSACTION_clearWindowContentFrameStats:
        {
          return "clearWindowContentFrameStats";
        }
        case TRANSACTION_getWindowContentFrameStats:
        {
          return "getWindowContentFrameStats";
        }
        case TRANSACTION_getDockedStackSide:
        {
          return "getDockedStackSide";
        }
        case TRANSACTION_registerPinnedTaskListener:
        {
          return "registerPinnedTaskListener";
        }
        case TRANSACTION_requestAppKeyboardShortcuts:
        {
          return "requestAppKeyboardShortcuts";
        }
        case TRANSACTION_requestImeKeyboardShortcuts:
        {
          return "requestImeKeyboardShortcuts";
        }
        case TRANSACTION_getStableInsets:
        {
          return "getStableInsets";
        }
        case TRANSACTION_registerShortcutKey:
        {
          return "registerShortcutKey";
        }
        case TRANSACTION_createInputConsumer:
        {
          return "createInputConsumer";
        }
        case TRANSACTION_destroyInputConsumer:
        {
          return "destroyInputConsumer";
        }
        case TRANSACTION_getCurrentImeTouchRegion:
        {
          return "getCurrentImeTouchRegion";
        }
        case TRANSACTION_registerDisplayFoldListener:
        {
          return "registerDisplayFoldListener";
        }
        case TRANSACTION_unregisterDisplayFoldListener:
        {
          return "unregisterDisplayFoldListener";
        }
        case TRANSACTION_registerDisplayWindowListener:
        {
          return "registerDisplayWindowListener";
        }
        case TRANSACTION_unregisterDisplayWindowListener:
        {
          return "unregisterDisplayWindowListener";
        }
        case TRANSACTION_startWindowTrace:
        {
          return "startWindowTrace";
        }
        case TRANSACTION_stopWindowTrace:
        {
          return "stopWindowTrace";
        }
        case TRANSACTION_saveWindowTraceToFile:
        {
          return "saveWindowTraceToFile";
        }
        case TRANSACTION_isWindowTraceEnabled:
        {
          return "isWindowTraceEnabled";
        }
        case TRANSACTION_startTransitionTrace:
        {
          return "startTransitionTrace";
        }
        case TRANSACTION_stopTransitionTrace:
        {
          return "stopTransitionTrace";
        }
        case TRANSACTION_isTransitionTraceEnabled:
        {
          return "isTransitionTraceEnabled";
        }
        case TRANSACTION_getWindowingMode:
        {
          return "getWindowingMode";
        }
        case TRANSACTION_setWindowingMode:
        {
          return "setWindowingMode";
        }
        case TRANSACTION_getRemoveContentMode:
        {
          return "getRemoveContentMode";
        }
        case TRANSACTION_setRemoveContentMode:
        {
          return "setRemoveContentMode";
        }
        case TRANSACTION_shouldShowWithInsecureKeyguard:
        {
          return "shouldShowWithInsecureKeyguard";
        }
        case TRANSACTION_setShouldShowWithInsecureKeyguard:
        {
          return "setShouldShowWithInsecureKeyguard";
        }
        case TRANSACTION_shouldShowSystemDecors:
        {
          return "shouldShowSystemDecors";
        }
        case TRANSACTION_isEligibleForDesktopMode:
        {
          return "isEligibleForDesktopMode";
        }
        case TRANSACTION_getDisplayImePolicy:
        {
          return "getDisplayImePolicy";
        }
        case TRANSACTION_setDisplayImePolicy:
        {
          return "setDisplayImePolicy";
        }
        case TRANSACTION_onNotificationShadeExpanded:
        {
          return "onNotificationShadeExpanded";
        }
        case TRANSACTION_syncInputTransactions:
        {
          return "syncInputTransactions";
        }
        case TRANSACTION_isLayerTracing:
        {
          return "isLayerTracing";
        }
        case TRANSACTION_setLayerTracing:
        {
          return "setLayerTracing";
        }
        case TRANSACTION_mirrorDisplay:
        {
          return "mirrorDisplay";
        }
        case TRANSACTION_setDisplayWindowInsetsController:
        {
          return "setDisplayWindowInsetsController";
        }
        case TRANSACTION_updateDisplayWindowRequestedVisibleTypes:
        {
          return "updateDisplayWindowRequestedVisibleTypes";
        }
        case TRANSACTION_updateDisplayWindowAnimatingTypes:
        {
          return "updateDisplayWindowAnimatingTypes";
        }
        case TRANSACTION_getWindowInsets:
        {
          return "getWindowInsets";
        }
        case TRANSACTION_getPossibleDisplayInfo:
        {
          return "getPossibleDisplayInfo";
        }
        case TRANSACTION_showGlobalActions:
        {
          return "showGlobalActions";
        }
        case TRANSACTION_setLayerTracingFlags:
        {
          return "setLayerTracingFlags";
        }
        case TRANSACTION_setActiveTransactionTracing:
        {
          return "setActiveTransactionTracing";
        }
        case TRANSACTION_requestScrollCapture:
        {
          return "requestScrollCapture";
        }
        case TRANSACTION_dispatchScrollToTop:
        {
          return "dispatchScrollToTop";
        }
        case TRANSACTION_holdLock:
        {
          return "holdLock";
        }
        case TRANSACTION_getSupportedDisplayHashAlgorithms:
        {
          return "getSupportedDisplayHashAlgorithms";
        }
        case TRANSACTION_verifyDisplayHash:
        {
          return "verifyDisplayHash";
        }
        case TRANSACTION_setDisplayHashThrottlingEnabled:
        {
          return "setDisplayHashThrottlingEnabled";
        }
        case TRANSACTION_attachWindowContextToDisplayArea:
        {
          return "attachWindowContextToDisplayArea";
        }
        case TRANSACTION_attachWindowContextToWindowToken:
        {
          return "attachWindowContextToWindowToken";
        }
        case TRANSACTION_attachWindowContextToDisplayContent:
        {
          return "attachWindowContextToDisplayContent";
        }
        case TRANSACTION_detachWindowContext:
        {
          return "detachWindowContext";
        }
        case TRANSACTION_reparentWindowContextToDisplayArea:
        {
          return "reparentWindowContextToDisplayArea";
        }
        case TRANSACTION_registerCrossWindowBlurEnabledListener:
        {
          return "registerCrossWindowBlurEnabledListener";
        }
        case TRANSACTION_unregisterCrossWindowBlurEnabledListener:
        {
          return "unregisterCrossWindowBlurEnabledListener";
        }
        case TRANSACTION_isTaskSnapshotSupported:
        {
          return "isTaskSnapshotSupported";
        }
        case TRANSACTION_getImeDisplayId:
        {
          return "getImeDisplayId";
        }
        case TRANSACTION_setTaskSnapshotEnabled:
        {
          return "setTaskSnapshotEnabled";
        }
        case TRANSACTION_registerTaskFpsCallback:
        {
          return "registerTaskFpsCallback";
        }
        case TRANSACTION_unregisterTaskFpsCallback:
        {
          return "unregisterTaskFpsCallback";
        }
        case TRANSACTION_snapshotTaskForRecents:
        {
          return "snapshotTaskForRecents";
        }
        case TRANSACTION_setRecentsAppBehindSystemBars:
        {
          return "setRecentsAppBehindSystemBars";
        }
        case TRANSACTION_getLetterboxBackgroundColorInArgb:
        {
          return "getLetterboxBackgroundColorInArgb";
        }
        case TRANSACTION_isLetterboxBackgroundMultiColored:
        {
          return "isLetterboxBackgroundMultiColored";
        }
        case TRANSACTION_captureDisplay:
        {
          return "captureDisplay";
        }
        case TRANSACTION_screenCapture:
        {
          return "screenCapture";
        }
        case TRANSACTION_isGlobalKey:
        {
          return "isGlobalKey";
        }
        case TRANSACTION_addToSurfaceSyncGroup:
        {
          return "addToSurfaceSyncGroup";
        }
        case TRANSACTION_markSurfaceSyncGroupReady:
        {
          return "markSurfaceSyncGroupReady";
        }
        case TRANSACTION_notifyScreenshotListeners:
        {
          return "notifyScreenshotListeners";
        }
        case TRANSACTION_replaceContentOnDisplay:
        {
          return "replaceContentOnDisplay";
        }
        case TRANSACTION_registerDecorViewGestureListener:
        {
          return "registerDecorViewGestureListener";
        }
        case TRANSACTION_unregisterDecorViewGestureListener:
        {
          return "unregisterDecorViewGestureListener";
        }
        case TRANSACTION_registerTrustedPresentationListener:
        {
          return "registerTrustedPresentationListener";
        }
        case TRANSACTION_unregisterTrustedPresentationListener:
        {
          return "unregisterTrustedPresentationListener";
        }
        case TRANSACTION_registerScreenRecordingCallback:
        {
          return "registerScreenRecordingCallback";
        }
        case TRANSACTION_unregisterScreenRecordingCallback:
        {
          return "unregisterScreenRecordingCallback";
        }
        case TRANSACTION_setDisplayEngagementMode:
        {
          return "setDisplayEngagementMode";
        }
        case TRANSACTION_getDisplayEngagementMode:
        {
          return "getDisplayEngagementMode";
        }
        case TRANSACTION_registerDisplayEngagementModeCallback:
        {
          return "registerDisplayEngagementModeCallback";
        }
        case TRANSACTION_unregisterDisplayEngagementModeCallback:
        {
          return "unregisterDisplayEngagementModeCallback";
        }
        case TRANSACTION_requestEngagementControlState:
        {
          return "requestEngagementControlState";
        }
        case TRANSACTION_registerEngagementControlRequestConsumer:
        {
          return "registerEngagementControlRequestConsumer";
        }
        case TRANSACTION_unregisterEngagementControlRequestConsumer:
        {
          return "unregisterEngagementControlRequestConsumer";
        }
        case TRANSACTION_setGlobalDragListener:
        {
          return "setGlobalDragListener";
        }
        case TRANSACTION_transferTouchGesture:
        {
          return "transferTouchGesture";
        }
        case TRANSACTION_getApplicationLaunchKeyboardShortcuts:
        {
          return "getApplicationLaunchKeyboardShortcuts";
        }
        case TRANSACTION_getIgnoreOrientationRequest:
        {
          return "getIgnoreOrientationRequest";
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
        case TRANSACTION_startViewServer:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.startViewServer(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_stopViewServer:
        {
          boolean _result = this.stopViewServer();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_isViewServerRunning:
        {
          boolean _result = this.isViewServerRunning();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_openSession:
        {
          android.view.IWindowSessionCallback _arg0;
          _arg0 = android.view.IWindowSessionCallback.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          android.view.IWindowSession _result = this.openSession(_arg0);
          reply.writeNoException();
          reply.writeStrongInterface(_result);
          break;
        }
        case TRANSACTION_getInitialDisplaySize:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.graphics.Point _arg1;
          _arg1 = new android.graphics.Point();
          data.enforceNoDataAvail();
          this.getInitialDisplaySize(_arg0, _arg1);
          reply.writeNoException();
          reply.writeTypedObject(_arg1, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_getBaseDisplaySize:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.graphics.Point _arg1;
          _arg1 = new android.graphics.Point();
          data.enforceNoDataAvail();
          this.getBaseDisplaySize(_arg0, _arg1);
          reply.writeNoException();
          reply.writeTypedObject(_arg1, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_setForcedDisplaySize:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          this.setForcedDisplaySize(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_clearForcedDisplaySize:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          this.clearForcedDisplaySize(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getInitialDisplayDensity:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          int _result = this.getInitialDisplayDensity(_arg0);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_getBaseDisplayDensity:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          int _result = this.getBaseDisplayDensity(_arg0);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_getDisplayIdByUniqueId:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          data.enforceNoDataAvail();
          int _result = this.getDisplayIdByUniqueId(_arg0);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_setForcedDisplayDensityForUser:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          this.setForcedDisplayDensityForUser(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_clearForcedDisplayDensityForUser:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.clearForcedDisplayDensityForUser(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setForcedDisplayDensityRatio:
        {
          int _arg0;
          _arg0 = data.readInt();
          float _arg1;
          _arg1 = data.readFloat();
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          this.setForcedDisplayDensityRatio(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setConfigurationChangeSettingsForUser:
        {
          java.util.List<android.window.ConfigurationChangeSetting> _arg0;
          _arg0 = data.createTypedArrayList(android.window.ConfigurationChangeSetting.CREATOR);
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.setConfigurationChangeSettingsForUser(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setForcedDisplayScalingMode:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.setForcedDisplayScalingMode(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setEventDispatching:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setEventDispatching(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isWindowToken:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          data.enforceNoDataAvail();
          boolean _result = this.isWindowToken(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_addWindowToken:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          int _arg1;
          _arg1 = data.readInt();
          int _arg2;
          _arg2 = data.readInt();
          android.os.Bundle _arg3;
          _arg3 = data.readTypedObject(android.os.Bundle.CREATOR);
          data.enforceNoDataAvail();
          this.addWindowToken(_arg0, _arg1, _arg2, _arg3);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_removeWindowToken:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.removeWindowToken(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setDisplayChangeWindowController:
        {
          android.view.IDisplayChangeWindowController _arg0;
          _arg0 = android.view.IDisplayChangeWindowController.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.setDisplayChangeWindowController(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_addShellRoot:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.view.IWindow _arg1;
          _arg1 = android.view.IWindow.Stub.asInterface(data.readStrongBinder());
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          android.view.SurfaceControl _result = this.addShellRoot(_arg0, _arg1, _arg2);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_setShellRootAccessibilityWindow:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          android.view.IWindow _arg2;
          _arg2 = android.view.IWindow.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.setShellRootAccessibilityWindow(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_overridePendingAppTransitionMultiThumbFuture:
        {
          android.view.IAppTransitionAnimationSpecsFuture _arg0;
          _arg0 = android.view.IAppTransitionAnimationSpecsFuture.Stub.asInterface(data.readStrongBinder());
          android.os.IRemoteCallback _arg1;
          _arg1 = android.os.IRemoteCallback.Stub.asInterface(data.readStrongBinder());
          boolean _arg2;
          _arg2 = data.readBoolean();
          int _arg3;
          _arg3 = data.readInt();
          data.enforceNoDataAvail();
          this.overridePendingAppTransitionMultiThumbFuture(_arg0, _arg1, _arg2, _arg3);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_overridePendingAppTransitionRemote:
        {
          android.view.RemoteAnimationAdapter _arg0;
          _arg0 = data.readTypedObject(android.view.RemoteAnimationAdapter.CREATOR);
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.overridePendingAppTransitionRemote(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_endProlongedAnimations:
        {
          this.endProlongedAnimations();
          reply.writeNoException();
          break;
        }
        case TRANSACTION_disableKeyguard:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          java.lang.String _arg1;
          _arg1 = data.readString();
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          this.disableKeyguard(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_reenableKeyguard:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.reenableKeyguard(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_exitKeyguardSecurely:
        {
          android.view.IOnKeyguardExitResult _arg0;
          _arg0 = android.view.IOnKeyguardExitResult.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.exitKeyguardSecurely(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isKeyguardLocked:
        {
          boolean _result = this.isKeyguardLocked();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_isKeyguardSecure:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.isKeyguardSecure(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_dismissKeyguard:
        {
          com.android.internal.policy.IKeyguardDismissCallback _arg0;
          _arg0 = com.android.internal.policy.IKeyguardDismissCallback.Stub.asInterface(data.readStrongBinder());
          java.lang.CharSequence _arg1;
          _arg1 = data.readTypedObject(android.text.TextUtils.CHAR_SEQUENCE_CREATOR);
          data.enforceNoDataAvail();
          this.dismissKeyguard(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_addKeyguardLockedStateListener:
        {
          com.android.internal.policy.IKeyguardLockedStateListener _arg0;
          _arg0 = com.android.internal.policy.IKeyguardLockedStateListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.addKeyguardLockedStateListener(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_removeKeyguardLockedStateListener:
        {
          com.android.internal.policy.IKeyguardLockedStateListener _arg0;
          _arg0 = com.android.internal.policy.IKeyguardLockedStateListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.removeKeyguardLockedStateListener(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setSwitchingUser:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setSwitchingUser(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_closeSystemDialogs:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          data.enforceNoDataAvail();
          this.closeSystemDialogs(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getAnimationScale:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          float _result = this.getAnimationScale(_arg0);
          reply.writeNoException();
          reply.writeFloat(_result);
          break;
        }
        case TRANSACTION_getAnimationScales:
        {
          float[] _result = this.getAnimationScales();
          reply.writeNoException();
          reply.writeFloatArray(_result);
          break;
        }
        case TRANSACTION_setAnimationScale:
        {
          int _arg0;
          _arg0 = data.readInt();
          float _arg1;
          _arg1 = data.readFloat();
          data.enforceNoDataAvail();
          this.setAnimationScale(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setAnimationScales:
        {
          float[] _arg0;
          _arg0 = data.createFloatArray();
          data.enforceNoDataAvail();
          this.setAnimationScales(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getCurrentAnimatorScale:
        {
          float _result = this.getCurrentAnimatorScale();
          reply.writeNoException();
          reply.writeFloat(_result);
          break;
        }
        case TRANSACTION_setInTouchMode:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.setInTouchMode(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setInTouchModeOnAllDisplays:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setInTouchModeOnAllDisplays(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isInTouchMode:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.isInTouchMode(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_showStrictModeViolation:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.showStrictModeViolation(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setStrictModeVisualIndicatorPreference:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          data.enforceNoDataAvail();
          this.setStrictModeVisualIndicatorPreference(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_refreshScreenCaptureDisabled:
        {
          this.refreshScreenCaptureDisabled();
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getDefaultDisplayRotation:
        {
          int _result = this.getDefaultDisplayRotation();
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_getDefaultDisplayDefaultRotation:
        {
          int _result = this.getDefaultDisplayDefaultRotation();
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_getDisplayUserRotation:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          int _result = this.getDisplayUserRotation(_arg0);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_watchRotation:
        {
          android.view.IRotationWatcher _arg0;
          _arg0 = android.view.IRotationWatcher.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          int _result = this.watchRotation(_arg0, _arg1);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_removeRotationWatcher:
        {
          android.view.IRotationWatcher _arg0;
          _arg0 = android.view.IRotationWatcher.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.removeRotationWatcher(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_registerProposedRotationListener:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          android.view.IRotationWatcher _arg1;
          _arg1 = android.view.IRotationWatcher.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          int _result = this.registerProposedRotationListener(_arg0, _arg1);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_getPreferredOptionsPanelGravity:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          int _result = this.getPreferredOptionsPanelGravity(_arg0);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_setDeviceStateAutoRotateSetting:
        {
          int _arg0;
          _arg0 = data.readInt();
          boolean _arg1;
          _arg1 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setDeviceStateAutoRotateSetting(_arg0, _arg1);
          break;
        }
        case TRANSACTION_freezeRotation:
        {
          int _arg0;
          _arg0 = data.readInt();
          java.lang.String _arg1;
          _arg1 = data.readString();
          data.enforceNoDataAvail();
          this.freezeRotation(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_thawRotation:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          data.enforceNoDataAvail();
          this.thawRotation(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isRotationFrozen:
        {
          boolean _result = this.isRotationFrozen();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_setRotationAtAngleIfAllowed:
        {
          int _arg0;
          _arg0 = data.readInt();
          java.lang.String _arg1;
          _arg1 = data.readString();
          data.enforceNoDataAvail();
          this.setRotationAtAngleIfAllowed(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_freezeDisplayRotation:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          java.lang.String _arg2;
          _arg2 = data.readString();
          data.enforceNoDataAvail();
          this.freezeDisplayRotation(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_thawDisplayRotation:
        {
          int _arg0;
          _arg0 = data.readInt();
          java.lang.String _arg1;
          _arg1 = data.readString();
          data.enforceNoDataAvail();
          this.thawDisplayRotation(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isDisplayRotationFrozen:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.isDisplayRotationFrozen(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_setFixedToUserRotation:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.setFixedToUserRotation(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setIgnoreOrientationRequest:
        {
          int _arg0;
          _arg0 = data.readInt();
          boolean _arg1;
          _arg1 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setIgnoreOrientationRequest(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_screenshotWallpaper:
        {
          android.graphics.Bitmap _result = this.screenshotWallpaper();
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_mirrorWallpaperSurface:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          android.view.SurfaceControl _result = this.mirrorWallpaperSurface(_arg0);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_registerWallpaperVisibilityListener:
        {
          android.view.IWallpaperVisibilityListener _arg0;
          _arg0 = android.view.IWallpaperVisibilityListener.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.registerWallpaperVisibilityListener(_arg0, _arg1);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_unregisterWallpaperVisibilityListener:
        {
          android.view.IWallpaperVisibilityListener _arg0;
          _arg0 = android.view.IWallpaperVisibilityListener.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.unregisterWallpaperVisibilityListener(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_registerSystemGestureExclusionListener:
        {
          android.view.ISystemGestureExclusionListener _arg0;
          _arg0 = android.view.ISystemGestureExclusionListener.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.registerSystemGestureExclusionListener(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_unregisterSystemGestureExclusionListener:
        {
          android.view.ISystemGestureExclusionListener _arg0;
          _arg0 = android.view.ISystemGestureExclusionListener.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.unregisterSystemGestureExclusionListener(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_hideTransientBars:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          this.hideTransientBars(_arg0);
          break;
        }
        case TRANSACTION_setRecentsVisibility:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setRecentsVisibility(_arg0);
          break;
        }
        case TRANSACTION_updateStaticPrivacyIndicatorBounds:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.graphics.Rect[] _arg1;
          _arg1 = data.createTypedArray(android.graphics.Rect.CREATOR);
          data.enforceNoDataAvail();
          this.updateStaticPrivacyIndicatorBounds(_arg0, _arg1);
          break;
        }
        case TRANSACTION_setNavBarVirtualKeyHapticFeedbackEnabled:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setNavBarVirtualKeyHapticFeedbackEnabled(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_hasNavigationBar:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.hasNavigationBar(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_lockNow:
        {
          android.os.Bundle _arg0;
          _arg0 = data.readTypedObject(android.os.Bundle.CREATOR);
          data.enforceNoDataAvail();
          this.lockNow(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isSafeModeEnabled:
        {
          boolean _result = this.isSafeModeEnabled();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_clearWindowContentFrameStats:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          data.enforceNoDataAvail();
          boolean _result = this.clearWindowContentFrameStats(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_getWindowContentFrameStats:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          data.enforceNoDataAvail();
          android.view.WindowContentFrameStats _result = this.getWindowContentFrameStats(_arg0);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_getDockedStackSide:
        {
          int _result = this.getDockedStackSide();
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_registerPinnedTaskListener:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.view.IPinnedTaskListener _arg1;
          _arg1 = android.view.IPinnedTaskListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.registerPinnedTaskListener(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_requestAppKeyboardShortcuts:
        {
          com.android.internal.os.IResultReceiver _arg0;
          _arg0 = com.android.internal.os.IResultReceiver.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.requestAppKeyboardShortcuts(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_requestImeKeyboardShortcuts:
        {
          com.android.internal.os.IResultReceiver _arg0;
          _arg0 = com.android.internal.os.IResultReceiver.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.requestImeKeyboardShortcuts(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getStableInsets:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.graphics.Rect _arg1;
          _arg1 = new android.graphics.Rect();
          data.enforceNoDataAvail();
          this.getStableInsets(_arg0, _arg1);
          reply.writeNoException();
          reply.writeTypedObject(_arg1, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_registerShortcutKey:
        {
          long _arg0;
          _arg0 = data.readLong();
          com.android.internal.policy.IShortcutService _arg1;
          _arg1 = com.android.internal.policy.IShortcutService.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.registerShortcutKey(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_createInputConsumer:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          java.lang.String _arg1;
          _arg1 = data.readString();
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          android.view.InputChannel _result = this.createInputConsumer(_arg0, _arg1, _arg2);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_destroyInputConsumer:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.destroyInputConsumer(_arg0, _arg1);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_getCurrentImeTouchRegion:
        {
          android.graphics.Region _result = this.getCurrentImeTouchRegion();
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_registerDisplayFoldListener:
        {
          android.view.IDisplayFoldListener _arg0;
          _arg0 = android.view.IDisplayFoldListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.registerDisplayFoldListener(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_unregisterDisplayFoldListener:
        {
          android.view.IDisplayFoldListener _arg0;
          _arg0 = android.view.IDisplayFoldListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.unregisterDisplayFoldListener(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_registerDisplayWindowListener:
        {
          android.view.IDisplayWindowListener _arg0;
          _arg0 = android.view.IDisplayWindowListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          int[] _result = this.registerDisplayWindowListener(_arg0);
          reply.writeNoException();
          reply.writeIntArray(_result);
          break;
        }
        case TRANSACTION_unregisterDisplayWindowListener:
        {
          android.view.IDisplayWindowListener _arg0;
          _arg0 = android.view.IDisplayWindowListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.unregisterDisplayWindowListener(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_startWindowTrace:
        {
          this.startWindowTrace();
          reply.writeNoException();
          break;
        }
        case TRANSACTION_stopWindowTrace:
        {
          this.stopWindowTrace();
          reply.writeNoException();
          break;
        }
        case TRANSACTION_saveWindowTraceToFile:
        {
          this.saveWindowTraceToFile();
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isWindowTraceEnabled:
        {
          boolean _result = this.isWindowTraceEnabled();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_startTransitionTrace:
        {
          this.startTransitionTrace();
          reply.writeNoException();
          break;
        }
        case TRANSACTION_stopTransitionTrace:
        {
          this.stopTransitionTrace();
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isTransitionTraceEnabled:
        {
          boolean _result = this.isTransitionTraceEnabled();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_getWindowingMode:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          int _result = this.getWindowingMode(_arg0);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_setWindowingMode:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.setWindowingMode(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getRemoveContentMode:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          int _result = this.getRemoveContentMode(_arg0);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_setRemoveContentMode:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.setRemoveContentMode(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_shouldShowWithInsecureKeyguard:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.shouldShowWithInsecureKeyguard(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_setShouldShowWithInsecureKeyguard:
        {
          int _arg0;
          _arg0 = data.readInt();
          boolean _arg1;
          _arg1 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setShouldShowWithInsecureKeyguard(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_shouldShowSystemDecors:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.shouldShowSystemDecors(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_isEligibleForDesktopMode:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.isEligibleForDesktopMode(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_getDisplayImePolicy:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          int _result = this.getDisplayImePolicy(_arg0);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_setDisplayImePolicy:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.setDisplayImePolicy(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_onNotificationShadeExpanded:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          boolean _arg1;
          _arg1 = data.readBoolean();
          data.enforceNoDataAvail();
          this.onNotificationShadeExpanded(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_syncInputTransactions:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.syncInputTransactions(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isLayerTracing:
        {
          boolean _result = this.isLayerTracing();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_setLayerTracing:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setLayerTracing(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_mirrorDisplay:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.view.SurfaceControl _arg1;
          _arg1 = new android.view.SurfaceControl();
          data.enforceNoDataAvail();
          boolean _result = this.mirrorDisplay(_arg0, _arg1);
          reply.writeNoException();
          reply.writeBoolean(_result);
          reply.writeTypedObject(_arg1, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_setDisplayWindowInsetsController:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.view.IDisplayWindowInsetsController _arg1;
          _arg1 = android.view.IDisplayWindowInsetsController.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.setDisplayWindowInsetsController(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_updateDisplayWindowRequestedVisibleTypes:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          int _arg2;
          _arg2 = data.readInt();
          android.view.inputmethod.ImeTracker.Token _arg3;
          _arg3 = data.readTypedObject(android.view.inputmethod.ImeTracker.Token.CREATOR);
          data.enforceNoDataAvail();
          this.updateDisplayWindowRequestedVisibleTypes(_arg0, _arg1, _arg2, _arg3);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_updateDisplayWindowAnimatingTypes:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          android.view.inputmethod.ImeTracker.Token _arg2;
          _arg2 = data.readTypedObject(android.view.inputmethod.ImeTracker.Token.CREATOR);
          data.enforceNoDataAvail();
          this.updateDisplayWindowAnimatingTypes(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getWindowInsets:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.os.IBinder _arg1;
          _arg1 = data.readStrongBinder();
          android.view.InsetsState _arg2;
          _arg2 = new android.view.InsetsState();
          data.enforceNoDataAvail();
          this.getWindowInsets(_arg0, _arg1, _arg2);
          reply.writeNoException();
          reply.writeTypedObject(_arg2, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_getPossibleDisplayInfo:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          java.util.List<android.view.DisplayInfo> _result = this.getPossibleDisplayInfo(_arg0);
          reply.writeNoException();
          reply.writeTypedList(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_showGlobalActions:
        {
          this.showGlobalActions();
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setLayerTracingFlags:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          this.setLayerTracingFlags(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setActiveTransactionTracing:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setActiveTransactionTracing(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_requestScrollCapture:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.os.IBinder _arg1;
          _arg1 = data.readStrongBinder();
          int _arg2;
          _arg2 = data.readInt();
          android.view.IScrollCaptureResponseListener _arg3;
          _arg3 = android.view.IScrollCaptureResponseListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.requestScrollCapture(_arg0, _arg1, _arg2, _arg3);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_dispatchScrollToTop:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          this.dispatchScrollToTop(_arg0, _arg1, _arg2);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_holdLock:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.holdLock(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getSupportedDisplayHashAlgorithms:
        {
          java.lang.String[] _result = this.getSupportedDisplayHashAlgorithms();
          reply.writeNoException();
          reply.writeStringArray(_result);
          break;
        }
        case TRANSACTION_verifyDisplayHash:
        {
          android.view.displayhash.DisplayHash _arg0;
          _arg0 = data.readTypedObject(android.view.displayhash.DisplayHash.CREATOR);
          data.enforceNoDataAvail();
          android.view.displayhash.VerifiedDisplayHash _result = this.verifyDisplayHash(_arg0);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_setDisplayHashThrottlingEnabled:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setDisplayHashThrottlingEnabled(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_attachWindowContextToDisplayArea:
        {
          android.app.IApplicationThread _arg0;
          _arg0 = android.app.IApplicationThread.Stub.asInterface(data.readStrongBinder());
          android.os.IBinder _arg1;
          _arg1 = data.readStrongBinder();
          int _arg2;
          _arg2 = data.readInt();
          int _arg3;
          _arg3 = data.readInt();
          android.os.Bundle _arg4;
          _arg4 = data.readTypedObject(android.os.Bundle.CREATOR);
          data.enforceNoDataAvail();
          android.window.WindowContextInfo _result = this.attachWindowContextToDisplayArea(_arg0, _arg1, _arg2, _arg3, _arg4);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_attachWindowContextToWindowToken:
        {
          android.app.IApplicationThread _arg0;
          _arg0 = android.app.IApplicationThread.Stub.asInterface(data.readStrongBinder());
          android.os.IBinder _arg1;
          _arg1 = data.readStrongBinder();
          android.os.IBinder _arg2;
          _arg2 = data.readStrongBinder();
          data.enforceNoDataAvail();
          android.window.WindowContextInfo _result = this.attachWindowContextToWindowToken(_arg0, _arg1, _arg2);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_attachWindowContextToDisplayContent:
        {
          android.app.IApplicationThread _arg0;
          _arg0 = android.app.IApplicationThread.Stub.asInterface(data.readStrongBinder());
          android.os.IBinder _arg1;
          _arg1 = data.readStrongBinder();
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          android.window.WindowContextInfo _result = this.attachWindowContextToDisplayContent(_arg0, _arg1, _arg2);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_detachWindowContext:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          data.enforceNoDataAvail();
          this.detachWindowContext(_arg0);
          break;
        }
        case TRANSACTION_reparentWindowContextToDisplayArea:
        {
          android.app.IApplicationThread _arg0;
          _arg0 = android.app.IApplicationThread.Stub.asInterface(data.readStrongBinder());
          android.os.IBinder _arg1;
          _arg1 = data.readStrongBinder();
          int _arg2;
          _arg2 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.reparentWindowContextToDisplayArea(_arg0, _arg1, _arg2);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_registerCrossWindowBlurEnabledListener:
        {
          android.view.ICrossWindowBlurEnabledListener _arg0;
          _arg0 = android.view.ICrossWindowBlurEnabledListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          boolean _result = this.registerCrossWindowBlurEnabledListener(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_unregisterCrossWindowBlurEnabledListener:
        {
          android.view.ICrossWindowBlurEnabledListener _arg0;
          _arg0 = android.view.ICrossWindowBlurEnabledListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.unregisterCrossWindowBlurEnabledListener(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_isTaskSnapshotSupported:
        {
          boolean _result = this.isTaskSnapshotSupported();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_getImeDisplayId:
        {
          int _result = this.getImeDisplayId();
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_setTaskSnapshotEnabled:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setTaskSnapshotEnabled(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_registerTaskFpsCallback:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.window.ITaskFpsCallback _arg1;
          _arg1 = android.window.ITaskFpsCallback.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.registerTaskFpsCallback(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_unregisterTaskFpsCallback:
        {
          android.window.ITaskFpsCallback _arg0;
          _arg0 = android.window.ITaskFpsCallback.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.unregisterTaskFpsCallback(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_snapshotTaskForRecents:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          android.graphics.Bitmap _result = this.snapshotTaskForRecents(_arg0);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_setRecentsAppBehindSystemBars:
        {
          boolean _arg0;
          _arg0 = data.readBoolean();
          data.enforceNoDataAvail();
          this.setRecentsAppBehindSystemBars(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getLetterboxBackgroundColorInArgb:
        {
          int _result = this.getLetterboxBackgroundColorInArgb();
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_isLetterboxBackgroundMultiColored:
        {
          boolean _result = this.isLetterboxBackgroundMultiColored();
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_captureDisplay:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.window.ScreenCaptureInternal.CaptureArgs _arg1;
          _arg1 = data.readTypedObject(android.window.ScreenCaptureInternal.CaptureArgs.CREATOR);
          android.window.ScreenCaptureInternal.ScreenCaptureListener _arg2;
          _arg2 = data.readTypedObject(android.window.ScreenCaptureInternal.ScreenCaptureListener.CREATOR);
          data.enforceNoDataAvail();
          this.captureDisplay(_arg0, _arg1, _arg2);
          break;
        }
        case TRANSACTION_screenCapture:
        {
          android.window.ScreenCapture.ScreenCaptureParams _arg0;
          _arg0 = data.readTypedObject(android.window.ScreenCapture.ScreenCaptureParams.CREATOR);
          android.window.IScreenCaptureCallback _arg1;
          _arg1 = android.window.IScreenCaptureCallback.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.screenCapture(_arg0, _arg1);
          break;
        }
        case TRANSACTION_isGlobalKey:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.isGlobalKey(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_addToSurfaceSyncGroup:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          boolean _arg1;
          _arg1 = data.readBoolean();
          android.window.ISurfaceSyncGroupCompletedListener _arg2;
          _arg2 = android.window.ISurfaceSyncGroupCompletedListener.Stub.asInterface(data.readStrongBinder());
          android.window.AddToSurfaceSyncGroupResult _arg3;
          _arg3 = new android.window.AddToSurfaceSyncGroupResult();
          data.enforceNoDataAvail();
          boolean _result = this.addToSurfaceSyncGroup(_arg0, _arg1, _arg2, _arg3);
          reply.writeNoException();
          reply.writeBoolean(_result);
          reply.writeTypedObject(_arg3, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_markSurfaceSyncGroupReady:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          data.enforceNoDataAvail();
          this.markSurfaceSyncGroupReady(_arg0);
          break;
        }
        case TRANSACTION_notifyScreenshotListeners:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          java.util.List<android.content.ComponentName> _result = this.notifyScreenshotListeners(_arg0);
          reply.writeNoException();
          reply.writeTypedList(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_replaceContentOnDisplay:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.view.SurfaceControl _arg1;
          _arg1 = data.readTypedObject(android.view.SurfaceControl.CREATOR);
          data.enforceNoDataAvail();
          boolean _result = this.replaceContentOnDisplay(_arg0, _arg1);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_registerDecorViewGestureListener:
        {
          android.view.IDecorViewGestureListener _arg0;
          _arg0 = android.view.IDecorViewGestureListener.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.registerDecorViewGestureListener(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_unregisterDecorViewGestureListener:
        {
          android.view.IDecorViewGestureListener _arg0;
          _arg0 = android.view.IDecorViewGestureListener.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.unregisterDecorViewGestureListener(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_registerTrustedPresentationListener:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          android.window.ITrustedPresentationListener _arg1;
          _arg1 = android.window.ITrustedPresentationListener.Stub.asInterface(data.readStrongBinder());
          android.window.TrustedPresentationThresholds _arg2;
          _arg2 = data.readTypedObject(android.window.TrustedPresentationThresholds.CREATOR);
          int _arg3;
          _arg3 = data.readInt();
          data.enforceNoDataAvail();
          this.registerTrustedPresentationListener(_arg0, _arg1, _arg2, _arg3);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_unregisterTrustedPresentationListener:
        {
          android.window.ITrustedPresentationListener _arg0;
          _arg0 = android.window.ITrustedPresentationListener.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.unregisterTrustedPresentationListener(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_registerScreenRecordingCallback:
        {
          android.window.IScreenRecordingCallback _arg0;
          _arg0 = android.window.IScreenRecordingCallback.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          boolean _result = this.registerScreenRecordingCallback(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_unregisterScreenRecordingCallback:
        {
          android.window.IScreenRecordingCallback _arg0;
          _arg0 = android.window.IScreenRecordingCallback.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.unregisterScreenRecordingCallback(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setDisplayEngagementMode:
        {
          int _arg0;
          _arg0 = data.readInt();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.setDisplayEngagementMode(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_getDisplayEngagementMode:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          int _result = this.getDisplayEngagementMode(_arg0);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_registerDisplayEngagementModeCallback:
        {
          android.window.IDisplayEngagementModeCallback _arg0;
          _arg0 = android.window.IDisplayEngagementModeCallback.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.registerDisplayEngagementModeCallback(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_unregisterDisplayEngagementModeCallback:
        {
          android.window.IDisplayEngagementModeCallback _arg0;
          _arg0 = android.window.IDisplayEngagementModeCallback.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.unregisterDisplayEngagementModeCallback(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_requestEngagementControlState:
        {
          android.os.IBinder _arg0;
          _arg0 = data.readStrongBinder();
          int _arg1;
          _arg1 = data.readInt();
          data.enforceNoDataAvail();
          this.requestEngagementControlState(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_registerEngagementControlRequestConsumer:
        {
          android.window.IEngagementControlRequestConsumer _arg0;
          _arg0 = android.window.IEngagementControlRequestConsumer.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.registerEngagementControlRequestConsumer(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_unregisterEngagementControlRequestConsumer:
        {
          android.window.IEngagementControlRequestConsumer _arg0;
          _arg0 = android.window.IEngagementControlRequestConsumer.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.unregisterEngagementControlRequestConsumer(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setGlobalDragListener:
        {
          android.window.IGlobalDragListener _arg0;
          _arg0 = android.window.IGlobalDragListener.Stub.asInterface(data.readStrongBinder());
          data.enforceNoDataAvail();
          this.setGlobalDragListener(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_transferTouchGesture:
        {
          android.window.InputTransferToken _arg0;
          _arg0 = data.readTypedObject(android.window.InputTransferToken.CREATOR);
          android.window.InputTransferToken _arg1;
          _arg1 = data.readTypedObject(android.window.InputTransferToken.CREATOR);
          data.enforceNoDataAvail();
          boolean _result = this.transferTouchGesture(_arg0, _arg1);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        case TRANSACTION_getApplicationLaunchKeyboardShortcuts:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          android.view.KeyboardShortcutGroup _result = this.getApplicationLaunchKeyboardShortcuts(_arg0);
          reply.writeNoException();
          reply.writeTypedObject(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_getIgnoreOrientationRequest:
        {
          int _arg0;
          _arg0 = data.readInt();
          data.enforceNoDataAvail();
          boolean _result = this.getIgnoreOrientationRequest(_arg0);
          reply.writeNoException();
          reply.writeBoolean(_result);
          break;
        }
        default:
        {
          return super.onTransact(code, data, reply, flags);
        }
      }
      return true;
    }
    private static final class Proxy implements android.view.IWindowManager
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
      /**
       * ===== NOTICE =====
       * The first three methods must remain the first three methods. Scripts
       * and tools rely on their transaction number to work properly.
       */
      // This is used for debugging
      @Override public boolean startViewServer(int port) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(port);
          boolean _status = mRemote.transact(Stub.TRANSACTION_startViewServer, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      // Transaction #1
      @Override public boolean stopViewServer() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_stopViewServer, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      // Transaction #2
      @Override public boolean isViewServerRunning() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isViewServerRunning, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      // Transaction #3
      @Override public android.view.IWindowSession openSession(android.view.IWindowSessionCallback callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.view.IWindowSession _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_openSession, _data, _reply, 0);
          _reply.readException();
          _result = android.view.IWindowSession.Stub.asInterface(_reply.readStrongBinder());
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public void getInitialDisplaySize(int displayId, android.graphics.Point size) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getInitialDisplaySize, _data, _reply, 0);
          _reply.readException();
          if ((0!=_reply.readInt())) {
            size.readFromParcel(_reply);
          }
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void getBaseDisplaySize(int displayId, android.graphics.Point size) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getBaseDisplaySize, _data, _reply, 0);
          _reply.readException();
          if ((0!=_reply.readInt())) {
            size.readFromParcel(_reply);
          }
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void setForcedDisplaySize(int displayId, int width, int height) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(width);
          _data.writeInt(height);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setForcedDisplaySize, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void clearForcedDisplaySize(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_clearForcedDisplaySize, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public int getInitialDisplayDensity(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getInitialDisplayDensity, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public int getBaseDisplayDensity(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getBaseDisplayDensity, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public int getDisplayIdByUniqueId(java.lang.String uniqueId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(uniqueId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getDisplayIdByUniqueId, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public void setForcedDisplayDensityForUser(int displayId, int density, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(density);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setForcedDisplayDensityForUser, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Clears forced density and forced density ratio in DisplayWindowSettings for the given
       * displayId.
       * 
       * @param displayId Id of the display.
       * @param userId Id of the user.
       */
      @Override public void clearForcedDisplayDensityForUser(int displayId, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_clearForcedDisplayDensityForUser, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Sets display forced density ratio and forced density in DisplayWindowSettings for
       * the given displayId. Ratio is used to update forced density to persist display size when
       * resolution change happens. Use {@link #setForcedDisplayDensityForUser} when there is no need
       * to handle resolution changes for the display. If setForcedDisplayDensityForUser is used after
       * this, the ratio will be reset. Use {@link #clearForcedDisplayDensityForUser} to reset.
       * 
       * @param displayId Id of the display.
       * @param ratio The ratio of forced density to the default density.
       * @param userId Id of the user.
       */
      @Override public void setForcedDisplayDensityRatio(int displayId, float ratio, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeFloat(ratio);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setForcedDisplayDensityRatio, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Sets settings for a specific user in a batch to minimize configuration updates.
       * 
       * <p>This method allows for applying multiple settings changes as a batch, which can
       * help avoid multiple configuration updates.
       * 
       * @param settings list of {@link android.window.ConfigurationChangeSetting} objects
       *                 representing the settings to be applied.
       * @param userId   the ID of the user whose settings should be applied.
       * @throws SecurityException if the caller does not have the {@link WRITE_SECURE_SETTINGS}
       *                           permission.
       * @hide
       */
      @Override public void setConfigurationChangeSettingsForUser(java.util.List<android.window.ConfigurationChangeSetting> settings, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeTypedList(settings, 0);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setConfigurationChangeSettingsForUser, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void setForcedDisplayScalingMode(int displayId, int mode) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(mode);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setForcedDisplayScalingMode, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      // 0 = auto, 1 = disable
      // These can only be called when holding the MANAGE_APP_TOKENS permission.
      @Override public void setEventDispatching(boolean enabled) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(enabled);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setEventDispatching, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Returns {@code true} if this binder is a registered window token. */
      @Override public boolean isWindowToken(android.os.IBinder binder) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(binder);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isWindowToken, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Adds window token for a given type.
       * 
       * @param token Token to be registered.
       * @param type Window type to be used with this token.
       * @param displayId The ID of the display where this token should be added.
       * @param options A bundle used to pass window-related options.
       */
      @Override public void addWindowToken(android.os.IBinder token, int type, int displayId, android.os.Bundle options) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          _data.writeInt(type);
          _data.writeInt(displayId);
          _data.writeTypedObject(options, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_addWindowToken, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Remove window token on a specific display.
       * 
       * @param token Token to be removed
       * @displayId The ID of the display where this token should be removed.
       */
      @Override public void removeWindowToken(android.os.IBinder token, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_removeWindowToken, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Sets a singular remote controller of display rotations. There can only be one. The
       * controller is called after the display has "frozen" for a rotation and display rotation will
       * only continue once the controller has finished calculating associated configurations.
       */
      @Override public void setDisplayChangeWindowController(android.view.IDisplayChangeWindowController controller) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(controller);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setDisplayChangeWindowController, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Adds a root container that a client shell can populate with its own windows (usually via
       * WindowlessWindowManager).
       * 
       * @param client an IWindow used for window-level communication (ime, finish draw, etc.).
       * @param shellRootLayer The container's layer. See WindowManager#ShellRootLayer.
       * @return a SurfaceControl to add things to.
       */
      @Override public android.view.SurfaceControl addShellRoot(int displayId, android.view.IWindow client, int shellRootLayer) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.view.SurfaceControl _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeStrongInterface(client);
          _data.writeInt(shellRootLayer);
          boolean _status = mRemote.transact(Stub.TRANSACTION_addShellRoot, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.view.SurfaceControl.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Sets the window token sent to accessibility for a particular shell root. The
       * displayId and windowType identify which shell-root to update.
       * 
       * @param target The IWindow that accessibility service interfaces with.
       */
      @Override public void setShellRootAccessibilityWindow(int displayId, int shellRootLayer, android.view.IWindow target) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(shellRootLayer);
          _data.writeStrongInterface(target);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setShellRootAccessibilityWindow, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Like overridePendingAppTransitionMultiThumb, but uses a future to supply the specs. This is
       * used for recents, where generating the thumbnails of the specs takes a non-trivial amount of
       * time, so we want to move that off the critical path for starting the new activity.
       */
      @Override public void overridePendingAppTransitionMultiThumbFuture(android.view.IAppTransitionAnimationSpecsFuture specsFuture, android.os.IRemoteCallback startedCallback, boolean scaleUp, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(specsFuture);
          _data.writeStrongInterface(startedCallback);
          _data.writeBoolean(scaleUp);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_overridePendingAppTransitionMultiThumbFuture, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void overridePendingAppTransitionRemote(android.view.RemoteAnimationAdapter remoteAnimationAdapter, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeTypedObject(remoteAnimationAdapter, 0);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_overridePendingAppTransitionRemote, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Used by system ui to report that recents has shown itself.
       * @deprecated to be removed once prebuilts are updated
       */
      @Deprecated
      @Override public void endProlongedAnimations() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_endProlongedAnimations, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      // these require DISABLE_KEYGUARD permission
      /** @deprecated use Activity.setShowWhenLocked instead. */
      @Deprecated
      @Override public void disableKeyguard(android.os.IBinder token, java.lang.String tag, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          _data.writeString(tag);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_disableKeyguard, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** @deprecated use Activity.setShowWhenLocked instead. */
      @Deprecated
      @Override public void reenableKeyguard(android.os.IBinder token, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_reenableKeyguard, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void exitKeyguardSecurely(android.view.IOnKeyguardExitResult callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_exitKeyguardSecurely, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public boolean isKeyguardLocked() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isKeyguardLocked, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public boolean isKeyguardSecure(int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isKeyguardSecure, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public void dismissKeyguard(com.android.internal.policy.IKeyguardDismissCallback callback, java.lang.CharSequence message) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          if (message!=null) {
            _data.writeInt(1);
            android.text.TextUtils.writeToParcel(message, _data, 0);
          }
          else {
            _data.writeInt(0);
          }
          boolean _status = mRemote.transact(Stub.TRANSACTION_dismissKeyguard, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void addKeyguardLockedStateListener(com.android.internal.policy.IKeyguardLockedStateListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_addKeyguardLockedStateListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void removeKeyguardLockedStateListener(com.android.internal.policy.IKeyguardLockedStateListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_removeKeyguardLockedStateListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      // Requires INTERACT_ACROSS_USERS_FULL permission
      @Override public void setSwitchingUser(boolean switching) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(switching);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setSwitchingUser, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void closeSystemDialogs(java.lang.String reason) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(reason);
          boolean _status = mRemote.transact(Stub.TRANSACTION_closeSystemDialogs, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      // These can only be called with the SET_ANIMATON_SCALE permission.
      @Override public float getAnimationScale(int which) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        float _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(which);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getAnimationScale, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readFloat();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public float[] getAnimationScales() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        float[] _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getAnimationScales, _data, _reply, 0);
          _reply.readException();
          _result = _reply.createFloatArray();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public void setAnimationScale(int which, float scale) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(which);
          _data.writeFloat(scale);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setAnimationScale, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void setAnimationScales(float[] scales) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeFloatArray(scales);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setAnimationScales, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public float getCurrentAnimatorScale() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        float _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getCurrentAnimatorScale, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readFloat();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      // Request to change the touch mode on the display represented by the displayId parameter.
      //
      // If com.android.internal.R.bool.config_perDisplayFocusEnabled is false, then it will request
      // to change the touch mode on all displays (disregarding displayId parameter).
      @Override public void setInTouchMode(boolean inTouch, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(inTouch);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setInTouchMode, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      // Request to change the touch mode on all displays (disregarding the value
      // com.android.internal.R.bool.config_perDisplayFocusEnabled).
      @Override public void setInTouchModeOnAllDisplays(boolean inTouch) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(inTouch);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setInTouchModeOnAllDisplays, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      // Returns the touch mode state for the display represented by the displayId parameter.
      @Override public boolean isInTouchMode(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isInTouchMode, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      // For StrictMode flashing a red border on violations from the UI
      // thread.  The uid/pid is implicit from the Binder call, and the Window
      // Manager uses that to determine whether or not the red border should
      // actually be shown.  (it will be ignored that pid doesn't have windows
      // on screen)
      @Override public void showStrictModeViolation(boolean on) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(on);
          boolean _status = mRemote.transact(Stub.TRANSACTION_showStrictModeViolation, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      // Proxy to set the system property for whether the flashing
      // should be enabled.  The 'enabled' value is null or blank for
      // the system default (differs per build variant) or any valid
      // boolean string as parsed by SystemProperties.getBoolean().
      @Override public void setStrictModeVisualIndicatorPreference(java.lang.String enabled) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(enabled);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setStrictModeVisualIndicatorPreference, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Set whether screen capture is disabled for all windows of a specific user from
       * the device policy cache.
       */
      @Override public void refreshScreenCaptureDisabled() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_refreshScreenCaptureDisabled, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Retrieve the current orientation of the primary screen.
       * @return Constant as per {@link android.view.Surface.Rotation}.
       * 
       * @see android.view.Display#DEFAULT_DISPLAY
       */
      @Override public int getDefaultDisplayRotation() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getDefaultDisplayRotation, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Retrieve the default rotation of the primary screen.
       * @return Constant as per {@link android.view.Surface.Rotation}.
       * 
       * @see android.view.Display#DEFAULT_DISPLAY
       */
      @Override public int getDefaultDisplayDefaultRotation() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getDefaultDisplayDefaultRotation, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Retrieve the display user rotation.
       * @param displayId Id of the display
       * @return Rotation one of {@link android.view.Surface#ROTATION_0},
       *        {@link android.view.Surface#ROTATION_90}, {@link android.view.Surface#ROTATION_180},
       *        {@link android.view.Surface#ROTATION_270} or -1 if display is not found.
       */
      @Override public int getDisplayUserRotation(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getDisplayUserRotation, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Watch the rotation of the specified screen.  Returns the current rotation,
       * calls back when it changes.
       */
      @Override public int watchRotation(android.view.IRotationWatcher watcher, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(watcher);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_watchRotation, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Remove a rotation watcher set using watchRotation.
       * @hide
       */
      @Override public void removeRotationWatcher(android.view.IRotationWatcher watcher) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(watcher);
          boolean _status = mRemote.transact(Stub.TRANSACTION_removeRotationWatcher, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Registers the listener to the context token and returns the current proposed rotation. */
      @Override public int registerProposedRotationListener(android.os.IBinder contextToken, android.view.IRotationWatcher listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(contextToken);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerProposedRotationListener, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Determine the preferred edge of the screen to pin the compact options menu against.
       * 
       * @param displayId Id of the display where the menu window currently resides.
       * @return a Gravity value for the options menu panel.
       * @hide
       */
      @Override public int getPreferredOptionsPanelGravity(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getPreferredOptionsPanelGravity, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Requests to update value of setting key {@link Settings.Secure#DEVICE_STATE_ROTATION_LOCK} to
       * {@link autoRotate} for {@link deviceState}.
       */
      @Override public void setDeviceStateAutoRotateSetting(int deviceState, boolean autoRotate) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(deviceState);
          _data.writeBoolean(autoRotate);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setDeviceStateAutoRotateSetting, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /**
       * Equivalent to calling {@link #freezeDisplayRotation(int, int)} with {@link
       * android.view.Display#DEFAULT_DISPLAY} and given rotation.
       */
      @Override public void freezeRotation(int rotation, java.lang.String caller) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(rotation);
          _data.writeString(caller);
          boolean _status = mRemote.transact(Stub.TRANSACTION_freezeRotation, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Equivalent to calling {@link #thawDisplayRotation(int)} with {@link
       * android.view.Display#DEFAULT_DISPLAY}.
       */
      @Override public void thawRotation(java.lang.String caller) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(caller);
          boolean _status = mRemote.transact(Stub.TRANSACTION_thawRotation, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Equivelant to call {@link #isDisplayRotationFrozen(int)} with {@link
       * android.view.Display#DEFAULT_DISPLAY}.
       */
      @Override public boolean isRotationFrozen() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isRotationFrozen, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Sets display rotation to {@link rotation} if auto-rotate is OFF. */
      @Override public void setRotationAtAngleIfAllowed(int rotation, java.lang.String caller) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(rotation);
          _data.writeString(caller);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setRotationAtAngleIfAllowed, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Lock the display orientation to the specified rotation, or to the current
       * rotation if -1. Sensor input will be ignored until thawRotation() is called.
       * 
       * @param displayId the ID of display which rotation should be frozen.
       * @param rotation one of {@link android.view.Surface#ROTATION_0},
       *        {@link android.view.Surface#ROTATION_90}, {@link android.view.Surface#ROTATION_180},
       *        {@link android.view.Surface#ROTATION_270} or -1 to freeze it to current rotation.
       * @hide
       */
      @Override public void freezeDisplayRotation(int displayId, int rotation, java.lang.String caller) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(rotation);
          _data.writeString(caller);
          boolean _status = mRemote.transact(Stub.TRANSACTION_freezeDisplayRotation, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Release the orientation lock imposed by freezeRotation() on the display.
       * 
       * @param displayId the ID of display which rotation should be thawed.
       * @hide
       */
      @Override public void thawDisplayRotation(int displayId, java.lang.String caller) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeString(caller);
          boolean _status = mRemote.transact(Stub.TRANSACTION_thawDisplayRotation, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Gets whether the rotation is frozen on the display.
       * 
       * @param displayId the ID of display which frozen is needed.
       * @return Whether the rotation is frozen.
       */
      @Override public boolean isDisplayRotationFrozen(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isDisplayRotationFrozen, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**  Sets if display rotation is fixed to user specified value for given displayId. */
      @Override public void setFixedToUserRotation(int displayId, int fixedToUserRotation) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(fixedToUserRotation);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setFixedToUserRotation, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**  Sets if all requested fixed orientation should be ignored for given displayId. */
      @Override public void setIgnoreOrientationRequest(int displayId, boolean ignoreOrientationRequest) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeBoolean(ignoreOrientationRequest);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setIgnoreOrientationRequest, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Screenshot the current wallpaper layer, including the whole screen. */
      @Override public android.graphics.Bitmap screenshotWallpaper() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.graphics.Bitmap _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_screenshotWallpaper, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.graphics.Bitmap.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Mirrors the wallpaper for the given display.
       * 
       * @param displayId ID of the display for the wallpaper.
       * @return A SurfaceControl for the parent of the mirrored wallpaper.
       */
      @Override public android.view.SurfaceControl mirrorWallpaperSurface(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.view.SurfaceControl _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_mirrorWallpaperSurface, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.view.SurfaceControl.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Registers a wallpaper visibility listener.
       * @return Current visibility.
       */
      @Override public boolean registerWallpaperVisibilityListener(android.view.IWallpaperVisibilityListener listener, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerWallpaperVisibilityListener, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Remove a visibility watcher that was added using registerWallpaperVisibilityListener. */
      @Override public void unregisterWallpaperVisibilityListener(android.view.IWallpaperVisibilityListener listener, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterWallpaperVisibilityListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Registers a system gesture exclusion listener for a given display. */
      @Override public void registerSystemGestureExclusionListener(android.view.ISystemGestureExclusionListener listener, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerSystemGestureExclusionListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Unregisters a system gesture exclusion listener for a given display. */
      @Override public void unregisterSystemGestureExclusionListener(android.view.ISystemGestureExclusionListener listener, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterSystemGestureExclusionListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Called by System UI to notify Window Manager to hide transient bars. */
      @Override public void hideTransientBars(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_hideTransientBars, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /** Called by System UI to notify of changes to the visibility of Recents. */
      @Override public void setRecentsVisibility(boolean visible) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(visible);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setRecentsVisibility, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /**
       * Called by System UI to indicate the maximum bounds of the system Privacy Indicator, for the
       * current orientation, whether the indicator is showing or not. Should be an array of length
       * 4, with the bounds for ROTATION_0, 90, 180, and 270, in that order.
       */
      @Override public void updateStaticPrivacyIndicatorBounds(int displayId, android.graphics.Rect[] staticBounds) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeTypedArray(staticBounds, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_updateStaticPrivacyIndicatorBounds, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /** Called by System UI to enable or disable haptic feedback on the navigation bar buttons. */
      @Override public void setNavBarVirtualKeyHapticFeedbackEnabled(boolean enabled) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(enabled);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setNavBarVirtualKeyHapticFeedbackEnabled, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Device has a software navigation bar (separate from the status bar) on specific display.
       * 
       * @param displayId the id of display to check if there is a software navigation bar.
       */
      @Override public boolean hasNavigationBar(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_hasNavigationBar, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Lock the device immediately with the specified options (can be null). */
      @Override public void lockNow(android.os.Bundle options) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeTypedObject(options, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_lockNow, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Device is in safe mode. */
      @Override public boolean isSafeModeEnabled() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isSafeModeEnabled, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Clears the frame statistics for a given window.
       * 
       * @param token The window token.
       * @return Whether the frame statistics were cleared.
       */
      @Override public boolean clearWindowContentFrameStats(android.os.IBinder token) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          boolean _status = mRemote.transact(Stub.TRANSACTION_clearWindowContentFrameStats, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Gets the content frame statistics for a given window.
       * 
       * @param token The window token.
       * @return The frame statistics or null if the window does not exist.
       */
      @Override public android.view.WindowContentFrameStats getWindowContentFrameStats(android.os.IBinder token) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.view.WindowContentFrameStats _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getWindowContentFrameStats, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.view.WindowContentFrameStats.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** This is a no-op. */
      @Override public int getDockedStackSide() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getDockedStackSide, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Registers a listener that will be called when the pinned task state changes. */
      @Override public void registerPinnedTaskListener(int displayId, android.view.IPinnedTaskListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerPinnedTaskListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Requests Keyboard Shortcuts from the displayed window.
       * 
       * @param receiver The receiver to deliver the results to.
       * @param deviceId The deviceId of KeyEvent by which this request is triggered, or -1 if it's
       *                 not triggered by a KeyEvent.
       * @see #requestImeKeyboardShortcuts(IResultReceiver, int)
       */
      @Override public void requestAppKeyboardShortcuts(com.android.internal.os.IResultReceiver receiver, int deviceId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(receiver);
          _data.writeInt(deviceId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_requestAppKeyboardShortcuts, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Requests Keyboard Shortcuts from currently selected IME.
       * 
       * @param receiver The receiver to deliver the results to.
       * @param deviceId The deviceId of KeyEvent by which this request is triggered, or -1 if it's
       *                 not triggered by a KeyEvent.
       * @see #requestAppKeyboardShortcuts(IResultReceiver, int)
       */
      @Override public void requestImeKeyboardShortcuts(com.android.internal.os.IResultReceiver receiver, int deviceId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(receiver);
          _data.writeInt(deviceId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_requestImeKeyboardShortcuts, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Retrieves the current stable insets from the primary display. */
      @Override public void getStableInsets(int displayId, android.graphics.Rect outInsets) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getStableInsets, _data, _reply, 0);
          _reply.readException();
          if ((0!=_reply.readInt())) {
            outInsets.readFromParcel(_reply);
          }
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Register shortcut key. Shortcut code is packed as:
       * (MetaState << Integer.SIZE) | KeyCode
       * @hide
       */
      @Override public void registerShortcutKey(long shortcutCode, com.android.internal.policy.IShortcutService keySubscriber) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeLong(shortcutCode);
          _data.writeStrongInterface(keySubscriber);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerShortcutKey, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Create an input consumer by name and display id. */
      @Override public android.view.InputChannel createInputConsumer(android.os.IBinder token, java.lang.String name, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.view.InputChannel _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          _data.writeString(name);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_createInputConsumer, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.view.InputChannel.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Destroy an input consumer by token and display id.
       * This method will also dispose the input channels associated with that InputConsumer.
       */
      @Override public boolean destroyInputConsumer(android.os.IBinder token, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_destroyInputConsumer, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Return the touch region for the current IME window, or an empty region if there is none. */
      @Override public android.graphics.Region getCurrentImeTouchRegion() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.graphics.Region _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getCurrentImeTouchRegion, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.graphics.Region.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Registers an IDisplayFoldListener. */
      @Override public void registerDisplayFoldListener(android.view.IDisplayFoldListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerDisplayFoldListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Unregisters an IDisplayFoldListener. */
      @Override public void unregisterDisplayFoldListener(android.view.IDisplayFoldListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterDisplayFoldListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Registers an IDisplayContainerListener, and returns the set of existing display ids. The
       * listener's onDisplayAdded() will not be called for the displays returned.
       */
      @Override public int[] registerDisplayWindowListener(android.view.IDisplayWindowListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int[] _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerDisplayWindowListener, _data, _reply, 0);
          _reply.readException();
          _result = _reply.createIntArray();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Unregisters an IDisplayContainerListener. */
      @Override public void unregisterDisplayWindowListener(android.view.IDisplayWindowListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterDisplayWindowListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Starts a window trace. */
      @Override public void startWindowTrace() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_startWindowTrace, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Stops a window trace. */
      @Override public void stopWindowTrace() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_stopWindowTrace, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** If window tracing is active, saves the window trace to file, otherwise does nothing */
      @Override public void saveWindowTraceToFile() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_saveWindowTraceToFile, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Returns true if window trace is enabled. */
      @Override public boolean isWindowTraceEnabled() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isWindowTraceEnabled, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Starts a transition trace. */
      @Override public void startTransitionTrace() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_startTransitionTrace, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Stops a transition trace. */
      @Override public void stopTransitionTrace() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_stopTransitionTrace, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Returns true if transition trace is enabled. */
      @Override public boolean isTransitionTraceEnabled() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isTransitionTraceEnabled, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Gets the windowing mode of the display.
       * 
       * @param displayId The id of the display.
       * @return {@link WindowConfiguration.WindowingMode}
       */
      @Override public int getWindowingMode(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getWindowingMode, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Sets the windowing mode of the display.
       * 
       * @param displayId The id of the display.
       * @param mode {@link WindowConfiguration.WindowingMode}
       */
      @Override public void setWindowingMode(int displayId, int mode) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(mode);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setWindowingMode, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Gets current remove content mode of the display.
       * <p>
       * What actions should be performed with the display's content when it is removed. Default
       * behavior for public displays in this case is to move all activities to the primary display
       * and make it focused. For private display is to destroy all activities.
       * </p>
       * 
       * @param displayId The id of the display.
       * @return The remove content mode of the display.
       * @see WindowManager#REMOVE_CONTENT_MODE_MOVE_TO_PRIMARY
       * @see WindowManager#REMOVE_CONTENT_MODE_DESTROY
       */
      @Override public int getRemoveContentMode(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getRemoveContentMode, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Sets the remove content mode of the display.
       * <p>
       * This mode indicates what actions should be performed with the display's content when it is
       * removed.
       * </p>
       * 
       * @param displayId The id of the display.
       * @param mode Remove content mode.
       * @see WindowManager#REMOVE_CONTENT_MODE_MOVE_TO_PRIMARY
       * @see WindowManager#REMOVE_CONTENT_MODE_DESTROY
       */
      @Override public void setRemoveContentMode(int displayId, int mode) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(mode);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setRemoveContentMode, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Indicates that the display should show its content when non-secure keyguard is shown.
       * <p>
       * This flag identifies secondary displays that will continue showing content if keyguard can be
       * dismissed without entering credentials.
       * </p><p>
       * An example of usage is a virtual display which content is displayed on external hardware
       * display that is not visible to the system directly.
       * </p>
       * 
       * @param displayId The id of the display.
       * @return {@code true} if the display should show its content when non-secure keyguard is
       *         shown.
       * @see KeyguardManager#isDeviceSecure()
       * @see KeyguardManager#isDeviceLocked()
       */
      @Override public boolean shouldShowWithInsecureKeyguard(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_shouldShowWithInsecureKeyguard, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Sets that the display should show its content when non-secure keyguard is shown.
       * 
       * @param displayId The id of the display.
       * @param shouldShow Indicates that the display should show its content when non-secure keyguard
       *                  is shown.
       * @see KeyguardManager#isDeviceSecure()
       * @see KeyguardManager#isDeviceLocked()
       */
      @Override public void setShouldShowWithInsecureKeyguard(int displayId, boolean shouldShow) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeBoolean(shouldShow);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setShouldShowWithInsecureKeyguard, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Indicates the display should show system decors.
       * <p>
       * System decors include status bar, navigation bar, launcher, and wallpaper.
       * </p>
       * 
       * @param displayId The id of the display.
       * @return {@code true} if the display should show system decors.
       */
      @Override public boolean shouldShowSystemDecors(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_shouldShowSystemDecors, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Indicates that the display is eligible for the desktop mode from WindowManager's perspective.
       * This includes:
       * - The default display;
       * - Any display that is allowed to switch the content mode between extended and mirroring
       * (which means it can dynamically add or remove system decors), and it is now in extended mode
       * (should currently show system decors).
       * <p>
       * System decors include status bar, navigation bar, launcher, and wallpaper.
       * </p>
       * 
       * @param displayId The id of the display.
       * @return {@code true} if the display is eligible for the desktop mode from WindowManager's
       * perspective.
       */
      @Override public boolean isEligibleForDesktopMode(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isEligibleForDesktopMode, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Indicates the policy for how the display should show IME.
       * 
       * @param displayId The id of the display.
       * @return The policy for how the display should show IME.
       * @see KeyguardManager#isDeviceSecure()
       * @see KeyguardManager#isDeviceLocked()
       */
      @Override public int getDisplayImePolicy(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getDisplayImePolicy, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Sets the policy for how the display should show IME.
       * 
       * @param displayId The id of the display.
       * @param imePolicy Indicates the policy for how the display should show IME.
       * @see KeyguardManager#isDeviceSecure()
       * @see KeyguardManager#isDeviceLocked()
       */
      @Override public void setDisplayImePolicy(int displayId, int imePolicy) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(imePolicy);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setDisplayImePolicy, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Called when the expanded state of notification shade is changed. */
      @Override public void onNotificationShadeExpanded(android.os.IBinder token, boolean expanded) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          _data.writeBoolean(expanded);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onNotificationShadeExpanded, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Waits until input information has been sent from WindowManager to native InputManager,
       * optionally waiting for animations to complete.
       * 
       * This is needed for testing since we need to ensure input information has been propagated to
       * native InputManager before proceeding with tests.
       */
      @Override public void syncInputTransactions(boolean waitForAnimations) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(waitForAnimations);
          boolean _status = mRemote.transact(Stub.TRANSACTION_syncInputTransactions, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Returns whether SurfaceFlinger layer tracing is enabled. */
      @Override public boolean isLayerTracing() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isLayerTracing, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Enables/disables SurfaceFlinger layer tracing. */
      @Override public void setLayerTracing(boolean enabled) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(enabled);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setLayerTracing, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Mirrors a specified display. The root of the mirrored hierarchy will be stored in
       * outSurfaceControl.
       * Requires the ACCESS_SURFACE_FLINGER permission.
       * 
       * @param displayId The id of the display to mirror
       * @param outSurfaceControl The SurfaceControl for the root of the mirrored hierarchy.
       * 
       * @return true if the display was successfully mirrored.
       */
      @Override public boolean mirrorDisplay(int displayId, android.view.SurfaceControl outSurfaceControl) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_mirrorDisplay, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
          if ((0!=_reply.readInt())) {
            outSurfaceControl.readFromParcel(_reply);
          }
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * When in multi-window mode, the provided displayWindowInsetsController will control insets
       * animations.
       */
      @Override public void setDisplayWindowInsetsController(int displayId, android.view.IDisplayWindowInsetsController displayWindowInsetsController) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeStrongInterface(displayWindowInsetsController);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setDisplayWindowInsetsController, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Called when a remote process updates the requested visibilities of insets on a display window
       * container.
       */
      @Override public void updateDisplayWindowRequestedVisibleTypes(int displayId, int visibleTypes, int mask, android.view.inputmethod.ImeTracker.Token statsToken) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(visibleTypes);
          _data.writeInt(mask);
          _data.writeTypedObject(statsToken, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_updateDisplayWindowRequestedVisibleTypes, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Updates the currently animating insets types of a remote process. */
      @Override public void updateDisplayWindowAnimatingTypes(int displayId, int animatingTypes, android.view.inputmethod.ImeTracker.Token statsToken) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(animatingTypes);
          _data.writeTypedObject(statsToken, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_updateDisplayWindowAnimatingTypes, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Called to get the expected window insets. */
      @Override public void getWindowInsets(int displayId, android.os.IBinder token, android.view.InsetsState outInsetsState) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeStrongBinder(token);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getWindowInsets, _data, _reply, 0);
          _reply.readException();
          if ((0!=_reply.readInt())) {
            outInsetsState.readFromParcel(_reply);
          }
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Returns a list of {@link android.view.DisplayInfo} for the logical display. This is not
       * guaranteed to include all possible device states. The list items are unique.
       * 
       * If invoked through a package other than a launcher app, returns an empty list.
       * 
       * @param displayId the id of the logical display
       */
      @Override public java.util.List<android.view.DisplayInfo> getPossibleDisplayInfo(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        java.util.List<android.view.DisplayInfo> _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getPossibleDisplayInfo, _data, _reply, 0);
          _reply.readException();
          _result = _reply.createTypedArrayList(android.view.DisplayInfo.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Called to show global actions. */
      @Override public void showGlobalActions() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_showGlobalActions, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Sets layer tracing flags for SurfaceFlingerTrace.
       * 
       * @param flags see definition in SurfaceTracing.cpp
       */
      @Override public void setLayerTracingFlags(int flags) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(flags);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setLayerTracingFlags, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Toggle active SurfaceFlinger transaction tracing. */
      @Override public void setActiveTransactionTracing(boolean active) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(active);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setActiveTransactionTracing, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Forwards a scroll capture request to the appropriate window, if available.
       * 
       * @param displayId the id of the display to target
       * @param behindClient token for a window, used to filter the search to windows behind it, or
       *                     {@code null} to accept a window at any zOrder
       * @param taskId specifies the id of a task the result must belong to, or -1 to ignore task ids
       * @param listener the object to receive the response
       */
      @Override public void requestScrollCapture(int displayId, android.os.IBinder behindClient, int taskId, android.view.IScrollCaptureResponseListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeStrongBinder(behindClient);
          _data.writeInt(taskId);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_requestScrollCapture, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Dispatches a scroll to top command to the appropriate window on the given display.
       * 
       * @param displayId The ID of the display.
       * @param x The x-coordinate of the command in the display's coordinate space.
       * @param targetTaskId The ID of the task that should receive the event, or -1 to use default
       *                     focus logic.
       */
      @Override public void dispatchScrollToTop(int displayId, int x, int targetTaskId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(x);
          _data.writeInt(targetTaskId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_dispatchScrollToTop, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Holds the WM lock for the specified amount of milliseconds.
       * Intended for use by the tests that need to imitate lock contention.
       * The token should be obtained by
       * {@link android.content.pm.PackageManager#getHoldLockToken()}.
       */
      @Override public void holdLock(android.os.IBinder token, int durationMs) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(token);
          _data.writeInt(durationMs);
          boolean _status = mRemote.transact(Stub.TRANSACTION_holdLock, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Gets an array of support hash algorithms that can be used to generate a DisplayHash. The
       * String value of one algorithm should be used when requesting to generate
       * the DisplayHash.
       * 
       * @return a String array of supported hash algorithms.
       */
      @Override public java.lang.String[] getSupportedDisplayHashAlgorithms() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        java.lang.String[] _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getSupportedDisplayHashAlgorithms, _data, _reply, 0);
          _reply.readException();
          _result = _reply.createStringArray();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Validate the DisplayHash was generated by the system. The DisplayHash passed in should be
       * the object generated when calling {@link IWindowSession#generateDisplayHash}
       * 
       * @param DisplayHash The hash to verify that it was generated by the system.
       * @return a {@link VerifiedDisplayHash} if the hash was generated by the system or null
       * if the token cannot be verified.
       */
      @Override public android.view.displayhash.VerifiedDisplayHash verifyDisplayHash(android.view.displayhash.DisplayHash displayHash) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.view.displayhash.VerifiedDisplayHash _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeTypedObject(displayHash, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_verifyDisplayHash, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.view.displayhash.VerifiedDisplayHash.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Call to enable or disable the throttling when generating a display hash. This should only be
       * used for testing. Throttling is enabled by default.
       * 
       * Must be called from a process that has {@link android.Manifest.permission#READ_FRAME_BUFFER}
       * permission.
       */
      @Override public void setDisplayHashThrottlingEnabled(boolean enable) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(enable);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setDisplayHashThrottlingEnabled, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Attaches a {@link android.window.WindowContext} to the DisplayArea specified by {@code type},
       * {@code displayId} and {@code options}.
       * <p>
       * Note that this API should be invoked after calling
       * {@link android.window.WindowTokenClient#attachContext(Context)}
       * </p><p>
       * Generally, this API is used for initializing a {@link android.window.WindowContext}
       * before obtaining a valid {@link com.android.server.wm.WindowToken}. A WindowToken is usually
       * generated when calling {@link android.view.WindowManager#addView(View, LayoutParams)}, or
       * obtained from {@link android.view.WindowManager.LayoutParams#token}.
       * </p><p>
       * In some cases, the WindowToken is passed from the server side because it is managed by the
       * system server. {@link #attachWindowContextToWindowToken(IBinder, IBinder)} could be used in
       * this case to attach the WindowContext to the WindowToken.</p>
       * 
       * @param appThread the process that the window context is on.
       * @param clientToken {@link android.window.WindowContext#getWindowContextToken()
       * the WindowContext's token}
       * @param type Window type of the window context
       * @param displayId The display associated with the window context
       * @param options A bundle used to pass window-related options and choose the right DisplayArea
       * 
       * @return the {@link WindowContextInfo} of the DisplayArea if the WindowContext is attached to
       * the DisplayArea successfully. {@code null}, otherwise.
       */
      @Override public android.window.WindowContextInfo attachWindowContextToDisplayArea(android.app.IApplicationThread appThread, android.os.IBinder clientToken, int type, int displayId, android.os.Bundle options) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.window.WindowContextInfo _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(appThread);
          _data.writeStrongBinder(clientToken);
          _data.writeInt(type);
          _data.writeInt(displayId);
          _data.writeTypedObject(options, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_attachWindowContextToDisplayArea, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.window.WindowContextInfo.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Attaches a {@link android.window.WindowContext} to a {@code WindowToken}.
       * <p>
       * This API is used when we hold a valid WindowToken and want to associate with the token and
       * receive its configuration updates.
       * </p><p>
       * Note that this API should be invoked after calling
       * {@link android.window.WindowTokenClient#attachContext(Context)}
       * </p>
       * 
       * @param appThread the process that the window context is on.
       * @param clientToken {@link android.window.WindowContext#getWindowContextToken()
       * the WindowContext's token}
       * @param token the WindowToken to attach
       * 
       * @return the {@link WindowContextInfo} of the WindowToken if the WindowContext is attached to
       * the WindowToken successfully. {@code null}, otherwise.
       * @throws IllegalArgumentException if the {@code clientToken} have not been attached to
       * the server or the WindowContext's type doesn't match WindowToken {@code token}'s type.
       * 
       * @see #attachWindowContextToDisplayArea(IBinder, int, int, Bundle)
       */
      @Override public android.window.WindowContextInfo attachWindowContextToWindowToken(android.app.IApplicationThread appThread, android.os.IBinder clientToken, android.os.IBinder token) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.window.WindowContextInfo _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(appThread);
          _data.writeStrongBinder(clientToken);
          _data.writeStrongBinder(token);
          boolean _status = mRemote.transact(Stub.TRANSACTION_attachWindowContextToWindowToken, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.window.WindowContextInfo.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Attaches a {@code clientToken} to associate with DisplayContent.
       * <p>
       * Note that this API should be invoked after calling
       * {@link android.window.WindowTokenClient#attachContext(Context)}
       * </p>
       * 
       * @param appThread the process that the window context is on.
       * @param clientToken {@link android.window.WindowContext#getWindowContextToken()
       * the WindowContext's token}
       * @param displayId The display associated with the window context
       * 
       * @return the {@link WindowContextInfo} of the DisplayContent if the WindowContext is attached
       * to the DisplayContent successfully. {@code null}, otherwise.
       * @throws android.view.WindowManager.InvalidDisplayException if the display ID is invalid
       */
      @Override public android.window.WindowContextInfo attachWindowContextToDisplayContent(android.app.IApplicationThread appThread, android.os.IBinder clientToken, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.window.WindowContextInfo _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(appThread);
          _data.writeStrongBinder(clientToken);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_attachWindowContextToDisplayContent, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.window.WindowContextInfo.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Detaches {@link android.window.WindowContext} from the window manager node it's currently
       * attached to. It is no-op if the WindowContext is not attached to a window manager node.
       * 
       * @param clientToken the window context's token
       */
      @Override public void detachWindowContext(android.os.IBinder clientToken) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(clientToken);
          boolean _status = mRemote.transact(Stub.TRANSACTION_detachWindowContext, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /**
       * Reparents the {@link android.window.WindowContext} to the
       * {@link com.android.server.wm.DisplayArea} on another display.
       * This method also reparent the WindowContext associated WindowToken to another display if
       * necessary.
       * <p>
       * {@code type} and {@code options} must be the same as the previous call of
       * {@link #attachWindowContextToDisplayArea} on the same Context otherwise this will fail
       * silently.
       * 
       * @param appThread the process that the window context is on.
       * @param clientToken the window context's token
       * @param type The window type of the WindowContext
       * @param displayId The new display id this context windows should be parented to
       * @param options Bundle the context was created with
       * 
       * @return True if the operation was successful, False otherwise.
       */
      @Override public boolean reparentWindowContextToDisplayArea(android.app.IApplicationThread appThread, android.os.IBinder clientToken, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(appThread);
          _data.writeStrongBinder(clientToken);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_reparentWindowContextToDisplayArea, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Registers a listener, which is to be called whenever cross-window blur is enabled/disabled.
       * 
       * @param listener the listener to be registered
       * @return true if cross-window blur is currently enabled; false otherwise
       */
      @Override public boolean registerCrossWindowBlurEnabledListener(android.view.ICrossWindowBlurEnabledListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerCrossWindowBlurEnabledListener, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Unregisters a listener which was registered with
       * {@link #registerCrossWindowBlurEnabledListener()}.
       * 
       * @param listener the listener to be unregistered
       */
      @Override public void unregisterCrossWindowBlurEnabledListener(android.view.ICrossWindowBlurEnabledListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterCrossWindowBlurEnabledListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public boolean isTaskSnapshotSupported() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isTaskSnapshotSupported, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Returns the preferred display ID to show software keyboard.
       * 
       * @see android.window.WindowProviderService#getLaunchedDisplayId
       */
      @Override public int getImeDisplayId() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getImeDisplayId, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Control if we should enable task snapshot features on this device.
       * @hide
       */
      @Override public void setTaskSnapshotEnabled(boolean enabled) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(enabled);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setTaskSnapshotEnabled, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Registers the frame rate per second count callback for one given task ID.
       * Each callback can only register for receiving FPS callback for one task id until unregister
       * is called. If there's no task associated with the given task id,
       * {@link IllegalArgumentException} will be thrown. If a task id destroyed after a callback is
       * registered, the registered callback will not be unregistered until
       * {@link unregisterTaskFpsCallback()} is called
       * @param taskId task id of the task.
       * @param callback callback to be registered.
       * 
       * @hide
       */
      @Override public void registerTaskFpsCallback(int taskId, android.window.ITaskFpsCallback callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(taskId);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerTaskFpsCallback, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Unregisters the frame rate per second count callback which was registered with
       * {@link #registerTaskFpsCallback(int,TaskFpsCallback)}.
       * 
       * @param callback callback to be unregistered.
       * 
       * @hide
       */
      @Override public void unregisterTaskFpsCallback(android.window.ITaskFpsCallback listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterTaskFpsCallback, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Take a snapshot using the same path that's used for Recents. This is used for Testing only.
       * 
       * @param taskId to take the snapshot of
       * 
       * Returns a bitmap of the screenshot or {@code null} if it was unable to screenshot.
       * @hide
       */
      @Override public android.graphics.Bitmap snapshotTaskForRecents(int taskId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.graphics.Bitmap _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(taskId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_snapshotTaskForRecents, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.graphics.Bitmap.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Informs the system whether the recents app is currently behind the system bars. If so,
       * means the recents app can control the SystemUI flags, and vice-versa.
       */
      @Override public void setRecentsAppBehindSystemBars(boolean behindSystemBars) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeBoolean(behindSystemBars);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setRecentsAppBehindSystemBars, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Gets the background color of the letterbox. Considered invalid if the background has
       * multiple colors {@link #isLetterboxBackgroundMultiColored}. Should be called by SystemUI when
       * computing the letterbox appearance for status bar treatment.
       */
      @Override public int getLetterboxBackgroundColorInArgb() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getLetterboxBackgroundColorInArgb, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Whether the outer area of the letterbox has multiple colors (e.g. blurred background).
       * Should be called by SystemUI when computing the letterbox appearance for status bar
       * treatment.
       */
      @Override public boolean isLetterboxBackgroundMultiColored() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isLetterboxBackgroundMultiColored, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Captures the entire display specified by the displayId using the args provided. If the args
       * are null or if the sourceCrop is invalid or null, the entire display bounds will be captured.
       */
      @Override public void captureDisplay(int displayId, android.window.ScreenCaptureInternal.CaptureArgs captureArgs, android.window.ScreenCaptureInternal.ScreenCaptureListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeTypedObject(captureArgs, 0);
          _data.writeTypedObject(listener, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_captureDisplay, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /** Implements the ScreenCapture system API. */
      @Override public void screenCapture(android.window.ScreenCapture.ScreenCaptureParams params, android.window.IScreenCaptureCallback callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeTypedObject(params, 0);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_screenCapture, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /**
       * Returns {@code true} if the key will be handled globally and not forwarded to all apps.
       * 
       * @param keyCode the key code to check
       * @return {@code true} if the key will be handled globally.
       */
      @Override public boolean isGlobalKey(int keyCode) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(keyCode);
          boolean _status = mRemote.transact(Stub.TRANSACTION_isGlobalKey, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Create or add to a SurfaceSyncGroup in WindowManager. WindowManager maintains some
       * SurfaceSyncGroups to ensure multiple processes can sync with each other without sharing
       * SurfaceControls
       */
      @Override public boolean addToSurfaceSyncGroup(android.os.IBinder syncGroupToken, boolean parentSyncGroupMerge, android.window.ISurfaceSyncGroupCompletedListener completedListener, android.window.AddToSurfaceSyncGroupResult addToSurfaceSyncGroupResult) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(syncGroupToken);
          _data.writeBoolean(parentSyncGroupMerge);
          _data.writeStrongInterface(completedListener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_addToSurfaceSyncGroup, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
          if ((0!=_reply.readInt())) {
            addToSurfaceSyncGroupResult.readFromParcel(_reply);
          }
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Mark a SurfaceSyncGroup stored in WindowManager as ready. */
      @Override public void markSurfaceSyncGroupReady(android.os.IBinder syncGroupToken) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(syncGroupToken);
          boolean _status = mRemote.transact(Stub.TRANSACTION_markSurfaceSyncGroupReady, _data, null, android.os.IBinder.FLAG_ONEWAY);
        }
        finally {
          _data.recycle();
        }
      }
      /**
       * Invoked when a screenshot is taken of the default display to notify registered listeners.
       * 
       * Should be invoked only by SysUI.
       * 
       * @param displayId id of the display screenshot.
       * @return List of ComponentNames corresponding to the activities that were notified.
       */
      @Override public java.util.List<android.content.ComponentName> notifyScreenshotListeners(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        java.util.List<android.content.ComponentName> _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_notifyScreenshotListeners, _data, _reply, 0);
          _reply.readException();
          _result = _reply.createTypedArrayList(android.content.ComponentName.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Replace the content of the displayId with the SurfaceControl passed in. This can be used for
       * tests when creating a VirtualDisplay, but only want to capture specific content and not
       * mirror the entire display.
       */
      @Override public boolean replaceContentOnDisplay(int displayId, android.view.SurfaceControl sc) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeTypedObject(sc, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_replaceContentOnDisplay, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Registers a DecorView gesture listener for a given display. */
      @Override public void registerDecorViewGestureListener(android.view.IDecorViewGestureListener listener, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerDecorViewGestureListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Unregisters a DecorView gesture listener for a given display. */
      @Override public void unregisterDecorViewGestureListener(android.view.IDecorViewGestureListener listener, int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterDecorViewGestureListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void registerTrustedPresentationListener(android.os.IBinder window, android.window.ITrustedPresentationListener listener, android.window.TrustedPresentationThresholds thresholds, int id) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(window);
          _data.writeStrongInterface(listener);
          _data.writeTypedObject(thresholds, 0);
          _data.writeInt(id);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerTrustedPresentationListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void unregisterTrustedPresentationListener(android.window.ITrustedPresentationListener listener, int id) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          _data.writeInt(id);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterTrustedPresentationListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public boolean registerScreenRecordingCallback(android.window.IScreenRecordingCallback callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerScreenRecordingCallback, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public void unregisterScreenRecordingCallback(android.window.IScreenRecordingCallback callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterScreenRecordingCallback, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Sets the user engagement mode for a specific display.
       * @see android.view.WindowManager#setDisplayEngagementMode
       */
      @Override public void setDisplayEngagementMode(int displayId, int engagementModeFlags) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          _data.writeInt(engagementModeFlags);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setDisplayEngagementMode, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Gets the user engagement mode for a specific display.
       * @see android.view.WindowManager#getDisplayEngagementMode
       */
      @Override public int getDisplayEngagementMode(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getDisplayEngagementMode, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Registers a callback for display engagement mode changes.
       * @see android.view.WindowManager#registerDisplayEngagementModeCallback
       */
      @Override public void registerDisplayEngagementModeCallback(android.window.IDisplayEngagementModeCallback callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerDisplayEngagementModeCallback, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Unregisters a callback for display engagement mode changes.
       * @see android.view.WindowManager#unregisterDisplayEngagementModeCallback
       */
      @Override public void unregisterDisplayEngagementModeCallback(android.window.IDisplayEngagementModeCallback callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterDisplayEngagementModeCallback, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /**
       * Requests an engagement state.
       * 
       * @param windowToken The IBinder token identifying the window making the request.
       * @param engagementControlFlags A bitmask of requested engagement states.
       *                               Pass 0 to clear all requests.
       */
      @Override public void requestEngagementControlState(android.os.IBinder windowToken, int engagementControlFlags) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongBinder(windowToken);
          _data.writeInt(engagementControlFlags);
          boolean _status = mRemote.transact(Stub.TRANSACTION_requestEngagementControlState, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Registers a consumer for engagement control requests. */
      @Override public void registerEngagementControlRequestConsumer(android.window.IEngagementControlRequestConsumer callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerEngagementControlRequestConsumer, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Unregisters a previously registered engagement control request consumer. */
      @Override public void unregisterEngagementControlRequestConsumer(android.window.IEngagementControlRequestConsumer callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterEngagementControlRequestConsumer, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      /** Sets the listener to be called back when a cross-window drag and drop operation happens. */
      @Override public void setGlobalDragListener(android.window.IGlobalDragListener listener) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(listener);
          boolean _status = mRemote.transact(Stub.TRANSACTION_setGlobalDragListener, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public boolean transferTouchGesture(android.window.InputTransferToken transferFromToken, android.window.InputTransferToken transferToToken) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeTypedObject(transferFromToken, 0);
          _data.writeTypedObject(transferToToken, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_transferTouchGesture, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /**
       * Request the application launch keyboard shortcuts the system has defined.
       * 
       * @param deviceId The id of the {@link InputDevice} that will handle the shortcut.
       */
      @Override public android.view.KeyboardShortcutGroup getApplicationLaunchKeyboardShortcuts(int deviceId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.view.KeyboardShortcutGroup _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(deviceId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getApplicationLaunchKeyboardShortcuts, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readTypedObject(android.view.KeyboardShortcutGroup.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      /** Returns whether the display with {@code displayId} ignores orientation request. */
      @Override public boolean getIgnoreOrientationRequest(int displayId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain(asBinder());
        android.os.Parcel _reply = android.os.Parcel.obtain();
        boolean _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(displayId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getIgnoreOrientationRequest, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readBoolean();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
    }
    /** @hide */
    public static final java.lang.String DESCRIPTOR = "android.view.IWindowManager";
    static final int TRANSACTION_startViewServer = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_stopViewServer = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
    static final int TRANSACTION_isViewServerRunning = (android.os.IBinder.FIRST_CALL_TRANSACTION + 2);
    static final int TRANSACTION_openSession = (android.os.IBinder.FIRST_CALL_TRANSACTION + 3);
    static final int TRANSACTION_getInitialDisplaySize = (android.os.IBinder.FIRST_CALL_TRANSACTION + 4);
    static final int TRANSACTION_getBaseDisplaySize = (android.os.IBinder.FIRST_CALL_TRANSACTION + 5);
    static final int TRANSACTION_setForcedDisplaySize = (android.os.IBinder.FIRST_CALL_TRANSACTION + 6);
    /** Helper method to enforce permissions for setForcedDisplaySize */
    protected void setForcedDisplaySize_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_clearForcedDisplaySize = (android.os.IBinder.FIRST_CALL_TRANSACTION + 7);
    /** Helper method to enforce permissions for clearForcedDisplaySize */
    protected void clearForcedDisplaySize_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_getInitialDisplayDensity = (android.os.IBinder.FIRST_CALL_TRANSACTION + 8);
    static final int TRANSACTION_getBaseDisplayDensity = (android.os.IBinder.FIRST_CALL_TRANSACTION + 9);
    static final int TRANSACTION_getDisplayIdByUniqueId = (android.os.IBinder.FIRST_CALL_TRANSACTION + 10);
    static final int TRANSACTION_setForcedDisplayDensityForUser = (android.os.IBinder.FIRST_CALL_TRANSACTION + 11);
    /** Helper method to enforce permissions for setForcedDisplayDensityForUser */
    protected void setForcedDisplayDensityForUser_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_clearForcedDisplayDensityForUser = (android.os.IBinder.FIRST_CALL_TRANSACTION + 12);
    /** Helper method to enforce permissions for clearForcedDisplayDensityForUser */
    protected void clearForcedDisplayDensityForUser_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_setForcedDisplayDensityRatio = (android.os.IBinder.FIRST_CALL_TRANSACTION + 13);
    /** Helper method to enforce permissions for setForcedDisplayDensityRatio */
    protected void setForcedDisplayDensityRatio_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_setConfigurationChangeSettingsForUser = (android.os.IBinder.FIRST_CALL_TRANSACTION + 14);
    /** Helper method to enforce permissions for setConfigurationChangeSettingsForUser */
    protected void setConfigurationChangeSettingsForUser_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_setForcedDisplayScalingMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 15);
    /** Helper method to enforce permissions for setForcedDisplayScalingMode */
    protected void setForcedDisplayScalingMode_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_setEventDispatching = (android.os.IBinder.FIRST_CALL_TRANSACTION + 16);
    static final int TRANSACTION_isWindowToken = (android.os.IBinder.FIRST_CALL_TRANSACTION + 17);
    static final int TRANSACTION_addWindowToken = (android.os.IBinder.FIRST_CALL_TRANSACTION + 18);
    static final int TRANSACTION_removeWindowToken = (android.os.IBinder.FIRST_CALL_TRANSACTION + 19);
    static final int TRANSACTION_setDisplayChangeWindowController = (android.os.IBinder.FIRST_CALL_TRANSACTION + 20);
    static final int TRANSACTION_addShellRoot = (android.os.IBinder.FIRST_CALL_TRANSACTION + 21);
    /** Helper method to enforce permissions for addShellRoot */
    protected void addShellRoot_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_setShellRootAccessibilityWindow = (android.os.IBinder.FIRST_CALL_TRANSACTION + 22);
    /** Helper method to enforce permissions for setShellRootAccessibilityWindow */
    protected void setShellRootAccessibilityWindow_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_overridePendingAppTransitionMultiThumbFuture = (android.os.IBinder.FIRST_CALL_TRANSACTION + 23);
    static final int TRANSACTION_overridePendingAppTransitionRemote = (android.os.IBinder.FIRST_CALL_TRANSACTION + 24);
    static final int TRANSACTION_endProlongedAnimations = (android.os.IBinder.FIRST_CALL_TRANSACTION + 25);
    static final int TRANSACTION_disableKeyguard = (android.os.IBinder.FIRST_CALL_TRANSACTION + 26);
    static final int TRANSACTION_reenableKeyguard = (android.os.IBinder.FIRST_CALL_TRANSACTION + 27);
    static final int TRANSACTION_exitKeyguardSecurely = (android.os.IBinder.FIRST_CALL_TRANSACTION + 28);
    /** Helper method to enforce permissions for exitKeyguardSecurely */
    protected void exitKeyguardSecurely_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.DISABLE_KEYGUARD, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_isKeyguardLocked = (android.os.IBinder.FIRST_CALL_TRANSACTION + 29);
    static final int TRANSACTION_isKeyguardSecure = (android.os.IBinder.FIRST_CALL_TRANSACTION + 30);
    static final int TRANSACTION_dismissKeyguard = (android.os.IBinder.FIRST_CALL_TRANSACTION + 31);
    static final int TRANSACTION_addKeyguardLockedStateListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 32);
    static final int TRANSACTION_removeKeyguardLockedStateListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 33);
    static final int TRANSACTION_setSwitchingUser = (android.os.IBinder.FIRST_CALL_TRANSACTION + 34);
    static final int TRANSACTION_closeSystemDialogs = (android.os.IBinder.FIRST_CALL_TRANSACTION + 35);
    static final int TRANSACTION_getAnimationScale = (android.os.IBinder.FIRST_CALL_TRANSACTION + 36);
    static final int TRANSACTION_getAnimationScales = (android.os.IBinder.FIRST_CALL_TRANSACTION + 37);
    static final int TRANSACTION_setAnimationScale = (android.os.IBinder.FIRST_CALL_TRANSACTION + 38);
    static final int TRANSACTION_setAnimationScales = (android.os.IBinder.FIRST_CALL_TRANSACTION + 39);
    static final int TRANSACTION_getCurrentAnimatorScale = (android.os.IBinder.FIRST_CALL_TRANSACTION + 40);
    static final int TRANSACTION_setInTouchMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 41);
    static final int TRANSACTION_setInTouchModeOnAllDisplays = (android.os.IBinder.FIRST_CALL_TRANSACTION + 42);
    static final int TRANSACTION_isInTouchMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 43);
    static final int TRANSACTION_showStrictModeViolation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 44);
    static final int TRANSACTION_setStrictModeVisualIndicatorPreference = (android.os.IBinder.FIRST_CALL_TRANSACTION + 45);
    static final int TRANSACTION_refreshScreenCaptureDisabled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 46);
    static final int TRANSACTION_getDefaultDisplayRotation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 47);
    static final int TRANSACTION_getDefaultDisplayDefaultRotation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 48);
    static final int TRANSACTION_getDisplayUserRotation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 49);
    static final int TRANSACTION_watchRotation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 50);
    static final int TRANSACTION_removeRotationWatcher = (android.os.IBinder.FIRST_CALL_TRANSACTION + 51);
    static final int TRANSACTION_registerProposedRotationListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 52);
    static final int TRANSACTION_getPreferredOptionsPanelGravity = (android.os.IBinder.FIRST_CALL_TRANSACTION + 53);
    static final int TRANSACTION_setDeviceStateAutoRotateSetting = (android.os.IBinder.FIRST_CALL_TRANSACTION + 54);
    static final int TRANSACTION_freezeRotation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 55);
    static final int TRANSACTION_thawRotation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 56);
    static final int TRANSACTION_isRotationFrozen = (android.os.IBinder.FIRST_CALL_TRANSACTION + 57);
    static final int TRANSACTION_setRotationAtAngleIfAllowed = (android.os.IBinder.FIRST_CALL_TRANSACTION + 58);
    static final int TRANSACTION_freezeDisplayRotation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 59);
    static final int TRANSACTION_thawDisplayRotation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 60);
    static final int TRANSACTION_isDisplayRotationFrozen = (android.os.IBinder.FIRST_CALL_TRANSACTION + 61);
    static final int TRANSACTION_setFixedToUserRotation = (android.os.IBinder.FIRST_CALL_TRANSACTION + 62);
    static final int TRANSACTION_setIgnoreOrientationRequest = (android.os.IBinder.FIRST_CALL_TRANSACTION + 63);
    static final int TRANSACTION_screenshotWallpaper = (android.os.IBinder.FIRST_CALL_TRANSACTION + 64);
    static final int TRANSACTION_mirrorWallpaperSurface = (android.os.IBinder.FIRST_CALL_TRANSACTION + 65);
    static final int TRANSACTION_registerWallpaperVisibilityListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 66);
    static final int TRANSACTION_unregisterWallpaperVisibilityListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 67);
    static final int TRANSACTION_registerSystemGestureExclusionListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 68);
    static final int TRANSACTION_unregisterSystemGestureExclusionListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 69);
    static final int TRANSACTION_hideTransientBars = (android.os.IBinder.FIRST_CALL_TRANSACTION + 70);
    static final int TRANSACTION_setRecentsVisibility = (android.os.IBinder.FIRST_CALL_TRANSACTION + 71);
    static final int TRANSACTION_updateStaticPrivacyIndicatorBounds = (android.os.IBinder.FIRST_CALL_TRANSACTION + 72);
    static final int TRANSACTION_setNavBarVirtualKeyHapticFeedbackEnabled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 73);
    /** Helper method to enforce permissions for setNavBarVirtualKeyHapticFeedbackEnabled */
    protected void setNavBarVirtualKeyHapticFeedbackEnabled_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.STATUS_BAR, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_hasNavigationBar = (android.os.IBinder.FIRST_CALL_TRANSACTION + 74);
    static final int TRANSACTION_lockNow = (android.os.IBinder.FIRST_CALL_TRANSACTION + 75);
    static final int TRANSACTION_isSafeModeEnabled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 76);
    static final int TRANSACTION_clearWindowContentFrameStats = (android.os.IBinder.FIRST_CALL_TRANSACTION + 77);
    static final int TRANSACTION_getWindowContentFrameStats = (android.os.IBinder.FIRST_CALL_TRANSACTION + 78);
    static final int TRANSACTION_getDockedStackSide = (android.os.IBinder.FIRST_CALL_TRANSACTION + 79);
    static final int TRANSACTION_registerPinnedTaskListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 80);
    static final int TRANSACTION_requestAppKeyboardShortcuts = (android.os.IBinder.FIRST_CALL_TRANSACTION + 81);
    static final int TRANSACTION_requestImeKeyboardShortcuts = (android.os.IBinder.FIRST_CALL_TRANSACTION + 82);
    static final int TRANSACTION_getStableInsets = (android.os.IBinder.FIRST_CALL_TRANSACTION + 83);
    static final int TRANSACTION_registerShortcutKey = (android.os.IBinder.FIRST_CALL_TRANSACTION + 84);
    static final int TRANSACTION_createInputConsumer = (android.os.IBinder.FIRST_CALL_TRANSACTION + 85);
    static final int TRANSACTION_destroyInputConsumer = (android.os.IBinder.FIRST_CALL_TRANSACTION + 86);
    static final int TRANSACTION_getCurrentImeTouchRegion = (android.os.IBinder.FIRST_CALL_TRANSACTION + 87);
    /** Helper method to enforce permissions for getCurrentImeTouchRegion */
    protected void getCurrentImeTouchRegion_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.RESTRICTED_VR_ACCESS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_registerDisplayFoldListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 88);
    static final int TRANSACTION_unregisterDisplayFoldListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 89);
    static final int TRANSACTION_registerDisplayWindowListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 90);
    static final int TRANSACTION_unregisterDisplayWindowListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 91);
    static final int TRANSACTION_startWindowTrace = (android.os.IBinder.FIRST_CALL_TRANSACTION + 92);
    static final int TRANSACTION_stopWindowTrace = (android.os.IBinder.FIRST_CALL_TRANSACTION + 93);
    static final int TRANSACTION_saveWindowTraceToFile = (android.os.IBinder.FIRST_CALL_TRANSACTION + 94);
    static final int TRANSACTION_isWindowTraceEnabled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 95);
    static final int TRANSACTION_startTransitionTrace = (android.os.IBinder.FIRST_CALL_TRANSACTION + 96);
    static final int TRANSACTION_stopTransitionTrace = (android.os.IBinder.FIRST_CALL_TRANSACTION + 97);
    static final int TRANSACTION_isTransitionTraceEnabled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 98);
    static final int TRANSACTION_getWindowingMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 99);
    static final int TRANSACTION_setWindowingMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 100);
    static final int TRANSACTION_getRemoveContentMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 101);
    static final int TRANSACTION_setRemoveContentMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 102);
    static final int TRANSACTION_shouldShowWithInsecureKeyguard = (android.os.IBinder.FIRST_CALL_TRANSACTION + 103);
    static final int TRANSACTION_setShouldShowWithInsecureKeyguard = (android.os.IBinder.FIRST_CALL_TRANSACTION + 104);
    static final int TRANSACTION_shouldShowSystemDecors = (android.os.IBinder.FIRST_CALL_TRANSACTION + 105);
    static final int TRANSACTION_isEligibleForDesktopMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 106);
    static final int TRANSACTION_getDisplayImePolicy = (android.os.IBinder.FIRST_CALL_TRANSACTION + 107);
    static final int TRANSACTION_setDisplayImePolicy = (android.os.IBinder.FIRST_CALL_TRANSACTION + 108);
    static final int TRANSACTION_onNotificationShadeExpanded = (android.os.IBinder.FIRST_CALL_TRANSACTION + 109);
    static final int TRANSACTION_syncInputTransactions = (android.os.IBinder.FIRST_CALL_TRANSACTION + 110);
    static final int TRANSACTION_isLayerTracing = (android.os.IBinder.FIRST_CALL_TRANSACTION + 111);
    static final int TRANSACTION_setLayerTracing = (android.os.IBinder.FIRST_CALL_TRANSACTION + 112);
    static final int TRANSACTION_mirrorDisplay = (android.os.IBinder.FIRST_CALL_TRANSACTION + 113);
    static final int TRANSACTION_setDisplayWindowInsetsController = (android.os.IBinder.FIRST_CALL_TRANSACTION + 114);
    /** Helper method to enforce permissions for setDisplayWindowInsetsController */
    protected void setDisplayWindowInsetsController_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_updateDisplayWindowRequestedVisibleTypes = (android.os.IBinder.FIRST_CALL_TRANSACTION + 115);
    /** Helper method to enforce permissions for updateDisplayWindowRequestedVisibleTypes */
    protected void updateDisplayWindowRequestedVisibleTypes_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_updateDisplayWindowAnimatingTypes = (android.os.IBinder.FIRST_CALL_TRANSACTION + 116);
    /** Helper method to enforce permissions for updateDisplayWindowAnimatingTypes */
    protected void updateDisplayWindowAnimatingTypes_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_getWindowInsets = (android.os.IBinder.FIRST_CALL_TRANSACTION + 117);
    static final int TRANSACTION_getPossibleDisplayInfo = (android.os.IBinder.FIRST_CALL_TRANSACTION + 118);
    static final int TRANSACTION_showGlobalActions = (android.os.IBinder.FIRST_CALL_TRANSACTION + 119);
    static final int TRANSACTION_setLayerTracingFlags = (android.os.IBinder.FIRST_CALL_TRANSACTION + 120);
    static final int TRANSACTION_setActiveTransactionTracing = (android.os.IBinder.FIRST_CALL_TRANSACTION + 121);
    static final int TRANSACTION_requestScrollCapture = (android.os.IBinder.FIRST_CALL_TRANSACTION + 122);
    static final int TRANSACTION_dispatchScrollToTop = (android.os.IBinder.FIRST_CALL_TRANSACTION + 123);
    /** Helper method to enforce permissions for dispatchScrollToTop */
    protected void dispatchScrollToTop_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.STATUS_BAR_SERVICE, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_holdLock = (android.os.IBinder.FIRST_CALL_TRANSACTION + 124);
    static final int TRANSACTION_getSupportedDisplayHashAlgorithms = (android.os.IBinder.FIRST_CALL_TRANSACTION + 125);
    static final int TRANSACTION_verifyDisplayHash = (android.os.IBinder.FIRST_CALL_TRANSACTION + 126);
    static final int TRANSACTION_setDisplayHashThrottlingEnabled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 127);
    static final int TRANSACTION_attachWindowContextToDisplayArea = (android.os.IBinder.FIRST_CALL_TRANSACTION + 128);
    static final int TRANSACTION_attachWindowContextToWindowToken = (android.os.IBinder.FIRST_CALL_TRANSACTION + 129);
    static final int TRANSACTION_attachWindowContextToDisplayContent = (android.os.IBinder.FIRST_CALL_TRANSACTION + 130);
    static final int TRANSACTION_detachWindowContext = (android.os.IBinder.FIRST_CALL_TRANSACTION + 131);
    static final int TRANSACTION_reparentWindowContextToDisplayArea = (android.os.IBinder.FIRST_CALL_TRANSACTION + 132);
    static final int TRANSACTION_registerCrossWindowBlurEnabledListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 133);
    static final int TRANSACTION_unregisterCrossWindowBlurEnabledListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 134);
    static final int TRANSACTION_isTaskSnapshotSupported = (android.os.IBinder.FIRST_CALL_TRANSACTION + 135);
    static final int TRANSACTION_getImeDisplayId = (android.os.IBinder.FIRST_CALL_TRANSACTION + 136);
    static final int TRANSACTION_setTaskSnapshotEnabled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 137);
    static final int TRANSACTION_registerTaskFpsCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 138);
    static final int TRANSACTION_unregisterTaskFpsCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 139);
    static final int TRANSACTION_snapshotTaskForRecents = (android.os.IBinder.FIRST_CALL_TRANSACTION + 140);
    static final int TRANSACTION_setRecentsAppBehindSystemBars = (android.os.IBinder.FIRST_CALL_TRANSACTION + 141);
    static final int TRANSACTION_getLetterboxBackgroundColorInArgb = (android.os.IBinder.FIRST_CALL_TRANSACTION + 142);
    static final int TRANSACTION_isLetterboxBackgroundMultiColored = (android.os.IBinder.FIRST_CALL_TRANSACTION + 143);
    static final int TRANSACTION_captureDisplay = (android.os.IBinder.FIRST_CALL_TRANSACTION + 144);
    static final int TRANSACTION_screenCapture = (android.os.IBinder.FIRST_CALL_TRANSACTION + 145);
    static final int TRANSACTION_isGlobalKey = (android.os.IBinder.FIRST_CALL_TRANSACTION + 146);
    static final int TRANSACTION_addToSurfaceSyncGroup = (android.os.IBinder.FIRST_CALL_TRANSACTION + 147);
    static final int TRANSACTION_markSurfaceSyncGroupReady = (android.os.IBinder.FIRST_CALL_TRANSACTION + 148);
    static final int TRANSACTION_notifyScreenshotListeners = (android.os.IBinder.FIRST_CALL_TRANSACTION + 149);
    static final int TRANSACTION_replaceContentOnDisplay = (android.os.IBinder.FIRST_CALL_TRANSACTION + 150);
    static final int TRANSACTION_registerDecorViewGestureListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 151);
    static final int TRANSACTION_unregisterDecorViewGestureListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 152);
    static final int TRANSACTION_registerTrustedPresentationListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 153);
    static final int TRANSACTION_unregisterTrustedPresentationListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 154);
    static final int TRANSACTION_registerScreenRecordingCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 155);
    /** Helper method to enforce permissions for registerScreenRecordingCallback */
    protected void registerScreenRecordingCallback_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.DETECT_SCREEN_RECORDING, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_unregisterScreenRecordingCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 156);
    /** Helper method to enforce permissions for unregisterScreenRecordingCallback */
    protected void unregisterScreenRecordingCallback_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.DETECT_SCREEN_RECORDING, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_setDisplayEngagementMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 157);
    /** Helper method to enforce permissions for setDisplayEngagementMode */
    protected void setDisplayEngagementMode_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.MANAGE_DISPLAYS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_getDisplayEngagementMode = (android.os.IBinder.FIRST_CALL_TRANSACTION + 158);
    static final int TRANSACTION_registerDisplayEngagementModeCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 159);
    static final int TRANSACTION_unregisterDisplayEngagementModeCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 160);
    static final int TRANSACTION_requestEngagementControlState = (android.os.IBinder.FIRST_CALL_TRANSACTION + 161);
    static final int TRANSACTION_registerEngagementControlRequestConsumer = (android.os.IBinder.FIRST_CALL_TRANSACTION + 162);
    /** Helper method to enforce permissions for registerEngagementControlRequestConsumer */
    protected void registerEngagementControlRequestConsumer_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.MANAGE_DISPLAYS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_unregisterEngagementControlRequestConsumer = (android.os.IBinder.FIRST_CALL_TRANSACTION + 163);
    /** Helper method to enforce permissions for unregisterEngagementControlRequestConsumer */
    protected void unregisterEngagementControlRequestConsumer_enforcePermission() throws SecurityException {
      mEnforcer.enforcePermission(android.Manifest.permission.MANAGE_DISPLAYS, getCallingPid(), getCallingUid());
    }
    static final int TRANSACTION_setGlobalDragListener = (android.os.IBinder.FIRST_CALL_TRANSACTION + 164);
    static final int TRANSACTION_transferTouchGesture = (android.os.IBinder.FIRST_CALL_TRANSACTION + 165);
    static final int TRANSACTION_getApplicationLaunchKeyboardShortcuts = (android.os.IBinder.FIRST_CALL_TRANSACTION + 166);
    static final int TRANSACTION_getIgnoreOrientationRequest = (android.os.IBinder.FIRST_CALL_TRANSACTION + 167);
  }
  /**
   * No overridden behavior is provided in terms of fixing rotation to user rotation. Use
   * other flags to derive the default behavior, such as {@link WindowManagerService#mIsPc}
   * and {@link WindowManagerService#mForceDesktopModeOnExternalDisplays}.
   */
  public static final int FIXED_TO_USER_ROTATION_DEFAULT = 0;
  /**
   * Don't fix display rotation to {@link DisplayRotation#mUserRotation} only. Always allow
   * other factors to play a role in deciding display rotation.
   */
  public static final int FIXED_TO_USER_ROTATION_DISABLED = 1;
  /** Only use {@link DisplayRotation#mUserRotation} as the display rotation. */
  public static final int FIXED_TO_USER_ROTATION_ENABLED = 2;
  /**
   * If auto-rotation is not supported, {@link DisplayRotation#mUserRotation} will be used.
   * Otherwise the behavior is same as {link #FIXED_TO_USER_ROTATION_DISABLED}.
   */
  public static final int FIXED_TO_USER_ROTATION_IF_NO_AUTO_ROTATION = 3;
  /**
   * ===== NOTICE =====
   * The first three methods must remain the first three methods. Scripts
   * and tools rely on their transaction number to work properly.
   */
  // This is used for debugging
  public boolean startViewServer(int port) throws android.os.RemoteException;
  // Transaction #1
  public boolean stopViewServer() throws android.os.RemoteException;
  // Transaction #2
  public boolean isViewServerRunning() throws android.os.RemoteException;
  // Transaction #3
  public android.view.IWindowSession openSession(android.view.IWindowSessionCallback callback) throws android.os.RemoteException;
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:128:1:128:25")
  public void getInitialDisplaySize(int displayId, android.graphics.Point size) throws android.os.RemoteException;
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:130:1:130:25")
  public void getBaseDisplaySize(int displayId, android.graphics.Point size) throws android.os.RemoteException;
  @android.annotation.EnforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS)
  public void setForcedDisplaySize(int displayId, int width, int height) throws android.os.RemoteException;
  @android.annotation.EnforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS)
  public void clearForcedDisplaySize(int displayId) throws android.os.RemoteException;
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:136:1:136:25")
  public int getInitialDisplayDensity(int displayId) throws android.os.RemoteException;
  public int getBaseDisplayDensity(int displayId) throws android.os.RemoteException;
  public int getDisplayIdByUniqueId(java.lang.String uniqueId) throws android.os.RemoteException;
  @android.annotation.EnforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS)
  public void setForcedDisplayDensityForUser(int displayId, int density, int userId) throws android.os.RemoteException;
  /**
   * Clears forced density and forced density ratio in DisplayWindowSettings for the given
   * displayId.
   * 
   * @param displayId Id of the display.
   * @param userId Id of the user.
   */
  @android.annotation.EnforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS)
  public void clearForcedDisplayDensityForUser(int displayId, int userId) throws android.os.RemoteException;
  /**
   * Sets display forced density ratio and forced density in DisplayWindowSettings for
   * the given displayId. Ratio is used to update forced density to persist display size when
   * resolution change happens. Use {@link #setForcedDisplayDensityForUser} when there is no need
   * to handle resolution changes for the display. If setForcedDisplayDensityForUser is used after
   * this, the ratio will be reset. Use {@link #clearForcedDisplayDensityForUser} to reset.
   * 
   * @param displayId Id of the display.
   * @param ratio The ratio of forced density to the default density.
   * @param userId Id of the user.
   */
  @android.annotation.EnforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS)
  public void setForcedDisplayDensityRatio(int displayId, float ratio, int userId) throws android.os.RemoteException;
  /**
   * Sets settings for a specific user in a batch to minimize configuration updates.
   * 
   * <p>This method allows for applying multiple settings changes as a batch, which can
   * help avoid multiple configuration updates.
   * 
   * @param settings list of {@link android.window.ConfigurationChangeSetting} objects
   *                 representing the settings to be applied.
   * @param userId   the ID of the user whose settings should be applied.
   * @throws SecurityException if the caller does not have the {@link WRITE_SECURE_SETTINGS}
   *                           permission.
   * @hide
   */
  @android.annotation.EnforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS)
  public void setConfigurationChangeSettingsForUser(java.util.List<android.window.ConfigurationChangeSetting> settings, int userId) throws android.os.RemoteException;
  @android.annotation.EnforcePermission(android.Manifest.permission.WRITE_SECURE_SETTINGS)
  public void setForcedDisplayScalingMode(int displayId, int mode) throws android.os.RemoteException;
  // 0 = auto, 1 = disable
  // These can only be called when holding the MANAGE_APP_TOKENS permission.
  public void setEventDispatching(boolean enabled) throws android.os.RemoteException;
  /** Returns {@code true} if this binder is a registered window token. */
  public boolean isWindowToken(android.os.IBinder binder) throws android.os.RemoteException;
  /**
   * Adds window token for a given type.
   * 
   * @param token Token to be registered.
   * @param type Window type to be used with this token.
   * @param displayId The ID of the display where this token should be added.
   * @param options A bundle used to pass window-related options.
   */
  public void addWindowToken(android.os.IBinder token, int type, int displayId, android.os.Bundle options) throws android.os.RemoteException;
  /**
   * Remove window token on a specific display.
   * 
   * @param token Token to be removed
   * @displayId The ID of the display where this token should be removed.
   */
  public void removeWindowToken(android.os.IBinder token, int displayId) throws android.os.RemoteException;
  /**
   * Sets a singular remote controller of display rotations. There can only be one. The
   * controller is called after the display has "frozen" for a rotation and display rotation will
   * only continue once the controller has finished calculating associated configurations.
   */
  public void setDisplayChangeWindowController(android.view.IDisplayChangeWindowController controller) throws android.os.RemoteException;
  /**
   * Adds a root container that a client shell can populate with its own windows (usually via
   * WindowlessWindowManager).
   * 
   * @param client an IWindow used for window-level communication (ime, finish draw, etc.).
   * @param shellRootLayer The container's layer. See WindowManager#ShellRootLayer.
   * @return a SurfaceControl to add things to.
   */
  @android.annotation.EnforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS)
  public android.view.SurfaceControl addShellRoot(int displayId, android.view.IWindow client, int shellRootLayer) throws android.os.RemoteException;
  /**
   * Sets the window token sent to accessibility for a particular shell root. The
   * displayId and windowType identify which shell-root to update.
   * 
   * @param target The IWindow that accessibility service interfaces with.
   */
  @android.annotation.EnforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS)
  public void setShellRootAccessibilityWindow(int displayId, int shellRootLayer, android.view.IWindow target) throws android.os.RemoteException;
  /**
   * Like overridePendingAppTransitionMultiThumb, but uses a future to supply the specs. This is
   * used for recents, where generating the thumbnails of the specs takes a non-trivial amount of
   * time, so we want to move that off the critical path for starting the new activity.
   */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:239:1:239:25")
  public void overridePendingAppTransitionMultiThumbFuture(android.view.IAppTransitionAnimationSpecsFuture specsFuture, android.os.IRemoteCallback startedCallback, boolean scaleUp, int displayId) throws android.os.RemoteException;
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:243:1:243:25")
  public void overridePendingAppTransitionRemote(android.view.RemoteAnimationAdapter remoteAnimationAdapter, int displayId) throws android.os.RemoteException;
  /**
   * Used by system ui to report that recents has shown itself.
   * @deprecated to be removed once prebuilts are updated
   */
  @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553L, overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:251:1:251:69")
  @Deprecated
  public void endProlongedAnimations() throws android.os.RemoteException;
  // these require DISABLE_KEYGUARD permission
  /** @deprecated use Activity.setShowWhenLocked instead. */
  @Deprecated
  public void disableKeyguard(android.os.IBinder token, java.lang.String tag, int userId) throws android.os.RemoteException;
  /** @deprecated use Activity.setShowWhenLocked instead. */
  @Deprecated
  public void reenableKeyguard(android.os.IBinder token, int userId) throws android.os.RemoteException;
  @android.annotation.EnforcePermission(android.Manifest.permission.DISABLE_KEYGUARD)
  public void exitKeyguardSecurely(android.view.IOnKeyguardExitResult callback) throws android.os.RemoteException;
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:261:1:261:25")
  public boolean isKeyguardLocked() throws android.os.RemoteException;
  @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553L, overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:263:1:263:69")
  public boolean isKeyguardSecure(int userId) throws android.os.RemoteException;
  public void dismissKeyguard(com.android.internal.policy.IKeyguardDismissCallback callback, java.lang.CharSequence message) throws android.os.RemoteException;
  @android.annotation.RequiresPermission(android.Manifest.permission.SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE)
  public void addKeyguardLockedStateListener(com.android.internal.policy.IKeyguardLockedStateListener listener) throws android.os.RemoteException;
  @android.annotation.RequiresPermission(android.Manifest.permission.SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE)
  public void removeKeyguardLockedStateListener(com.android.internal.policy.IKeyguardLockedStateListener listener) throws android.os.RemoteException;
  // Requires INTERACT_ACROSS_USERS_FULL permission
  public void setSwitchingUser(boolean switching) throws android.os.RemoteException;
  public void closeSystemDialogs(java.lang.String reason) throws android.os.RemoteException;
  // These can only be called with the SET_ANIMATON_SCALE permission.
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:281:1:281:25")
  public float getAnimationScale(int which) throws android.os.RemoteException;
  @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553L, overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:283:1:283:69")
  public float[] getAnimationScales() throws android.os.RemoteException;
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:285:1:285:25")
  public void setAnimationScale(int which, float scale) throws android.os.RemoteException;
  @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553L, overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:287:1:287:69")
  public void setAnimationScales(float[] scales) throws android.os.RemoteException;
  public float getCurrentAnimatorScale() throws android.os.RemoteException;
  // Request to change the touch mode on the display represented by the displayId parameter.
  //
  // If com.android.internal.R.bool.config_perDisplayFocusEnabled is false, then it will request
  // to change the touch mode on all displays (disregarding displayId parameter).
  public void setInTouchMode(boolean inTouch, int displayId) throws android.os.RemoteException;
  // Request to change the touch mode on all displays (disregarding the value
  // com.android.internal.R.bool.config_perDisplayFocusEnabled).
  public void setInTouchModeOnAllDisplays(boolean inTouch) throws android.os.RemoteException;
  // Returns the touch mode state for the display represented by the displayId parameter.
  public boolean isInTouchMode(int displayId) throws android.os.RemoteException;
  // For StrictMode flashing a red border on violations from the UI
  // thread.  The uid/pid is implicit from the Binder call, and the Window
  // Manager uses that to determine whether or not the red border should
  // actually be shown.  (it will be ignored that pid doesn't have windows
  // on screen)
  @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 28, overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:310:1:310:44")
  public void showStrictModeViolation(boolean on) throws android.os.RemoteException;
  // Proxy to set the system property for whether the flashing
  // should be enabled.  The 'enabled' value is null or blank for
  // the system default (differs per build variant) or any valid
  // boolean string as parsed by SystemProperties.getBoolean().
  @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553L, overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:317:1:317:69")
  public void setStrictModeVisualIndicatorPreference(java.lang.String enabled) throws android.os.RemoteException;
  /**
   * Set whether screen capture is disabled for all windows of a specific user from
   * the device policy cache.
   */
  public void refreshScreenCaptureDisabled() throws android.os.RemoteException;
  /**
   * Retrieve the current orientation of the primary screen.
   * @return Constant as per {@link android.view.Surface.Rotation}.
   * 
   * @see android.view.Display#DEFAULT_DISPLAY
   */
  public int getDefaultDisplayRotation() throws android.os.RemoteException;
  /**
   * Retrieve the default rotation of the primary screen.
   * @return Constant as per {@link android.view.Surface.Rotation}.
   * 
   * @see android.view.Display#DEFAULT_DISPLAY
   */
  public int getDefaultDisplayDefaultRotation() throws android.os.RemoteException;
  /**
   * Retrieve the display user rotation.
   * @param displayId Id of the display
   * @return Rotation one of {@link android.view.Surface#ROTATION_0},
   *        {@link android.view.Surface#ROTATION_90}, {@link android.view.Surface#ROTATION_180},
   *        {@link android.view.Surface#ROTATION_270} or -1 if display is not found.
   */
  public int getDisplayUserRotation(int displayId) throws android.os.RemoteException;
  /**
   * Watch the rotation of the specified screen.  Returns the current rotation,
   * calls back when it changes.
   */
  public int watchRotation(android.view.IRotationWatcher watcher, int displayId) throws android.os.RemoteException;
  /**
   * Remove a rotation watcher set using watchRotation.
   * @hide
   */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:361:1:361:25")
  public void removeRotationWatcher(android.view.IRotationWatcher watcher) throws android.os.RemoteException;
  /** Registers the listener to the context token and returns the current proposed rotation. */
  public int registerProposedRotationListener(android.os.IBinder contextToken, android.view.IRotationWatcher listener) throws android.os.RemoteException;
  /**
   * Determine the preferred edge of the screen to pin the compact options menu against.
   * 
   * @param displayId Id of the display where the menu window currently resides.
   * @return a Gravity value for the options menu panel.
   * @hide
   */
  public int getPreferredOptionsPanelGravity(int displayId) throws android.os.RemoteException;
  /**
   * Requests to update value of setting key {@link Settings.Secure#DEVICE_STATE_ROTATION_LOCK} to
   * {@link autoRotate} for {@link deviceState}.
   */
  public void setDeviceStateAutoRotateSetting(int deviceState, boolean autoRotate) throws android.os.RemoteException;
  /**
   * Equivalent to calling {@link #freezeDisplayRotation(int, int)} with {@link
   * android.view.Display#DEFAULT_DISPLAY} and given rotation.
   */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:386:1:386:25")
  public void freezeRotation(int rotation, java.lang.String caller) throws android.os.RemoteException;
  /**
   * Equivalent to calling {@link #thawDisplayRotation(int)} with {@link
   * android.view.Display#DEFAULT_DISPLAY}.
   */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:393:1:393:25")
  public void thawRotation(java.lang.String caller) throws android.os.RemoteException;
  /**
   * Equivelant to call {@link #isDisplayRotationFrozen(int)} with {@link
   * android.view.Display#DEFAULT_DISPLAY}.
   */
  public boolean isRotationFrozen() throws android.os.RemoteException;
  /** Sets display rotation to {@link rotation} if auto-rotate is OFF. */
  public void setRotationAtAngleIfAllowed(int rotation, java.lang.String caller) throws android.os.RemoteException;
  /**
   * Lock the display orientation to the specified rotation, or to the current
   * rotation if -1. Sensor input will be ignored until thawRotation() is called.
   * 
   * @param displayId the ID of display which rotation should be frozen.
   * @param rotation one of {@link android.view.Surface#ROTATION_0},
   *        {@link android.view.Surface#ROTATION_90}, {@link android.view.Surface#ROTATION_180},
   *        {@link android.view.Surface#ROTATION_270} or -1 to freeze it to current rotation.
   * @hide
   */
  public void freezeDisplayRotation(int displayId, int rotation, java.lang.String caller) throws android.os.RemoteException;
  /**
   * Release the orientation lock imposed by freezeRotation() on the display.
   * 
   * @param displayId the ID of display which rotation should be thawed.
   * @hide
   */
  public void thawDisplayRotation(int displayId, java.lang.String caller) throws android.os.RemoteException;
  /**
   * Gets whether the rotation is frozen on the display.
   * 
   * @param displayId the ID of display which frozen is needed.
   * @return Whether the rotation is frozen.
   */
  public boolean isDisplayRotationFrozen(int displayId) throws android.os.RemoteException;
  /**  Sets if display rotation is fixed to user specified value for given displayId. */
  public void setFixedToUserRotation(int displayId, int fixedToUserRotation) throws android.os.RemoteException;
  /**  Sets if all requested fixed orientation should be ignored for given displayId. */
  public void setIgnoreOrientationRequest(int displayId, boolean ignoreOrientationRequest) throws android.os.RemoteException;
  /** Screenshot the current wallpaper layer, including the whole screen. */
  public android.graphics.Bitmap screenshotWallpaper() throws android.os.RemoteException;
  /**
   * Mirrors the wallpaper for the given display.
   * 
   * @param displayId ID of the display for the wallpaper.
   * @return A SurfaceControl for the parent of the mirrored wallpaper.
   */
  public android.view.SurfaceControl mirrorWallpaperSurface(int displayId) throws android.os.RemoteException;
  /**
   * Registers a wallpaper visibility listener.
   * @return Current visibility.
   */
  public boolean registerWallpaperVisibilityListener(android.view.IWallpaperVisibilityListener listener, int displayId) throws android.os.RemoteException;
  /** Remove a visibility watcher that was added using registerWallpaperVisibilityListener. */
  public void unregisterWallpaperVisibilityListener(android.view.IWallpaperVisibilityListener listener, int displayId) throws android.os.RemoteException;
  /** Registers a system gesture exclusion listener for a given display. */
  public void registerSystemGestureExclusionListener(android.view.ISystemGestureExclusionListener listener, int displayId) throws android.os.RemoteException;
  /** Unregisters a system gesture exclusion listener for a given display. */
  public void unregisterSystemGestureExclusionListener(android.view.ISystemGestureExclusionListener listener, int displayId) throws android.os.RemoteException;
  /** Called by System UI to notify Window Manager to hide transient bars. */
  public void hideTransientBars(int displayId) throws android.os.RemoteException;
  /** Called by System UI to notify of changes to the visibility of Recents. */
  public void setRecentsVisibility(boolean visible) throws android.os.RemoteException;
  /**
   * Called by System UI to indicate the maximum bounds of the system Privacy Indicator, for the
   * current orientation, whether the indicator is showing or not. Should be an array of length
   * 4, with the bounds for ROTATION_0, 90, 180, and 270, in that order.
   */
  public void updateStaticPrivacyIndicatorBounds(int displayId, android.graphics.Rect[] staticBounds) throws android.os.RemoteException;
  /** Called by System UI to enable or disable haptic feedback on the navigation bar buttons. */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:504:1:504:25")
  @android.annotation.EnforcePermission(android.Manifest.permission.STATUS_BAR)
  public void setNavBarVirtualKeyHapticFeedbackEnabled(boolean enabled) throws android.os.RemoteException;
  /**
   * Device has a software navigation bar (separate from the status bar) on specific display.
   * 
   * @param displayId the id of display to check if there is a software navigation bar.
   */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:512:1:512:25")
  public boolean hasNavigationBar(int displayId) throws android.os.RemoteException;
  /** Lock the device immediately with the specified options (can be null). */
  @android.compat.annotation.UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553L, overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:518:1:518:69")
  public void lockNow(android.os.Bundle options) throws android.os.RemoteException;
  /** Device is in safe mode. */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:524:1:524:25")
  public boolean isSafeModeEnabled() throws android.os.RemoteException;
  /**
   * Clears the frame statistics for a given window.
   * 
   * @param token The window token.
   * @return Whether the frame statistics were cleared.
   */
  public boolean clearWindowContentFrameStats(android.os.IBinder token) throws android.os.RemoteException;
  /**
   * Gets the content frame statistics for a given window.
   * 
   * @param token The window token.
   * @return The frame statistics or null if the window does not exist.
   */
  public android.view.WindowContentFrameStats getWindowContentFrameStats(android.os.IBinder token) throws android.os.RemoteException;
  /** This is a no-op. */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:546:1:546:25")
  public int getDockedStackSide() throws android.os.RemoteException;
  /** Registers a listener that will be called when the pinned task state changes. */
  public void registerPinnedTaskListener(int displayId, android.view.IPinnedTaskListener listener) throws android.os.RemoteException;
  /**
   * Requests Keyboard Shortcuts from the displayed window.
   * 
   * @param receiver The receiver to deliver the results to.
   * @param deviceId The deviceId of KeyEvent by which this request is triggered, or -1 if it's
   *                 not triggered by a KeyEvent.
   * @see #requestImeKeyboardShortcuts(IResultReceiver, int)
   */
  public void requestAppKeyboardShortcuts(com.android.internal.os.IResultReceiver receiver, int deviceId) throws android.os.RemoteException;
  /**
   * Requests Keyboard Shortcuts from currently selected IME.
   * 
   * @param receiver The receiver to deliver the results to.
   * @param deviceId The deviceId of KeyEvent by which this request is triggered, or -1 if it's
   *                 not triggered by a KeyEvent.
   * @see #requestAppKeyboardShortcuts(IResultReceiver, int)
   */
  public void requestImeKeyboardShortcuts(com.android.internal.os.IResultReceiver receiver, int deviceId) throws android.os.RemoteException;
  /** Retrieves the current stable insets from the primary display. */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:577:1:577:25")
  public void getStableInsets(int displayId, android.graphics.Rect outInsets) throws android.os.RemoteException;
  /**
   * Register shortcut key. Shortcut code is packed as:
   * (MetaState << Integer.SIZE) | KeyCode
   * @hide
   */
  public void registerShortcutKey(long shortcutCode, com.android.internal.policy.IShortcutService keySubscriber) throws android.os.RemoteException;
  /** Create an input consumer by name and display id. */
  /* A16 prebuilt NexusLauncher/WallpaperPicker compat: 4-arg out-param createInputConsumer wrapper */
  default public void createInputConsumer(android.os.IBinder token, java.lang.String name, int displayId, android.view.InputChannel inputChannel) throws android.os.RemoteException {
    android.view.InputChannel ch = createInputConsumer(token, name, displayId);
    if (ch != null) {
      if (inputChannel != null) {
        ch.copyTo(inputChannel);
      }
      ch.dispose();
    }
  }
  public android.view.InputChannel createInputConsumer(android.os.IBinder token, java.lang.String name, int displayId) throws android.os.RemoteException;
  /**
   * Destroy an input consumer by token and display id.
   * This method will also dispose the input channels associated with that InputConsumer.
   */
  @android.compat.annotation.UnsupportedAppUsage(overrideSourcePosition="frameworks/base/core/java/android/view/IWindowManager.aidl:596:1:596:25")
  public boolean destroyInputConsumer(android.os.IBinder token, int displayId) throws android.os.RemoteException;
  /** Return the touch region for the current IME window, or an empty region if there is none. */
  @android.annotation.EnforcePermission(android.Manifest.permission.RESTRICTED_VR_ACCESS)
  public android.graphics.Region getCurrentImeTouchRegion() throws android.os.RemoteException;
  /** Registers an IDisplayFoldListener. */
  public void registerDisplayFoldListener(android.view.IDisplayFoldListener listener) throws android.os.RemoteException;
  /** Unregisters an IDisplayFoldListener. */
  public void unregisterDisplayFoldListener(android.view.IDisplayFoldListener listener) throws android.os.RemoteException;
  /**
   * Registers an IDisplayContainerListener, and returns the set of existing display ids. The
   * listener's onDisplayAdded() will not be called for the displays returned.
   */
  public int[] registerDisplayWindowListener(android.view.IDisplayWindowListener listener) throws android.os.RemoteException;
  /** Unregisters an IDisplayContainerListener. */
  public void unregisterDisplayWindowListener(android.view.IDisplayWindowListener listener) throws android.os.RemoteException;
  /** Starts a window trace. */
  public void startWindowTrace() throws android.os.RemoteException;
  /** Stops a window trace. */
  public void stopWindowTrace() throws android.os.RemoteException;
  /** If window tracing is active, saves the window trace to file, otherwise does nothing */
  public void saveWindowTraceToFile() throws android.os.RemoteException;
  /** Returns true if window trace is enabled. */
  public boolean isWindowTraceEnabled() throws android.os.RemoteException;
  /** Starts a transition trace. */
  public void startTransitionTrace() throws android.os.RemoteException;
  /** Stops a transition trace. */
  public void stopTransitionTrace() throws android.os.RemoteException;
  /** Returns true if transition trace is enabled. */
  public boolean isTransitionTraceEnabled() throws android.os.RemoteException;
  /**
   * Gets the windowing mode of the display.
   * 
   * @param displayId The id of the display.
   * @return {@link WindowConfiguration.WindowingMode}
   */
  public int getWindowingMode(int displayId) throws android.os.RemoteException;
  /**
   * Sets the windowing mode of the display.
   * 
   * @param displayId The id of the display.
   * @param mode {@link WindowConfiguration.WindowingMode}
   */
  public void setWindowingMode(int displayId, int mode) throws android.os.RemoteException;
  /**
   * Gets current remove content mode of the display.
   * <p>
   * What actions should be performed with the display's content when it is removed. Default
   * behavior for public displays in this case is to move all activities to the primary display
   * and make it focused. For private display is to destroy all activities.
   * </p>
   * 
   * @param displayId The id of the display.
   * @return The remove content mode of the display.
   * @see WindowManager#REMOVE_CONTENT_MODE_MOVE_TO_PRIMARY
   * @see WindowManager#REMOVE_CONTENT_MODE_DESTROY
   */
  public int getRemoveContentMode(int displayId) throws android.os.RemoteException;
  /**
   * Sets the remove content mode of the display.
   * <p>
   * This mode indicates what actions should be performed with the display's content when it is
   * removed.
   * </p>
   * 
   * @param displayId The id of the display.
   * @param mode Remove content mode.
   * @see WindowManager#REMOVE_CONTENT_MODE_MOVE_TO_PRIMARY
   * @see WindowManager#REMOVE_CONTENT_MODE_DESTROY
   */
  public void setRemoveContentMode(int displayId, int mode) throws android.os.RemoteException;
  /**
   * Indicates that the display should show its content when non-secure keyguard is shown.
   * <p>
   * This flag identifies secondary displays that will continue showing content if keyguard can be
   * dismissed without entering credentials.
   * </p><p>
   * An example of usage is a virtual display which content is displayed on external hardware
   * display that is not visible to the system directly.
   * </p>
   * 
   * @param displayId The id of the display.
   * @return {@code true} if the display should show its content when non-secure keyguard is
   *         shown.
   * @see KeyguardManager#isDeviceSecure()
   * @see KeyguardManager#isDeviceLocked()
   */
  public boolean shouldShowWithInsecureKeyguard(int displayId) throws android.os.RemoteException;
  /**
   * Sets that the display should show its content when non-secure keyguard is shown.
   * 
   * @param displayId The id of the display.
   * @param shouldShow Indicates that the display should show its content when non-secure keyguard
   *                  is shown.
   * @see KeyguardManager#isDeviceSecure()
   * @see KeyguardManager#isDeviceLocked()
   */
  public void setShouldShowWithInsecureKeyguard(int displayId, boolean shouldShow) throws android.os.RemoteException;
  /**
   * Indicates the display should show system decors.
   * <p>
   * System decors include status bar, navigation bar, launcher, and wallpaper.
   * </p>
   * 
   * @param displayId The id of the display.
   * @return {@code true} if the display should show system decors.
   */
  public boolean shouldShowSystemDecors(int displayId) throws android.os.RemoteException;
  /**
   * Indicates that the display is eligible for the desktop mode from WindowManager's perspective.
   * This includes:
   * - The default display;
   * - Any display that is allowed to switch the content mode between extended and mirroring
   * (which means it can dynamically add or remove system decors), and it is now in extended mode
   * (should currently show system decors).
   * <p>
   * System decors include status bar, navigation bar, launcher, and wallpaper.
   * </p>
   * 
   * @param displayId The id of the display.
   * @return {@code true} if the display is eligible for the desktop mode from WindowManager's
   * perspective.
   */
  public boolean isEligibleForDesktopMode(int displayId) throws android.os.RemoteException;
  /**
   * Indicates the policy for how the display should show IME.
   * 
   * @param displayId The id of the display.
   * @return The policy for how the display should show IME.
   * @see KeyguardManager#isDeviceSecure()
   * @see KeyguardManager#isDeviceLocked()
   */
  public int getDisplayImePolicy(int displayId) throws android.os.RemoteException;
  /**
   * Sets the policy for how the display should show IME.
   * 
   * @param displayId The id of the display.
   * @param imePolicy Indicates the policy for how the display should show IME.
   * @see KeyguardManager#isDeviceSecure()
   * @see KeyguardManager#isDeviceLocked()
   */
  public void setDisplayImePolicy(int displayId, int imePolicy) throws android.os.RemoteException;
  /** Called when the expanded state of notification shade is changed. */
  public void onNotificationShadeExpanded(android.os.IBinder token, boolean expanded) throws android.os.RemoteException;
  /**
   * Waits until input information has been sent from WindowManager to native InputManager,
   * optionally waiting for animations to complete.
   * 
   * This is needed for testing since we need to ensure input information has been propagated to
   * native InputManager before proceeding with tests.
   */
  public void syncInputTransactions(boolean waitForAnimations) throws android.os.RemoteException;
  /** Returns whether SurfaceFlinger layer tracing is enabled. */
  public boolean isLayerTracing() throws android.os.RemoteException;
  /** Enables/disables SurfaceFlinger layer tracing. */
  public void setLayerTracing(boolean enabled) throws android.os.RemoteException;
  /**
   * Mirrors a specified display. The root of the mirrored hierarchy will be stored in
   * outSurfaceControl.
   * Requires the ACCESS_SURFACE_FLINGER permission.
   * 
   * @param displayId The id of the display to mirror
   * @param outSurfaceControl The SurfaceControl for the root of the mirrored hierarchy.
   * 
   * @return true if the display was successfully mirrored.
   */
  public boolean mirrorDisplay(int displayId, android.view.SurfaceControl outSurfaceControl) throws android.os.RemoteException;
  /**
   * When in multi-window mode, the provided displayWindowInsetsController will control insets
   * animations.
   */
  @android.annotation.EnforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS)
  public void setDisplayWindowInsetsController(int displayId, android.view.IDisplayWindowInsetsController displayWindowInsetsController) throws android.os.RemoteException;
  /**
   * Called when a remote process updates the requested visibilities of insets on a display window
   * container.
   */
  @android.annotation.EnforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS)
  public void updateDisplayWindowRequestedVisibleTypes(int displayId, int visibleTypes, int mask, android.view.inputmethod.ImeTracker.Token statsToken) throws android.os.RemoteException;
  /** Updates the currently animating insets types of a remote process. */
  @android.annotation.EnforcePermission(android.Manifest.permission.MANAGE_APP_TOKENS)
  public void updateDisplayWindowAnimatingTypes(int displayId, int animatingTypes, android.view.inputmethod.ImeTracker.Token statsToken) throws android.os.RemoteException;
  /** Called to get the expected window insets. */
  public void getWindowInsets(int displayId, android.os.IBinder token, android.view.InsetsState outInsetsState) throws android.os.RemoteException;
  /**
   * Returns a list of {@link android.view.DisplayInfo} for the logical display. This is not
   * guaranteed to include all possible device states. The list items are unique.
   * 
   * If invoked through a package other than a launcher app, returns an empty list.
   * 
   * @param displayId the id of the logical display
   */
  public java.util.List<android.view.DisplayInfo> getPossibleDisplayInfo(int displayId) throws android.os.RemoteException;
  /** Called to show global actions. */
  public void showGlobalActions() throws android.os.RemoteException;
  /**
   * Sets layer tracing flags for SurfaceFlingerTrace.
   * 
   * @param flags see definition in SurfaceTracing.cpp
   */
  public void setLayerTracingFlags(int flags) throws android.os.RemoteException;
  /** Toggle active SurfaceFlinger transaction tracing. */
  public void setActiveTransactionTracing(boolean active) throws android.os.RemoteException;
  /**
   * Forwards a scroll capture request to the appropriate window, if available.
   * 
   * @param displayId the id of the display to target
   * @param behindClient token for a window, used to filter the search to windows behind it, or
   *                     {@code null} to accept a window at any zOrder
   * @param taskId specifies the id of a task the result must belong to, or -1 to ignore task ids
   * @param listener the object to receive the response
   */
  public void requestScrollCapture(int displayId, android.os.IBinder behindClient, int taskId, android.view.IScrollCaptureResponseListener listener) throws android.os.RemoteException;
  /**
   * Dispatches a scroll to top command to the appropriate window on the given display.
   * 
   * @param displayId The ID of the display.
   * @param x The x-coordinate of the command in the display's coordinate space.
   * @param targetTaskId The ID of the task that should receive the event, or -1 to use default
   *                     focus logic.
   */
  @android.annotation.EnforcePermission(android.Manifest.permission.STATUS_BAR_SERVICE)
  public void dispatchScrollToTop(int displayId, int x, int targetTaskId) throws android.os.RemoteException;
  /**
   * Holds the WM lock for the specified amount of milliseconds.
   * Intended for use by the tests that need to imitate lock contention.
   * The token should be obtained by
   * {@link android.content.pm.PackageManager#getHoldLockToken()}.
   */
  public void holdLock(android.os.IBinder token, int durationMs) throws android.os.RemoteException;
  /**
   * Gets an array of support hash algorithms that can be used to generate a DisplayHash. The
   * String value of one algorithm should be used when requesting to generate
   * the DisplayHash.
   * 
   * @return a String array of supported hash algorithms.
   */
  public java.lang.String[] getSupportedDisplayHashAlgorithms() throws android.os.RemoteException;
  /**
   * Validate the DisplayHash was generated by the system. The DisplayHash passed in should be
   * the object generated when calling {@link IWindowSession#generateDisplayHash}
   * 
   * @param DisplayHash The hash to verify that it was generated by the system.
   * @return a {@link VerifiedDisplayHash} if the hash was generated by the system or null
   * if the token cannot be verified.
   */
  public android.view.displayhash.VerifiedDisplayHash verifyDisplayHash(android.view.displayhash.DisplayHash displayHash) throws android.os.RemoteException;
  /**
   * Call to enable or disable the throttling when generating a display hash. This should only be
   * used for testing. Throttling is enabled by default.
   * 
   * Must be called from a process that has {@link android.Manifest.permission#READ_FRAME_BUFFER}
   * permission.
   */
  public void setDisplayHashThrottlingEnabled(boolean enable) throws android.os.RemoteException;
  /**
   * Attaches a {@link android.window.WindowContext} to the DisplayArea specified by {@code type},
   * {@code displayId} and {@code options}.
   * <p>
   * Note that this API should be invoked after calling
   * {@link android.window.WindowTokenClient#attachContext(Context)}
   * </p><p>
   * Generally, this API is used for initializing a {@link android.window.WindowContext}
   * before obtaining a valid {@link com.android.server.wm.WindowToken}. A WindowToken is usually
   * generated when calling {@link android.view.WindowManager#addView(View, LayoutParams)}, or
   * obtained from {@link android.view.WindowManager.LayoutParams#token}.
   * </p><p>
   * In some cases, the WindowToken is passed from the server side because it is managed by the
   * system server. {@link #attachWindowContextToWindowToken(IBinder, IBinder)} could be used in
   * this case to attach the WindowContext to the WindowToken.</p>
   * 
   * @param appThread the process that the window context is on.
   * @param clientToken {@link android.window.WindowContext#getWindowContextToken()
   * the WindowContext's token}
   * @param type Window type of the window context
   * @param displayId The display associated with the window context
   * @param options A bundle used to pass window-related options and choose the right DisplayArea
   * 
   * @return the {@link WindowContextInfo} of the DisplayArea if the WindowContext is attached to
   * the DisplayArea successfully. {@code null}, otherwise.
   */
  public android.window.WindowContextInfo attachWindowContextToDisplayArea(android.app.IApplicationThread appThread, android.os.IBinder clientToken, int type, int displayId, android.os.Bundle options) throws android.os.RemoteException;
  /**
   * Attaches a {@link android.window.WindowContext} to a {@code WindowToken}.
   * <p>
   * This API is used when we hold a valid WindowToken and want to associate with the token and
   * receive its configuration updates.
   * </p><p>
   * Note that this API should be invoked after calling
   * {@link android.window.WindowTokenClient#attachContext(Context)}
   * </p>
   * 
   * @param appThread the process that the window context is on.
   * @param clientToken {@link android.window.WindowContext#getWindowContextToken()
   * the WindowContext's token}
   * @param token the WindowToken to attach
   * 
   * @return the {@link WindowContextInfo} of the WindowToken if the WindowContext is attached to
   * the WindowToken successfully. {@code null}, otherwise.
   * @throws IllegalArgumentException if the {@code clientToken} have not been attached to
   * the server or the WindowContext's type doesn't match WindowToken {@code token}'s type.
   * 
   * @see #attachWindowContextToDisplayArea(IBinder, int, int, Bundle)
   */
  public android.window.WindowContextInfo attachWindowContextToWindowToken(android.app.IApplicationThread appThread, android.os.IBinder clientToken, android.os.IBinder token) throws android.os.RemoteException;
  /**
   * Attaches a {@code clientToken} to associate with DisplayContent.
   * <p>
   * Note that this API should be invoked after calling
   * {@link android.window.WindowTokenClient#attachContext(Context)}
   * </p>
   * 
   * @param appThread the process that the window context is on.
   * @param clientToken {@link android.window.WindowContext#getWindowContextToken()
   * the WindowContext's token}
   * @param displayId The display associated with the window context
   * 
   * @return the {@link WindowContextInfo} of the DisplayContent if the WindowContext is attached
   * to the DisplayContent successfully. {@code null}, otherwise.
   * @throws android.view.WindowManager.InvalidDisplayException if the display ID is invalid
   */
  public android.window.WindowContextInfo attachWindowContextToDisplayContent(android.app.IApplicationThread appThread, android.os.IBinder clientToken, int displayId) throws android.os.RemoteException;
  /**
   * Detaches {@link android.window.WindowContext} from the window manager node it's currently
   * attached to. It is no-op if the WindowContext is not attached to a window manager node.
   * 
   * @param clientToken the window context's token
   */
  public void detachWindowContext(android.os.IBinder clientToken) throws android.os.RemoteException;
  /**
   * Reparents the {@link android.window.WindowContext} to the
   * {@link com.android.server.wm.DisplayArea} on another display.
   * This method also reparent the WindowContext associated WindowToken to another display if
   * necessary.
   * <p>
   * {@code type} and {@code options} must be the same as the previous call of
   * {@link #attachWindowContextToDisplayArea} on the same Context otherwise this will fail
   * silently.
   * 
   * @param appThread the process that the window context is on.
   * @param clientToken the window context's token
   * @param type The window type of the WindowContext
   * @param displayId The new display id this context windows should be parented to
   * @param options Bundle the context was created with
   * 
   * @return True if the operation was successful, False otherwise.
   */
  public boolean reparentWindowContextToDisplayArea(android.app.IApplicationThread appThread, android.os.IBinder clientToken, int displayId) throws android.os.RemoteException;
  /**
   * Registers a listener, which is to be called whenever cross-window blur is enabled/disabled.
   * 
   * @param listener the listener to be registered
   * @return true if cross-window blur is currently enabled; false otherwise
   */
  public boolean registerCrossWindowBlurEnabledListener(android.view.ICrossWindowBlurEnabledListener listener) throws android.os.RemoteException;
  /**
   * Unregisters a listener which was registered with
   * {@link #registerCrossWindowBlurEnabledListener()}.
   * 
   * @param listener the listener to be unregistered
   */
  public void unregisterCrossWindowBlurEnabledListener(android.view.ICrossWindowBlurEnabledListener listener) throws android.os.RemoteException;
  public boolean isTaskSnapshotSupported() throws android.os.RemoteException;
  /**
   * Returns the preferred display ID to show software keyboard.
   * 
   * @see android.window.WindowProviderService#getLaunchedDisplayId
   */
  public int getImeDisplayId() throws android.os.RemoteException;
  /**
   * Control if we should enable task snapshot features on this device.
   * @hide
   */
  public void setTaskSnapshotEnabled(boolean enabled) throws android.os.RemoteException;
  /**
   * Registers the frame rate per second count callback for one given task ID.
   * Each callback can only register for receiving FPS callback for one task id until unregister
   * is called. If there's no task associated with the given task id,
   * {@link IllegalArgumentException} will be thrown. If a task id destroyed after a callback is
   * registered, the registered callback will not be unregistered until
   * {@link unregisterTaskFpsCallback()} is called
   * @param taskId task id of the task.
   * @param callback callback to be registered.
   * 
   * @hide
   */
  public void registerTaskFpsCallback(int taskId, android.window.ITaskFpsCallback callback) throws android.os.RemoteException;
  /**
   * Unregisters the frame rate per second count callback which was registered with
   * {@link #registerTaskFpsCallback(int,TaskFpsCallback)}.
   * 
   * @param callback callback to be unregistered.
   * 
   * @hide
   */
  public void unregisterTaskFpsCallback(android.window.ITaskFpsCallback listener) throws android.os.RemoteException;
  /**
   * Take a snapshot using the same path that's used for Recents. This is used for Testing only.
   * 
   * @param taskId to take the snapshot of
   * 
   * Returns a bitmap of the screenshot or {@code null} if it was unable to screenshot.
   * @hide
   */
  public android.graphics.Bitmap snapshotTaskForRecents(int taskId) throws android.os.RemoteException;
  /**
   * Informs the system whether the recents app is currently behind the system bars. If so,
   * means the recents app can control the SystemUI flags, and vice-versa.
   */
  public void setRecentsAppBehindSystemBars(boolean behindSystemBars) throws android.os.RemoteException;
  /**
   * Gets the background color of the letterbox. Considered invalid if the background has
   * multiple colors {@link #isLetterboxBackgroundMultiColored}. Should be called by SystemUI when
   * computing the letterbox appearance for status bar treatment.
   */
  public int getLetterboxBackgroundColorInArgb() throws android.os.RemoteException;
  /**
   * Whether the outer area of the letterbox has multiple colors (e.g. blurred background).
   * Should be called by SystemUI when computing the letterbox appearance for status bar
   * treatment.
   */
  public boolean isLetterboxBackgroundMultiColored() throws android.os.RemoteException;
  /**
   * Captures the entire display specified by the displayId using the args provided. If the args
   * are null or if the sourceCrop is invalid or null, the entire display bounds will be captured.
   */
  public void captureDisplay(int displayId, android.window.ScreenCaptureInternal.CaptureArgs captureArgs, android.window.ScreenCaptureInternal.ScreenCaptureListener listener) throws android.os.RemoteException;
  /** Implements the ScreenCapture system API. */
  public void screenCapture(android.window.ScreenCapture.ScreenCaptureParams params, android.window.IScreenCaptureCallback callback) throws android.os.RemoteException;
  /**
   * Returns {@code true} if the key will be handled globally and not forwarded to all apps.
   * 
   * @param keyCode the key code to check
   * @return {@code true} if the key will be handled globally.
   */
  public boolean isGlobalKey(int keyCode) throws android.os.RemoteException;
  /**
   * Create or add to a SurfaceSyncGroup in WindowManager. WindowManager maintains some
   * SurfaceSyncGroups to ensure multiple processes can sync with each other without sharing
   * SurfaceControls
   */
  public boolean addToSurfaceSyncGroup(android.os.IBinder syncGroupToken, boolean parentSyncGroupMerge, android.window.ISurfaceSyncGroupCompletedListener completedListener, android.window.AddToSurfaceSyncGroupResult addToSurfaceSyncGroupResult) throws android.os.RemoteException;
  /** Mark a SurfaceSyncGroup stored in WindowManager as ready. */
  public void markSurfaceSyncGroupReady(android.os.IBinder syncGroupToken) throws android.os.RemoteException;
  /**
   * Invoked when a screenshot is taken of the default display to notify registered listeners.
   * 
   * Should be invoked only by SysUI.
   * 
   * @param displayId id of the display screenshot.
   * @return List of ComponentNames corresponding to the activities that were notified.
   */
  public java.util.List<android.content.ComponentName> notifyScreenshotListeners(int displayId) throws android.os.RemoteException;
  /**
   * Replace the content of the displayId with the SurfaceControl passed in. This can be used for
   * tests when creating a VirtualDisplay, but only want to capture specific content and not
   * mirror the entire display.
   */
  @android.annotation.RequiresPermission(android.Manifest.permission.ACCESS_SURFACE_FLINGER)
  public boolean replaceContentOnDisplay(int displayId, android.view.SurfaceControl sc) throws android.os.RemoteException;
  /** Registers a DecorView gesture listener for a given display. */
  @android.annotation.RequiresPermission(android.Manifest.permission.MONITOR_INPUT)
  public void registerDecorViewGestureListener(android.view.IDecorViewGestureListener listener, int displayId) throws android.os.RemoteException;
  /** Unregisters a DecorView gesture listener for a given display. */
  @android.annotation.RequiresPermission(android.Manifest.permission.MONITOR_INPUT)
  public void unregisterDecorViewGestureListener(android.view.IDecorViewGestureListener listener, int displayId) throws android.os.RemoteException;
  public void registerTrustedPresentationListener(android.os.IBinder window, android.window.ITrustedPresentationListener listener, android.window.TrustedPresentationThresholds thresholds, int id) throws android.os.RemoteException;
  public void unregisterTrustedPresentationListener(android.window.ITrustedPresentationListener listener, int id) throws android.os.RemoteException;
  @android.annotation.EnforcePermission(android.Manifest.permission.DETECT_SCREEN_RECORDING)
  public boolean registerScreenRecordingCallback(android.window.IScreenRecordingCallback callback) throws android.os.RemoteException;
  @android.annotation.EnforcePermission(android.Manifest.permission.DETECT_SCREEN_RECORDING)
  public void unregisterScreenRecordingCallback(android.window.IScreenRecordingCallback callback) throws android.os.RemoteException;
  /**
   * Sets the user engagement mode for a specific display.
   * @see android.view.WindowManager#setDisplayEngagementMode
   */
  @android.annotation.EnforcePermission(android.Manifest.permission.MANAGE_DISPLAYS)
  public void setDisplayEngagementMode(int displayId, int engagementModeFlags) throws android.os.RemoteException;
  /**
   * Gets the user engagement mode for a specific display.
   * @see android.view.WindowManager#getDisplayEngagementMode
   */
  public int getDisplayEngagementMode(int displayId) throws android.os.RemoteException;
  /**
   * Registers a callback for display engagement mode changes.
   * @see android.view.WindowManager#registerDisplayEngagementModeCallback
   */
  public void registerDisplayEngagementModeCallback(android.window.IDisplayEngagementModeCallback callback) throws android.os.RemoteException;
  /**
   * Unregisters a callback for display engagement mode changes.
   * @see android.view.WindowManager#unregisterDisplayEngagementModeCallback
   */
  public void unregisterDisplayEngagementModeCallback(android.window.IDisplayEngagementModeCallback callback) throws android.os.RemoteException;
  /**
   * Requests an engagement state.
   * 
   * @param windowToken The IBinder token identifying the window making the request.
   * @param engagementControlFlags A bitmask of requested engagement states.
   *                               Pass 0 to clear all requests.
   */
  public void requestEngagementControlState(android.os.IBinder windowToken, int engagementControlFlags) throws android.os.RemoteException;
  /** Registers a consumer for engagement control requests. */
  @android.annotation.EnforcePermission(android.Manifest.permission.MANAGE_DISPLAYS)
  public void registerEngagementControlRequestConsumer(android.window.IEngagementControlRequestConsumer callback) throws android.os.RemoteException;
  /** Unregisters a previously registered engagement control request consumer. */
  @android.annotation.EnforcePermission(android.Manifest.permission.MANAGE_DISPLAYS)
  public void unregisterEngagementControlRequestConsumer(android.window.IEngagementControlRequestConsumer callback) throws android.os.RemoteException;
  /** Sets the listener to be called back when a cross-window drag and drop operation happens. */
  public void setGlobalDragListener(android.window.IGlobalDragListener listener) throws android.os.RemoteException;
  public boolean transferTouchGesture(android.window.InputTransferToken transferFromToken, android.window.InputTransferToken transferToToken) throws android.os.RemoteException;
  /**
   * Request the application launch keyboard shortcuts the system has defined.
   * 
   * @param deviceId The id of the {@link InputDevice} that will handle the shortcut.
   */
  public android.view.KeyboardShortcutGroup getApplicationLaunchKeyboardShortcuts(int deviceId) throws android.os.RemoteException;
  /** Returns whether the display with {@code displayId} ignores orientation request. */
  public boolean getIgnoreOrientationRequest(int displayId) throws android.os.RemoteException;
}
