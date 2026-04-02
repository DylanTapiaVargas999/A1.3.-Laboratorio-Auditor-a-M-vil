package com.sonyericsson.music.playerservice.dlnacast;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.mediarouter.media.MediaItemStatus;
import androidx.mediarouter.media.MediaRouter;
import androidx.mediarouter.media.MediaSessionStatus;
import androidx.mediarouter.media.RemotePlaybackClient;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.Track;
import com.sonymobile.music.common.ThreadingUtils;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class RemotePlayer {
    static final int ERROR_PERMISSION_DENIED = 1000000;
    private final Context mContext;
    volatile MediaItem mCurrentMediaItem;
    RemotePlayerListener mListener;
    private final Handler mMainThreadHandler;
    PrepareCallback mPrepareCallback;
    RemotePrepareOperation mPrepareOperation;
    RemotePlaybackClient mRemoteClient;
    volatile boolean mRemoteClientReleased = true;
    RemoteStatusCallback mRemoteStatusCallback;
    SessionCallback mSessionCallback;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MediaItem {
        private final String mItemId;
        private final String mMimeType;
        private final Track mTrack;

        MediaItem(Track track, String str, String str2) {
            this.mTrack = track;
            this.mMimeType = str;
            this.mItemId = str2;
        }

        String getItemId() {
            return this.mItemId;
        }

        String getMimeType() {
            return this.mMimeType;
        }

        Track getTrack() {
            return this.mTrack;
        }

        boolean hasValidItemId() {
            return !TextUtils.isEmpty(this.mItemId);
        }
    }

    /* loaded from: classes.dex */
    enum PlayerState {
        IDLE,
        PREPARED,
        PREPARING,
        STARTED,
        PAUSED,
        COMPLETED,
        ERROR,
        END
    }

    /* loaded from: classes.dex */
    private class PrepareCallback extends RemotePlaybackClient.ItemActionCallback {
        private PrepareCallback() {
        }

        @Override // androidx.mediarouter.media.RemotePlaybackClient.ActionCallback
        public void onError(String str, int i, Bundle bundle) {
            super.onError(str, i, bundle);
            RemotePlayer remotePlayer = RemotePlayer.this;
            if (remotePlayer.mPrepareOperation != null) {
                remotePlayer.mListener.onUpdateState(PlayerState.ERROR);
                RemotePlayer remotePlayer2 = RemotePlayer.this;
                remotePlayer2.mListener.onError(remotePlayer2.mPrepareOperation.getTrack(), 1);
            }
            RemotePlayer.this.mPrepareOperation = null;
        }

        @Override // androidx.mediarouter.media.RemotePlaybackClient.ItemActionCallback
        public void onResult(Bundle bundle, String str, MediaSessionStatus mediaSessionStatus, String str2, MediaItemStatus mediaItemStatus) {
            super.onResult(bundle, str, mediaSessionStatus, str2, mediaItemStatus);
            RemotePrepareOperation remotePrepareOperation = RemotePlayer.this.mPrepareOperation;
            if (remotePrepareOperation != null) {
                Track track = remotePrepareOperation.getTrack();
                if (mediaItemStatus.getContentDuration() > 0) {
                    track = track.buildUpon().duration((int) mediaItemStatus.getContentDuration()).build();
                }
                RemotePlayer remotePlayer = RemotePlayer.this;
                remotePlayer.mCurrentMediaItem = new MediaItem(track, remotePlayer.mPrepareOperation.getMimeType(), str2);
                RemotePlayer remotePlayer2 = RemotePlayer.this;
                remotePlayer2.mListener.onPrepared(remotePlayer2.mCurrentMediaItem.getTrack());
                RemotePlayer.this.mListener.onUpdateState(PlayerState.STARTED);
                RemotePlayer.this.mPrepareOperation = null;
            }
        }
    }

    /* loaded from: classes.dex */
    interface RemotePlayerListener {
        void onCompletion(Track track);

        void onError(Track track, int i);

        void onPlaybackPositionUpdate();

        void onPrepared(Track track);

        void onUpdateState(PlayerState playerState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class RemotePrepareOperation {
        private final String mMimeType;
        private final Track mTrack;

        RemotePrepareOperation(Track track, String str) {
            this.mTrack = track;
            this.mMimeType = str;
        }

        String getMimeType() {
            return this.mMimeType;
        }

        Track getTrack() {
            return this.mTrack;
        }
    }

    /* loaded from: classes.dex */
    private class RemoteStatusCallback extends RemotePlaybackClient.StatusCallback {
        private RemoteStatusCallback() {
        }

        private boolean isPermissionDenied(MediaItemStatus mediaItemStatus) {
            Bundle extras;
            return (mediaItemStatus == null || (extras = mediaItemStatus.getExtras()) == null || extras.getInt("com.sonymobile.somcmediarouter.provider.dlna.intent.extra.DLNA_ERROR_CODE", -1) != 2) ? false : true;
        }

        @Override // androidx.mediarouter.media.RemotePlaybackClient.StatusCallback
        public void onItemStatusChanged(Bundle bundle, String str, MediaSessionStatus mediaSessionStatus, String str2, MediaItemStatus mediaItemStatus) {
            RemotePlayerListener remotePlayerListener;
            PlayerState playerState;
            RemotePlayerListener remotePlayerListener2;
            Track track;
            int i;
            super.onItemStatusChanged(bundle, str, mediaSessionStatus, str2, mediaItemStatus);
            if (RemotePlayer.this.mCurrentMediaItem == null || TextUtils.isEmpty(str2) || !str2.equals(RemotePlayer.this.mCurrentMediaItem.getItemId())) {
                return;
            }
            int playbackState = mediaItemStatus.getPlaybackState();
            if (playbackState == 1) {
                remotePlayerListener = RemotePlayer.this.mListener;
                playerState = PlayerState.STARTED;
            } else if (playbackState != 2) {
                if (playbackState == 4) {
                    RemotePlayer.this.mListener.onUpdateState(PlayerState.COMPLETED);
                    RemotePlayer remotePlayer = RemotePlayer.this;
                    remotePlayer.mListener.onCompletion(remotePlayer.mCurrentMediaItem.getTrack());
                    return;
                } else if (playbackState != 7) {
                    return;
                } else {
                    if (isPermissionDenied(mediaItemStatus)) {
                        RemotePlayer remotePlayer2 = RemotePlayer.this;
                        remotePlayerListener2 = remotePlayer2.mListener;
                        track = remotePlayer2.mCurrentMediaItem.getTrack();
                        i = RemotePlayer.ERROR_PERMISSION_DENIED;
                    } else {
                        RemotePlayer remotePlayer3 = RemotePlayer.this;
                        remotePlayerListener2 = remotePlayer3.mListener;
                        track = remotePlayer3.mCurrentMediaItem.getTrack();
                        i = 0;
                    }
                    remotePlayerListener2.onError(track, i);
                    return;
                }
            } else {
                remotePlayerListener = RemotePlayer.this.mListener;
                playerState = PlayerState.PAUSED;
            }
            remotePlayerListener.onUpdateState(playerState);
        }

        @Override // androidx.mediarouter.media.RemotePlaybackClient.StatusCallback
        public void onSessionChanged(String str) {
            super.onSessionChanged(str);
        }

        @Override // androidx.mediarouter.media.RemotePlaybackClient.StatusCallback
        public void onSessionStatusChanged(Bundle bundle, String str, MediaSessionStatus mediaSessionStatus) {
            super.onSessionStatusChanged(bundle, str, mediaSessionStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class SessionCallback extends RemotePlaybackClient.SessionActionCallback {
        private SessionCallback() {
        }

        @Override // androidx.mediarouter.media.RemotePlaybackClient.ActionCallback
        public void onError(String str, int i, Bundle bundle) {
            super.onError(str, i, bundle);
            if (RemotePlayer.this.mCurrentMediaItem != null) {
                RemotePlayer.this.mListener.onUpdateState(PlayerState.ERROR);
                RemotePlayer remotePlayer = RemotePlayer.this;
                remotePlayer.mListener.onError(remotePlayer.mCurrentMediaItem.getTrack(), 1);
            }
        }

        @Override // androidx.mediarouter.media.RemotePlaybackClient.SessionActionCallback
        public void onResult(Bundle bundle, String str, MediaSessionStatus mediaSessionStatus) {
            super.onResult(bundle, str, mediaSessionStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RemotePlayer(Context context, RemotePlayerListener remotePlayerListener) {
        this.mContext = context;
        this.mMainThreadHandler = new Handler(context.getMainLooper());
        this.mListener = remotePlayerListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void createRemoteClient(final MediaRouter.RouteInfo routeInfo) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mMainThreadHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.1
            @Override // java.lang.Runnable
            public void run() {
                RemotePlayer remotePlayer = RemotePlayer.this;
                if (remotePlayer.mRemoteClient != null && !remotePlayer.mRemoteClientReleased) {
                    RemotePlayer.this.mRemoteClient.release();
                    RemotePlayer.this.mRemoteClientReleased = true;
                }
                RemotePlayer.this.mRemoteClient = new RemotePlaybackClient(RemotePlayer.this.mContext, routeInfo);
                RemotePlayer remotePlayer2 = RemotePlayer.this;
                remotePlayer2.mRemoteStatusCallback = new RemoteStatusCallback();
                RemotePlayer remotePlayer3 = RemotePlayer.this;
                remotePlayer3.mPrepareCallback = new PrepareCallback();
                RemotePlayer remotePlayer4 = RemotePlayer.this;
                remotePlayer4.mSessionCallback = new SessionCallback();
                RemotePlayer remotePlayer5 = RemotePlayer.this;
                remotePlayer5.mRemoteClient.setStatusCallback(remotePlayer5.mRemoteStatusCallback);
                RemotePlayer.this.mRemoteClientReleased = false;
                RemotePlayer.this.mCurrentMediaItem = null;
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        this.mListener.onUpdateState(PlayerState.IDLE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getCurrentPosition() {
        if (this.mRemoteClientReleased) {
            return 0;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final long[] jArr = {0};
        this.mMainThreadHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.7
            @Override // java.lang.Runnable
            public void run() {
                RemotePlaybackClient remotePlaybackClient = RemotePlayer.this.mRemoteClient;
                if (remotePlaybackClient == null || !remotePlaybackClient.hasSession() || RemotePlayer.this.mCurrentMediaItem == null) {
                    jArr[0] = -1;
                    countDownLatch.countDown();
                    return;
                }
                RemotePlayer remotePlayer = RemotePlayer.this;
                remotePlayer.mRemoteClient.getStatus(remotePlayer.mCurrentMediaItem.getItemId(), null, new RemotePlaybackClient.ItemActionCallback() { // from class: com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.7.1
                    @Override // androidx.mediarouter.media.RemotePlaybackClient.ActionCallback
                    public void onError(String str, int i, Bundle bundle) {
                        super.onError(str, i, bundle);
                        AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                        jArr[0] = -1;
                        countDownLatch.countDown();
                    }

                    @Override // androidx.mediarouter.media.RemotePlaybackClient.ItemActionCallback
                    public void onResult(Bundle bundle, String str, MediaSessionStatus mediaSessionStatus, String str2, MediaItemStatus mediaItemStatus) {
                        super.onResult(bundle, str, mediaSessionStatus, str2, mediaItemStatus);
                        jArr[0] = mediaItemStatus.getContentPosition();
                        countDownLatch.countDown();
                    }
                });
            }
        });
        try {
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        return (int) jArr[0];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDuration() {
        MediaItem mediaItem = this.mCurrentMediaItem;
        if (mediaItem != null) {
            return mediaItem.getTrack().getDuration();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean pause() {
        if (this.mRemoteClientReleased) {
            return false;
        }
        this.mMainThreadHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.5
            @Override // java.lang.Runnable
            public void run() {
                RemotePlaybackClient remotePlaybackClient = RemotePlayer.this.mRemoteClient;
                if (remotePlaybackClient == null || !remotePlaybackClient.hasSession() || RemotePlayer.this.mCurrentMediaItem == null) {
                    return;
                }
                RemotePlayer remotePlayer = RemotePlayer.this;
                remotePlayer.mRemoteClient.pause(null, remotePlayer.mSessionCallback);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean play() {
        if (this.mRemoteClientReleased) {
            return false;
        }
        this.mMainThreadHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.4
            @Override // java.lang.Runnable
            public void run() {
                RemotePlaybackClient remotePlaybackClient = RemotePlayer.this.mRemoteClient;
                if (remotePlaybackClient == null || !remotePlaybackClient.hasSession() || RemotePlayer.this.mCurrentMediaItem == null) {
                    return;
                }
                RemotePlayer remotePlayer = RemotePlayer.this;
                remotePlayer.mRemoteClient.resume(null, remotePlayer.mSessionCallback);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean prepareAndPlayAsync(final Track track, final String str, final long j) {
        if (this.mRemoteClientReleased) {
            return false;
        }
        this.mListener.onUpdateState(PlayerState.PREPARING);
        this.mMainThreadHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.3
            @Override // java.lang.Runnable
            public void run() {
                RemotePlayer remotePlayer = RemotePlayer.this;
                if (remotePlayer.mRemoteClient != null) {
                    remotePlayer.mPrepareOperation = new RemotePrepareOperation(track, str);
                    Bundle bundle = new Bundle();
                    bundle.putString("android.media.metadata.ARTIST", track.getArtist());
                    bundle.putString("android.media.metadata.ALBUM_ARTIST", track.getArtist());
                    bundle.putString("android.media.metadata.ALBUM_TITLE", track.getAlbum());
                    bundle.putString("android.media.metadata.TITLE", track.getTitle());
                    Uri uri = track.getUri();
                    Uri dataUri = track.getDataUri();
                    if (DBUtils.isMediaStoreUri(uri)) {
                        uri = Uri.parse("file://" + dataUri);
                    }
                    Uri uri2 = uri;
                    RemotePlayer remotePlayer2 = RemotePlayer.this;
                    remotePlayer2.mRemoteClient.play(uri2, str, bundle, j, null, remotePlayer2.mPrepareCallback);
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void releaseRemoteClient() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mMainThreadHandler.removeCallbacksAndMessages(null);
        this.mMainThreadHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.2
            @Override // java.lang.Runnable
            public void run() {
                RemotePlayer.this.synchronousReleaseRemoteClient();
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        this.mListener.onUpdateState(PlayerState.END);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPlaybackPos(final long j) {
        if (this.mRemoteClientReleased) {
            return;
        }
        this.mMainThreadHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.6
            @Override // java.lang.Runnable
            public void run() {
                RemotePlaybackClient remotePlaybackClient = RemotePlayer.this.mRemoteClient;
                if (remotePlaybackClient == null || !remotePlaybackClient.hasSession() || RemotePlayer.this.mCurrentMediaItem == null || !RemotePlayer.this.mCurrentMediaItem.hasValidItemId()) {
                    return;
                }
                RemotePlayer remotePlayer = RemotePlayer.this;
                remotePlayer.mRemoteClient.seek(remotePlayer.mCurrentMediaItem.getItemId(), j, null, new RemotePlaybackClient.ItemActionCallback() { // from class: com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.6.1
                    @Override // androidx.mediarouter.media.RemotePlaybackClient.ActionCallback
                    public void onError(String str, int i, Bundle bundle) {
                        super.onError(str, i, bundle);
                        RemotePlayer.this.mListener.onPlaybackPositionUpdate();
                    }

                    @Override // androidx.mediarouter.media.RemotePlaybackClient.ItemActionCallback
                    public void onResult(Bundle bundle, String str, MediaSessionStatus mediaSessionStatus, String str2, MediaItemStatus mediaItemStatus) {
                        super.onResult(bundle, str, mediaSessionStatus, str2, mediaItemStatus);
                        RemotePlayer.this.mListener.onPlaybackPositionUpdate();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void synchronousReleaseRemoteClient() {
        ThreadingUtils.throwIfNotMainDebug();
        RemotePlaybackClient remotePlaybackClient = this.mRemoteClient;
        if (remotePlaybackClient != null) {
            if (remotePlaybackClient.hasSession()) {
                this.mRemoteClient.stop(null, this.mSessionCallback);
            }
            if (!this.mRemoteClientReleased) {
                this.mRemoteClient.release();
                this.mRemoteClientReleased = true;
            }
            this.mCurrentMediaItem = null;
            this.mPrepareOperation = null;
            this.mRemoteClient = null;
        }
    }
}
