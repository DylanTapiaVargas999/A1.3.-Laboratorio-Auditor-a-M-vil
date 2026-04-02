package com.sonyericsson.music.playerservice.googlecast;

import android.content.Context;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import com.google.android.gms.cast.Cast;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.RemoteMediaPlayer;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.images.WebImage;
import com.sonyericsson.music.common.Debug;
import com.sonyericsson.music.common.FolderUtils;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.http.CastCipher;
import com.sonyericsson.music.playerservice.googlecast.GoogleCastConnection;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class CastPlayer {
    private GoogleApiClient mApiClient;
    private final Context mContext;
    private PendingResult mCurrentLoadOperation;
    private final GoogleCastConnection mGoogleCastConnection;
    private final GoogleCastConnection.OnAppConnectionListener mGoogleCastConnectionListener;
    private final Handler mHandler;
    private final String mHttpAddress;
    private boolean mIsPlaying;
    private final CastPlayerListener mListener;
    private RemoteMediaPlayer mRemoteMediaPlayer;
    private final RemoteMediaPlayer.OnStatusUpdatedListener mStatusListener = new RemoteMediaPlayer.OnStatusUpdatedListener() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.1
        private void logRemotePlayerState(MediaStatus mediaStatus) {
            Debug debug;
            Class<?> cls;
            String str;
            int playerState = mediaStatus.getPlayerState();
            if (playerState == 1) {
                Debug debug2 = Debug.DEBUG;
                debug2.logD(getClass(), "Remote state: idle");
                Class<?> cls2 = getClass();
                debug2.logD(cls2, "idle reason: " + mediaStatus.getIdleReason());
                Class<?> cls3 = getClass();
                debug2.logD(cls3, "mIsPlaying: " + CastPlayer.this.mIsPlaying);
                return;
            }
            if (playerState == 2) {
                debug = Debug.DEBUG;
                cls = getClass();
                str = "Remote state: playing";
            } else if (playerState == 3) {
                debug = Debug.DEBUG;
                cls = getClass();
                str = "Remote state: paused";
            } else if (playerState != 4) {
                debug = Debug.DEBUG;
                cls = getClass();
                str = "Remote state: unknown";
            } else {
                debug = Debug.DEBUG;
                cls = getClass();
                str = "Remote state: buffering";
            }
            debug.logD(cls, str);
        }

        @Override // com.google.android.gms.cast.RemoteMediaPlayer.OnStatusUpdatedListener
        public void onStatusUpdated() {
            CastPlayer.this.mHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.1.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaStatus mediaStatus = CastPlayer.this.mRemoteMediaPlayer.getMediaStatus();
                    boolean z = false;
                    if (mediaStatus != null) {
                        boolean z2 = Debug.DOLOGGING;
                        int playerState = mediaStatus.getPlayerState();
                        if (playerState == 2 || (playerState == 4 && CastPlayer.this.mIsPlaying)) {
                            z = true;
                        }
                        if (CastPlayer.this.mIsPlaying && playerState == 1 && mediaStatus.getIdleReason() == 1) {
                            CastPlayer.this.updateCurrentState(PlayerState.COMPLETED);
                        }
                    }
                    CastPlayer.this.mIsPlaying = z;
                }
            });
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface CastPlayerListener extends MediaPlayer.OnSeekCompleteListener {
        void onPlayerStateChanged(PlayerState playerState);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum PlayerState {
        IDLE,
        PREPARED,
        PREPARING,
        STARTED,
        PAUSED,
        COMPLETED,
        ERROR
    }

    public CastPlayer(Context context, GoogleCastConnection googleCastConnection, CastPlayerListener castPlayerListener, String str) {
        GoogleCastConnection.OnAppConnectionListener onAppConnectionListener = new GoogleCastConnection.OnAppConnectionListener() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.2
            @Override // com.sonyericsson.music.playerservice.googlecast.GoogleCastConnection.OnAppConnectionListener
            public void onAppDisconnected() {
                CastPlayer.this.mHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean z = Debug.DOLOGGING;
                        try {
                            if (CastPlayer.this.mApiClient == null || CastPlayer.this.mRemoteMediaPlayer == null) {
                                return;
                            }
                            Cast.CastApi.removeMessageReceivedCallbacks(CastPlayer.this.mApiClient, CastPlayer.this.mRemoteMediaPlayer.getNamespace());
                        } catch (IOException unused) {
                            boolean z2 = Debug.DOLOGGING;
                        }
                    }
                });
            }

            @Override // com.sonyericsson.music.playerservice.googlecast.GoogleCastConnection.OnAppConnectionListener
            public void onReconnectChannel() {
                CastPlayer.this.mHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean z = Debug.DOLOGGING;
                        if (CastPlayer.this.mRemoteMediaPlayer != null) {
                            try {
                                Cast.CastApi.setMessageReceivedCallbacks(CastPlayer.this.mApiClient, CastPlayer.this.mRemoteMediaPlayer.getNamespace(), CastPlayer.this.mRemoteMediaPlayer);
                            } catch (IOException unused) {
                            }
                        }
                    }
                });
            }
        };
        this.mGoogleCastConnectionListener = onAppConnectionListener;
        boolean z = Debug.DOLOGGING;
        this.mHandler = new Handler();
        this.mListener = castPlayerListener;
        this.mContext = context;
        this.mGoogleCastConnection = googleCastConnection;
        googleCastConnection.setOnAppConnectionListener(onAppConnectionListener);
        this.mApiClient = googleCastConnection.getApiClient();
        this.mHttpAddress = str;
        if (!createRemoteMediaPlayer()) {
            throw new IllegalStateException("Unable to create CastPlayer");
        }
    }

    private void loadMetaData(MediaMetadata mediaMetadata, Track track) {
        Cursor query = this.mContext.getContentResolver().query(track.getUri(), new String[]{"title", "artist"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndexOrThrow("title"));
                    String string2 = query.getString(query.getColumnIndexOrThrow("artist"));
                    mediaMetadata.putString("com.google.android.gms.cast.metadata.TITLE", string);
                    mediaMetadata.putString("com.google.android.gms.cast.metadata.ARTIST", string2);
                    if (supportAlbumArt()) {
                        boolean z = Debug.DOLOGGING;
                        CastCipher castCipher = CastCipher.getInstance();
                        String encrypt = castCipher.encrypt("album_art/" + track.getUri().getLastPathSegment());
                        mediaMetadata.addImage(new WebImage(Uri.parse(this.mHttpAddress + FolderUtils.SLASH + encrypt)));
                    } else {
                        boolean z2 = Debug.DOLOGGING;
                    }
                }
                query.close();
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
    }

    private boolean supportAlbumArt() {
        return this.mGoogleCastConnection.hasVideoOutCapability();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCurrentState(PlayerState playerState) {
        this.mListener.onPlayerStateChanged(playerState);
    }

    private boolean validateCastConnection() {
        GoogleApiClient googleApiClient = this.mApiClient;
        if (googleApiClient != null && googleApiClient.isConnected()) {
            Cast.CastApi castApi = Cast.CastApi;
            if (castApi.getApplicationMetadata(this.mApiClient) != null && GoogleCastConnection.APP_ID.equals(castApi.getApplicationMetadata(this.mApiClient).getApplicationId())) {
                return true;
            }
        }
        return false;
    }

    protected boolean createRemoteMediaPlayer() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final boolean[] zArr = new boolean[1];
        RemoteMediaPlayer remoteMediaPlayer = new RemoteMediaPlayer();
        this.mRemoteMediaPlayer = remoteMediaPlayer;
        try {
            Cast.CastApi.setMessageReceivedCallbacks(this.mApiClient, remoteMediaPlayer.getNamespace(), this.mRemoteMediaPlayer);
            this.mRemoteMediaPlayer.requestStatus(this.mApiClient).setResultCallback(new ResultCallback() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.3
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(RemoteMediaPlayer.MediaChannelResult mediaChannelResult) {
                    zArr[0] = mediaChannelResult.getStatus().isSuccess();
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                Debug.DEBUG.logE(getClass(), "Waiting for RemoteMediaPlayer failed", e);
            }
            if (zArr[0]) {
                boolean z = Debug.DOLOGGING;
                this.mRemoteMediaPlayer.setOnStatusUpdatedListener(this.mStatusListener);
            } else {
                Debug.DEBUG.logE(getClass(), "Failure loading RemoteMediaPlayer");
            }
            return zArr[0];
        } catch (IOException unused) {
            Debug.DEBUG.logE(getClass(), "Exception while creating media channel");
            throw new IllegalStateException("Unable to create media channel");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getCurrentPosition() {
        if (validateCastConnection()) {
            return (int) this.mRemoteMediaPlayer.getApproximateStreamPosition();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDuration() {
        if (validateCastConnection()) {
            return (int) this.mRemoteMediaPlayer.getStreamDuration();
        }
        return -1;
    }

    boolean isPlaying() {
        return this.mIsPlaying;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void pause() {
        if (validateCastConnection()) {
            this.mRemoteMediaPlayer.pause(this.mApiClient).setResultCallback(new ResultCallback() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.5
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(final RemoteMediaPlayer.MediaChannelResult mediaChannelResult) {
                    CastPlayer.this.mHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CastPlayer castPlayer;
                            PlayerState playerState;
                            if (mediaChannelResult.getStatus().isSuccess()) {
                                castPlayer = CastPlayer.this;
                                playerState = PlayerState.PAUSED;
                            } else {
                                castPlayer = CastPlayer.this;
                                playerState = PlayerState.ERROR;
                            }
                            castPlayer.updateCurrentState(playerState);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void prepare(final Track track) {
        boolean z = Debug.DOLOGGING;
        if (validateCastConnection()) {
            updateCurrentState(PlayerState.PREPARING);
            MediaMetadata mediaMetadata = new MediaMetadata(3);
            String lastPathSegment = track.getUri().getLastPathSegment();
            String type = this.mContext.getContentResolver().getType(track.getUri());
            loadMetaData(mediaMetadata, track);
            MediaInfo build = new MediaInfo.Builder(this.mHttpAddress + FolderUtils.SLASH + CastCipher.getInstance().encrypt("track/" + lastPathSegment)).setContentType(type).setStreamType(1).setMetadata(mediaMetadata).build();
            PendingResult pendingResult = this.mCurrentLoadOperation;
            if (pendingResult != null) {
                pendingResult.cancel();
            }
            try {
                PendingResult load = this.mRemoteMediaPlayer.load(this.mApiClient, build, false);
                this.mCurrentLoadOperation = load;
                load.setResultCallback(new ResultCallback() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.4
                    @Override // com.google.android.gms.common.api.ResultCallback
                    public void onResult(final RemoteMediaPlayer.MediaChannelResult mediaChannelResult) {
                        CastPlayer.this.mHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                CastPlayer.this.mCurrentLoadOperation = null;
                                if (mediaChannelResult.getStatus().isSuccess()) {
                                    CastPlayer.this.updateCurrentState(PlayerState.PREPARED);
                                    boolean z2 = Debug.DOLOGGING;
                                    return;
                                }
                                boolean z3 = Debug.DOLOGGING;
                                CastPlayer.this.updateCurrentState(PlayerState.ERROR);
                            }
                        });
                    }
                });
            } catch (IllegalStateException | Exception unused) {
                boolean z2 = Debug.DOLOGGING;
                updateCurrentState(PlayerState.ERROR);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void seekTo(int i) {
        if (validateCastConnection()) {
            this.mRemoteMediaPlayer.seek(this.mApiClient, i).setResultCallback(new ResultCallback() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.6
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(RemoteMediaPlayer.MediaChannelResult mediaChannelResult) {
                    CastPlayer.this.mHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CastPlayer.this.mListener.onSeekComplete(null);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void start() {
        if (validateCastConnection()) {
            this.mRemoteMediaPlayer.play(this.mApiClient).setResultCallback(new ResultCallback() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.7
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(final RemoteMediaPlayer.MediaChannelResult mediaChannelResult) {
                    CastPlayer.this.mHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastPlayer.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CastPlayer castPlayer;
                            PlayerState playerState;
                            if (mediaChannelResult.getStatus().isSuccess()) {
                                castPlayer = CastPlayer.this;
                                playerState = PlayerState.STARTED;
                            } else {
                                castPlayer = CastPlayer.this;
                                playerState = PlayerState.ERROR;
                            }
                            castPlayer.updateCurrentState(playerState);
                        }
                    });
                }
            });
        }
    }
}
