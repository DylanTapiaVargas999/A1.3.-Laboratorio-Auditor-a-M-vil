package com.sonymobile.somcmediarouter.provider.dlna;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import com.sonyericsson.music.proxyservice.aidl.MediaPlaybackConstants;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.somcmediarouter.provider.dlna.PollingManager;
import com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice.PlayanywhereServiceCompat;
import com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat;
import com.sonymobile.somcmediarouter.provider.utils.IdCreator;
import com.sonymobile.somcmediarouter.provider.utils.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class DlnaPlayer {
    private static final Uri DUMMY_URI = Uri.parse("dummy://content");
    private static final String TAG = "DlnaPlayer";
    private boolean mBondForPlayAnywherePlayer;
    private boolean mBondForPlayAnywhereService;
    private boolean mBondForPlayerService;
    private BroadcastReceiver mBroadcastReceiver;
    private Context mContext;
    private volatile DlnaPlayerCallback mControllerCallback;
    private String mDlnaPlayerId;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private final IdleState mIdleState;
    private InnerThread mInnerThread;
    private AtomicLong mLastPlaybackPositionUpdatedTime;
    private final OpenedState mOpenedState;
    private final OpeningState mOpeningState;
    private PlayerServiceCompat.Player mPaPlayer;
    private final PlayerServiceCompat.Callbacks mPaPlayerCallbacksCompat;
    private ServiceConnection mPaPlayerCompatConnection;
    private final PlayerServiceCompat.Factory mPaPlayerFactoryCompat;
    private ServiceConnection mPaServiceConnection;
    private final PlayanywhereServiceCompat.Factory mPaServiceFactoryCompat;
    private boolean mPendingCallbackPlaying;
    private String mPendingItemId;
    private final PlayerServiceCompat.Callbacks mPlayerCallbacksCompat;
    private ServiceConnection mPlayerCompatConnection;
    private final PlayerServiceCompat.Factory mPlayerFactoryCompat;
    private final Object mPlayerServiceLock;
    private PollingManager.Callback mPollingCalback;
    private final PollingManager mPollingManager;
    private boolean mRegistered;
    private final ReleasingState mReleasingState;
    private InnerDlnaPlayerState mState;
    private final UriTrackingManager mUriTrackingManager;
    private PlayerServiceCompat.Player mPlayerService = null;
    private boolean mIsReleaseCalled = false;
    private volatile PendingContentsInfo mPendingInfo = null;
    private AtomicBoolean mIsInnerInitialized = new AtomicBoolean(false);
    private AtomicInteger mDlnaPlaybackPosition = new AtomicInteger(-1);
    private AtomicInteger mDlnaDuration = new AtomicInteger(-1);
    private AtomicInteger mDlnaPlayerState = new AtomicInteger(1);
    private boolean mIsOpen = false;
    private boolean mIsSeek = false;
    private AtomicBoolean mIsDuringSetup = new AtomicBoolean(false);
    private AtomicBoolean mIgnoreInvalidPlaybackPosition = new AtomicBoolean(false);
    private final Object mTrackingLock = new Object();

    /* loaded from: classes.dex */
    public interface DlnaPlayerCallback {
        void onPlayerBuffering();

        void onPlayerConnected(String str);

        void onPlayerDisconnected(String str);

        void onPlayerError(String str, int i, Bundle bundle);

        void onPlayerIdled(boolean z, boolean z2);

        void onPlayerOpened(String str);

        void onPlayerPaused();

        void onPlayerPlaying(String str);

        void onPlayerReceivePlaybackInfo();

        void onPlayerReleased();

        void onPlayerSkipped();

        void onPlayerUpdatePosition();

        void onPlayerVolumeUpdate(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class IdleState extends InnerDlnaPlayerState {
        private IdleState() {
            super();
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void open(Uri uri, int i, int i2, boolean z, Bundle bundle) {
            innerOpen(uri, i, i2, z, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class InnerDlnaPlayerState {
        private InnerDlnaPlayerState() {
        }

        private Bundle createDmrInfo(Bundle bundle) {
            if (bundle == null) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaPlayer.TAG, "createDmrInfo() failure : invalid parameter.");
                    return null;
                }
                return null;
            }
            String string = bundle.getString("KEY_DLNA_UDN");
            String string2 = bundle.getString("KEY_DLNA_NAME");
            String string3 = bundle.getString("KEY_DLNA_ICON_URI");
            boolean z = bundle.getBoolean("KEY_DLNA_RESIZE_MODE");
            if (Log.LOG_ENABLE) {
                String str = DlnaPlayer.TAG;
                Log.d(str, "createDmrInfo() create udn : " + string + " name : " + string2 + " icon : " + string3 + " resize mode : " + z);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("com.sonyericsson.dlna.intent.extra.DEVICE_UDN", string);
            bundle2.putString("com.sonyericsson.dlna.intent.extra.DEVICE_FRIENDLY_NAME", string2);
            bundle2.putBoolean("com.sonyericsson.dlna.intent.extra.PERFORMANCE_PREFERRED", z);
            return bundle2;
        }

        protected Bundle convertError(Intent intent) {
            Bundle bundle = new Bundle();
            int intExtra = DlnaPlayer.this.mPlayerCallbacksCompat.getIntExtra(intent, "extra_error_code", -1);
            if (intExtra != -1) {
                bundle.putInt("com.sonymobile.somcmediarouter.provider.dlna.intent.extra.DLNA_ERROR_CODE", intExtra);
            }
            bundle.putString("com.sonymobile.somcmediarouter.provider.dlna.intent.extra.DLNA_ERROR_TITLE", DlnaPlayer.this.mPlayerCallbacksCompat.getStringExtra(intent, "extra_error_title"));
            bundle.putString("com.sonymobile.somcmediarouter.provider.dlna.intent.extra.DLNA_ERROR_MESSAGE", DlnaPlayer.this.mPlayerCallbacksCompat.getStringExtra(intent, "extra_error_message"));
            return bundle;
        }

        protected void innerOpen(Uri uri, int i, int i2, boolean z, Bundle bundle) {
            if (uri == null) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaPlayer.TAG, "innerOpen() failure : Uri is not set.");
                }
                if (DlnaPlayer.this.mControllerCallback != null) {
                    DlnaPlayer.this.mControllerCallback.onPlayerError("open failure : Uri is not set.", 3, null);
                    return;
                }
                return;
            }
            DlnaPlayer.this.mPendingInfo = null;
            synchronized (DlnaPlayer.this.mPlayerServiceLock) {
                try {
                    if (DlnaPlayer.this.mPlayerService == null) {
                        updatePendingInfo(uri, i, i2, z, bundle);
                        return;
                    }
                    Bundle createDmrInfo = createDmrInfo(bundle);
                    if (DlnaPlayer.this.mPaPlayer != null) {
                        try {
                            DlnaPlayer.this.mPaPlayer.setPlayerId(DlnaPlayer.this.mDlnaPlayerId);
                        } catch (RemoteException unused) {
                        }
                    }
                    try {
                        DlnaPlayer.this.saveDlnaPlaybackPosition(i2);
                        if (i2 >= 0) {
                            DlnaPlayer.this.mIgnoreInvalidPlaybackPosition.set(true);
                        }
                        DlnaPlayer.this.mPlayerService.open(uri, i, i2, z, createDmrInfo);
                        DlnaPlayer.this.logOfDlnaPlayerOpen(uri, i, i2, z, createDmrInfo);
                        DlnaPlayer.this.mIsReleaseCalled = false;
                        DlnaPlayer dlnaPlayer = DlnaPlayer.this;
                        dlnaPlayer.updateInnerDlnaPlayerState(dlnaPlayer.mOpeningState);
                    } catch (RemoteException e) {
                        if (Log.LOG_ENABLE) {
                            String str = DlnaPlayer.TAG;
                            Log.d(str, "innerOpen() failure : " + e.getMessage());
                        }
                        if (DlnaPlayer.this.mControllerCallback != null) {
                            DlnaPlayer.this.mControllerCallback.onPlayerError("open failure", 3, null);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        protected void innerRelease() {
            synchronized (DlnaPlayer.this.mPlayerServiceLock) {
                if (DlnaPlayer.this.mPlayerService == null && DlnaPlayer.this.mControllerCallback != null) {
                    DlnaPlayer.this.mControllerCallback.onPlayerReleased();
                }
                try {
                    if (Log.LOG_ENABLE) {
                        Log.d(DlnaPlayer.TAG, "release()");
                    }
                    DlnaPlayer.this.mIsReleaseCalled = true;
                    DlnaPlayer dlnaPlayer = DlnaPlayer.this;
                    dlnaPlayer.updateInnerDlnaPlayerState(dlnaPlayer.mReleasingState);
                    if (DlnaPlayer.this.mPlayerService != null) {
                        DlnaPlayer.this.mPlayerService.release();
                        DlnaPlayer.this.mPollingManager.disableGetPosition();
                        updatePlaybackPosition();
                    }
                } catch (RemoteException e) {
                    if (Log.LOG_ENABLE) {
                        String str = DlnaPlayer.TAG;
                        Log.d(str, "innerRelease() failure : " + e.getMessage());
                    }
                    if (DlnaPlayer.this.mControllerCallback != null) {
                        DlnaPlayer.this.mControllerCallback.onPlayerError("release failure", 3, null);
                    }
                    DlnaPlayer dlnaPlayer2 = DlnaPlayer.this;
                    dlnaPlayer2.updateInnerDlnaPlayerState(dlnaPlayer2.mIdleState);
                }
            }
        }

        protected boolean isTrackingUri(Intent intent) {
            if (intent == null) {
                return true;
            }
            DlnaPlayer.this.mUriTrackingManager.setNotifiedUri(DlnaPlayer.this.mPlayerCallbacksCompat.getStringExtra(intent, "extra_track_uri"));
            return DlnaPlayer.this.mUriTrackingManager.isTracking();
        }

        public void onBuffering(Intent intent) {
            if (isTrackingUri(intent)) {
                if (DlnaPlayer.this.mControllerCallback != null) {
                    DlnaPlayer.this.mControllerCallback.onPlayerBuffering();
                }
            } else if (Log.LOG_ENABLE) {
                Log.d(DlnaPlayer.TAG, "Invalidate BUFFERING of non-tracking URI.");
            }
        }

        public void onError(Intent intent) {
            int i;
            if (DlnaPlayer.this.mControllerCallback != null) {
                int intExtra = DlnaPlayer.this.mPlayerCallbacksCompat.getIntExtra(intent, "extra_error_code", -1);
                if (Log.LOG_ENABLE) {
                    String str = DlnaPlayer.TAG;
                    Log.d(str, "onError() errorCode=" + intExtra);
                }
                if (intExtra == -1) {
                    try {
                        i = DlnaPlayer.this.getMediaItemStatus(PositionGetType.CACHED).getInt("KEY_DLNA_PLAYER_STATE");
                    } catch (RemoteException unused) {
                    }
                    DlnaPlayer.this.mControllerCallback.onPlayerError("DLNA Error", i, convertError(intent));
                }
                i = 3;
                DlnaPlayer.this.mControllerCallback.onPlayerError("DLNA Error", i, convertError(intent));
            }
        }

        public void onIdle(Intent intent) {
            boolean booleanExtra = DlnaPlayer.this.mPlayerCallbacksCompat.getBooleanExtra(intent, "extra_track_completed");
            boolean booleanExtra2 = intent.getBooleanExtra("com.sonyericsson.dlna.playerservice.playercallbacks.EXTRA_IS_NEXT_AVAILABLE", true);
            if (DlnaPlayer.this.mControllerCallback != null) {
                DlnaPlayer.this.mControllerCallback.onPlayerIdled(booleanExtra, booleanExtra2);
            }
        }

        public void onOpened(Intent intent) {
            synchronized (DlnaPlayer.this.mTrackingLock) {
                try {
                    if (!isTrackingUri(intent)) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "Invalidate OPENED of non-tracking URI.");
                        }
                        return;
                    }
                    String notifiedItemId = DlnaPlayer.this.mUriTrackingManager.getNotifiedItemId();
                    updateVolume();
                    updateDuration();
                    if (DlnaPlayer.this.mControllerCallback != null) {
                        DlnaPlayer.this.mControllerCallback.onPlayerOpened(notifiedItemId);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void onPaused(Intent intent) {
            if (isTrackingUri(intent)) {
                if (DlnaPlayer.this.mControllerCallback != null) {
                    DlnaPlayer.this.mControllerCallback.onPlayerPaused();
                }
            } else if (Log.LOG_ENABLE) {
                Log.d(DlnaPlayer.TAG, "Invalidate PAUSED of non-tracking URI.");
            }
        }

        public void onPlaying(Intent intent) {
            synchronized (DlnaPlayer.this.mTrackingLock) {
                try {
                    if (!isTrackingUri(intent)) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "Invalidate PLAYING of non-tracking URI.");
                        }
                    } else if (DlnaPlayer.this.mDlnaDuration.get() < 0) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "Ignore this playing: Invalid dutation value");
                        }
                    } else {
                        String notifiedItemId = DlnaPlayer.this.mUriTrackingManager.getNotifiedItemId();
                        if (DlnaPlayer.this.mControllerCallback != null) {
                            DlnaPlayer.this.mControllerCallback.onPlayerPlaying(notifiedItemId);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void onReleased(Intent intent) {
            resetInnerData();
            if (DlnaPlayer.this.mControllerCallback != null) {
                DlnaPlayer.this.mControllerCallback.onPlayerReleased();
            }
        }

        public void onSkipped(Intent intent) {
            if (isTrackingUri(intent)) {
                if (DlnaPlayer.this.mControllerCallback != null) {
                    DlnaPlayer.this.mControllerCallback.onPlayerSkipped();
                }
            } else if (Log.LOG_ENABLE) {
                Log.d(DlnaPlayer.TAG, "Invalidate SKIPPED of non-tracking URI.");
            }
        }

        public abstract void open(Uri uri, int i, int i2, boolean z, Bundle bundle);

        public void pause() {
        }

        protected void pendingOpen() {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaPlayer.TAG, "pendingOpen()");
            }
            if (DlnaPlayer.this.mPendingInfo != null) {
                DlnaPlayer.this.mIsOpen = true;
                innerOpen(DlnaPlayer.this.mPendingInfo.mUri, DlnaPlayer.this.mPendingInfo.mPlaylistPosition, DlnaPlayer.this.mPendingInfo.mPlaybackPosition, DlnaPlayer.this.mPendingInfo.mStart, DlnaPlayer.this.mPendingInfo.mBundle);
            }
        }

        public void play() {
        }

        public void release() {
        }

        protected void resetInnerData() {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaPlayer.TAG, "resetInnerData()");
            }
            DlnaPlayer.this.mIgnoreInvalidPlaybackPosition.set(false);
            DlnaPlayer.this.saveDlnaPlaybackPosition(-1);
            DlnaPlayer.this.mDlnaDuration.set(-1);
        }

        protected void updateDuration() {
            synchronized (DlnaPlayer.this.mTrackingLock) {
                try {
                    int i = -1;
                    if (!DlnaPlayer.this.mUriTrackingManager.isTracking()) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "updateDuration() failed: Not tracking data.");
                        }
                        DlnaPlayer.this.mDlnaDuration.set(-1);
                        return;
                    }
                    for (int i2 = 300; i2 > 0; i2--) {
                        try {
                            synchronized (DlnaPlayer.this.mPlayerServiceLock) {
                                if (DlnaPlayer.this.mPlayerService == null) {
                                    if (Log.LOG_ENABLE) {
                                        Log.d(DlnaPlayer.TAG, "updateDuration() failed: Invalid player service.");
                                    }
                                    return;
                                }
                                i = DlnaPlayer.this.mPlayerService.getDuration();
                                if (i >= 0) {
                                    break;
                                }
                                SystemClock.sleep(100L);
                            }
                        } catch (RemoteException unused) {
                            if (Log.LOG_ENABLE) {
                                Log.d(DlnaPlayer.TAG, "updateDuration() failed: Internal RemoteException.");
                                return;
                            }
                            return;
                        }
                    }
                    if (Log.LOG_ENABLE) {
                        Log.d(DlnaPlayer.TAG, "updateDuration() success: save duration = " + i);
                    }
                    DlnaPlayer.this.mDlnaDuration.set(i);
                } finally {
                }
            }
        }

        protected void updatePendingInfo(Uri uri, int i, int i2, boolean z, Bundle bundle) {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaPlayer.TAG, "updatePendingInfo()");
            }
            DlnaPlayer.this.mPendingInfo = new PendingContentsInfo(uri, i, i2, z, bundle);
        }

        protected void updatePlaybackPosition() {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaPlayer.TAG, "updatePlaybackPosition()");
            }
            synchronized (DlnaPlayer.this.mPlayerServiceLock) {
                if (DlnaPlayer.this.mPlayerService == null) {
                    return;
                }
                try {
                    if (7 != DlnaPlayer.this.mDlnaPlayerState.get()) {
                        DlnaPlayer dlnaPlayer = DlnaPlayer.this;
                        dlnaPlayer.saveDlnaPlaybackPosition(dlnaPlayer.mPlayerService.getPlaybackPosition());
                    }
                    if (Log.LOG_SEEK_PERFORMANCE_ENABLE && DlnaPlayer.this.mIsSeek) {
                        String str = DlnaPlayer.TAG;
                        Log.d(str, "[PERFORMANCE] after seeking get position = " + DlnaPlayer.this.mDlnaPlaybackPosition.get());
                    }
                    if (DlnaPlayer.this.mControllerCallback != null) {
                        DlnaPlayer.this.mControllerCallback.onPlayerUpdatePosition();
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        protected void updateVolume() {
            int i;
            if (Log.LOG_ENABLE) {
                Log.d(DlnaPlayer.TAG, "updateVolume()");
            }
            synchronized (DlnaPlayer.this.mPlayerServiceLock) {
                try {
                    if (DlnaPlayer.this.mPlayerService == null) {
                        return;
                    }
                    DlnaPlayerCallback dlnaPlayerCallback = DlnaPlayer.this.mControllerCallback;
                    if (dlnaPlayerCallback != null) {
                        try {
                            i = DlnaPlayer.this.mPlayerService.getVolume();
                        } catch (RemoteException unused) {
                            i = -1;
                        }
                        dlnaPlayerCallback.onPlayerVolumeUpdate(i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class InnerThread implements Handler.Callback {
        private InnerThread() {
        }

        private void callbackPendingPlayerPlaying() {
            if (DlnaPlayer.this.mPendingCallbackPlaying) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaPlayer.TAG, "callbackPendingPlayerPlaying");
                }
                if (DlnaPlayer.this.mControllerCallback != null) {
                    DlnaPlayer.this.mControllerCallback.onPlayerPlaying(DlnaPlayer.this.mPendingItemId);
                }
                DlnaPlayer.this.mPendingCallbackPlaying = false;
            }
        }

        private void waitServiceBound() {
            DlnaPlayer.this.setupDlnaPlayer();
            synchronized (this) {
                try {
                    wait(10000L);
                } catch (InterruptedException unused) {
                    if (DlnaPlayer.this.mControllerCallback != null) {
                        DlnaPlayer.this.mControllerCallback.onPlayerError("bind error", 3, null);
                    }
                }
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (Log.LOG_ENABLE) {
                String str = DlnaPlayer.TAG;
                Log.d(str, "handleMessage msg.what : " + message.what);
            }
            int i = message.what;
            if (i == 0) {
                DlnaPlayer.this.mIsInnerInitialized.set(true);
                DlnaPlayer.this.mIsDuringSetup.set(true);
                waitServiceBound();
                DlnaPlayer.this.mIsDuringSetup.set(false);
            } else if (i == 3) {
                Object[] objArr = (Object[]) message.obj;
                DlnaPlayer.this.mState.open((Uri) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Boolean) objArr[3]).booleanValue(), (Bundle) objArr[4]);
            } else if (i == 4) {
                DlnaPlayer.this.mState.play();
            } else if (i == 5) {
                DlnaPlayer.this.mState.pause();
            } else if (i == 10) {
                DlnaPlayer.this.mState.release();
            } else if (i == 11) {
                DlnaPlayer.this.mState.onIdle((Intent) message.obj);
            } else if (i == 12) {
                DlnaPlayer.this.mState.onOpened((Intent) message.obj);
            } else if (i == 13) {
                DlnaPlayer.this.mState.onPlaying((Intent) message.obj);
            } else if (i == 14) {
                DlnaPlayer.this.mState.onPaused((Intent) message.obj);
            } else if (i == 15) {
                DlnaPlayer.this.mState.onSkipped((Intent) message.obj);
            } else if (i == 16) {
                DlnaPlayer.this.mState.onReleased((Intent) message.obj);
            } else if (i == 17) {
                DlnaPlayer.this.mState.onBuffering((Intent) message.obj);
            } else if (i == 18) {
                DlnaPlayer.this.mState.onError((Intent) message.obj);
            } else if (i != 19) {
                if (i == 20) {
                    if (((Boolean) message.obj).booleanValue()) {
                        DlnaPlayer.this.mIgnoreInvalidPlaybackPosition.set(false);
                    }
                    DlnaPlayer.this.mState.updatePlaybackPosition();
                } else if (i != 21) {
                    return false;
                } else {
                    if (DlnaPlayer.this.mControllerCallback != null) {
                        DlnaPlayer.this.mControllerCallback.onPlayerReceivePlaybackInfo();
                    }
                }
                callbackPendingPlayerPlaying();
            } else if (DlnaPlayer.this.mState.equals(DlnaPlayer.this.mReleasingState)) {
                DlnaPlayer.this.mState.pendingOpen();
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    private class OpenedState extends InnerDlnaPlayerState {
        private OpenedState() {
            super();
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void onOpened(Intent intent) {
            if (DlnaPlayer.this.mPaServiceFactoryCompat == null || !DlnaPlayer.this.mPaServiceFactoryCompat.isConnectPlayanywhere()) {
                super.onOpened(intent);
                return;
            }
            DlnaPlayer dlnaPlayer = DlnaPlayer.this;
            dlnaPlayer.updateInnerDlnaPlayerState(dlnaPlayer.mIdleState);
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void onPlaying(Intent intent) {
            synchronized (DlnaPlayer.this.mTrackingLock) {
                try {
                    if (!isTrackingUri(intent)) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "Invalidate PLAYING of non-tracking URI.");
                        }
                        return;
                    }
                    DlnaPlayer dlnaPlayer = DlnaPlayer.this;
                    dlnaPlayer.mPendingItemId = dlnaPlayer.mUriTrackingManager.getNotifiedItemId();
                    DlnaPlayer.this.mPendingCallbackPlaying = true;
                    DlnaPlayer.this.mPollingManager.enableGetPosition();
                    DlnaPlayer.this.mPollingManager.startThread();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void open(Uri uri, int i, int i2, boolean z, Bundle bundle) {
            innerOpen(uri, i, i2, z, bundle);
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void pause() {
            synchronized (DlnaPlayer.this.mPlayerServiceLock) {
                try {
                    if (DlnaPlayer.this.mPlayerService == null) {
                        if (DlnaPlayer.this.mControllerCallback != null) {
                            DlnaPlayer.this.mControllerCallback.onPlayerError("pause failure", 3, null);
                        }
                        return;
                    }
                    try {
                        DlnaPlayer.this.mPlayerService.pause();
                        DlnaPlayer.this.mPollingManager.disableGetPosition();
                        updatePlaybackPosition();
                    } catch (RemoteException unused) {
                        if (DlnaPlayer.this.mControllerCallback != null) {
                            DlnaPlayer.this.mControllerCallback.onPlayerError("pause failure", 3, null);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void play() {
            synchronized (DlnaPlayer.this.mPlayerServiceLock) {
                try {
                    if (DlnaPlayer.this.mPlayerService == null) {
                        if (DlnaPlayer.this.mControllerCallback != null) {
                            DlnaPlayer.this.mControllerCallback.onPlayerError("play failure", 3, null);
                        }
                        return;
                    }
                    try {
                        DlnaPlayer.this.mIsOpen = true;
                        DlnaPlayer.this.mPlayerService.play();
                    } catch (RemoteException unused) {
                        if (DlnaPlayer.this.mControllerCallback != null) {
                            DlnaPlayer.this.mControllerCallback.onPlayerError("play failure", 3, null);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void release() {
            innerRelease();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class OpeningState extends InnerDlnaPlayerState {
        private OpeningState() {
            super();
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void onError(Intent intent) {
            super.onError(intent);
            if (DlnaPlayer.this.mPlayerCallbacksCompat.getIntExtra(intent, "extra_error_code", -1) != -1) {
                DlnaPlayer dlnaPlayer = DlnaPlayer.this;
                dlnaPlayer.updateInnerDlnaPlayerState(dlnaPlayer.mIdleState);
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void onOpened(Intent intent) {
            synchronized (DlnaPlayer.this.mTrackingLock) {
                try {
                    if (!isTrackingUri(intent)) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "Invalidate OPENED of non-tracking URI.");
                        }
                        return;
                    }
                    String notifiedItemId = DlnaPlayer.this.mUriTrackingManager.getNotifiedItemId();
                    updateVolume();
                    updateDuration();
                    DlnaPlayerCallback dlnaPlayerCallback = DlnaPlayer.this.mControllerCallback;
                    if (dlnaPlayerCallback != null) {
                        dlnaPlayerCallback.onPlayerOpened(notifiedItemId);
                    }
                    DlnaPlayer dlnaPlayer = DlnaPlayer.this;
                    dlnaPlayer.updateInnerDlnaPlayerState(dlnaPlayer.mOpenedState);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void open(Uri uri, int i, int i2, boolean z, Bundle bundle) {
            innerOpen(uri, i, i2, z, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class PendingContentsInfo {
        public Bundle mBundle;
        public int mPlaybackPosition;
        public int mPlaylistPosition;
        public boolean mStart;
        public Uri mUri;

        PendingContentsInfo(Uri uri, int i, int i2, boolean z, Bundle bundle) {
            this.mUri = uri;
            this.mPlaylistPosition = i;
            this.mPlaybackPosition = i2;
            this.mStart = z;
            this.mBundle = bundle;
        }
    }

    /* loaded from: classes.dex */
    public enum PositionGetType {
        CACHED,
        CALCULATED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ReleasingState extends InnerDlnaPlayerState {
        private ReleasingState() {
            super();
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void onReleased(Intent intent) {
            resetInnerData();
            if (DlnaPlayer.this.mPendingInfo != null) {
                DlnaPlayer dlnaPlayer = DlnaPlayer.this;
                dlnaPlayer.updateInnerDlnaPlayerState(dlnaPlayer.mIdleState);
                pendingOpen();
                return;
            }
            if (DlnaPlayer.this.mControllerCallback != null) {
                DlnaPlayer.this.mControllerCallback.onPlayerReleased();
            }
            DlnaPlayer dlnaPlayer2 = DlnaPlayer.this;
            dlnaPlayer2.updateInnerDlnaPlayerState(dlnaPlayer2.mIdleState);
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.InnerDlnaPlayerState
        public void open(Uri uri, int i, int i2, boolean z, Bundle bundle) {
            updatePendingInfo(uri, i, i2, z, bundle);
        }
    }

    public DlnaPlayer(Context context) {
        this.mDlnaPlayerId = null;
        IdleState idleState = new IdleState();
        this.mIdleState = idleState;
        this.mOpeningState = new OpeningState();
        this.mOpenedState = new OpenedState();
        this.mReleasingState = new ReleasingState();
        this.mState = idleState;
        this.mInnerThread = new InnerThread();
        this.mHandlerThread = null;
        this.mHandler = null;
        this.mBondForPlayerService = false;
        this.mBondForPlayAnywherePlayer = false;
        this.mBondForPlayAnywhereService = false;
        this.mLastPlaybackPositionUpdatedTime = new AtomicLong(-1L);
        this.mPlayerServiceLock = new Object();
        this.mPendingCallbackPlaying = false;
        this.mPendingItemId = null;
        this.mPlayerCompatConnection = new ServiceConnection() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaPlayer.TAG, "player : onServiceConnected()");
                }
                synchronized (DlnaPlayer.this.mPlayerServiceLock) {
                    try {
                        DlnaPlayer dlnaPlayer = DlnaPlayer.this;
                        dlnaPlayer.mPlayerService = dlnaPlayer.mPlayerFactoryCompat.getPlayer(iBinder);
                        if (DlnaPlayer.this.mPlayerService != null) {
                            try {
                                if (!DlnaPlayer.this.mBondForPlayAnywherePlayer) {
                                    DlnaPlayer.this.mPlayerService.setPlayerId(DlnaPlayer.this.mDlnaPlayerId);
                                    DlnaPlayer.this.mContext.stopService(DlnaPlayer.this.mPaPlayerFactoryCompat.getPlayerServiceIntent());
                                }
                                DlnaPlayer.this.mPlayerService.init();
                            } catch (RemoteException e) {
                                if (Log.LOG_ENABLE) {
                                    Log.e(DlnaPlayer.TAG, e.getMessage());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                DlnaPlayer.this.areServicesBound();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaPlayer.TAG, "player : onServiceDisconnected()");
                }
                synchronized (DlnaPlayer.this.mPlayerServiceLock) {
                    try {
                        if (DlnaPlayer.this.mIsReleaseCalled) {
                            DlnaPlayer.this.mIsReleaseCalled = false;
                        } else {
                            DlnaPlayer.this.dispose();
                            DlnaPlayer.this.setup();
                        }
                        if (DlnaPlayer.this.mControllerCallback != null) {
                            DlnaPlayer.this.mControllerCallback.onPlayerDisconnected(DlnaPlayer.this.mDlnaPlayerId);
                        }
                        DlnaPlayer.this.mPlayerService = null;
                        DlnaPlayer.this.mDlnaPlayerId = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.mPaPlayerCompatConnection = new ServiceConnection() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                boolean z = Log.LOG_ENABLE;
                if (z) {
                    Log.d(DlnaPlayer.TAG, "PA player : onServiceConnected()");
                }
                DlnaPlayer dlnaPlayer = DlnaPlayer.this;
                dlnaPlayer.mPaPlayer = dlnaPlayer.mPaPlayerFactoryCompat.getPlayer(iBinder);
                if (z) {
                    try {
                        Log.d(DlnaPlayer.TAG, "Competition evasion with playanywhere player.");
                    } catch (RemoteException unused) {
                    }
                }
                DlnaPlayer.this.mPaPlayer.setPlayerId(DlnaPlayer.this.mDlnaPlayerId);
                DlnaPlayer.this.mPaPlayer.open(DlnaPlayer.DUMMY_URI, 0, 0, false, null);
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused2) {
                }
                if (DlnaPlayer.this.mBondForPlayerService) {
                    return;
                }
                Intent playerServiceIntent = DlnaPlayer.this.mPlayerFactoryCompat.getPlayerServiceIntent();
                DlnaPlayer.this.mContext.startService(playerServiceIntent);
                DlnaPlayer.this.mContext.bindService(playerServiceIntent, DlnaPlayer.this.mPlayerCompatConnection, 1);
                DlnaPlayer.this.mBondForPlayerService = true;
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaPlayer.TAG, "PA player : onServiceDisconnected()");
                }
                DlnaPlayer.this.mBondForPlayAnywherePlayer = false;
                if (DlnaPlayer.this.mBondForPlayAnywhereService) {
                    DlnaPlayer.this.mContext.unbindService(DlnaPlayer.this.mPaServiceConnection);
                    DlnaPlayer.this.mBondForPlayAnywhereService = false;
                }
                DlnaPlayer.this.mPaPlayer = null;
            }
        };
        this.mPaServiceConnection = new ServiceConnection() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.3
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaPlayer.TAG, "PA service : onServiceConnected()");
                }
                if (DlnaPlayer.this.mPaServiceFactoryCompat.isConnectPlayanywhere(iBinder)) {
                    if (DlnaPlayer.this.mBondForPlayAnywherePlayer) {
                        return;
                    }
                    Intent playerServiceIntent = DlnaPlayer.this.mPaPlayerFactoryCompat.getPlayerServiceIntent();
                    DlnaPlayer.this.mContext.startService(playerServiceIntent);
                    DlnaPlayer.this.mContext.bindService(playerServiceIntent, DlnaPlayer.this.mPaPlayerCompatConnection, 1);
                    DlnaPlayer.this.mBondForPlayAnywherePlayer = true;
                } else if (DlnaPlayer.this.mBondForPlayerService) {
                } else {
                    Intent playerServiceIntent2 = DlnaPlayer.this.mPlayerFactoryCompat.getPlayerServiceIntent();
                    DlnaPlayer.this.mContext.startService(playerServiceIntent2);
                    DlnaPlayer.this.mContext.bindService(playerServiceIntent2, DlnaPlayer.this.mPlayerCompatConnection, 1);
                    DlnaPlayer.this.mBondForPlayerService = true;
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaPlayer.TAG, "PA service : onServiceDisconnected()");
                }
                DlnaPlayer.this.mBondForPlayAnywherePlayer = false;
                if (DlnaPlayer.this.mBondForPlayAnywherePlayer) {
                    if (DlnaPlayer.this.mPaPlayer != null) {
                        try {
                            DlnaPlayer.this.mPaPlayer.release();
                        } catch (RemoteException unused) {
                            if (Log.LOG_ENABLE) {
                                Log.d(DlnaPlayer.TAG, "PA service : release PA player failed");
                            }
                        }
                    }
                    DlnaPlayer.this.mContext.unbindService(DlnaPlayer.this.mPaPlayerCompatConnection);
                    DlnaPlayer.this.mBondForPlayAnywherePlayer = false;
                }
                DlnaPlayer.this.mPaPlayer = null;
            }
        };
        this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.4
            private void handleDlnaPlaybackInfo(Intent intent) {
                if (!DlnaPlayer.this.mIsOpen) {
                    if (Log.LOG_ENABLE) {
                        Log.d(DlnaPlayer.TAG, "handleDlnaPlaybackInfo() failed: Must not handle when there is not an OPEN request");
                    }
                } else if (DlnaPlayer.this.mState.equals(DlnaPlayer.this.mOpeningState)) {
                    if (Log.LOG_ENABLE) {
                        Log.d(DlnaPlayer.TAG, "handleDlnaPlaybackInfo() failed: Ignore this intent when the OPENING state.");
                    }
                } else if (DlnaPlayer.this.mIsSeek) {
                    DlnaPlayer.this.mIsSeek = false;
                    if (Log.LOG_ENABLE) {
                        Log.d(DlnaPlayer.TAG, "handleDlnaPlaybackInfo() failed: Ignore this intent when receiving the first playback info after seek");
                    }
                } else {
                    int intExtra = DlnaPlayer.this.mPlayerCallbacksCompat.getIntExtra(intent, "extra_playback_position_changed", -1);
                    int i = DlnaPlayer.this.mDlnaDuration.get();
                    if (intExtra > i) {
                        if (Log.LOG_ENABLE) {
                            String str = DlnaPlayer.TAG;
                            Log.d(str, "handleDlnaPlaybackInfo() failed: Ignore the position beyond the duration. duration = " + i + " : notice position = " + intExtra);
                            return;
                        }
                        return;
                    }
                    DlnaPlayer.this.mIgnoreInvalidPlaybackPosition.set(false);
                    DlnaPlayer.this.saveDlnaPlaybackPosition(intExtra);
                    if (Log.LOG_ENABLE) {
                        String str2 = DlnaPlayer.TAG;
                        Log.d(str2, "ACTION_PLAYBACK_INFO: position=" + intExtra);
                    }
                    try {
                        DlnaPlayer.this.sendMessage(21, intent);
                    } catch (RemoteException unused) {
                    }
                    DlnaPlayer.this.mPollingManager.restartThread();
                }
            }

            private void handleDlnaPlayerState(final Intent intent) {
                DlnaPlayer dlnaPlayer;
                int i;
                if (!DlnaPlayer.this.mIsOpen) {
                    if (Log.LOG_ENABLE) {
                        Log.d(DlnaPlayer.TAG, "handleDlnaPlayerState() failed: Must not handle when there is not an OPEN request");
                        return;
                    }
                    return;
                }
                try {
                    if (DlnaPlayer.this.mPlayerCallbacksCompat.stateEquals(intent, "state_opened")) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "ACTION_PLAYER_STATE state=STATE_OPENED");
                        }
                        DlnaPlayer.this.updateDlnaPlayerState(4);
                        dlnaPlayer = DlnaPlayer.this;
                        i = 12;
                    } else if (DlnaPlayer.this.mPlayerCallbacksCompat.stateEquals(intent, "state_playing")) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "ACTION_PLAYER_STATE state=STATE_PLAYING");
                        }
                        DlnaPlayer.this.updateDlnaPlayerState(6);
                        dlnaPlayer = DlnaPlayer.this;
                        i = 13;
                    } else if (DlnaPlayer.this.mPlayerCallbacksCompat.stateEquals(intent, "state_released")) {
                        if (DlnaPlayer.this.mHandler == null) {
                            return;
                        }
                        DlnaPlayer.this.mHandler.postDelayed(new Runnable() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.4.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (Log.LOG_ENABLE) {
                                    Log.d(DlnaPlayer.TAG, "ACTION_PLAYER_STATE state=STATE_RELEASED");
                                }
                                DlnaPlayer.this.mIsOpen = false;
                                DlnaPlayer.this.updateDlnaPlayerState(2);
                                try {
                                    DlnaPlayer.this.sendMessage(16, intent);
                                } catch (RemoteException unused) {
                                }
                            }
                        }, 100L);
                        return;
                    } else if (DlnaPlayer.this.mPlayerCallbacksCompat.stateEquals(intent, "state_paused")) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "ACTION_PLAYER_STATE state=STATE_PAUSED");
                        }
                        DlnaPlayer.this.updateDlnaPlayerState(7);
                        dlnaPlayer = DlnaPlayer.this;
                        i = 14;
                    } else if (DlnaPlayer.this.mPlayerCallbacksCompat.stateEquals(intent, "state_error")) {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "ACTION_PLAYER_STATE state=STATE_ERROR");
                        }
                        if (DlnaPlayer.this.mPlayerCallbacksCompat.getIntExtra(intent, "extra_error_code", -1) != -1) {
                            DlnaPlayer.this.updateDlnaPlayerState(3);
                        }
                        dlnaPlayer = DlnaPlayer.this;
                        i = 18;
                    } else if (!DlnaPlayer.this.mPlayerCallbacksCompat.stateEquals(intent, "state_idle")) {
                        return;
                    } else {
                        if (Log.LOG_ENABLE) {
                            Log.d(DlnaPlayer.TAG, "ACTION_PLAYER_STATE state=STATE_IDLE");
                        }
                        DlnaPlayer.this.updateDlnaPlayerState(1);
                        dlnaPlayer = DlnaPlayer.this;
                        i = 11;
                    }
                    dlnaPlayer.sendMessage(i, intent);
                } catch (RemoteException unused) {
                }
            }

            private boolean isPlayanywhereReleased(final Intent intent) {
                String stringExtra;
                if (DlnaPlayer.this.mPaPlayerCallbacksCompat.getAction("action_player_state").equals(intent.getAction()) && (stringExtra = DlnaPlayer.this.mPaPlayerCallbacksCompat.getStringExtra(intent, "extra_player_id")) != null && stringExtra.equals(DlnaPlayer.this.mDlnaPlayerId) && DlnaPlayer.this.mPaPlayerCallbacksCompat.stateEquals(intent, "state_released") && DlnaPlayer.this.mHandler != null) {
                    DlnaPlayer.this.mHandler.postDelayed(new Runnable() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DlnaPlayer.this.mIsOpen = false;
                            DlnaPlayer.this.updateDlnaPlayerState(2);
                            try {
                                DlnaPlayer.this.sendMessage(16, intent);
                            } catch (RemoteException unused) {
                            }
                        }
                    }, 100L);
                    return true;
                }
                return false;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                boolean z = Log.LOG_ENABLE;
                if (z) {
                    String str = DlnaPlayer.TAG;
                    Log.d(str, "onReceive action : " + intent.getAction());
                }
                if (isPlayanywhereReleased(intent)) {
                    if (z) {
                        Log.d(DlnaPlayer.TAG, "Do not handle notice of released playanywhere player.");
                        return;
                    }
                    return;
                }
                String stringExtra = DlnaPlayer.this.mPlayerCallbacksCompat.getStringExtra(intent, "extra_player_id");
                if (stringExtra == null) {
                    if (z) {
                        Log.d(DlnaPlayer.TAG, "onReceive: player id is not set.");
                        return;
                    }
                    return;
                }
                if (z) {
                    String str2 = DlnaPlayer.TAG;
                    Log.d(str2, "onReceive: player id = " + stringExtra);
                }
                if ("action_player_state".equals(DlnaPlayer.this.mPlayerCallbacksCompat.getAction(intent))) {
                    handleDlnaPlayerState(intent);
                } else if ("action_playback_info".equals(DlnaPlayer.this.mPlayerCallbacksCompat.getAction(intent))) {
                    handleDlnaPlaybackInfo(intent);
                }
            }
        };
        this.mPollingCalback = new PollingManager.Callback() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.5
            @Override // com.sonymobile.somcmediarouter.provider.dlna.PollingManager.Callback
            public void requestUpdatePosition(boolean z) {
                if (Log.LOG_ENABLE) {
                    String str = DlnaPlayer.TAG;
                    Log.d(str, "requestUpdatePosition() isUpdate: " + z);
                }
                try {
                    DlnaPlayer.this.sendMessage(20, Boolean.valueOf(z));
                } catch (RemoteException unused) {
                }
            }
        };
        this.mContext = context;
        this.mDlnaPlayerId = IdCreator.createDlnaPlayerId();
        PlayerServiceCompat.Factory factory = PlayerServiceCompat.getFactory(context);
        this.mPlayerFactoryCompat = factory;
        PlayerServiceCompat.Factory factory2 = PlayerServiceCompat.getFactory(context, 1);
        this.mPaPlayerFactoryCompat = factory2;
        if (factory == null) {
            this.mPlayerCallbacksCompat = null;
        } else {
            this.mPlayerCallbacksCompat = factory.getCallbacks();
        }
        this.mPaPlayerCallbacksCompat = factory2 != null ? factory2.getCallbacks() : null;
        this.mPaServiceFactoryCompat = PlayanywhereServiceCompat.getFactory(context);
        this.mPollingManager = new PollingManager(this.mPollingCalback);
        this.mUriTrackingManager = new UriTrackingManager(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void areServicesBound() {
        int i;
        synchronized (this.mPlayerServiceLock) {
            try {
                if (this.mPlayerService == null) {
                    if (Log.LOG_ENABLE) {
                        Log.d(TAG, "areServicesBound() failure: no service bound yet.");
                    }
                    return;
                }
                boolean z = Log.LOG_ENABLE;
                if (z) {
                    Log.d(TAG, "areServicesBound()");
                }
                synchronized (this.mInnerThread) {
                    this.mInnerThread.notifyAll();
                }
                if (this.mControllerCallback == null) {
                    if (z) {
                        Log.d(TAG, "areServicesBound() failure: invalid callback.");
                    }
                    return;
                }
                try {
                    i = this.mPlayerService.getVolume();
                } catch (RemoteException e) {
                    if (Log.LOG_ENABLE) {
                        String str = TAG;
                        Log.d(str, "getVolume failure: " + e.getMessage());
                    }
                    i = -1;
                }
                this.mControllerCallback.onPlayerConnected(this.mDlnaPlayerId);
                this.mControllerCallback.onPlayerVolumeUpdate(i);
                if (this.mPendingInfo != null) {
                    try {
                        sendMessage(19);
                    } catch (RemoteException unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int calculateDlnaPlaybackPosition() {
        int i = this.mDlnaPlaybackPosition.get();
        if (i < 0) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "calculateDlnaPlaybackPosition() Position is not saved.");
            }
            return i;
        } else if (6 != this.mDlnaPlayerState.get()) {
            if (Log.LOG_ENABLE) {
                String str = TAG;
                Log.d(str, "calculateDlnaPlaybackPosition() State other than PLAYING. return[" + i + "]");
            }
            this.mLastPlaybackPositionUpdatedTime.set(-1L);
            return i;
        } else {
            long j = this.mLastPlaybackPositionUpdatedTime.get();
            long uptimeMillis = SystemClock.uptimeMillis();
            int i2 = (j < 0 || uptimeMillis < 0) ? -1 : (int) (uptimeMillis - j);
            boolean z = Log.LOG_ENABLE;
            if (z) {
                String str2 = TAG;
                Log.d(str2, "calculateDlnaPlaybackPosition() Calculation parameters position = " + i + " | last time = " + j + " | now time = " + uptimeMillis);
            }
            if (i2 > 0) {
                i += i2;
            }
            if (z) {
                String str3 = TAG;
                Log.d(str3, "calculateDlnaPlaybackPosition() return[" + i + "]");
            }
            return i;
        }
    }

    private void disposeDlnaPlayer() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "disposeDlnaPlayer()");
        }
        synchronized (this.mPlayerServiceLock) {
            PlayerServiceCompat.Player player = this.mPlayerService;
            if (player != null) {
                try {
                    player.release();
                } catch (RemoteException unused) {
                }
                this.mPlayerService = null;
            }
        }
        PlayerServiceCompat.Player player2 = this.mPaPlayer;
        if (player2 != null) {
            try {
                player2.release();
            } catch (RemoteException unused2) {
            }
            this.mPaPlayer = null;
        }
        if (this.mBondForPlayAnywhereService) {
            this.mContext.unbindService(this.mPaServiceConnection);
            this.mBondForPlayAnywhereService = false;
        }
        if (this.mBondForPlayAnywherePlayer) {
            this.mContext.unbindService(this.mPaPlayerCompatConnection);
            this.mBondForPlayAnywherePlayer = false;
        }
        if (this.mBondForPlayerService) {
            Intent playerServiceIntent = this.mPlayerFactoryCompat.getPlayerServiceIntent();
            this.mContext.unbindService(this.mPlayerCompatConnection);
            this.mContext.stopService(playerServiceIntent);
            this.mBondForPlayerService = false;
        }
        if (this.mRegistered) {
            this.mContext.unregisterReceiver(this.mBroadcastReceiver);
            this.mRegistered = false;
        }
    }

    private void finishThread() {
        if (this.mHandlerThread != null) {
            if (Log.LOG_ENABLE) {
                String str = TAG;
                Log.d(str, "finishThread() thread name : " + this.mHandlerThread.getName());
            }
            this.mHandler.getLooper().quit();
            this.mHandlerThread = null;
            this.mHandler = null;
        }
    }

    private int getPlaybackPosition(PositionGetType positionGetType) {
        int calculateDlnaPlaybackPosition = PositionGetType.CACHED.equals(positionGetType) ? this.mDlnaPlaybackPosition.get() : PositionGetType.CALCULATED.equals(positionGetType) ? calculateDlnaPlaybackPosition() : -1;
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "getPlaybackPosition() type:" + positionGetType + " | position = " + calculateDlnaPlaybackPosition);
        }
        return calculateDlnaPlaybackPosition;
    }

    private void innerDispose() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "innerDispose()");
        }
        if (this.mIsInnerInitialized.get()) {
            disposeDlnaPlayer();
            this.mIsInnerInitialized.set(false);
        }
        synchronized (this.mTrackingLock) {
            this.mUriTrackingManager.clear();
        }
    }

    private void innerInit() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "innerInit()");
        }
        if (!this.mIsInnerInitialized.get()) {
            updateInnerDlnaPlayerState(this.mIdleState);
            try {
                sendMessage(0);
            } catch (RemoteException unused) {
            }
        }
        synchronized (this.mTrackingLock) {
            this.mUriTrackingManager.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logOfDlnaPlayerOpen(Uri uri, int i, int i2, boolean z, Bundle bundle) {
        if (Log.LOG_ENABLE) {
            StringBuilder sb = new StringBuilder();
            String str = TAG;
            sb.append(str);
            sb.append(" Open detailed log");
            Log.d(sb.toString(), "============================================================");
            Log.d(str + " Open detailed log", " uri              : " + uri);
            Log.d(str + " Open detailed log", " playlistPosition : " + i);
            Log.d(str + " Open detailed log", " playbackPosition : " + i2);
            Log.d(str + " Open detailed log", " autoStart        : " + z);
            Log.d(str + " Open detailed log", " data             : " + bundle);
            Log.d(str + " Open detailed log", "============================================================");
        }
    }

    private void logOfRequest(String str) {
        if (Log.LOG_ENABLE) {
            StringBuilder sb = new StringBuilder();
            String str2 = TAG;
            sb.append(str2);
            sb.append(" Player request log");
            Log.d(sb.toString(), "============================================================");
            Log.d(str2 + " Player request log", " Request command [" + str + "]");
            Log.d(str2 + " Player request log", " player id  : " + this.mDlnaPlayerId);
            Log.d(str2 + " Player request log", " state      : " + this.mState.getClass().getSimpleName());
            Log.d(str2 + " Player request log", "============================================================");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveDlnaPlaybackPosition(int i) {
        if (i > this.mDlnaPlaybackPosition.get()) {
            this.mIgnoreInvalidPlaybackPosition.set(false);
        }
        if (!this.mIgnoreInvalidPlaybackPosition.get()) {
            if (Log.LOG_ENABLE) {
                String str = TAG;
                Log.d(str, "Saving DLNA position to local. position = " + i);
            }
            this.mDlnaPlaybackPosition.set(i);
            this.mLastPlaybackPositionUpdatedTime.set(i < 0 ? -1L : SystemClock.uptimeMillis());
        } else if (Log.LOG_ENABLE) {
            String str2 = TAG;
            Log.d(str2, "Saving DLNA position of local has been suppressed. input position = " + i + " now position = " + this.mDlnaPlaybackPosition.get());
        }
    }

    private void sendMessage(int i) {
        sendMessage(i, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage(int i, Object obj) {
        if (this.mHandler == null) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "sendMessage() failure : handler is null. (cancel sendMessage)");
            }
            throw new RemoteException("handler is null!");
        }
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "sendMessage() what : " + i + " obj : " + obj);
        }
        this.mHandler.obtainMessage(i, obj).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupDlnaPlayer() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "setupDlnaPlayer()");
        }
        if (!this.mRegistered) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(this.mPlayerCallbacksCompat.getAction("action_player_state"));
            intentFilter.addAction(this.mPlayerCallbacksCompat.getAction("action_playback_info"));
            intentFilter.addAction(this.mPaPlayerCallbacksCompat.getAction("action_player_state"));
            this.mContext.registerReceiver(this.mBroadcastReceiver, intentFilter);
            this.mRegistered = true;
        }
        PlayanywhereServiceCompat.Factory factory = this.mPaServiceFactoryCompat;
        if (factory != null && this.mPaPlayerFactoryCompat != null) {
            this.mContext.bindService(factory.getPlayanywhereServiceIntent(), this.mPaServiceConnection, 1);
            this.mBondForPlayAnywhereService = true;
        } else if (this.mBondForPlayerService) {
        } else {
            Intent playerServiceIntent = this.mPlayerFactoryCompat.getPlayerServiceIntent();
            this.mContext.startService(playerServiceIntent);
            this.mContext.bindService(playerServiceIntent, this.mPlayerCompatConnection, 1);
            this.mBondForPlayerService = true;
        }
    }

    private void startThread() {
        HandlerThread handlerThread = new HandlerThread("DlnaPlayerThread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        Looper looper = this.mHandlerThread.getLooper();
        if (looper != null) {
            synchronized (this.mInnerThread) {
                this.mHandler = new Handler(looper, this.mInnerThread);
            }
        }
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "startThread() thread name : " + this.mHandlerThread.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDlnaPlayerState(int i) {
        int andSet = this.mDlnaPlayerState.getAndSet(i);
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "player state changed: [" + PlayerServiceCompat.States.valueOf(andSet) + " -> " + PlayerServiceCompat.States.valueOf(i) + "]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateInnerDlnaPlayerState(InnerDlnaPlayerState innerDlnaPlayerState) {
        InnerDlnaPlayerState innerDlnaPlayerState2 = this.mState;
        this.mState = innerDlnaPlayerState;
        if (Log.LOG_ENABLE) {
            String simpleName = innerDlnaPlayerState2 != null ? innerDlnaPlayerState2.getClass().getSimpleName() : null;
            String simpleName2 = innerDlnaPlayerState2 != null ? innerDlnaPlayerState.getClass().getSimpleName() : null;
            String str = TAG;
            Log.d(str, "inner player state changed: [" + simpleName + " -> " + simpleName2 + "]");
        }
    }

    public void dispose() {
        boolean z = Log.LOG_ENABLE;
        if (z) {
            Log.d(TAG, "dispose() <in>");
        }
        this.mControllerCallback = null;
        finishThread();
        innerDispose();
        this.mPollingManager.stopThread();
        if (z) {
            Log.d(TAG, "dispose() <out>");
        }
    }

    public Bundle getMediaItemStatus(PositionGetType positionGetType) {
        int i;
        synchronized (this.mPlayerServiceLock) {
            try {
                if (this.mPlayerService == null && !this.mIsDuringSetup.get()) {
                    throw new RemoteException("is not instance of player service.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.mIsDuringSetup.get()) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "DlnaPlayer setup has not been completed.");
            }
            i = 1;
        } else {
            i = this.mDlnaPlayerState.get();
        }
        int playbackPosition = getPlaybackPosition(positionGetType);
        int i2 = this.mDlnaDuration.get();
        if (i == 1 && playbackPosition >= i2 && this.mState.equals(this.mOpeningState)) {
            playbackPosition = this.mDlnaPlaybackPosition.get();
        }
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_DLNA_PLAYER_STATE", i);
        bundle.putInt("KEY_DLNA_POSITION", playbackPosition);
        bundle.putInt("KEY_DLNA_DURATION", i2);
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "getMediaItemStatus() PlayerID:" + this.mDlnaPlayerId + " State:" + i + " Position:" + playbackPosition + " Duration:" + i2);
        }
        return bundle;
    }

    public int getVolume() {
        int volume;
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "getVolume()");
        }
        synchronized (this.mPlayerServiceLock) {
            try {
                PlayerServiceCompat.Player player = this.mPlayerService;
                if (player == null) {
                    throw new RemoteException("is not instance of player service.");
                }
                volume = player.getVolume();
            } catch (Throwable th) {
                throw th;
            }
        }
        return volume;
    }

    public void open(Uri uri, int i, int i2, boolean z, String str, Bundle bundle, String str2) {
        updateDlnaPlayerState(1);
        this.mIsOpen = true;
        this.mDlnaDuration.set(-1);
        this.mIsSeek = false;
        this.mPollingManager.cancelUpdateForOnShot();
        synchronized (this.mTrackingLock) {
            this.mUriTrackingManager.save(str, uri.toString(), str2);
        }
        Object[] objArr = {uri, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), bundle};
        if (Log.LOG_ENABLE) {
            logOfRequest(GoogleAnalyticsConstants.Actions.OPEN);
        }
        sendMessage(3, objArr);
    }

    public void pause() {
        if (Log.LOG_ENABLE) {
            logOfRequest(MediaPlaybackConstants.CMDPAUSE);
        }
        this.mIsSeek = false;
        this.mPollingManager.cancelUpdateForOnShot();
        sendMessage(5);
    }

    public void play() {
        if (Log.LOG_ENABLE) {
            logOfRequest("play");
        }
        sendMessage(4);
    }

    public void release() {
        if (Log.LOG_ENABLE) {
            logOfRequest("release");
        }
        sendMessage(10);
    }

    public void setControllerCallback(DlnaPlayerCallback dlnaPlayerCallback) {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "setControllerCallback()");
        }
        this.mControllerCallback = dlnaPlayerCallback;
    }

    public void setPlaybackPosition(int i) {
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "setPlaybackPosition() setPosition : " + i);
        }
        synchronized (this.mPlayerServiceLock) {
            try {
                PlayerServiceCompat.Player player = this.mPlayerService;
                if (player == null) {
                    throw new RemoteException("is not instance of player service.");
                }
                player.setPlaybackPosition(i);
                if (Log.LOG_SEEK_PERFORMANCE_ENABLE) {
                    String str2 = TAG;
                    Log.d(str2, "[PERFORMANCE] start seeking set position = " + i);
                }
                this.mIgnoreInvalidPlaybackPosition.set(false);
                saveDlnaPlaybackPosition(i);
                if (6 == this.mDlnaPlayerState.get()) {
                    this.mIsSeek = true;
                    this.mPollingManager.requestUpdateForOnShot();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setVolume(int i) {
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "setVolume() set volume : " + i);
        }
        synchronized (this.mPlayerServiceLock) {
            try {
                PlayerServiceCompat.Player player = this.mPlayerService;
                if (player == null) {
                    throw new RemoteException("is not instance of player service.");
                }
                player.setVolume(i);
                if (this.mControllerCallback != null) {
                    this.mControllerCallback.onPlayerVolumeUpdate(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setup() {
        if (this.mHandlerThread != null) {
            return;
        }
        boolean z = Log.LOG_ENABLE;
        if (z) {
            Log.d(TAG, "setup() <in>");
        }
        startThread();
        innerInit();
        this.mPollingManager.createThread();
        this.mPollingManager.disableGetPosition();
        if (z) {
            Log.d(TAG, "setup() <out>");
        }
    }
}
