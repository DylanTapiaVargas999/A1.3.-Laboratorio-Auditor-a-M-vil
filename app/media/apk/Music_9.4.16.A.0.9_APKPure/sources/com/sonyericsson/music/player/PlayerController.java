package com.sonyericsson.music.player;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.content.CursorLoader;
import androidx.loader.content.Loader;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.common.CustomHeadsetHookHandler;
import com.sonyericsson.music.common.DrmUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents;
import com.sonyericsson.music.player.PlayerState;
import com.sonyericsson.music.playqueue.provider.PlayqueueProvider;
import com.sonyericsson.music.playqueue.provider.PlayqueueStoreInternal;
import com.sonyericsson.music.proxyservice.aidl.IMediaPlayback;
import com.sonyericsson.music.proxyservice.aidl.MediaPlaybackState;
import java.util.List;
/* loaded from: classes.dex */
public class PlayerController extends Fragment implements Loader.OnLoadCompleteListener, CustomHeadsetHookHandler.HeadsetHookPatternListener {
    private static final long CLEAR_PENDING_DELAY_MS = 1500;
    private static final String[] COLUMNS = {"_id", "title", "artist", "duration", "album", "track_uri", "album_id", "artist_id", "available", PlayqueueStoreInternal.Columns.HD_AUDIO};
    private static final long COMMIT_PLAY_QUEUE_POSITION_DELAY_MS = 350;
    private static final long POSITION_REFRESH_INTERVAL_MS = 500;
    private static final int REFRESH_TRIES_IN_PAUSED_STATE = 5;
    public static final String TAG = "PlayerController";
    private CustomHeadsetHookHandler mHeadsetHookHandler;
    private Cursor mPlayQueueCursor;
    private Loader mPlayQueueLoader;
    private PlayerArtDecoder mPlayerArtDecoder;
    private boolean mServiceIntentsRegistered;
    private final MediaPlaybackWrapper mServiceWrapper;
    private final Handler mHandler = new Handler();
    private final Runnable mPositionRefreshRunnable = new Runnable() { // from class: com.sonyericsson.music.player.PlayerController.1
        @Override // java.lang.Runnable
        public void run() {
            PlayerController.this.refreshState();
        }
    };
    private final Runnable mClearPendingStatesRunnable = new Runnable() { // from class: com.sonyericsson.music.player.PlayerController.2
        @Override // java.lang.Runnable
        public void run() {
            PlayerController.this.clearPendingStates();
        }
    };
    private final CommitPendingPlayQueuePositionRunnable mCommitPendingPlayQueuePositionRunnable = new CommitPendingPlayQueuePositionRunnable();
    private final PlayerStateObservable mObservable = new PlayerStateObservable();
    private PlayerState mPlayerState = PlayerState.EMPTY;
    private PlayerState.LoadingState mLoadingState = PlayerState.LoadingState.IDLE;
    private int mPendingPlayQueuePosition = -1;
    private boolean mPendingPlayQueuePositionCommited = true;
    private int mPendingPlaybackPos = 0;
    private int mRefreshTriesInPausedState = 5;
    private final BroadcastReceiver mMediaPlaybackListener = new BroadcastReceiver() { // from class: com.sonyericsson.music.player.PlayerController.3
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
            if (r3 != false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0082, code lost:
            r3 = r2.this$0;
            r4 = com.sonyericsson.music.player.PlayerState.LoadingState.BUFFERING;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0099, code lost:
            if (r2.this$0.mServiceWrapper.getPlaybackState().getRouteType() == 3) goto L22;
         */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceive(android.content.Context r3, android.content.Intent r4) {
            /*
                r2 = this;
                com.sonyericsson.music.player.PlayerController r0 = com.sonyericsson.music.player.PlayerController.this
                boolean r0 = com.sonyericsson.music.player.PlayerController.m381$$Nest$fgetmServiceIntentsRegistered(r0)
                if (r0 == 0) goto Ld8
                com.sonyericsson.music.player.PlayerController r0 = com.sonyericsson.music.player.PlayerController.this
                com.sonyericsson.music.player.MediaPlaybackWrapper r0 = com.sonyericsson.music.player.PlayerController.m382$$Nest$fgetmServiceWrapper(r0)
                boolean r0 = r0.isServiceSet()
                if (r0 != 0) goto L16
                goto Ld8
            L16:
                java.lang.String r0 = r4.getAction()
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackPreparedIntent(r3)
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto Lc8
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackSkippedIntent(r3)
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto Lc8
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackStartedIntent(r3)
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto Lc8
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackCompletedIntent(r3)
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto Lc8
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackPausedIntent(r3)
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto Lc8
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getPlaybackErrorIntent(r3)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L58
                goto Lc8
            L58:
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getBufferingUpdatedIntent(r3)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L9c
                com.sonyericsson.music.player.PlayerController r3 = com.sonyericsson.music.player.PlayerController.this
                com.sonyericsson.music.player.MediaPlaybackWrapper r3 = com.sonyericsson.music.player.PlayerController.m382$$Nest$fgetmServiceWrapper(r3)
                com.sonyericsson.music.proxyservice.aidl.MediaPlaybackState r3 = r3.getPlaybackState()
                boolean r3 = r3.isBuffering()
                com.sonyericsson.music.player.PlayerController r4 = com.sonyericsson.music.player.PlayerController.this
                com.sonyericsson.music.player.MediaPlaybackWrapper r4 = com.sonyericsson.music.player.PlayerController.m382$$Nest$fgetmServiceWrapper(r4)
                com.sonyericsson.music.proxyservice.aidl.MediaPlaybackState r4 = r4.getPlaybackState()
                boolean r4 = r4.isInPlayQueueMode()
                if (r4 != 0) goto L87
                if (r3 == 0) goto Lc8
            L82:
                com.sonyericsson.music.player.PlayerController r3 = com.sonyericsson.music.player.PlayerController.this
                com.sonyericsson.music.player.PlayerState$LoadingState r4 = com.sonyericsson.music.player.PlayerState.LoadingState.BUFFERING
                goto Lc4
            L87:
                if (r3 != 0) goto L8a
                goto Lc8
            L8a:
                com.sonyericsson.music.player.PlayerController r3 = com.sonyericsson.music.player.PlayerController.this
                com.sonyericsson.music.player.MediaPlaybackWrapper r3 = com.sonyericsson.music.player.PlayerController.m382$$Nest$fgetmServiceWrapper(r3)
                com.sonyericsson.music.proxyservice.aidl.MediaPlaybackState r3 = r3.getPlaybackState()
                int r3 = r3.getRouteType()
                r4 = 3
                if (r3 != r4) goto Lcd
                goto L82
            L9c:
                java.lang.String r3 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackToBePreparedIntent(r3)
                boolean r3 = r0.equals(r3)
                if (r3 == 0) goto Lcd
                android.os.Bundle r3 = r4.getExtras()
                java.lang.String r0 = "IS_LOCAL"
                r1 = 1
                boolean r3 = r3.getBoolean(r0, r1)
                android.os.Bundle r4 = r4.getExtras()
                java.lang.String r0 = "PLAYQUEUE_SUPPORTED"
                r1 = 0
                boolean r4 = r4.getBoolean(r0, r1)
                if (r3 != 0) goto Lc8
                if (r4 == 0) goto Lc8
                com.sonyericsson.music.player.PlayerController r3 = com.sonyericsson.music.player.PlayerController.this
                com.sonyericsson.music.player.PlayerState$LoadingState r4 = com.sonyericsson.music.player.PlayerState.LoadingState.PREPARING
            Lc4:
                com.sonyericsson.music.player.PlayerController.m383$$Nest$fputmLoadingState(r3, r4)
                goto Lcd
            Lc8:
                com.sonyericsson.music.player.PlayerController r3 = com.sonyericsson.music.player.PlayerController.this
                com.sonyericsson.music.player.PlayerState$LoadingState r4 = com.sonyericsson.music.player.PlayerState.LoadingState.IDLE
                goto Lc4
            Lcd:
                com.sonyericsson.music.player.PlayerController r3 = com.sonyericsson.music.player.PlayerController.this
                r4 = 5
                com.sonyericsson.music.player.PlayerController.m384$$Nest$fputmRefreshTriesInPausedState(r3, r4)
                com.sonyericsson.music.player.PlayerController r3 = com.sonyericsson.music.player.PlayerController.this
                r3.refreshState()
            Ld8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.player.PlayerController.AnonymousClass3.onReceive(android.content.Context, android.content.Intent):void");
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.player.PlayerController$4  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$CustomHeadsetHookHandler$ClickState;
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult;

        static {
            int[] iArr = new int[CustomHeadsetHookHandler.ClickState.values().length];
            $SwitchMap$com$sonyericsson$music$common$CustomHeadsetHookHandler$ClickState = iArr;
            try {
                iArr[CustomHeadsetHookHandler.ClickState.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$CustomHeadsetHookHandler$ClickState[CustomHeadsetHookHandler.ClickState.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$CustomHeadsetHookHandler$ClickState[CustomHeadsetHookHandler.ClickState.TRIPLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$CustomHeadsetHookHandler$ClickState[CustomHeadsetHookHandler.ClickState.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[DrmUtils.RightsCheckResult.values().length];
            $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult = iArr2;
            try {
                iArr2[DrmUtils.RightsCheckResult.HAS_DRM_RIGHTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult[DrmUtils.RightsCheckResult.HAS_NO_DRM_RIGHTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class CommitPendingPlayQueuePositionRunnable implements Runnable {
        private boolean mForcePlay = false;

        CommitPendingPlayQueuePositionRunnable() {
        }

        void forcePlay(boolean z) {
            this.mForcePlay = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayerController.this.commitPendingPlayQueuePosition(this.mForcePlay);
        }
    }

    public PlayerController() {
        setRetainInstance(true);
        this.mServiceWrapper = new MediaPlaybackWrapper();
        CustomHeadsetHookHandler customHeadsetHookHandler = new CustomHeadsetHookHandler();
        this.mHeadsetHookHandler = customHeadsetHookHandler;
        customHeadsetHookHandler.setListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPendingStates() {
        this.mPendingPlayQueuePosition = -1;
        this.mPendingPlaybackPos = 0;
        this.mPendingPlayQueuePositionCommited = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitPendingPlayQueuePosition(boolean z) {
        if (this.mPendingPlayQueuePosition != -1) {
            this.mHandler.removeCallbacks(this.mCommitPendingPlayQueuePositionRunnable);
            if (!isServiceSet()) {
                clearPendingStates();
            } else if (this.mPendingPlayQueuePositionCommited) {
            } else {
                this.mServiceWrapper.setQueuePosition(getActivity(), this.mPendingPlayQueuePosition, !z ? getPlayerState().isPlaying() : true);
                this.mPendingPlayQueuePositionCommited = true;
                this.mHandler.postDelayed(this.mClearPendingStatesRunnable, CLEAR_PENDING_DELAY_MS);
            }
        }
    }

    private Loader createLoader() {
        return new CursorLoader(getActivity(), PlayqueueProvider.getPlayqueueContentUri(getActivity()), COLUMNS, null, null, "play_order");
    }

    private void dispatchChanges(PlayerState playerState, PlayerState playerState2) {
        if (playerState.isPlaying() != playerState2.isPlaying()) {
            this.mObservable.dispatchIsPlayingChanged(playerState2);
        }
        if (playerState.getLoadingState() != playerState2.getLoadingState()) {
            this.mObservable.dispatchLoadingStateChanged(playerState2);
        }
        Track currentTrack = playerState.getCurrentTrack();
        Track currentTrack2 = playerState2.getCurrentTrack();
        if (currentTrack != null ? !currentTrack.equalMetadata(currentTrack2) : currentTrack2 != null) {
            this.mObservable.dispatchCurrentTrackChanged(playerState2);
        }
        if (playerState.getCurrentTrackColor() != playerState2.getCurrentTrackColor()) {
            this.mObservable.dispatchCurrentTrackColorChanged(playerState2);
        }
        if (playerState.getRepeatMode() != playerState2.getRepeatMode()) {
            this.mObservable.dispatchRepeatModeChanged(playerState2);
        }
        if (playerState.isShuffle() != playerState2.isShuffle()) {
            this.mObservable.dispatchShuffleChanged(playerState2);
        }
        if (playerState.getPlaybackPosition() != playerState2.getPlaybackPosition()) {
            this.mObservable.dispatchPlaybackPositionChanged(playerState2);
        }
        if (playerState.isInPlayQueueMode() != playerState2.isInPlayQueueMode()) {
            this.mObservable.dispatchIsInPlayQueueModeChanged(playerState2);
        }
        if (!TextUtils.equals(playerState.getRouteId(), playerState2.getRouteId())) {
            this.mObservable.dispatchRouteIdChanged(playerState2);
        }
        if (playerState.getPlayQueueCursor() != playerState2.getPlayQueueCursor() || (isSameMetadata(currentTrack, currentTrack2) && getPlayQueuePos(playerState) != getPlayQueuePos(playerState2))) {
            this.mObservable.dispatchPlayQueueChanged(playerState2);
        }
        if (playerState.getDelayedPauseEndMillis() != playerState2.getDelayedPauseEndMillis()) {
            this.mObservable.dispatchDelayedPauseEndMillisChanged(playerState2);
        }
    }

    private MusicActivity getMusicActivity() {
        FragmentActivity activity = getActivity();
        if (activity == null || !(activity instanceof MusicActivity)) {
            throw new IllegalStateException("no activity " + activity);
        }
        return (MusicActivity) activity;
    }

    private int getPlayQueuePos(PlayerState playerState) {
        Track currentTrack = playerState.getCurrentTrack();
        if (currentTrack != null) {
            return currentTrack.getPlayqueuePosition();
        }
        return -1;
    }

    private boolean isCurrentPlayQueuePosition(int i) {
        PlayerState playerState = getPlayerState();
        return playerState.isInPlayQueueMode() && playerState.getCurrentTrack().getPlayqueuePosition() == i;
    }

    private boolean isSameMetadata(Track track, Track track2) {
        return track == null ? track2 == null : track.equalMetadata(track2);
    }

    private void registerServiceIntents() {
        Context applicationContext = getActivity().getApplicationContext();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(PlaybackControlStateIntents.getTrackPreparedIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackCompletedIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackStartedIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackSkippedIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackPausedIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackSeekedIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getPlaybackErrorIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getShuffleChangedIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getRepeatModeChangedIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getBufferingUpdatedIntent(applicationContext));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackToBePreparedIntent(applicationContext));
        intentFilter.setPriority(PermissionUtils.BroadcastPriorities.BROADCAST_PRIORITY_PLAYER_CONTROLLER_BUFFERING.getPriority());
        if (Build.VERSION.SDK_INT >= 33) {
            applicationContext.registerReceiver(this.mMediaPlaybackListener, intentFilter, PermissionUtils.BROADCAST_PERMISSION, null, 4);
        } else {
            applicationContext.registerReceiver(this.mMediaPlaybackListener, intentFilter, PermissionUtils.BROADCAST_PERMISSION, null);
        }
        this.mServiceIntentsRegistered = true;
    }

    private void schedulePendingPlayQueuePosition(int i, boolean z) {
        this.mHandler.removeCallbacks(this.mCommitPendingPlayQueuePositionRunnable);
        this.mHandler.removeCallbacks(this.mClearPendingStatesRunnable);
        this.mCommitPendingPlayQueuePositionRunnable.forcePlay(z);
        this.mHandler.postDelayed(this.mCommitPendingPlayQueuePositionRunnable, COMMIT_PLAY_QUEUE_POSITION_DELAY_MS);
        this.mPendingPlayQueuePosition = i;
        this.mPendingPlayQueuePositionCommited = false;
        refreshState();
    }

    private void schedulePositionUpdate(boolean z) {
        int i;
        this.mHandler.removeCallbacks(this.mPositionRefreshRunnable);
        if (z) {
            i = 5;
        } else {
            int i2 = this.mRefreshTriesInPausedState;
            if (i2 <= 0) {
                return;
            }
            i = i2 - 1;
        }
        this.mRefreshTriesInPausedState = i;
        this.mHandler.postDelayed(this.mPositionRefreshRunnable, POSITION_REFRESH_INTERVAL_MS);
    }

    private void scheduleRelativePendingPlayQueuePosition(int i) {
        PlayerState playerState = getPlayerState();
        int playqueuePosition = playerState.getCurrentTrack().getPlayqueuePosition();
        int count = playerState.getPlayQueueCursor().getCount();
        schedulePendingPlayQueuePosition((((playqueuePosition + i) % count) + count) % count, false);
    }

    private void unregisterServiceIntents() {
        if (this.mServiceIntentsRegistered) {
            getActivity().getApplicationContext().unregisterReceiver(this.mMediaPlaybackListener);
            this.mServiceIntentsRegistered = false;
        }
    }

    private void unschedulePendingPlayQueuePosition() {
        this.mHandler.removeCallbacks(this.mCommitPendingPlayQueuePositionRunnable);
        this.mHandler.removeCallbacks(this.mClearPendingStatesRunnable);
        this.mPendingPlayQueuePosition = -1;
        this.mPendingPlaybackPos = 0;
        this.mPendingPlayQueuePositionCommited = true;
    }

    private void unschedulePositionUpdate() {
        this.mHandler.removeCallbacks(this.mPositionRefreshRunnable);
    }

    public void enqueue(Uri uri, int i, boolean z) {
        if (isServiceSet()) {
            this.mServiceWrapper.enqueue(uri, i, z);
        }
    }

    public void enqueueTrack(Uri uri, Uri uri2, int i, int i2, boolean z) {
        if (isServiceSet()) {
            this.mServiceWrapper.enqueueTrack(uri, uri2, i, i2, z);
        }
    }

    public MediaPlaybackState getPlaybackState() {
        return isServiceSet() ? this.mServiceWrapper.getPlaybackState() : MediaPlaybackState.DEFAULT;
    }

    public PlayerArtDecoder getPlayerArtDecoder() {
        return this.mPlayerArtDecoder;
    }

    public PlayerState getPlayerState() {
        return this.mPlayerState;
    }

    public boolean handleKeyEvent(int i, KeyEvent keyEvent) {
        if (i != 79) {
            if (i == 126) {
                if (keyEvent.getAction() == 1) {
                    play();
                    return true;
                }
                return true;
            }
            if (i != 127) {
                switch (i) {
                    case 85:
                        break;
                    case 86:
                        break;
                    case 87:
                        if (keyEvent.getAction() == 1) {
                            next();
                            return true;
                        }
                        return true;
                    case 88:
                        if (keyEvent.getAction() == 1) {
                            previous();
                            return true;
                        }
                        return true;
                    case 89:
                    case 90:
                        if (keyEvent.getAction() == 0) {
                            startWinding(i == 90);
                            return true;
                        } else if (keyEvent.getAction() == 1) {
                            stopWinding();
                            return true;
                        } else {
                            return true;
                        }
                    default:
                        return false;
                }
            }
            if (keyEvent.getAction() == 1) {
                pause();
                return true;
            }
            return true;
        }
        if (keyEvent.getAction() == 1) {
            this.mHeadsetHookHandler.handleHeadsetHook();
            return true;
        }
        return true;
    }

    public boolean isServiceSet() {
        return this.mServiceWrapper.isServiceSet();
    }

    public void loadPlayQueueIfEmpty() {
        if (isServiceSet()) {
            this.mPlayQueueLoader.startLoading();
            this.mServiceWrapper.loadPlayQueueIfEmpty();
        }
    }

    public void moveTrack(int i, int i2) {
        if (isServiceSet()) {
            this.mServiceWrapper.moveTrack(i, i2);
        }
    }

    public void next() {
        if (isServiceSet()) {
            this.mPendingPlaybackPos = 0;
            if (getPlayerState().isInPlayQueueMode()) {
                scheduleRelativePendingPlayQueuePosition(1);
            } else {
                this.mServiceWrapper.next();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mPlayerArtDecoder = new PlayerArtDecoder(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Loader createLoader = createLoader();
        this.mPlayQueueLoader = createLoader;
        createLoader.registerListener(0, this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mObservable.unregisterAll();
        this.mPlayQueueLoader.unregisterListener(this);
        this.mPlayQueueLoader.reset();
        this.mPlayQueueCursor = null;
        refreshState();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mPlayerArtDecoder.destroy();
        this.mPlayerArtDecoder = null;
    }

    @Override // com.sonyericsson.music.common.CustomHeadsetHookHandler.HeadsetHookPatternListener
    public void onHeadsetHookPattern(CustomHeadsetHookHandler.ClickState clickState) {
        int i = AnonymousClass4.$SwitchMap$com$sonyericsson$music$common$CustomHeadsetHookHandler$ClickState[clickState.ordinal()];
        if (i == 1) {
            playPause();
        } else if (i == 2) {
            next();
        } else if (i != 3) {
        } else {
            previous();
        }
    }

    @Override // androidx.loader.content.Loader.OnLoadCompleteListener
    public void onLoadComplete(Loader loader, Cursor cursor) {
        this.mPlayQueueCursor = cursor;
        refreshState();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        registerServiceIntents();
        this.mPlayQueueLoader.startLoading();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        unregisterServiceIntents();
        unschedulePendingPlayQueuePosition();
        unschedulePositionUpdate();
        this.mPlayQueueLoader.stopLoading();
    }

    public void open(Uri uri, int i, boolean z) {
        if (isServiceSet()) {
            this.mServiceWrapper.open(getActivity(), uri, i, z);
        }
    }

    public void open(Uri uri, int i, boolean z, int i2) {
        if (isServiceSet()) {
            this.mServiceWrapper.open(getActivity(), uri, i, z, i2);
        }
    }

    public void open(Uri uri, String str, String str2, String str3, int i) {
        if (isServiceSet()) {
            this.mServiceWrapper.open(getActivity(), uri, str, str2, str3, i);
        }
    }

    public void openSmartPlaylist(int i, int i2, boolean z) {
        if (isServiceSet()) {
            this.mServiceWrapper.openSmartPlaylist(getActivity(), i, i2, z);
        }
    }

    public void pause() {
        if (isServiceSet()) {
            this.mServiceWrapper.pause();
        }
    }

    public void pauseDelayed(long j) {
        if (isServiceSet()) {
            this.mServiceWrapper.pauseDelayed(j);
            if (!this.mPlayerState.isPlaying()) {
                this.mRefreshTriesInPausedState = 5;
            }
            refreshState();
        }
    }

    public void play() {
        if (isServiceSet()) {
            this.mServiceWrapper.play();
        }
    }

    public void playPause() {
        Uri uri;
        if (isServiceSet()) {
            PlayerState playerState = getPlayerState();
            if (playerState.isPlaying()) {
                this.mServiceWrapper.pause();
                return;
            }
            MusicActivity musicActivity = getMusicActivity();
            Track currentTrack = playerState.getCurrentTrack();
            if (currentTrack == null || (uri = currentTrack.getUri()) == null) {
                return;
            }
            DrmUtils drmUtils = musicActivity.getDrmUtils();
            int i = AnonymousClass4.$SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult[drmUtils.hasValidRights(uri).ordinal()];
            if (i == 1) {
                this.mServiceWrapper.play();
            } else if (i != 2) {
            } else {
                drmUtils.renewRights(musicActivity, uri);
            }
        }
    }

    public void previous() {
        if (isServiceSet()) {
            this.mPendingPlaybackPos = 0;
            if (!getPlayerState().isInPlayQueueMode() || getPlayerState().getPlaybackPosition() >= 5000) {
                this.mServiceWrapper.prev();
            } else {
                scheduleRelativePendingPlayQueuePosition(-1);
            }
        }
    }

    protected void refreshState() {
        PlayerState playerState = this.mPlayerState;
        this.mPlayerState = this.mServiceWrapper.isServiceSet() ? PlayerState.create(this.mServiceWrapper, this.mPlayQueueCursor, this.mLoadingState, this.mPendingPlayQueuePosition, this.mPendingPlaybackPos, playerState) : PlayerState.EMPTY;
        schedulePositionUpdate(this.mPlayerState.isPlaying());
        dispatchChanges(playerState, this.mPlayerState);
    }

    public void registerPlayerStateListener(PlayerStateListener playerStateListener) {
        this.mObservable.registerObserver(playerStateListener);
    }

    public void removeTrack(int i) {
        if (isServiceSet()) {
            this.mServiceWrapper.removeTrack(i);
        }
    }

    public void removeTracks(List<Uri> list) {
        if (isServiceSet()) {
            this.mServiceWrapper.removeTracks(list);
        }
    }

    public void setClearAudioEnabled(boolean z) {
        if (isServiceSet()) {
            this.mServiceWrapper.setClearAudioEnabled(z);
        }
    }

    public void setMediaRoute(Bundle bundle, String str, List<String> list) {
        if (isServiceSet()) {
            this.mServiceWrapper.setMediaRoute(bundle, str, list);
        }
    }

    public void setPlayQueuePosition(int i, boolean z) {
        if (z || !isCurrentPlayQueuePosition(i)) {
            this.mPendingPlaybackPos = 0;
            schedulePendingPlayQueuePosition(i, z);
        }
    }

    public void setPlaybackPosition(int i) {
        if (isServiceSet()) {
            commitPendingPlayQueuePosition(false);
            if (this.mPendingPlayQueuePosition != -1) {
                this.mPendingPlaybackPos = i;
            } else {
                this.mPendingPlaybackPos = 0;
            }
            this.mServiceWrapper.setPlaybackPosition(i);
            if (!this.mPlayerState.isPlaying()) {
                this.mRefreshTriesInPausedState = 5;
            }
            refreshState();
        }
    }

    public void setRepeatMode(int i) {
        if (isServiceSet()) {
            this.mServiceWrapper.setRepeatMode(i);
        }
    }

    public void setService(IMediaPlayback iMediaPlayback) {
        this.mServiceWrapper.setMediaPlayback(iMediaPlayback);
        refreshState();
        if (iMediaPlayback == null) {
            this.mHeadsetHookHandler.onDestroy();
        } else {
            this.mHeadsetHookHandler.setListener(this);
        }
    }

    public void setShuffle(boolean z) {
        if (isServiceSet()) {
            unschedulePendingPlayQueuePosition();
            this.mServiceWrapper.setShuffle(z);
        }
    }

    public void startWinding(boolean z) {
        if (isServiceSet()) {
            this.mServiceWrapper.startWinding(z);
        }
    }

    public void stopWinding() {
        if (isServiceSet()) {
            this.mServiceWrapper.stopWinding();
        }
    }

    public void unregisterPlayerStateListener(PlayerStateListener playerStateListener) {
        this.mObservable.unregisterObserver(playerStateListener);
    }

    public void updateMediaRouteAndScan() {
        if (isServiceSet()) {
            this.mServiceWrapper.upateMediaRouteAndScan();
        }
    }
}
