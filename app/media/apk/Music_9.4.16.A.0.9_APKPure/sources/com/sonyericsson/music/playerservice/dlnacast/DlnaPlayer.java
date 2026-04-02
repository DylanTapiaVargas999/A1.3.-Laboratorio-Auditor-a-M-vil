package com.sonyericsson.music.playerservice.dlnacast;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import androidx.mediarouter.media.MediaRouter;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.Debug;
import com.sonyericsson.music.common.DrmUtils;
import com.sonyericsson.music.common.DrmUtilsImpl;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.playerservice.BasePlayer;
import com.sonyericsson.music.playerservice.PlayerServiceState;
import com.sonyericsson.music.playerservice.PrepareOperation;
import com.sonyericsson.music.playerservice.dlnacast.RemotePlayer;
import com.sonyericsson.music.playqueue.PlayqueueStore;
import com.sonymobile.music.common.NetworkConnectivityUtil;
/* loaded from: classes.dex */
public class DlnaPlayer extends BasePlayer implements RemotePlayer.RemotePlayerListener {
    private final Context mContext;
    final Runnable mDelayedGetPlaybackPosRunnable;
    private DrmUtils mDrmUtils;
    private int mErrorCount;
    private boolean mIsInContinuousPlayingState;
    private int mPlayqueueDirection;
    private PrepareOperation mPrepareOperation;
    private RemotePlayer mRemotePlayer;
    private boolean mRemotePlayerReleased;
    private volatile RemotePlayer.PlayerState mRemotePlayerState;
    private final MediaRouter.RouteInfo mRouteInfo;
    private int mSavedPlaybackPosition;
    private boolean mStopOnError;
    private Handler mWorkerThreadHandler;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.playerservice.dlnacast.DlnaPlayer$6  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp;

        static {
            int[] iArr = new int[PrepareOperation.PrepareOp.values().length];
            $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp = iArr;
            try {
                iArr[PrepareOperation.PrepareOp.SKIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp[PrepareOperation.PrepareOp.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp[PrepareOperation.PrepareOp.FAST_FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp[PrepareOperation.PrepareOp.REWIND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public DlnaPlayer(Context context, String str, MediaRouter.RouteInfo routeInfo) {
        super(context, str);
        this.mRemotePlayerReleased = false;
        this.mRemotePlayerState = RemotePlayer.PlayerState.END;
        this.mPlayqueueDirection = 0;
        this.mDelayedGetPlaybackPosRunnable = new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.DlnaPlayer.1
            @Override // java.lang.Runnable
            public void run() {
                DlnaPlayer.this.handleOnPlaybackPositionUpdate();
            }
        };
        this.mContext = context;
        this.mRouteInfo = routeInfo;
        this.mRemotePlayer = new RemotePlayer(context, this);
    }

    private void createRemotePlaybackClient() {
        this.mRemotePlayer.createRemoteClient(this.mRouteInfo);
        this.mPlayerServiceState.notifyIdle(false, null, null, 0, -1);
    }

    private void discardWinding() {
    }

    private String getMimeType(Uri uri) {
        Cursor query = this.mContext.getContentResolver().query(uri, new String[]{"mime_type"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    return query.getString(query.getColumnIndexOrThrow("mime_type"));
                }
            } finally {
                query.close();
            }
        }
        return query != null ? null : null;
    }

    private void handleError(BasePlayer.ErrorMessage errorMessage) {
        int i;
        String str;
        String str2;
        int i2;
        PlayerServiceState playerServiceState;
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
                int i3 = this.mErrorCount + 1;
                this.mErrorCount = i3;
                if (i3 >= count) {
                    this.mIsInContinuousPlayingState = false;
                    this.mErrorCount = 0;
                }
                Track track2 = this.mCurrentTrack;
                if (track2 != null) {
                    str = track2.getUri().toString();
                    str2 = this.mCurrentTrack.getDataUri() != null ? this.mCurrentTrack.getDataUri().toString() : null;
                    i = this.mCurrentTrack.getPlayqueuePosition();
                } else {
                    i = 0;
                    str = null;
                    str2 = null;
                }
                this.mPlayerServiceState.notifyBuffering(str, str2, i, -102);
                boolean isNetworkConnected = NetworkConnectivityUtil.isNetworkConnected(this.mContext, 1);
                if (errorCode == 1000000 || !isNetworkConnected) {
                    this.mStopOnError = true;
                    i2 = 1;
                } else {
                    i2 = errorCode;
                }
                if (this.mStopOnError) {
                    playerServiceState = this.mPlayerServiceState;
                } else if (this.mIsInContinuousPlayingState && count > 1) {
                    Track track3 = this.mCurrentTrack;
                    if (track3 != null) {
                        this.mPlayerServiceState.notifyIdle(true, str, str2, track3.getPlayqueuePosition(), -1);
                    }
                    if (this.mPlayqueueDirection == 0) {
                        next();
                        return;
                    } else {
                        previous();
                        return;
                    }
                } else {
                    playerServiceState = this.mPlayerServiceState;
                    i2 = 50;
                }
                playerServiceState.notifyError(i2, null, isPlaying, str, str2, i);
                this.mIsInContinuousPlayingState = false;
                releaseRemotePlaybackClient(false, false, false);
            }
        }
    }

    private void internalPlay() {
        PrepareOperation prepareOperation;
        if (this.mRemotePlayer == null) {
            return;
        }
        discardWinding();
        Track track = this.mCurrentTrack;
        int i = track == null ? 0 : !isTrackPlayable(track) ? 10 : Integer.MIN_VALUE;
        if (i > Integer.MIN_VALUE) {
            releaseRemotePlaybackClient(true, false, false);
            this.mStopOnError = false;
            handleError(new BasePlayer.ErrorMessage(i, null, this.mCurrentTrack, false));
            return;
        }
        RemotePlayer.PlayerState playerState = this.mRemotePlayerState;
        if (!isPlayerPreparedAndReady()) {
            if (openCurrentTrack(this.mSavedPlaybackPosition, true, PrepareOperation.PrepareOp.NONE)) {
                return;
            }
            releaseRemotePlaybackClient(true, false, false);
        } else if (!isPlaying() && (playerState == RemotePlayer.PlayerState.PREPARED || playerState == RemotePlayer.PlayerState.PAUSED)) {
            this.mIsInContinuousPlayingState = this.mRemotePlayer.play();
        } else if (!isPlaying() && playerState == RemotePlayer.PlayerState.PREPARING && (prepareOperation = this.mPrepareOperation) != null) {
            prepareOperation.setStartPlaying(true);
        } else {
            Debug debug = Debug.DEBUG;
            Class<?> cls = getClass();
            debug.logE(cls, "DlnaPlayer:internalPlay ignored play command. mRemotePlayserState: " + this.mRemotePlayerState);
        }
    }

    private boolean isPlayerPreparedAndReady() {
        RemotePlayer.PlayerState playerState = this.mRemotePlayerState;
        return (playerState == RemotePlayer.PlayerState.ERROR || playerState == RemotePlayer.PlayerState.END || playerState == RemotePlayer.PlayerState.COMPLETED || playerState == RemotePlayer.PlayerState.IDLE) ? false : true;
    }

    private boolean isPlaying() {
        return this.mRemotePlayer != null && this.mRemotePlayerState == RemotePlayer.PlayerState.STARTED;
    }

    private void notifyOpenAndSkipAtPrepare(PrepareOperation prepareOperation, Track track) {
        PrepareOperation.PrepareOp operation = prepareOperation.getOperation();
        String uri = track.getDataUri() != null ? track.getDataUri().toString() : null;
        int i = AnonymousClass6.$SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp[operation.ordinal()];
        if (i == 1) {
            this.mPlayerServiceState.notifySkipped(track.getUri().toString(), uri, prepareOperation.getOldPlaybackPos(), track.getPlayqueuePosition());
        } else if (i != 2) {
        } else {
            this.mPlayerServiceState.notifyOpened(track.getUri().toString(), uri, track.getPlayqueuePosition());
        }
    }

    private boolean openCurrentTrack(int i, boolean z, PrepareOperation.PrepareOp prepareOp) {
        this.mSavedPlaybackPosition = i;
        discardWinding();
        Track track = this.mCurrentTrack;
        if (track == null || track.getUri() == null) {
            return false;
        }
        prepareRemotePlaybackClient(this.mCurrentTrack, getMimeType(this.mCurrentTrack.getUri()), z, i, prepareOp);
        return true;
    }

    private boolean openTrackFromPq(int i, int i2, boolean z, PrepareOperation.PrepareOp prepareOp) {
        if (this.mRemotePlayer == null || openTrackFromPlayQueuePos(i) == null || !isTrackPlayable(this.mCurrentTrack)) {
            return false;
        }
        return openCurrentTrack(i2, z, prepareOp);
    }

    private void prepareRemotePlaybackClient(Track track, String str, boolean z, int i, PrepareOperation.PrepareOp prepareOp) {
        int playbackPosition = getPlaybackPosition();
        if (this.mRemotePlayerState == RemotePlayer.PlayerState.END) {
            createRemotePlaybackClient();
        }
        this.mPrepareOperation = new PrepareOperation(track, z, i, playbackPosition, prepareOp);
        if (!z) {
            handleOnPrepared(track, false);
            return;
        }
        if (!this.mRemotePlayer.prepareAndPlayAsync(track, str, i)) {
            handleError(new BasePlayer.ErrorMessage(0, null, track, isPlaying()));
            return;
        }
        this.mIsInContinuousPlayingState = true;
        this.mPlayerServiceState.notifyBuffering(this.mCurrentTrack.getUri().toString(), this.mCurrentTrack.getDataUri() != null ? this.mCurrentTrack.getDataUri().toString() : null, this.mCurrentTrack.getPlayqueuePosition(), -101);
    }

    private void releaseRemotePlaybackClient(boolean z, boolean z2, boolean z3) {
        if (this.mRemotePlayer != null) {
            if (z && this.mRemotePlayerState != RemotePlayer.PlayerState.ERROR && this.mRemotePlayerState != RemotePlayer.PlayerState.IDLE && this.mRemotePlayerState != RemotePlayer.PlayerState.END) {
                this.mSavedPlaybackPosition = this.mRemotePlayer.getCurrentPosition();
            } else if (!z) {
                this.mSavedPlaybackPosition = 0;
            }
            this.mIsInContinuousPlayingState = false;
            RemotePlayer remotePlayer = this.mRemotePlayer;
            if (z3) {
                remotePlayer.synchronousReleaseRemoteClient();
            } else {
                remotePlayer.releaseRemoteClient();
            }
        } else {
            this.mSavedPlaybackPosition = 0;
        }
        this.mErrorCount = 0;
        if (z2) {
            this.mPlayerServiceState.notifyReleased();
        }
        this.mPlayerServiceState.notifyAudioSessionUpdated(-1);
    }

    private void setPlayQueuePosition(int i, boolean z, boolean z2) {
        if (this.mRemotePlayer == null) {
            return;
        }
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mDelayedGetPlaybackPosRunnable);
        }
        this.mStopOnError = true;
        if (openTrackFromPq(i, 0, z, z2 ? PrepareOperation.PrepareOp.SKIP : PrepareOperation.PrepareOp.NONE)) {
            return;
        }
        releaseRemotePlaybackClient(true, false, false);
    }

    public void contextDestroyed() {
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mWorkerThreadHandler = null;
        if (this.mRemotePlayerReleased) {
            return;
        }
        releaseRemotePlaybackClient(false, true, true);
        this.mRemotePlayer = null;
        this.mRemotePlayerReleased = true;
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public int getDuration() {
        if (this.mRemotePlayer == null || !isPlayerPreparedAndReady()) {
            Track track = this.mCurrentTrack;
            return track != null ? track.getDuration() : super.getDuration();
        }
        return this.mRemotePlayer.getDuration();
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public int getPlaybackPosition() {
        if (this.mRemotePlayer == null || !isPlayerPreparedAndReady()) {
            int i = this.mSavedPlaybackPosition;
            return i > 0 ? i : super.getPlaybackPosition();
        }
        return this.mRemotePlayer.getCurrentPosition();
    }

    void handleOnCompletion(Track track) {
        Track track2;
        if (this.mRemotePlayer == null || (track2 = this.mCurrentTrack) == null || !track2.isSame(track, true)) {
            return;
        }
        this.mStopOnError = false;
        this.mSavedPlaybackPosition = 0;
        String uri = this.mCurrentTrack.getUri().toString();
        String uri2 = this.mCurrentTrack.getDataUri() != null ? this.mCurrentTrack.getDataUri().toString() : null;
        int playqueuePosition = this.mCurrentTrack.getPlayqueuePosition();
        this.mPlayerServiceState.notifyIdle(true, uri, uri2, playqueuePosition, -1);
        if (this.mIsInContinuousPlayingState) {
            int i = this.mRepeatMode;
            if (i != 1) {
                if (i == 2) {
                    setPlayQueuePosition(getPlayQueuePosition(), true, false);
                    return;
                } else if (i != 0) {
                    return;
                } else {
                    Cursor cursor = this.mPlayQueueInfo.getCursor();
                    if (cursor == null) {
                        setPlaybackPosition(0);
                        this.mPlayerServiceState.notifySkipped(uri, uri2, 0, 0);
                        this.mPlayerServiceState.notifyPaused(uri, uri2, playqueuePosition, true, 0);
                        this.mIsInContinuousPlayingState = false;
                        releaseRemotePlaybackClient(false, false, false);
                        return;
                    } else if (cursor.isLast()) {
                        this.mIsInContinuousPlayingState = false;
                        this.mPlayerServiceState.notifyPaused(uri, uri2, playqueuePosition, true, 0);
                    }
                }
            }
            next();
        }
    }

    void handleOnError(Track track, int i) {
        if (this.mRemotePlayer == null) {
            return;
        }
        handleError(new BasePlayer.ErrorMessage(i, null, track, isPlaying()));
    }

    void handleOnPlaybackPositionUpdate() {
        if (this.mCurrentTrack == null || this.mRemotePlayer == null) {
            return;
        }
        this.mPlayerServiceState.notifySeekDone(this.mCurrentTrack.getUri().toString(), this.mCurrentTrack.getPlayqueuePosition(), getPlaybackPosition());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void handleOnPrepared(com.sonyericsson.music.common.Track r13, boolean r14) {
        /*
            r12 = this;
            com.sonyericsson.music.playerservice.dlnacast.RemotePlayer r0 = r12.mRemotePlayer
            if (r0 == 0) goto Lcb
            com.sonyericsson.music.playerservice.PrepareOperation r0 = r12.mPrepareOperation
            if (r0 == 0) goto Lcb
            com.sonyericsson.music.common.Track r0 = r0.getTrack()
            if (r0 == 0) goto Lcb
            com.sonyericsson.music.playerservice.PrepareOperation r0 = r12.mPrepareOperation
            com.sonyericsson.music.common.Track r0 = r0.getTrack()
            r1 = 1
            boolean r13 = r0.isSame(r13, r1)
            if (r13 == 0) goto Lcb
            com.sonyericsson.music.common.Track r13 = r12.mCurrentTrack
            if (r13 != 0) goto L21
            goto Lcb
        L21:
            com.sonyericsson.music.playerservice.PrepareOperation r13 = r12.mPrepareOperation
            com.sonyericsson.music.playerservice.PrepareOperation$PrepareOp r13 = r13.getOperation()
            int[] r0 = com.sonyericsson.music.playerservice.dlnacast.DlnaPlayer.AnonymousClass6.$SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp
            int r2 = r13.ordinal()
            r0 = r0[r2]
            r2 = 0
            if (r0 == r1) goto L3e
            r3 = 2
            if (r0 == r3) goto L3e
            r3 = 3
            if (r0 == r3) goto L3c
            r3 = 4
            if (r0 == r3) goto L3c
            goto L45
        L3c:
            r0 = r1
            goto L46
        L3e:
            com.sonyericsson.music.playerservice.PrepareOperation r0 = r12.mPrepareOperation
            com.sonyericsson.music.common.Track r3 = r12.mCurrentTrack
            r12.notifyOpenAndSkipAtPrepare(r0, r3)
        L45:
            r0 = r2
        L46:
            com.sonyericsson.music.playerservice.PrepareOperation r3 = r12.mPrepareOperation
            int r3 = r3.getPlaybackPos()
            boolean r4 = r12.isPlayerPreparedAndReady()
            if (r4 == 0) goto L59
            com.sonyericsson.music.playerservice.dlnacast.RemotePlayer r4 = r12.mRemotePlayer
            int r4 = r4.getDuration()
            goto L5f
        L59:
            com.sonyericsson.music.common.Track r4 = r12.mCurrentTrack
            int r4 = r4.getDuration()
        L5f:
            if (r3 <= r4) goto L62
            r3 = r4
        L62:
            if (r14 != 0) goto L69
            if (r3 <= 0) goto L69
            r12.setPlaybackPosition(r3)
        L69:
            com.sonyericsson.music.playerservice.PrepareOperation r4 = r12.mPrepareOperation
            boolean r4 = r4.shouldStartPlaying()
            if (r4 == 0) goto L76
            if (r14 != 0) goto L76
            r12.internalPlay()
        L76:
            r5 = 0
            if (r4 != 0) goto L7f
            if (r14 == 0) goto L7f
            r12.pause()
            goto Lc9
        L7f:
            if (r0 == 0) goto L8b
            com.sonyericsson.music.playerservice.PrepareOperation$PrepareOp r14 = com.sonyericsson.music.playerservice.PrepareOperation.PrepareOp.FAST_FORWARD
            if (r13 != r14) goto L86
            goto L87
        L86:
            r1 = r2
        L87:
            r12.startWinding(r1)
            goto Lc9
        L8b:
            if (r14 != 0) goto Lc9
            com.sonyericsson.music.common.Track r13 = r12.mCurrentTrack
            android.net.Uri r13 = r13.getUri()
            java.lang.String r13 = r13.toString()
            com.sonyericsson.music.common.Track r14 = r12.mCurrentTrack
            android.net.Uri r14 = r14.getDataUri()
            if (r14 == 0) goto Laa
            com.sonyericsson.music.common.Track r14 = r12.mCurrentTrack
            android.net.Uri r14 = r14.getDataUri()
            java.lang.String r14 = r14.toString()
            goto Lab
        Laa:
            r14 = r5
        Lab:
            com.sonyericsson.music.common.Track r0 = r12.mCurrentTrack
            int r0 = r0.getPlayqueuePosition()
            com.sonyericsson.music.playerservice.PlayerServiceState r6 = r12.mPlayerServiceState
            r10 = 0
            r11 = 0
            r7 = r13
            r8 = r14
            r9 = r0
            r6.notifyPaused(r7, r8, r9, r10, r11)
            com.sonyericsson.music.playerservice.PlayerServiceState r1 = r12.mPlayerServiceState
            r4 = -102(0xffffffffffffff9a, float:NaN)
            r1.notifyBuffering(r13, r14, r0, r4)
            r12.releaseRemotePlaybackClient(r2, r2, r2)
            if (r3 < 0) goto Lc9
            r12.mSavedPlaybackPosition = r3
        Lc9:
            r12.mPrepareOperation = r5
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.playerservice.dlnacast.DlnaPlayer.handleOnPrepared(com.sonyericsson.music.common.Track, boolean):void");
    }

    void handlePlayingStateUpdated(boolean z) {
        if (this.mRemotePlayer == null && this.mCurrentTrack == null) {
            return;
        }
        String uri = this.mCurrentTrack.getUri().toString();
        String uri2 = this.mCurrentTrack.getDataUri() != null ? this.mCurrentTrack.getDataUri().toString() : null;
        int playqueuePosition = this.mCurrentTrack.getPlayqueuePosition();
        this.mPlayerServiceState.notifyBuffering(uri, uri2, playqueuePosition, -102);
        if (!z) {
            this.mPlayerServiceState.notifyPaused(uri, uri2, playqueuePosition, true, 0);
            return;
        }
        this.mPlayerServiceState.notifyPlaying(uri, uri2, playqueuePosition, -1);
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.postDelayed(this.mDelayedGetPlaybackPosRunnable, 2000L);
            this.mWorkerThreadHandler.postDelayed(this.mDelayedGetPlaybackPosRunnable, 5000L);
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void init() {
        super.init();
        this.mDrmUtils = new DrmUtilsImpl(this.mContext);
        this.mWorkerThreadHandler = new Handler();
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer
    protected boolean isTrackPlayable(Uri uri) {
        DrmUtils drmUtils;
        if (!DBUtils.isMediaStoreUri(uri) || (drmUtils = this.mDrmUtils) == null) {
            return true;
        }
        return (drmUtils.hasValidRights(uri) == DrmUtils.RightsCheckResult.HAS_DRM_RIGHTS) && this.mDrmUtils.canForward(uri);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void next() {
        super.next();
        if (this.mRemotePlayer == null) {
            return;
        }
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mDelayedGetPlaybackPosRunnable);
        }
        if (!validatePlayQueue()) {
            releaseRemotePlaybackClient(true, false, false);
            return;
        }
        Cursor cursor = this.mPlayQueueInfo.getCursor();
        this.mStopOnError = false;
        boolean findNextPlayableTrack = findNextPlayableTrack(-1, !this.mIsInContinuousPlayingState);
        if (findNextPlayableTrack) {
            int position = cursor.getPosition();
            this.mPlayqueueDirection = 0;
            findNextPlayableTrack = openTrackFromPq(position, 0, this.mRemotePlayerState == RemotePlayer.PlayerState.STARTED || this.mIsInContinuousPlayingState, PrepareOperation.PrepareOp.SKIP);
        }
        if (findNextPlayableTrack) {
            return;
        }
        releaseRemotePlaybackClient(true, false, false);
    }

    @Override // com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.RemotePlayerListener
    public void onCompletion(final Track track) {
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.DlnaPlayer.3
                @Override // java.lang.Runnable
                public void run() {
                    DlnaPlayer.this.handleOnCompletion(track);
                }
            });
        }
    }

    @Override // com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.RemotePlayerListener
    public void onError(final Track track, final int i) {
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.DlnaPlayer.2
                @Override // java.lang.Runnable
                public void run() {
                    DlnaPlayer.this.handleOnError(track, i);
                }
            });
        }
    }

    @Override // com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.RemotePlayerListener
    public void onPlaybackPositionUpdate() {
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.postDelayed(this.mDelayedGetPlaybackPosRunnable, 2000L);
        }
    }

    @Override // com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.RemotePlayerListener
    public void onPrepared(final Track track) {
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.DlnaPlayer.4
                @Override // java.lang.Runnable
                public void run() {
                    DlnaPlayer.this.handleOnPrepared(track, true);
                }
            });
        }
    }

    @Override // com.sonyericsson.music.playerservice.dlnacast.RemotePlayer.RemotePlayerListener
    public void onUpdateState(final RemotePlayer.PlayerState playerState) {
        this.mRemotePlayerState = playerState;
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            if (playerState == RemotePlayer.PlayerState.STARTED || playerState == RemotePlayer.PlayerState.PAUSED) {
                handler.post(new Runnable() { // from class: com.sonyericsson.music.playerservice.dlnacast.DlnaPlayer.5
                    @Override // java.lang.Runnable
                    public void run() {
                        DlnaPlayer.this.handlePlayingStateUpdated(playerState == RemotePlayer.PlayerState.STARTED);
                    }
                });
            }
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void open(Uri uri, int i, int i2, boolean z) {
        super.open(uri, i, i2, z);
        if (this.mRemotePlayer == null) {
            return;
        }
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mDelayedGetPlaybackPosRunnable);
        }
        this.mErrorCount = 0;
        this.mStopOnError = true;
        if (!PlayqueueStore.Playqueue.getContentUri().equals(uri)) {
            throw new IllegalStateException("Non-pq not supported");
        }
        int openPlayQueue = openPlayQueue(uri, i);
        if (openPlayQueue <= -1) {
            releaseRemotePlaybackClient(true, false, false);
        } else if (openTrackFromPq(openPlayQueue, i2, z, PrepareOperation.PrepareOp.OPEN)) {
        } else {
            handleError(new BasePlayer.ErrorMessage(0, null, this.mCurrentTrack, false));
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void pause() {
        boolean z;
        super.pause();
        if (this.mRemotePlayer == null) {
            return;
        }
        discardWinding();
        this.mIsInContinuousPlayingState = false;
        PrepareOperation prepareOperation = this.mPrepareOperation;
        if (prepareOperation != null) {
            prepareOperation.setStartPlaying(false);
            z = true;
        } else {
            z = false;
        }
        if (isPlaying()) {
            this.mRemotePlayer.pause();
        } else if (!z) {
            return;
        }
        Track track = this.mCurrentTrack;
        String uri = track != null ? track.getUri().toString() : null;
        Track track2 = this.mCurrentTrack;
        Uri dataUri = track2 != null ? track2.getDataUri() : null;
        String uri2 = dataUri != null ? dataUri.toString() : null;
        Track track3 = this.mCurrentTrack;
        int playqueuePosition = track3 != null ? track3.getPlayqueuePosition() : 0;
        this.mPlayerServiceState.notifyBuffering(uri, uri2, playqueuePosition, -102);
        if (this.mCurrentTrack != null) {
            this.mPlayerServiceState.notifyPaused(uri, uri2, playqueuePosition, true, 0);
        } else {
            this.mPlayerServiceState.notifyPaused(null, null, 0, false, 0);
        }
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
            this.mPlayerServiceState.notifyBuffering(null, null, 0, -102);
            this.mPlayerServiceState.notifyError(50, null, false, null, null, i);
            releaseRemotePlaybackClient(false, false, false);
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void previous() {
        super.previous();
        if (this.mRemotePlayer == null) {
            return;
        }
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mDelayedGetPlaybackPosRunnable);
        }
        if (!validatePlayQueue()) {
            releaseRemotePlaybackClient(true, false, false);
            return;
        }
        Cursor cursor = this.mPlayQueueInfo.getCursor();
        this.mStopOnError = false;
        boolean findPreviousPlayableTrack = findPreviousPlayableTrack(!this.mIsInContinuousPlayingState);
        if (findPreviousPlayableTrack) {
            int position = cursor.getPosition();
            this.mPlayqueueDirection = 1;
            findPreviousPlayableTrack = openTrackFromPq(position, 0, this.mRemotePlayerState == RemotePlayer.PlayerState.STARTED || this.mIsInContinuousPlayingState, PrepareOperation.PrepareOp.SKIP);
        }
        if (findPreviousPlayableTrack) {
            return;
        }
        releaseRemotePlaybackClient(true, false, false);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void release() {
        super.release();
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mWorkerThreadHandler = null;
        if (!this.mRemotePlayerReleased) {
            releaseRemotePlaybackClient(false, true, false);
            this.mRemotePlayer = null;
            this.mRemotePlayerReleased = true;
        }
        DrmUtils drmUtils = this.mDrmUtils;
        if (drmUtils != null) {
            drmUtils.close();
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void setPlayQueuePosition(int i, boolean z) {
        super.setPlayQueuePosition(i, z);
        setPlayQueuePosition(i, z, true);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void setPlaybackPosition(int i) {
        super.setPlaybackPosition(i);
        if (this.mRemotePlayer == null || this.mCurrentTrack == null) {
            return;
        }
        Handler handler = this.mWorkerThreadHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mDelayedGetPlaybackPosRunnable);
        }
        PrepareOperation prepareOperation = this.mPrepareOperation;
        if (prepareOperation != null) {
            prepareOperation.setPlaybackPos(i);
        }
        RemotePlayer.PlayerState playerState = this.mRemotePlayerState;
        if (!isPlayerPreparedAndReady()) {
            this.mSavedPlaybackPosition = i;
        } else if (playerState == RemotePlayer.PlayerState.PREPARED || playerState == RemotePlayer.PlayerState.STARTED || playerState == RemotePlayer.PlayerState.PAUSED) {
            this.mSavedPlaybackPosition = i;
            this.mRemotePlayer.setPlaybackPos(i);
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void startWinding(boolean z) {
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void stopWinding() {
    }
}
