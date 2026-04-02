package com.sonymobile.somcmediarouter.provider.dlna;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.mediarouter.media.MediaItemStatus;
import androidx.mediarouter.media.MediaRouteProvider;
import androidx.mediarouter.media.MediaRouter;
import androidx.mediarouter.media.MediaSessionStatus;
import com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer;
import com.sonymobile.somcmediarouter.provider.utils.IdCreator;
import com.sonymobile.somcmediarouter.provider.utils.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class DlnaMediaRouteController extends MediaRouteProvider.RouteController {
    private static final String TAG = "DlnaMediaRouteController";
    private Context mContext;
    private MediaItemStatus mCurrentItemStatus;
    private PendingIntent mItemReceiver;
    private MediaItemStatus mOldItemStatus;
    private DlnaPlayer mPlayer;
    private ProviderCallback mProviderCallback;
    private String mRouteId;
    private Bundle mSelectedDlnaData;
    private final Object mItemStatusLock = new Object();
    private AtomicInteger mCurrentVolume = new AtomicInteger(-1);
    private AtomicBoolean mSeeking = new AtomicBoolean(false);
    private DlnaPlayer.DlnaPlayerCallback mControllerCallback = new DlnaPlayer.DlnaPlayerCallback() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteController.1
        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerBuffering() {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaMediaRouteController.TAG, "onPlayerBuffering()");
            }
            DlnaMediaRouteController.this.handleItemStatusChange(3, null, null);
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerConnected(String str) {
            if (Log.LOG_ENABLE) {
                String str2 = DlnaMediaRouteController.TAG;
                Log.d(str2, "onPlayerConnected() player id : " + str);
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerDisconnected(String str) {
            if (Log.LOG_ENABLE) {
                String str2 = DlnaMediaRouteController.TAG;
                Log.d(str2, "onPlayerDisconnected() player id : " + str);
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerError(String str, int i, Bundle bundle) {
            if (Log.LOG_ENABLE) {
                String str2 = DlnaMediaRouteController.TAG;
                Log.d(str2, "onPlayerError() message:" + str);
            }
            DlnaMediaRouteController.this.mProviderCallback.onUpdateDmrList();
            DlnaMediaRouteController dlnaMediaRouteController = DlnaMediaRouteController.this;
            dlnaMediaRouteController.handleItemStatusChange(dlnaMediaRouteController.convertPlaybackState(i), bundle, null);
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerIdled(boolean z, boolean z2) {
            if (Log.LOG_ENABLE) {
                String str = DlnaMediaRouteController.TAG;
                Log.d(str, "onPlayerIdled() isCompleted = " + z + ", isNextAvailable = " + z2);
            }
            if (z) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("com.sonymobile.somcmediarouter.provider.dlna.intent.extra.DLNA_IS_NEXT_AVAILABLE", z2);
                DlnaMediaRouteController.this.handleItemStatusChange(4, bundle, null);
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerOpened(String str) {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaMediaRouteController.TAG, "onPlayerOpened()");
            }
            DlnaMediaRouteController.this.mSeeking.set(false);
            DlnaMediaRouteController.this.handleItemStatusChange(3, null, str);
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerPaused() {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaMediaRouteController.TAG, "onPlayerPaused()");
            }
            DlnaMediaRouteController.this.handleItemStatusChange(2, null, null);
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerPlaying(String str) {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaMediaRouteController.TAG, "onPlayerPlaying()");
            }
            DlnaMediaRouteController.this.mSeeking.set(false);
            DlnaMediaRouteController.this.handleItemStatusChange(1, null, str);
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerReceivePlaybackInfo() {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaMediaRouteController.TAG, "onPlayerReceivePlaybackInfo()");
            }
            if (DlnaMediaRouteController.this.mSeeking.getAndSet(false)) {
                DlnaMediaRouteController dlnaMediaRouteController = DlnaMediaRouteController.this;
                dlnaMediaRouteController.handleItemStatusChange(dlnaMediaRouteController.mOldItemStatus.getPlaybackState(), DlnaMediaRouteController.this.mOldItemStatus.getExtras(), null);
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerReleased() {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaMediaRouteController.TAG, "onPlayerReleased()");
            }
            DlnaMediaRouteController.this.handleItemStatusChange(5, null, null);
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerSkipped() {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaMediaRouteController.TAG, "onPlayerSkipped()");
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerUpdatePosition() {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaMediaRouteController.TAG, "onPlayerUpdatePosition()");
            }
            if (DlnaMediaRouteController.this.mSeeking.getAndSet(false)) {
                DlnaMediaRouteController dlnaMediaRouteController = DlnaMediaRouteController.this;
                dlnaMediaRouteController.handleItemStatusChange(dlnaMediaRouteController.mOldItemStatus.getPlaybackState(), DlnaMediaRouteController.this.mOldItemStatus.getExtras(), null);
            }
        }

        @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaPlayer.DlnaPlayerCallback
        public void onPlayerVolumeUpdate(int i) {
            int andSet = DlnaMediaRouteController.this.mCurrentVolume.getAndSet(i);
            if (Log.LOG_ENABLE) {
                String str = DlnaMediaRouteController.TAG;
                Log.d(str, "onPlayerVolumeUpdate() change volume : " + andSet + " -> " + i);
            }
            if (DlnaMediaRouteController.this.mProviderCallback != null) {
                DlnaMediaRouteController.this.mProviderCallback.onVolumeChanged(DlnaMediaRouteController.this.mRouteId, i);
            }
        }
    };
    private Handler mHandler = null;
    private HandlerThread mHandlerThread = null;
    private DlnaControllerHandler mThread = new DlnaControllerHandler();
    private Object mHandlerLock = new Object();
    private String mSessionId = null;
    private String mItemId = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class DlnaControllerHandler implements Handler.Callback {
        private DlnaControllerHandler() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                Object[] objArr = (Object[]) message.obj;
                Intent intent = (Intent) objArr[0];
                MediaRouter.ControlRequestCallback controlRequestCallback = (MediaRouter.ControlRequestCallback) objArr[1];
                String action = intent != null ? intent.getAction() : null;
                if (Log.LOG_ENABLE) {
                    String str = DlnaMediaRouteController.TAG;
                    Log.d(str, "handleMessage() action:" + action);
                }
                if (action == null || action.isEmpty()) {
                    return true;
                }
                if (action.equals("android.media.intent.action.PLAY")) {
                    DlnaMediaRouteController.this.handlePlay(intent, controlRequestCallback);
                } else if (action.equals("android.media.intent.action.SEEK")) {
                    DlnaMediaRouteController.this.handleSeek(intent, controlRequestCallback);
                } else if (action.equals("android.media.intent.action.GET_STATUS")) {
                    DlnaMediaRouteController.this.handleGetStatus(intent, controlRequestCallback);
                } else if (action.equals("android.media.intent.action.PAUSE")) {
                    DlnaMediaRouteController.this.handlePause(intent, controlRequestCallback);
                } else if (action.equals("android.media.intent.action.RESUME")) {
                    DlnaMediaRouteController.this.handleResume(intent, controlRequestCallback);
                } else if (action.equals("android.media.intent.action.STOP")) {
                    DlnaMediaRouteController.this.handleStop(intent, controlRequestCallback);
                }
            } else if (i == 1) {
                DlnaMediaRouteController.this.handleSetVolume(message.arg1);
            } else if (i == 2) {
                DlnaMediaRouteController.this.handleUpdateVolume(message.arg1);
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface ProviderCallback {
        void onClearRouteId();

        void onUpdateDmrList();

        void onVolumeChanged(String str, int i);
    }

    public DlnaMediaRouteController(Context context, String str, Bundle bundle, ProviderCallback providerCallback) {
        this.mOldItemStatus = null;
        this.mCurrentItemStatus = null;
        this.mProviderCallback = null;
        this.mContext = context;
        this.mRouteId = str;
        this.mSelectedDlnaData = bundle;
        this.mOldItemStatus = null;
        this.mCurrentItemStatus = null;
        this.mProviderCallback = providerCallback;
        DlnaPlayer dlnaPlayer = new DlnaPlayer(this.mContext);
        this.mPlayer = dlnaPlayer;
        dlnaPlayer.setControllerCallback(this.mControllerCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int convertPlaybackState(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 5;
        }
        if (i != 3) {
            if (i == 4) {
                return 3;
            }
            if (i == 5 || i == 6) {
                return 1;
            }
            if (i == 7) {
                return 2;
            }
        }
        return 7;
    }

    private String convertStateToString(int i) {
        return i == 0 ? "pending" : i == 3 ? "buffering" : i == 1 ? "playing" : i == 2 ? "paused" : i == 4 ? "finished" : i == 5 ? "canceled" : i == 6 ? "invalidated" : i == 7 ? "error" : Integer.toString(i);
    }

    private Bundle createDefalutResultBundle(MediaItemStatus mediaItemStatus) {
        Bundle bundle = new Bundle();
        bundle.putString("android.media.intent.extra.SESSION_ID", this.mSessionId);
        bundle.putBundle("android.media.intent.extra.SESSION_STATUS", getSessionStatus(this.mSessionId).asBundle());
        bundle.putString("android.media.intent.extra.ITEM_ID", this.mItemId);
        bundle.putBundle("android.media.intent.extra.ITEM_STATUS", mediaItemStatus != null ? mediaItemStatus.asBundle() : null);
        return bundle;
    }

    private MediaItemStatus createMediaItemStatus(Bundle bundle) {
        return createMediaItemStatus(bundle, -1);
    }

    private MediaItemStatus createMediaItemStatus(Bundle bundle, int i) {
        if (bundle == null) {
            return null;
        }
        if (i == -1) {
            i = convertPlaybackState(bundle.getInt("KEY_DLNA_PLAYER_STATE", 3));
        }
        return new MediaItemStatus.Builder(i).setContentPosition(bundle.getInt("KEY_DLNA_POSITION", -1)).setContentDuration(bundle.getInt("KEY_DLNA_DURATION", -1)).setTimestamp(SystemClock.elapsedRealtime()).build();
    }

    private MediaItemStatus getItemStatus() {
        MediaItemStatus mediaItemStatus;
        DlnaPlayer dlnaPlayer = this.mPlayer;
        if (dlnaPlayer == null) {
            return new MediaItemStatus.Builder(7).build();
        }
        try {
            mediaItemStatus = createMediaItemStatus(dlnaPlayer.getMediaItemStatus(DlnaPlayer.PositionGetType.CACHED));
        } catch (RemoteException unused) {
            mediaItemStatus = null;
        }
        return mediaItemStatus != null ? mediaItemStatus : new MediaItemStatus.Builder(7).build();
    }

    private MediaSessionStatus getSessionStatus(String str) {
        return new MediaSessionStatus.Builder((str == null || !str.equals(this.mSessionId)) ? 2 : 0).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGetStatus(Intent intent, MediaRouter.ControlRequestCallback controlRequestCallback) {
        try {
            Bundle mediaItemStatus = this.mPlayer.getMediaItemStatus(this.mSeeking.get() ? DlnaPlayer.PositionGetType.CACHED : DlnaPlayer.PositionGetType.CALCULATED);
            notifyResult(controlRequestCallback, this.mSeeking.get() ? createMediaItemStatus(mediaItemStatus, 3) : createMediaItemStatus(mediaItemStatus));
        } catch (RemoteException e) {
            notifyError(controlRequestCallback, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleItemStatusChange(int i, Bundle bundle, String str) {
        MediaItemStatus itemStatus = getItemStatus();
        MediaItemStatus.Builder builder = new MediaItemStatus.Builder(i);
        builder.setContentPosition(itemStatus.getContentPosition()).setContentDuration(itemStatus.getContentDuration()).setTimestamp(itemStatus.getTimestamp()).setExtras(itemStatus.getExtras());
        if (bundle != null) {
            builder.setExtras(bundle);
        }
        handleItemStatusChange(builder.build(), str);
    }

    private void handleItemStatusChange(MediaItemStatus mediaItemStatus, String str) {
        if (!isItemStatusChanged(mediaItemStatus)) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "handleItemStatusChange() Status is not changed.");
            }
        } else if (this.mItemReceiver == null) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "handleItemStatusChange() Invalid receiver.");
            }
        } else {
            Intent intent = new Intent();
            intent.putExtra("android.media.intent.extra.SESSION_ID", this.mSessionId);
            if (str == null) {
                str = this.mItemId;
            }
            intent.putExtra("android.media.intent.extra.ITEM_ID", str);
            intent.putExtra("android.media.intent.extra.ITEM_STATUS", mediaItemStatus.asBundle());
            try {
                this.mItemReceiver.send(this.mContext, 0, intent);
                if (Log.LOG_ENABLE) {
                    String str2 = TAG;
                    Log.d(str2, "Success: send notice of onItemStatusChanged(). [" + mediaItemStatus + "]");
                }
            } catch (PendingIntent.CanceledException unused) {
                if (Log.LOG_ENABLE) {
                    String str3 = TAG;
                    Log.d(str3, "Failure: Could not send notice. [" + mediaItemStatus + "]");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePause(Intent intent, MediaRouter.ControlRequestCallback controlRequestCallback) {
        try {
            this.mPlayer.pause();
            this.mSeeking.set(false);
            notifyResult(controlRequestCallback, (MediaItemStatus) null);
        } catch (RemoteException e) {
            notifyError(controlRequestCallback, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePlay(Intent intent, MediaRouter.ControlRequestCallback controlRequestCallback) {
        Uri data = intent.getData();
        if (data == null) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "play failure: invalid uri");
            }
            notifyError(controlRequestCallback, "invalid uri");
            return;
        }
        setSessionId(intent.getStringExtra("android.media.intent.extra.SESSION_ID"));
        String type = intent.getType();
        long longExtra = intent.getLongExtra("android.media.intent.extra.ITEM_POSITION", 0L);
        Bundle bundleExtra = intent.getBundleExtra("android.media.intent.extra.ITEM_METADATA");
        Bundle bundleExtra2 = intent.getBundleExtra("android.media.intent.extra.HTTP_HEADERS");
        Bundle extras = intent.getExtras();
        boolean z = extras != null ? extras.getBoolean("com.sonymobile.somcmediarouter.provider.dlna.intent.extra.DLNA_RESIZE_MODE", false) : false;
        Bundle bundle = this.mSelectedDlnaData;
        bundle.putBoolean("KEY_DLNA_RESIZE_MODE", z);
        this.mItemReceiver = (PendingIntent) intent.getParcelableExtra("android.media.intent.extra.ITEM_STATUS_UPDATE_RECEIVER");
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "play request, uri=" + data + ", mime=" + type + ", sid=" + this.mSessionId + ", playbackPos=" + longExtra + ", playqueuePos=0, metadata=" + bundleExtra + ", headers=" + bundleExtra2 + ", receiver=" + this.mItemReceiver);
        }
        try {
            String createItemId = IdCreator.createItemId();
            this.mItemId = createItemId;
            this.mPlayer.open(data, 0, (int) longExtra, true, type, bundle, createItemId);
            notifyResult(controlRequestCallback, 0, longExtra);
        } catch (RemoteException e) {
            notifyError(controlRequestCallback, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResume(Intent intent, MediaRouter.ControlRequestCallback controlRequestCallback) {
        try {
            this.mPlayer.play();
            notifyResult(controlRequestCallback, 3);
        } catch (RemoteException e) {
            notifyError(controlRequestCallback, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSeek(Intent intent, MediaRouter.ControlRequestCallback controlRequestCallback) {
        long longExtra = intent.getLongExtra("android.media.intent.extra.ITEM_POSITION", 0L);
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "seek request, position= " + longExtra);
        }
        try {
            this.mPlayer.setPlaybackPosition((int) longExtra);
            int playbackState = getItemStatus().getPlaybackState();
            if (playbackState != 1) {
                notifyResult(controlRequestCallback, playbackState);
                return;
            }
            this.mSeeking.set(true);
            notifyResult(controlRequestCallback, 3);
        } catch (RemoteException e) {
            notifyError(controlRequestCallback, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSetVolume(int i) {
        try {
            this.mPlayer.setVolume(i);
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStop(Intent intent, MediaRouter.ControlRequestCallback controlRequestCallback) {
        try {
            this.mPlayer.release();
            notifyResult(controlRequestCallback, (MediaItemStatus) null);
        } catch (RemoteException e) {
            notifyError(controlRequestCallback, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUpdateVolume(int i) {
        int i2;
        try {
            i2 = this.mPlayer.getVolume();
        } catch (RemoteException unused) {
            i2 = this.mCurrentVolume.get();
        }
        if (i2 < 0) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "onUpdateVolume() failure: value of unjust volume.");
                return;
            }
            return;
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = 0;
        }
        onSetVolume(i3);
    }

    private boolean isSupportedCategory(Intent intent) {
        return intent.hasCategory("android.media.intent.category.REMOTE_PLAYBACK");
    }

    private void notifyError(MediaRouter.ControlRequestCallback controlRequestCallback, String str) {
        notifyError(controlRequestCallback, str, 7, null);
    }

    private void notifyError(MediaRouter.ControlRequestCallback controlRequestCallback, String str, int i, Bundle bundle) {
        handleItemStatusChange(i, bundle, null);
        if (controlRequestCallback != null) {
            if (Log.LOG_ENABLE) {
                String str2 = TAG;
                Log.d(str2, "Call for onError() in cancel factor. Message[" + str + "] Data[" + bundle + "]");
            }
            controlRequestCallback.onError("Error Message : " + str, bundle);
        }
    }

    private void notifyResult(MediaRouter.ControlRequestCallback controlRequestCallback, int i) {
        MediaItemStatus itemStatus = getItemStatus();
        notifyResult(controlRequestCallback, new MediaItemStatus.Builder(i).setContentPosition(itemStatus.getContentPosition()).setContentDuration(itemStatus.getContentDuration()).setTimestamp(itemStatus.getTimestamp()).setExtras(itemStatus.getExtras()).build());
    }

    private void notifyResult(MediaRouter.ControlRequestCallback controlRequestCallback, int i, long j) {
        MediaItemStatus itemStatus = getItemStatus();
        notifyResult(controlRequestCallback, new MediaItemStatus.Builder(i).setContentPosition(j).setContentDuration(itemStatus.getContentDuration()).setTimestamp(itemStatus.getTimestamp()).setExtras(itemStatus.getExtras()).build());
    }

    private void notifyResult(MediaRouter.ControlRequestCallback controlRequestCallback, MediaItemStatus mediaItemStatus) {
        if (mediaItemStatus == null) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "notifyResult(): Notify current status when invalid status");
            }
            synchronized (this.mItemStatusLock) {
                mediaItemStatus = this.mCurrentItemStatus;
            }
        }
        Bundle createDefalutResultBundle = createDefalutResultBundle(mediaItemStatus);
        if (controlRequestCallback != null && createDefalutResultBundle != null) {
            if (Log.LOG_ENABLE) {
                String str = TAG;
                Log.d(str, "Success: call for onResult(). Data[" + createDefalutResultBundle + "]");
            }
            controlRequestCallback.onResult(createDefalutResultBundle);
        } else if (Log.LOG_ENABLE) {
            String str2 = TAG;
            Log.d(str2, "Failure: could not call onResult(). Data[" + mediaItemStatus + "] Callback[" + controlRequestCallback + "]");
        }
        if (mediaItemStatus != null) {
            handleItemStatusChange(mediaItemStatus, null);
        }
    }

    private boolean returnOnControlRequest(MediaRouter.ControlRequestCallback controlRequestCallback, String str) {
        if (controlRequestCallback == null) {
            return false;
        }
        controlRequestCallback.onError("Player Exception : " + str, null);
        return true;
    }

    private boolean sendMediaControlMessage(Intent intent, MediaRouter.ControlRequestCallback controlRequestCallback) {
        if (controlRequestCallback == null) {
            return false;
        }
        Object[] objArr = {intent, controlRequestCallback};
        Message message = new Message();
        message.what = 0;
        message.obj = objArr;
        synchronized (this.mHandlerLock) {
            try {
                Handler handler = this.mHandler;
                if (handler == null) {
                    return false;
                }
                handler.sendMessage(message);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void sendVolumeControlMessage(int i) {
        Message message = new Message();
        message.what = 1;
        message.arg1 = i;
        synchronized (this.mHandlerLock) {
            try {
                Handler handler = this.mHandler;
                if (handler != null) {
                    handler.removeMessages(1);
                    this.mHandler.sendMessage(message);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void sendVolumeSetMessage(int i) {
        Message message = new Message();
        message.what = 2;
        message.arg1 = i;
        synchronized (this.mHandlerLock) {
            try {
                Handler handler = this.mHandler;
                if (handler != null) {
                    handler.sendMessage(message);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setSessionId(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = r2.mSessionId
            if (r0 == 0) goto Lb
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto Lb
            return
        Lb:
            if (r3 == 0) goto L16
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L16
        L13:
            r2.mSessionId = r3
            goto L1f
        L16:
            java.lang.String r3 = r2.mSessionId
            if (r3 != 0) goto L1f
            java.lang.String r3 = com.sonymobile.somcmediarouter.provider.utils.IdCreator.createSessionId()
            goto L13
        L1f:
            boolean r3 = com.sonymobile.somcmediarouter.provider.utils.Log.LOG_ENABLE
            if (r3 == 0) goto L3b
            java.lang.String r3 = com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteController.TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "setSessionId() ID: "
            r0.append(r1)
            java.lang.String r1 = r2.mSessionId
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.sonymobile.somcmediarouter.provider.utils.Log.d(r3, r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteController.setSessionId(java.lang.String):void");
    }

    private void startThread() {
        synchronized (this.mHandlerLock) {
            try {
                if (this.mHandlerThread != null) {
                    return;
                }
                if (Log.LOG_ENABLE) {
                    Log.d(TAG, "startThread()");
                }
                HandlerThread handlerThread = new HandlerThread(TAG);
                this.mHandlerThread = handlerThread;
                handlerThread.start();
                Looper looper = this.mHandlerThread.getLooper();
                if (looper != null) {
                    synchronized (this.mThread) {
                        this.mHandler = new Handler(looper, this.mThread);
                    }
                }
            } finally {
            }
        }
    }

    private void stopThread() {
        synchronized (this.mHandlerLock) {
            try {
                if (this.mHandlerThread != null) {
                    if (Log.LOG_ENABLE) {
                        Log.d(TAG, "stopThread()");
                    }
                    this.mHandler.getLooper().quit();
                    this.mHandlerThread = null;
                    this.mHandler = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private MediaItemStatus updateCurrentItemStatus(MediaItemStatus mediaItemStatus) {
        String str;
        String str2;
        if (mediaItemStatus == null) {
            return null;
        }
        synchronized (this.mItemStatusLock) {
            try {
                MediaItemStatus mediaItemStatus2 = this.mCurrentItemStatus;
                if (mediaItemStatus2 != null && mediaItemStatus2.getPlaybackState() == mediaItemStatus.getPlaybackState()) {
                    if (Log.LOG_ENABLE) {
                        Log.d(TAG, "Not update new status to old item for same state");
                    }
                    this.mCurrentItemStatus = mediaItemStatus;
                    return mediaItemStatus2;
                }
                this.mOldItemStatus = mediaItemStatus2;
                this.mCurrentItemStatus = mediaItemStatus;
                if (mediaItemStatus2 == null) {
                    if (Log.LOG_ENABLE) {
                        str = TAG;
                        str2 = "media item new state = " + convertStateToString(mediaItemStatus.getPlaybackState());
                        Log.d(str, str2);
                    }
                    return mediaItemStatus2;
                }
                if (Log.LOG_ENABLE) {
                    str = TAG;
                    str2 = "media item state changed: [" + convertStateToString(mediaItemStatus2.getPlaybackState()) + " -> " + convertStateToString(mediaItemStatus.getPlaybackState()) + "]";
                    Log.d(str, str2);
                }
                return mediaItemStatus2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean isItemStatusChanged(MediaItemStatus mediaItemStatus) {
        if (mediaItemStatus == null) {
            return false;
        }
        MediaItemStatus updateCurrentItemStatus = updateCurrentItemStatus(mediaItemStatus);
        return updateCurrentItemStatus == null || mediaItemStatus.getPlaybackState() == 7 || mediaItemStatus.getExtras() != null || updateCurrentItemStatus.getPlaybackState() != mediaItemStatus.getPlaybackState();
    }

    @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
    public boolean onControlRequest(Intent intent, MediaRouter.ControlRequestCallback controlRequestCallback) {
        boolean z = Log.LOG_ENABLE;
        boolean z2 = false;
        if (z) {
            String str = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("onControlRequest() routeID: ");
            sb.append(this.mRouteId);
            sb.append(" callback:");
            sb.append(controlRequestCallback != null);
            Log.d(str, sb.toString());
        }
        if (isSupportedCategory(intent)) {
            String action = intent.getAction();
            if (action.equals("android.media.intent.action.PLAY") || action.equals("android.media.intent.action.SEEK") || action.equals("android.media.intent.action.GET_STATUS") || action.equals("android.media.intent.action.PAUSE") || action.equals("android.media.intent.action.RESUME") || action.equals("android.media.intent.action.STOP")) {
                z2 = sendMediaControlMessage(intent, controlRequestCallback);
            }
            if (z) {
                String str2 = TAG;
                Log.d(str2, "onControlRequest() result: " + z2 + " action: " + action);
            }
            return z2;
        }
        return returnOnControlRequest(controlRequestCallback, null);
    }

    @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
    public void onRelease() {
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "onRelease() routeID: " + this.mRouteId);
        }
        stopThread();
        this.mPlayer.dispose();
    }

    @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
    public void onSelect() {
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "onSelect() routeID: " + this.mRouteId);
        }
        this.mPlayer.setup();
        startThread();
    }

    @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
    public void onSetVolume(int i) {
        if (i >= 0) {
            sendVolumeControlMessage(i);
        } else if (Log.LOG_ENABLE) {
            Log.d(TAG, "onSetVolume() failure: value of unjust volume.");
        }
    }

    @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
    public void onUnselect() {
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "onUnselect() routeID: " + this.mRouteId);
        }
        stopThread();
        this.mPlayer.dispose();
        this.mProviderCallback.onClearRouteId();
    }

    @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
    public void onUpdateVolume(int i) {
        sendVolumeSetMessage(i);
    }
}
