package com.sonyericsson.music.playerservice.googlecast;

import android.content.Context;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.cast.Cast;
import com.google.android.gms.cast.CastDevice;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.Debug;
import com.sonyericsson.music.common.DrmUtils;
import com.sonyericsson.music.common.DrmUtilsImpl;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.http.HttpServer;
import com.sonyericsson.music.playerservice.BasePlayer;
import com.sonyericsson.music.playerservice.PrepareOperation;
import com.sonyericsson.music.playerservice.googlecast.CastPlayer;
import com.sonyericsson.music.playerservice.googlecast.GoogleCastConnection;
import com.sonyericsson.music.playqueue.PlayqueueStore;
import java.net.InetAddress;
import java.util.Locale;
/* loaded from: classes.dex */
public class CastService extends BasePlayer implements CastPlayer.CastPlayerListener {
    private final Cast.Listener mCastClientListener;
    private CastPlayer.PlayerState mCastPlayerState;
    private final Context mContext;
    private DrmUtils mDrmUtils;
    private int mErrorCount;
    private Handler mEventHandler;
    private GoogleCastConnection mGoogleCastWrapper;
    private HttpServer mHttpServer;
    private String mHttpServerAddress;
    private boolean mIsInContinuousPlayingState;
    private final GoogleCastConnection.OnErrorListener mOnErrorListener;
    private CastPlayer mPlayer;
    private int mPlayqueueDirection;
    private PrepareOperation mPrepareOperation;
    private Throwable mReleaseCastPlayerThrowable;
    private int mSavedPlaybackPosition;
    private boolean mStopOnError;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.playerservice.googlecast.CastService$5  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp;
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$playerservice$googlecast$CastPlayer$PlayerState;

        static {
            int[] iArr = new int[CastPlayer.PlayerState.values().length];
            $SwitchMap$com$sonyericsson$music$playerservice$googlecast$CastPlayer$PlayerState = iArr;
            try {
                iArr[CastPlayer.PlayerState.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playerservice$googlecast$CastPlayer$PlayerState[CastPlayer.PlayerState.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playerservice$googlecast$CastPlayer$PlayerState[CastPlayer.PlayerState.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playerservice$googlecast$CastPlayer$PlayerState[CastPlayer.PlayerState.PREPARED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[PrepareOperation.PrepareOp.values().length];
            $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp = iArr2;
            try {
                iArr2[PrepareOperation.PrepareOp.SKIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp[PrepareOperation.PrepareOp.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp[PrepareOperation.PrepareOp.FAST_FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp[PrepareOperation.PrepareOp.REWIND.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public CastService(Context context, String str) {
        super(context, str);
        this.mPlayqueueDirection = 0;
        this.mCastClientListener = new Cast.Listener() { // from class: com.sonyericsson.music.playerservice.googlecast.CastService.1
            @Override // com.google.android.gms.cast.Cast.Listener
            public void onApplicationDisconnected(int i) {
                CastService.this.mEventHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastService.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (CastService.this.mGoogleCastWrapper != null) {
                            CastService.this.mGoogleCastWrapper.teardown();
                        }
                        CastService.this.mCastPlayerState = CastPlayer.PlayerState.ERROR;
                        CastService.this.mStopOnError = true;
                        ((BasePlayer) CastService.this).mPlayerServiceState.notifyPaused(((BasePlayer) CastService.this).mCurrentTrack.getUri().toString(), ((BasePlayer) CastService.this).mCurrentTrack.getDataUri().toString(), ((BasePlayer) CastService.this).mCurrentTrack.getPlayqueuePosition(), true, 0);
                        CastService castService = CastService.this;
                        castService.handleError(new BasePlayer.ErrorMessage(1, null, ((BasePlayer) castService).mCurrentTrack, false));
                    }
                });
            }

            @Override // com.google.android.gms.cast.Cast.Listener
            public void onApplicationMetadataChanged(final ApplicationMetadata applicationMetadata) {
                CastService.this.mEventHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastService.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                });
            }

            @Override // com.google.android.gms.cast.Cast.Listener
            public void onApplicationStatusChanged() {
                CastService.this.mEventHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastService.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (CastService.this.mGoogleCastWrapper == null || CastService.this.mGoogleCastWrapper.getApiClient() == null) {
                            return;
                        }
                        CastService.this.mGoogleCastWrapper.getApiClient().isConnected();
                    }
                });
            }

            @Override // com.google.android.gms.cast.Cast.Listener
            public void onVolumeChanged() {
            }
        };
        this.mOnErrorListener = new GoogleCastConnection.OnErrorListener() { // from class: com.sonyericsson.music.playerservice.googlecast.CastService.2
            @Override // com.sonyericsson.music.playerservice.googlecast.GoogleCastConnection.OnErrorListener
            public void onErrorListener() {
                CastService.this.mCastPlayerState = CastPlayer.PlayerState.ERROR;
                CastService.this.mStopOnError = true;
                ((BasePlayer) CastService.this).mPlayerServiceState.notifyPaused(((BasePlayer) CastService.this).mCurrentTrack.getUri().toString(), ((BasePlayer) CastService.this).mCurrentTrack.getDataUri().toString(), ((BasePlayer) CastService.this).mCurrentTrack.getPlayqueuePosition(), true, 0);
                CastService castService = CastService.this;
                castService.handleError(new BasePlayer.ErrorMessage(1, null, ((BasePlayer) castService).mCurrentTrack, false));
            }
        };
        this.mContext = context;
        HttpServer httpServer = HttpServer.getHttpServer(context);
        this.mHttpServer = httpServer;
        if (httpServer != null) {
            try {
                httpServer.startServer();
                InetAddress inetAddress = this.mHttpServer.getInetAddress();
                String upperCase = inetAddress != null ? inetAddress.getHostAddress().toUpperCase(Locale.US) : null;
                if (upperCase != null) {
                    this.mHttpServerAddress = "http://" + upperCase + ":" + this.mHttpServer.getPort();
                } else {
                    this.mHttpServer.stopServer();
                    this.mHttpServerAddress = null;
                    this.mHttpServer = null;
                }
                boolean z = Debug.DOLOGGING;
            } catch (IllegalStateException unused) {
                boolean z2 = Debug.DOLOGGING;
                this.mHttpServer = null;
            }
        }
    }

    private boolean connectCast() {
        if (this.mGoogleCastWrapper == null) {
            GoogleCastConnection googleCastConnection = new GoogleCastConnection(this.mContext);
            this.mGoogleCastWrapper = googleCastConnection;
            googleCastConnection.setErrorListener(this.mOnErrorListener);
        }
        if (this.mGoogleCastWrapper.isApplicationRunning()) {
            return true;
        }
        return this.mGoogleCastWrapper.launchReceiver(CastDevice.getFromBundle(GoogleCastConnection.getCastDevice()), this.mCastClientListener);
    }

    private boolean createCastPlayer() {
        BasePlayer.ErrorMessage errorMessage;
        if (this.mHttpServer == null) {
            errorMessage = new BasePlayer.ErrorMessage(1, null, this.mCurrentTrack, false);
        } else {
            if (this.mPlayer != null) {
                Debug.DEBUG.logW(getClass(), "About to create a new player. There shouldn't exist any old player here, but it does. Release it.");
                releaseCastPlayer(false, false);
            }
            if (connectCast()) {
                try {
                    this.mPlayer = new CastPlayer(this.mContext, this.mGoogleCastWrapper, this, this.mHttpServerAddress);
                    this.mPlayerServiceState.notifyIdle(false, null, null, 0, -1);
                    this.mCastPlayerState = CastPlayer.PlayerState.IDLE;
                    return true;
                } catch (IllegalStateException unused) {
                    errorMessage = new BasePlayer.ErrorMessage(1, null, this.mCurrentTrack, false);
                }
            } else {
                errorMessage = new BasePlayer.ErrorMessage(1, null, this.mCurrentTrack, false);
            }
        }
        handleError(errorMessage);
        this.mCastPlayerState = CastPlayer.PlayerState.ERROR;
        return false;
    }

    private void discardWinding() {
    }

    private void handleCompleted() {
        this.mEventHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastService.3
            @Override // java.lang.Runnable
            public void run() {
                boolean z = Debug.DOLOGGING;
                CastService.this.mStopOnError = false;
                if (((BasePlayer) CastService.this).mCurrentTrack == null || ((BasePlayer) CastService.this).mCurrentTrack.getUri() == null) {
                    return;
                }
                String uri = ((BasePlayer) CastService.this).mCurrentTrack.getUri().toString();
                String uri2 = ((BasePlayer) CastService.this).mCurrentTrack.getDataUri().toString();
                ((BasePlayer) CastService.this).mPlayerServiceState.notifyIdle(true, uri, uri, ((BasePlayer) CastService.this).mCurrentTrack.getPlayqueuePosition(), -1);
                if (!CastService.this.mIsInContinuousPlayingState) {
                    Debug.DEBUG.logW(getClass(), "mIsInContinuousPlayingState false in onCompletion");
                    return;
                }
                if (((BasePlayer) CastService.this).mRepeatMode != 1) {
                    if (((BasePlayer) CastService.this).mRepeatMode == 2) {
                        CastService castService = CastService.this;
                        castService.setPlayQueuePosition(castService.getPlayQueuePosition(), true, false);
                        return;
                    } else if (((BasePlayer) CastService.this).mRepeatMode != 0) {
                        return;
                    } else {
                        if (((BasePlayer) CastService.this).mPlayQueueInfo.getCursor().isLast()) {
                            CastService.this.mIsInContinuousPlayingState = false;
                            ((BasePlayer) CastService.this).mPlayerServiceState.notifyPaused(uri, uri2, ((BasePlayer) CastService.this).mCurrentTrack.getPlayqueuePosition(), true, 0);
                        }
                    }
                }
                CastService.this.next();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(BasePlayer.ErrorMessage errorMessage) {
        String str;
        String str2;
        int i;
        int errorCode = errorMessage.getErrorCode();
        String errorMessage2 = errorMessage.getErrorMessage();
        Track track = errorMessage.getTrack();
        boolean isPlaying = errorMessage.isPlaying();
        if (track != null || this.mCurrentTrack == null) {
            if (track == null || track.isSame(this.mCurrentTrack, true)) {
                StringBuilder sb = new StringBuilder("Error code: ");
                sb.append(errorCode);
                if (errorMessage2 != null) {
                    sb.append(" ");
                    sb.append(errorMessage2);
                }
                Debug.DEBUG.logE(getClass(), sb.toString());
                discardWinding();
                Cursor cursor = this.mPlayQueueInfo.getCursor();
                int count = cursor != null ? cursor.getCount() : 0;
                int i2 = this.mErrorCount + 1;
                this.mErrorCount = i2;
                if (i2 >= count) {
                    this.mIsInContinuousPlayingState = false;
                    this.mErrorCount = 0;
                }
                Track track2 = this.mCurrentTrack;
                if (track2 != null) {
                    str = track2.getUri().toString();
                    str2 = this.mCurrentTrack.getDataUri().toString();
                    i = this.mCurrentTrack.getPlayqueuePosition();
                } else {
                    str = null;
                    str2 = null;
                    i = 0;
                }
                if (this.mStopOnError) {
                    this.mPlayerServiceState.notifyError(errorCode, null, isPlaying, str, str2, i);
                } else if (this.mIsInContinuousPlayingState && count > 1) {
                    Track track3 = this.mCurrentTrack;
                    if (track3 != null) {
                        this.mPlayerServiceState.notifyIdle(true, str, str2, track3.getPlayqueuePosition(), -1);
                    }
                    this.mEventHandler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.googlecast.CastService.4
                        @Override // java.lang.Runnable
                        public void run() {
                            if (CastService.this.mPlayqueueDirection == 0) {
                                CastService.this.next();
                            } else {
                                CastService.this.previous();
                            }
                        }
                    });
                    return;
                } else {
                    this.mPlayerServiceState.notifyError(50, null, isPlaying, str, str2, i);
                }
                this.mIsInContinuousPlayingState = false;
                releaseCastPlayer(false, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleOnPrepared() {
        /*
            r9 = this;
            com.sonyericsson.music.playerservice.PrepareOperation r0 = r9.mPrepareOperation
            if (r0 == 0) goto Lc2
            com.sonyericsson.music.common.Track r0 = r0.getTrack()
            if (r0 == 0) goto Lc2
            com.sonyericsson.music.playerservice.PrepareOperation r0 = r9.mPrepareOperation
            com.sonyericsson.music.common.Track r0 = r0.getTrack()
            com.sonyericsson.music.common.Track r1 = r9.mCurrentTrack
            r2 = 1
            boolean r0 = r0.isSame(r1, r2)
            if (r0 != 0) goto L1b
            goto Lc2
        L1b:
            com.sonyericsson.music.playerservice.PrepareOperation r0 = r9.mPrepareOperation
            com.sonyericsson.music.playerservice.PrepareOperation$PrepareOp r0 = r0.getOperation()
            com.sonyericsson.music.common.Track r1 = r9.mCurrentTrack
            android.net.Uri r1 = r1.getUri()
            java.lang.String r4 = r1.toString()
            com.sonyericsson.music.common.Track r1 = r9.mCurrentTrack
            android.net.Uri r1 = r1.getDataUri()
            java.lang.String r5 = r1.toString()
            int[] r1 = com.sonyericsson.music.playerservice.googlecast.CastService.AnonymousClass5.$SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp
            int r3 = r0.ordinal()
            r1 = r1[r3]
            r3 = 0
            if (r1 == r2) goto L58
            r6 = 2
            if (r1 == r6) goto L4c
            r6 = 3
            if (r1 == r6) goto L4a
            r6 = 4
            if (r1 == r6) goto L4a
            goto L69
        L4a:
            r1 = r2
            goto L6a
        L4c:
            com.sonyericsson.music.playerservice.PlayerServiceState r1 = r9.mPlayerServiceState
            com.sonyericsson.music.common.Track r6 = r9.mCurrentTrack
            int r6 = r6.getPlayqueuePosition()
            r1.notifyOpened(r4, r5, r6)
            goto L69
        L58:
            com.sonyericsson.music.playerservice.PlayerServiceState r1 = r9.mPlayerServiceState
            com.sonyericsson.music.playerservice.PrepareOperation r6 = r9.mPrepareOperation
            int r6 = r6.getOldPlaybackPos()
            com.sonyericsson.music.common.Track r7 = r9.mCurrentTrack
            int r7 = r7.getPlayqueuePosition()
            r1.notifySkipped(r4, r5, r6, r7)
        L69:
            r1 = r3
        L6a:
            com.sonyericsson.music.playerservice.PrepareOperation r6 = r9.mPrepareOperation
            int r6 = r6.getPlaybackPos()
            com.sonyericsson.music.playerservice.googlecast.CastPlayer r7 = r9.mPlayer
            if (r7 == 0) goto L7c
            int r7 = r7.getDuration()
            if (r6 <= r7) goto L95
            r6 = r7
            goto L95
        L7c:
            java.lang.Throwable r7 = r9.mReleaseCastPlayerThrowable
            if (r7 == 0) goto L95
            boolean r7 = com.sonyericsson.music.common.MusicUtils.isDebugBuild()
            if (r7 != 0) goto L8d
            boolean r7 = com.sonyericsson.music.common.MusicUtils.isImBuild()
            if (r7 != 0) goto L8d
            goto L95
        L8d:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.Throwable r1 = r9.mReleaseCastPlayerThrowable
            r0.<init>(r1)
            throw r0
        L95:
            if (r6 <= 0) goto L9a
            r9.setPlaybackPosition(r6)
        L9a:
            com.sonyericsson.music.playerservice.PrepareOperation r6 = r9.mPrepareOperation
            boolean r6 = r6.shouldStartPlaying()
            if (r6 == 0) goto La6
            r9.internalPlay()
            goto Lbf
        La6:
            if (r1 == 0) goto Lb2
            com.sonyericsson.music.playerservice.PrepareOperation$PrepareOp r1 = com.sonyericsson.music.playerservice.PrepareOperation.PrepareOp.FAST_FORWARD
            if (r0 != r1) goto Lad
            goto Lae
        Lad:
            r2 = r3
        Lae:
            r9.startWinding(r2)
            goto Lbf
        Lb2:
            com.sonyericsson.music.playerservice.PlayerServiceState r3 = r9.mPlayerServiceState
            com.sonyericsson.music.common.Track r0 = r9.mCurrentTrack
            int r6 = r0.getPlayqueuePosition()
            r7 = 0
            r8 = 0
            r3.notifyPaused(r4, r5, r6, r7, r8)
        Lbf:
            r0 = 0
            r9.mPrepareOperation = r0
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.playerservice.googlecast.CastService.handleOnPrepared():void");
    }

    private void internalPlay() {
        PrepareOperation prepareOperation;
        discardWinding();
        CastPlayer.PlayerState playerState = this.mCastPlayerState;
        if (playerState == CastPlayer.PlayerState.ERROR) {
            handleError(new BasePlayer.ErrorMessage(50, null, this.mCurrentTrack, true));
        } else if (this.mPlayer == null || (playerState == CastPlayer.PlayerState.COMPLETED && this.mCurrentTrack != null)) {
            openCurrentTrack(this.mSavedPlaybackPosition, true, PrepareOperation.PrepareOp.NONE);
        } else if (!isPlaying() && (playerState == CastPlayer.PlayerState.PREPARED || playerState == CastPlayer.PlayerState.STARTED || playerState == CastPlayer.PlayerState.PAUSED || playerState == CastPlayer.PlayerState.IDLE)) {
            this.mPlayer.start();
            this.mIsInContinuousPlayingState = true;
            this.mErrorCount = 0;
            this.mPlayerServiceState.notifyPlaying(this.mCurrentTrack.getUri().toString(), this.mCurrentTrack.getDataUri().toString(), this.mCurrentTrack.getPlayqueuePosition(), -1);
        } else if (!isPlaying() && playerState == CastPlayer.PlayerState.PREPARING && (prepareOperation = this.mPrepareOperation) != null) {
            prepareOperation.setStartPlaying(true);
        } else {
            Debug debug = Debug.DEBUG;
            Class<?> cls = getClass();
            debug.logE(cls, "CastService:play ignored play command; service state: " + this.mPlayerServiceState.getState() + " player state: " + this.mCastPlayerState);
        }
    }

    private boolean isPlayerPreparedAndReady() {
        CastPlayer.PlayerState playerState = this.mCastPlayerState;
        return (playerState == CastPlayer.PlayerState.PREPARED || playerState == CastPlayer.PlayerState.STARTED || playerState == CastPlayer.PlayerState.PAUSED || playerState == CastPlayer.PlayerState.COMPLETED) && this.mPlayer != null;
    }

    private boolean isPlaying() {
        return this.mPlayer != null && this.mCastPlayerState == CastPlayer.PlayerState.STARTED;
    }

    private void openCurrentTrack(int i, boolean z, PrepareOperation.PrepareOp prepareOp) {
        this.mSavedPlaybackPosition = i;
        discardWinding();
        if (this.mCurrentTrack == null || this.mPlayerServiceState.getState() == 2 || !prepareCastPlayer(this.mCurrentTrack, z, i, prepareOp)) {
            releaseCastPlayer(true, false);
        }
    }

    private boolean openTrackFromPq(int i, int i2, boolean z, PrepareOperation.PrepareOp prepareOp) {
        if (openTrackFromPlayQueuePos(i) == null || !isTrackPlayable(this.mCurrentTrack)) {
            return false;
        }
        openCurrentTrack(i2, z, prepareOp);
        return true;
    }

    private boolean prepareCastPlayer(Track track, boolean z, int i, PrepareOperation.PrepareOp prepareOp) {
        int playbackPosition = getPlaybackPosition();
        if (this.mPlayer != null || createCastPlayer()) {
            this.mPrepareOperation = new PrepareOperation(this.mCurrentTrack, z, i, playbackPosition, prepareOp);
            this.mPlayer.prepare(track);
            return true;
        }
        return false;
    }

    private void releaseCastPlayer(boolean z, boolean z2) {
        CastPlayer.PlayerState playerState;
        CastPlayer castPlayer = this.mPlayer;
        if (castPlayer != null) {
            if (z && (playerState = this.mCastPlayerState) != CastPlayer.PlayerState.ERROR && playerState != CastPlayer.PlayerState.IDLE) {
                this.mSavedPlaybackPosition = castPlayer.getCurrentPosition();
            } else if (!z) {
                this.mSavedPlaybackPosition = 0;
            }
            this.mIsInContinuousPlayingState = false;
        } else {
            this.mSavedPlaybackPosition = 0;
        }
        this.mPlayer = null;
        this.mReleaseCastPlayerThrowable = new Throwable("mPlayer set to Null");
        this.mErrorCount = 0;
        if (z2) {
            this.mPlayerServiceState.notifyReleased();
        }
        this.mPlayerServiceState.notifyAudioSessionUpdated(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlayQueuePosition(int i, boolean z, boolean z2) {
        Cursor cursor = this.mPlayQueueInfo.getCursor();
        this.mStopOnError = true;
        PrepareOperation.PrepareOp prepareOp = z2 ? PrepareOperation.PrepareOp.SKIP : PrepareOperation.PrepareOp.NONE;
        cursor.moveToPosition(i);
        if (openTrackFromPq(i, 0, z, prepareOp)) {
            return;
        }
        handleError(new BasePlayer.ErrorMessage(0, null, this.mCurrentTrack, true));
        this.mCastPlayerState = CastPlayer.PlayerState.ERROR;
        releaseCastPlayer(true, false);
    }

    private void tearDownCast() {
        GoogleCastConnection googleCastConnection = this.mGoogleCastWrapper;
        if (googleCastConnection != null) {
            googleCastConnection.teardown();
            this.mGoogleCastWrapper = null;
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public int getDuration() {
        super.getDuration();
        if (this.mCurrentTrack != null) {
            if (isPlayerPreparedAndReady()) {
                int duration = this.mPlayer.getDuration();
                this.mCurrentTrack = this.mCurrentTrack.buildUpon().duration(duration).build();
                return duration;
            }
            return this.mCurrentTrack.getDuration();
        }
        return 0;
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public int getPlaybackPosition() {
        super.getPlaybackPosition();
        return isPlayerPreparedAndReady() ? this.mPlayer.getCurrentPosition() : this.mSavedPlaybackPosition;
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void init() {
        super.init();
        this.mEventHandler = new Handler();
        this.mDrmUtils = new DrmUtilsImpl(this.mContext);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer
    protected boolean isTrackPlayable(Uri uri) {
        DrmUtils drmUtils;
        if (!DBUtils.isMediaStoreUri(uri) || (drmUtils = this.mDrmUtils) == null) {
            return false;
        }
        return drmUtils.canForward(uri);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void next() {
        super.next();
        boolean z = Debug.DOLOGGING;
        boolean z2 = true;
        if (!validatePlayQueue()) {
            releaseCastPlayer(true, false);
            return;
        }
        Cursor cursor = this.mPlayQueueInfo.getCursor();
        this.mStopOnError = false;
        if (!findNextPlayableTrack(-1, !this.mIsInContinuousPlayingState)) {
            releaseCastPlayer(true, false);
            return;
        }
        int position = cursor.getPosition();
        this.mPlayqueueDirection = 0;
        if (this.mCastPlayerState != CastPlayer.PlayerState.STARTED && !this.mIsInContinuousPlayingState) {
            z2 = false;
        }
        openTrackFromPq(position, 0, z2, PrepareOperation.PrepareOp.SKIP);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void onAudioFocusChange(int i) {
        super.onAudioFocusChange(i);
    }

    @Override // com.sonyericsson.music.playerservice.googlecast.CastPlayer.CastPlayerListener
    public void onPlayerStateChanged(CastPlayer.PlayerState playerState) {
        CastPlayer.PlayerState playerState2 = this.mCastPlayerState;
        this.mCastPlayerState = playerState;
        int i = AnonymousClass5.$SwitchMap$com$sonyericsson$music$playerservice$googlecast$CastPlayer$PlayerState[playerState.ordinal()];
        boolean z = false;
        if (i == 1) {
            this.mStopOnError = false;
        } else if (i == 2) {
            if (isPlaying() || (playerState2 == CastPlayer.PlayerState.PREPARING && this.mPrepareOperation.shouldStartPlaying())) {
                z = true;
            }
            handleError(new BasePlayer.ErrorMessage(50, null, this.mCurrentTrack, z));
        } else if (i == 3) {
            handleCompleted();
        } else if (i != 4) {
        } else {
            handleOnPrepared();
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        this.mPlayerServiceState.notifySeekDone(this.mCurrentTrack.getUri().toString(), this.mCurrentTrack.getPlayqueuePosition(), getPlaybackPosition());
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void open(Uri uri, int i, int i2, boolean z) {
        super.open(uri, i, i2, z);
        this.mErrorCount = 0;
        this.mStopOnError = true;
        if (!PlayqueueStore.Playqueue.getContentUri().equals(uri)) {
            throw new IllegalStateException("Non-pq not supported");
        }
        int openPlayQueue = openPlayQueue(uri, i);
        if (openPlayQueue <= -1) {
            releaseCastPlayer(true, false);
        } else if (openTrackFromPq(openPlayQueue, i2, z, PrepareOperation.PrepareOp.OPEN)) {
        } else {
            this.mCastPlayerState = CastPlayer.PlayerState.ERROR;
            handleError(new BasePlayer.ErrorMessage(0, null, this.mCurrentTrack, false));
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void pause() {
        super.pause();
        discardWinding();
        boolean z = false;
        this.mIsInContinuousPlayingState = false;
        PrepareOperation prepareOperation = this.mPrepareOperation;
        if (prepareOperation != null) {
            prepareOperation.setStartPlaying(false);
            z = true;
        }
        if (this.mPlayer != null && (isPlaying() || this.mCastPlayerState == CastPlayer.PlayerState.PAUSED)) {
            this.mPlayer.pause();
        } else if (!z) {
            return;
        }
        Track track = this.mCurrentTrack;
        if (track == null) {
            this.mPlayerServiceState.notifyPaused(null, null, 0, false, 0);
            return;
        }
        String uri = track.getUri().toString();
        String uri2 = this.mCurrentTrack.getDataUri().toString();
        this.mPlayerServiceState.notifyPaused(uri, uri2, this.mCurrentTrack.getPlayqueuePosition(), true, 0);
        this.mPlayerServiceState.notifyBuffering(uri, uri2, -1, -102);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void play() {
        super.play();
        this.mStopOnError = true;
        internalPlay();
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer
    protected void playQueueUpdated(boolean z, int i) {
        if (z) {
            pause();
            this.mCurrentTrack = null;
            this.mPlayerServiceState.notifyError(50, null, false, null, null, i);
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void previous() {
        super.previous();
        boolean z = true;
        if (!validatePlayQueue()) {
            releaseCastPlayer(true, false);
            return;
        }
        Cursor cursor = this.mPlayQueueInfo.getCursor();
        this.mStopOnError = false;
        if (!findPreviousPlayableTrack(!this.mIsInContinuousPlayingState)) {
            releaseCastPlayer(true, false);
            return;
        }
        int position = cursor.getPosition();
        this.mPlayqueueDirection = 1;
        if (this.mCastPlayerState != CastPlayer.PlayerState.STARTED && !this.mIsInContinuousPlayingState) {
            z = false;
        }
        openTrackFromPq(position, 0, z, PrepareOperation.PrepareOp.SKIP);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void release() {
        super.release();
        HttpServer httpServer = this.mHttpServer;
        if (httpServer != null) {
            httpServer.stopServer();
            this.mHttpServer = null;
        }
        DrmUtils drmUtils = this.mDrmUtils;
        if (drmUtils != null) {
            drmUtils.close();
        }
        tearDownCast();
        releaseCastPlayer(false, true);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void setPlayQueuePosition(int i, boolean z) {
        super.setPlayQueuePosition(i, z);
        setPlayQueuePosition(i, z, true);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void setPlaybackPosition(int i) {
        super.setPlaybackPosition(i);
        if (isPlayerPreparedAndReady()) {
            this.mPlayer.seekTo(i);
            this.mSavedPlaybackPosition = i;
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void startWinding(boolean z) {
        super.startWinding(z);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void stopWinding() {
        super.stopWinding();
    }
}
