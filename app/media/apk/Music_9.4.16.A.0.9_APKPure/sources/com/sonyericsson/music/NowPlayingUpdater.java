package com.sonyericsson.music;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.player.PlayerController;
import com.sonyericsson.music.player.PlayerState;
import com.sonyericsson.music.player.PlayerStateListener;
import com.sonyericsson.music.playqueue.provider.PlayqueueStoreInternal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
/* loaded from: classes.dex */
public class NowPlayingUpdater {
    private static final String RETAIN_KEY_INFO = "now_playing_info";
    private static final String RETAIN_KEY_TASK = "now_playing_task";
    private static final Executor sNowPlayingExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.sonyericsson.music.NowPlayingUpdater.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "NowPlayingThread");
            thread.setPriority(1);
            return thread;
        }
    });
    private MusicActivity mActivity;
    private NowPlayingInfo mNowPlayingInfo;
    NowPlayingTask mNowPlayingTask;
    private PlayerController mPlayerController;
    private PlayerStateListener mPlayerStateListener;
    final List<NowPlayingInfoListener> mFocusStateListeners = Collections.synchronizedList(new ArrayList());
    final List<NowPlayingInfoListener> mPlayStateListeners = Collections.synchronizedList(new ArrayList());
    private boolean mRefreshOnConnect = false;
    private boolean mChangeTypeFocused = false;
    private final PlayerStateListener mFinalPlayerStateListener = new PlayerStateListener.PlayerStateAdapter() { // from class: com.sonyericsson.music.NowPlayingUpdater.2
        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onCurrentTrackChanged(PlayerState playerState) {
            NowPlayingUpdater.this.fetchNowPlayingInfo(playerState, false, new NowPlayingInfo.State(playerState.isPlaying() ? 1 : 2, true));
        }

        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onIsInPlayQueueModeChanged(PlayerState playerState) {
            int i;
            boolean z;
            if (playerState.isInPlayQueueMode()) {
                i = playerState.isPlaying() ? 1 : 2;
                z = true;
            } else {
                i = 0;
                z = false;
            }
            NowPlayingUpdater.this.fetchNowPlayingInfo(playerState, true, new NowPlayingInfo.State(i, z));
        }

        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onIsPlayingChanged(PlayerState playerState) {
            NowPlayingUpdater.this.fetchNowPlayingInfo(playerState, false, new NowPlayingInfo.State(playerState.isPlaying() ? 1 : 2, false));
        }

        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onLoadingStateChanged(PlayerState playerState) {
            NowPlayingUpdater.this.fetchNowPlayingInfo(playerState, false, new NowPlayingInfo.State(playerState.getLoadingState() == PlayerState.LoadingState.IDLE ? playerState.isPlaying() ? 1 : 2 : 4, false));
        }

        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onPlayQueueChanged(PlayerState playerState) {
            NowPlayingUpdater.this.fetchNowPlayingInfo(playerState, true, new NowPlayingInfo.State(playerState.isPlaying() ? 1 : 2, true));
        }
    };
    private final MediaServiceConnection mServiceConnectionListener = new MediaServiceConnection() { // from class: com.sonyericsson.music.NowPlayingUpdater.3
        @Override // com.sonyericsson.music.MediaServiceConnection
        public void onMediaServiceConnected(PlayerController playerController) {
            NowPlayingUpdater.this.mPlayerController = playerController;
            if (NowPlayingUpdater.this.mRefreshOnConnect) {
                NowPlayingUpdater.this.mRefreshOnConnect = false;
                PlayerState playerState = playerController.getPlayerState();
                int i = playerState.isPlaying() ? 1 : 2;
                NowPlayingUpdater nowPlayingUpdater = NowPlayingUpdater.this;
                nowPlayingUpdater.fetchNowPlayingInfo(playerState, true, new NowPlayingInfo.State(i, nowPlayingUpdater.mChangeTypeFocused));
            }
            NowPlayingUpdater.this.registerPlayerStateListener();
        }

        @Override // com.sonyericsson.music.MediaServiceConnection
        public void onMediaServiceDisconnected() {
            NowPlayingUpdater.this.unregisterPlayerStateListener();
            NowPlayingUpdater.this.mPlayerController = null;
        }
    };

    /* renamed from: com.sonyericsson.music.NowPlayingUpdater$4  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$NowPlayingUpdater$ChangeType;

        static {
            int[] iArr = new int[ChangeType.values().length];
            $SwitchMap$com$sonyericsson$music$NowPlayingUpdater$ChangeType = iArr;
            try {
                iArr[ChangeType.PLAY_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$NowPlayingUpdater$ChangeType[ChangeType.FOCUS_CHANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum ChangeType {
        FOCUS_CHANGE,
        PLAY_CHANGE
    }

    /* loaded from: classes.dex */
    public static class NowPlayingInfo {
        private final int mPlayOrder;
        private final int mPlayQueuePosition;
        private final Uri mSourceUri;
        private State mState;
        private final Uri mTrackUri;

        /* loaded from: classes.dex */
        public static class State {
            public static final int LOADING = 4;
            public static final int NONE = 0;
            public static final int PAUSED = 2;
            public static final int PLAYING = 1;
            private boolean mChangeTypeFocused;
            private int mStateValue;

            public State(int i, boolean z) {
                this.mStateValue = i;
                this.mChangeTypeFocused = z;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof State) && this.mStateValue == ((State) obj).mStateValue;
            }

            public int hashCode() {
                return this.mStateValue;
            }

            public boolean isInLoadingState() {
                return (this.mStateValue & 4) == 4;
            }

            public boolean isInPausedState() {
                return (this.mStateValue & 2) == 2;
            }

            public boolean isInPlayingState() {
                return (this.mStateValue & 1) == 1;
            }

            public boolean isNoState() {
                return this.mStateValue == 0;
            }

            public boolean reportAsChangeTypeFocused() {
                return this.mChangeTypeFocused;
            }

            public void setReportAsChangeTypeFocused() {
                this.mChangeTypeFocused = true;
            }
        }

        public NowPlayingInfo(Uri uri, int i, Uri uri2, State state, int i2) {
            this.mSourceUri = uri;
            this.mPlayOrder = i;
            this.mTrackUri = uri2;
            this.mState = state;
            this.mPlayQueuePosition = i2;
        }

        public boolean equals(Object obj) {
            Uri uri;
            State state;
            if (this == obj) {
                return true;
            }
            if (obj instanceof NowPlayingInfo) {
                NowPlayingInfo nowPlayingInfo = (NowPlayingInfo) obj;
                Uri uri2 = this.mTrackUri;
                return uri2 != null && uri2.equals(nowPlayingInfo.mTrackUri) && this.mPlayOrder == nowPlayingInfo.mPlayOrder && (uri = this.mSourceUri) != null && uri.equals(nowPlayingInfo.mSourceUri) && (state = this.mState) != null && state.equals(nowPlayingInfo.mState) && this.mPlayQueuePosition == nowPlayingInfo.mPlayQueuePosition;
            }
            return false;
        }

        public int getPlayOrder() {
            return this.mPlayOrder;
        }

        public int getPlayQueuePosition() {
            return this.mPlayQueuePosition;
        }

        public Uri getSourceUri() {
            return this.mSourceUri;
        }

        public State getState() {
            return this.mState;
        }

        public Uri getTrackUri() {
            return this.mTrackUri;
        }

        public int hashCode() {
            int i = this.mPlayOrder;
            Uri uri = this.mTrackUri;
            if (uri != null) {
                i += uri.hashCode();
            }
            Uri uri2 = this.mSourceUri;
            if (uri2 != null) {
                i += uri2.hashCode();
            }
            State state = this.mState;
            if (state != null) {
                i += state.hashCode();
            }
            return i + this.mPlayQueuePosition;
        }

        public void setState(State state) {
            this.mState = state;
        }
    }

    /* loaded from: classes.dex */
    public interface NowPlayingInfoListener {
        void onNowPlayingInfoChanged(NowPlayingInfo nowPlayingInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class NowPlayingTask extends AsyncTask<Object, Void, NowPlayingInfo> {
        private Context mContext;
        private boolean mIsFinished = false;
        private final boolean mNotify;
        private NowPlayingInfo mNowPlayingInfo;
        private final NowPlayingInfo.State mState;
        private NowPlayingUpdater mUpdater;

        NowPlayingTask(Context context, NowPlayingUpdater nowPlayingUpdater, boolean z, NowPlayingInfo.State state) {
            this.mContext = context.getApplicationContext();
            this.mUpdater = nowPlayingUpdater;
            this.mNotify = z;
            this.mState = state;
        }

        void attach(NowPlayingUpdater nowPlayingUpdater) {
            this.mUpdater = nowPlayingUpdater;
        }

        void detach() {
            this.mUpdater = null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.AsyncTask
        public NowPlayingInfo doInBackground(Object... objArr) {
            int intValue = ((Integer) objArr[0]).intValue();
            Uri uri = (Uri) objArr[1];
            Cursor cursor = null;
            r5 = null;
            r5 = null;
            NowPlayingInfo nowPlayingInfo = null;
            try {
                Cursor query = this.mContext.getContentResolver().query(PlayqueueStoreInternal.PlayqueueEntrySource.getContentUri(this.mContext, intValue), new String[]{"uri", "play_order"}, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            String string = query.getString(query.getColumnIndex("uri"));
                            int i = query.getInt(query.getColumnIndex("play_order"));
                            if (string != null) {
                                nowPlayingInfo = new NowPlayingInfo(Uri.parse(string), i, uri, this.mState, intValue);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (query != null) {
                    query.close();
                }
                return nowPlayingInfo;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        void doPostExecute() {
            NowPlayingUpdater nowPlayingUpdater = this.mUpdater;
            if (nowPlayingUpdater != null) {
                nowPlayingUpdater.onNowPlayingInfoAvailable(this.mNowPlayingInfo, this.mNotify);
            }
        }

        boolean isDoInBackgroundFinished() {
            return this.mIsFinished;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(NowPlayingInfo nowPlayingInfo) {
            this.mIsFinished = true;
            this.mNowPlayingInfo = nowPlayingInfo;
            doPostExecute();
        }
    }

    private void addFocusStateListener(NowPlayingInfoListener nowPlayingInfoListener) {
        if (this.mFocusStateListeners.contains(nowPlayingInfoListener)) {
            return;
        }
        this.mFocusStateListeners.add(nowPlayingInfoListener);
    }

    private void addPlayStateListener(NowPlayingInfoListener nowPlayingInfoListener) {
        if (this.mPlayStateListeners.contains(nowPlayingInfoListener)) {
            return;
        }
        this.mPlayStateListeners.add(nowPlayingInfoListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchNowPlayingInfo(PlayerState playerState, boolean z, NowPlayingInfo.State state) {
        int i;
        Uri uri;
        NowPlayingTask nowPlayingTask = this.mNowPlayingTask;
        if (nowPlayingTask != null) {
            nowPlayingTask.cancel(true);
            if (this.mNowPlayingTask.mState != null && this.mNowPlayingTask.mState.reportAsChangeTypeFocused()) {
                state.setReportAsChangeTypeFocused();
            }
        }
        if (playerState.isInPlayQueueMode()) {
            Track currentTrack = playerState.getCurrentTrack();
            if (currentTrack != null) {
                i = currentTrack.getPlayqueuePosition();
                uri = currentTrack.getUri();
            } else {
                i = 0;
                uri = null;
            }
            NowPlayingTask nowPlayingTask2 = new NowPlayingTask(this.mActivity, this, z, state);
            this.mNowPlayingTask = nowPlayingTask2;
            nowPlayingTask2.executeOnExecutor(sNowPlayingExecutor, Integer.valueOf(i), uri);
        }
    }

    private void removePlayStateListener(NowPlayingInfoListener nowPlayingInfoListener) {
        if (nowPlayingInfoListener != null) {
            this.mPlayStateListeners.remove(nowPlayingInfoListener);
        }
    }

    public void addChangeListener(NowPlayingInfoListener nowPlayingInfoListener, ChangeType changeType) {
        int i;
        boolean z = false;
        if (changeType == ChangeType.PLAY_CHANGE) {
            addPlayStateListener(nowPlayingInfoListener);
            PlayerController playerController = this.mPlayerController;
            if (playerController != null) {
                i = playerController.getPlayerState().isPlaying() ? 1 : 2;
            }
            i = 0;
        } else {
            if (changeType == ChangeType.FOCUS_CHANGE) {
                addFocusStateListener(nowPlayingInfoListener);
                i = 0;
                z = true;
            }
            i = 0;
        }
        PlayerController playerController2 = this.mPlayerController;
        if (playerController2 == null) {
            this.mRefreshOnConnect = true;
            this.mChangeTypeFocused = z;
        } else if (this.mNowPlayingTask == null || z) {
            fetchNowPlayingInfo(playerController2.getPlayerState(), true, new NowPlayingInfo.State(i, z));
        }
    }

    public void addListener(NowPlayingInfoListener nowPlayingInfoListener) {
        addChangeListener(nowPlayingInfoListener, ChangeType.FOCUS_CHANGE);
    }

    void onNowPlayingInfoAvailable(NowPlayingInfo nowPlayingInfo, boolean z) {
        boolean z2 = true;
        if (nowPlayingInfo != null && !z && nowPlayingInfo.equals(this.mNowPlayingInfo)) {
            z2 = false;
        }
        this.mNowPlayingInfo = nowPlayingInfo;
        if (z2) {
            if (nowPlayingInfo == null || nowPlayingInfo.getState().reportAsChangeTypeFocused()) {
                Collection<NowPlayingInfoListener> synchronizedCollection = Collections.synchronizedCollection(this.mFocusStateListeners);
                synchronized (synchronizedCollection) {
                    try {
                        for (NowPlayingInfoListener nowPlayingInfoListener : synchronizedCollection) {
                            nowPlayingInfoListener.onNowPlayingInfoChanged(this.mNowPlayingInfo);
                        }
                    } finally {
                    }
                }
            }
            NowPlayingInfo nowPlayingInfo2 = this.mNowPlayingInfo;
            if (nowPlayingInfo2 == null || !nowPlayingInfo2.getState().isNoState()) {
                Collection<NowPlayingInfoListener> synchronizedCollection2 = Collections.synchronizedCollection(this.mPlayStateListeners);
                synchronized (synchronizedCollection2) {
                    try {
                        for (NowPlayingInfoListener nowPlayingInfoListener2 : synchronizedCollection2) {
                            nowPlayingInfoListener2.onNowPlayingInfoChanged(this.mNowPlayingInfo);
                        }
                    } finally {
                    }
                }
            }
        }
        this.mNowPlayingTask = null;
    }

    public void registerPlayerStateListener() {
        PlayerController playerController = this.mPlayerController;
        if (playerController == null || this.mPlayerStateListener != null) {
            return;
        }
        PlayerStateListener playerStateListener = this.mFinalPlayerStateListener;
        this.mPlayerStateListener = playerStateListener;
        playerController.registerPlayerStateListener(playerStateListener);
    }

    public void removeChangeListener(NowPlayingInfoListener nowPlayingInfoListener, ChangeType changeType) {
        int i = AnonymousClass4.$SwitchMap$com$sonyericsson$music$NowPlayingUpdater$ChangeType[changeType.ordinal()];
        if (i == 1) {
            removePlayStateListener(nowPlayingInfoListener);
        } else if (i != 2) {
        } else {
            removeListener(nowPlayingInfoListener);
        }
    }

    public void removeListener(NowPlayingInfoListener nowPlayingInfoListener) {
        if (nowPlayingInfoListener != null) {
            this.mFocusStateListeners.remove(nowPlayingInfoListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void start(MusicActivity musicActivity) {
        this.mActivity = musicActivity;
        musicActivity.addMusicServiceConnectedListener(this.mServiceConnectionListener);
        this.mNowPlayingInfo = (NowPlayingInfo) RetainManager.getInstance().remove(RETAIN_KEY_INFO);
        NowPlayingTask nowPlayingTask = (NowPlayingTask) RetainManager.getInstance().remove(RETAIN_KEY_TASK);
        this.mNowPlayingTask = nowPlayingTask;
        if (nowPlayingTask != null) {
            nowPlayingTask.attach(this);
            if (this.mNowPlayingTask.isDoInBackgroundFinished()) {
                this.mNowPlayingTask.doPostExecute();
                this.mNowPlayingTask = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void stop() {
        RetainManager.getInstance().put(RETAIN_KEY_INFO, this.mNowPlayingInfo);
        if (!this.mFocusStateListeners.isEmpty()) {
            this.mFocusStateListeners.clear();
        }
        if (!this.mPlayStateListeners.isEmpty()) {
            this.mPlayStateListeners.clear();
        }
        NowPlayingTask nowPlayingTask = this.mNowPlayingTask;
        if (nowPlayingTask != null && !nowPlayingTask.isDoInBackgroundFinished() && !this.mNowPlayingTask.isCancelled()) {
            RetainManager.getInstance().put(RETAIN_KEY_TASK, this.mNowPlayingTask);
            this.mNowPlayingTask.detach();
            this.mNowPlayingTask = null;
        }
        unregisterPlayerStateListener();
        this.mActivity.removeMusicServiceConnectedListener(this.mServiceConnectionListener);
        this.mActivity = null;
    }

    public void unregisterPlayerStateListener() {
        PlayerStateListener playerStateListener;
        PlayerController playerController = this.mPlayerController;
        if (playerController == null || (playerStateListener = this.mPlayerStateListener) == null) {
            return;
        }
        playerController.unregisterPlayerStateListener(playerStateListener);
        this.mPlayerStateListener = null;
    }
}
