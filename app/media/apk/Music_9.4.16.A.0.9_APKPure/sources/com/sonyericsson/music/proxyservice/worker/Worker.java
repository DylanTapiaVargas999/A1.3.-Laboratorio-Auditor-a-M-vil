package com.sonyericsson.music.proxyservice.worker;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.sonyericsson.music.Constants;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.Debug;
import com.sonyericsson.music.common.GawUtils;
import com.sonyericsson.music.common.HandlerBasedBroadcastReceiver;
import com.sonyericsson.music.common.LocalBroadcastManagerFactory;
import com.sonyericsson.music.common.MediaStoreUriMatcher;
import com.sonyericsson.music.common.PaletteUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.common.TrackFactory;
import com.sonyericsson.music.datacollection.firebase.FirebaseAnalyticsProxy;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents;
import com.sonyericsson.music.playerservice.PlayerCallbacks;
import com.sonyericsson.music.playerservice.PlayerService;
import com.sonyericsson.music.playerservice.dlnacast.DlnaPlayer;
import com.sonyericsson.music.playerservice.localplayer.LocalPlayer;
import com.sonyericsson.music.playerutil.PlayerCallbacksInternal;
import com.sonyericsson.music.playqueue.PlayqueueStore;
import com.sonyericsson.music.playqueue.provider.PlayqueueProvider;
import com.sonyericsson.music.proxyservice.ProxyServiceUtils;
import com.sonyericsson.music.proxyservice.playbackeventhandling.DataPlatformHandler;
import com.sonyericsson.music.proxyservice.playbackeventhandling.PlayTimeLogger;
import com.sonyericsson.music.proxyservice.playbackeventhandling.RecentlyPlayedLogger;
import com.sonyericsson.music.proxyservice.worker.WorkerInternalUpdate;
import com.sonyericsson.music.proxyservice.worker.WorkerListener;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.GoogleAnalyticsProxy;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Worker extends Handler {
    private static final int ALL_TRACKS_LIMIT = 50;
    static final int HANDLE_PLAYQUEUE_UPDATE_DELAY = 200;
    static final long PLAYBACK_POSITION_DEFAULT_RETURN_VALUE = 0;
    private static final int TASK_WORKER_RELEASE = 100000;
    private static boolean sIsTest = false;
    private ArtDecoder mArtDecoder;
    private final BroadcastReceiver mBroadcastReceiver;
    Context mContext;
    private CurrentArt mCurrentArt;
    Track mCurrentTrack;
    private String mGaPlayType;
    private boolean mIsReleased;
    private LastPlayedInfo mLastPlayedInfo;
    Track mLastRemoteControlTrack;
    MainThreadHandler mMainThreadHandler;
    private PlayQueue mPlayQueue;
    boolean mPlayQueueOperatedOn;
    Uri mPlayQueueUri;
    private Handler mPlaybackEventHandler;
    private List<HandlerBasedBroadcastReceiver> mPlaybackEventHandlers;
    PlayerService mPlayer;
    private final PlayQueueObserver mPlayqueueObserver;
    Track mPreviousTrack;
    boolean mRegisteredPlayQueueObserver;
    private volatile int mRepeatMode;
    private final WindingTracker mWindingTracker;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CurrentArt {
        private Bitmap mCurrentAlbumArt;
        private Uri mCurrentTrackUri;
        private boolean mIsLowRamDevice;

        CurrentArt(Context context) {
            this.mIsLowRamDevice = checkLowRamDevice(context);
        }

        private static boolean checkLowRamDevice(Context context) {
            return ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        }

        void clear() {
            this.mCurrentTrackUri = null;
            this.mCurrentAlbumArt = null;
        }

        Bitmap get(Uri uri) {
            Bitmap bitmap;
            if (this.mIsLowRamDevice || uri == null || !uri.equals(this.mCurrentTrackUri) || (bitmap = this.mCurrentAlbumArt) == null) {
                return null;
            }
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            return this.mCurrentAlbumArt.copy(config, false);
        }

        void set(Uri uri, Bitmap bitmap) {
            if (this.mIsLowRamDevice) {
                return;
            }
            this.mCurrentTrackUri = uri;
            this.mCurrentAlbumArt = bitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class PlayQueueObserver extends ContentObserver {
        public PlayQueueObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            Worker worker = Worker.this;
            if (worker.mRegisteredPlayQueueObserver) {
                worker.removeMessages(23);
                Worker.this.sendEmptyMessageDelayed(23, 200L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class WindingTracker {
        private static final int TRACK_PLAYBACK_POS = 0;
        private Handler mHandler;
        boolean mSeekForward = true;
        boolean mStopped = true;

        @SuppressLint({"HandlerLeak"})
        public WindingTracker(Looper looper) {
            this.mHandler = new Handler(looper) { // from class: com.sonyericsson.music.proxyservice.worker.Worker.WindingTracker.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what != 0) {
                        return;
                    }
                    int playbackPosition = Worker.this.getPlaybackPosition(true);
                    Worker worker = Worker.this;
                    MainThreadHandler mainThreadHandler = worker.mMainThreadHandler;
                    String trackSeekedIntent = PlaybackControlStateIntents.getTrackSeekedIntent(worker.mContext);
                    Worker worker2 = Worker.this;
                    mainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.SeekUpdate(trackSeekedIntent, worker2.mCurrentTrack, playbackPosition, worker2.isPlaying(), null, WindingTracker.this.mSeekForward));
                    Worker.this.mMainThreadHandler.postToMain(15, playbackPosition, -1, null);
                    WindingTracker windingTracker = WindingTracker.this;
                    if (windingTracker.mStopped) {
                        removeMessages(0);
                    } else {
                        windingTracker.sendTrackPlaybackPosMsg(500);
                    }
                }
            };
        }

        boolean isWinding() {
            return !this.mStopped;
        }

        void sendTrackPlaybackPosMsg(int i) {
            this.mHandler.sendEmptyMessageDelayed(0, i);
        }

        void start(boolean z) {
            this.mStopped = false;
            this.mSeekForward = z;
            sendTrackPlaybackPosMsg(0);
        }

        void stop() {
            this.mStopped = true;
        }
    }

    public Worker(Looper looper, Context context, WorkerListener workerListener) {
        super(looper);
        this.mRepeatMode = 1;
        this.mPlayQueueOperatedOn = false;
        this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.sonyericsson.music.proxyservice.worker.Worker.1
            private void audioSessionUpdated(Intent intent) {
                Worker.this.mMainThreadHandler.postToMain(19, intent.getIntExtra(PlayerCallbacksInternal.EXTRA_AUDIO_SESSION_ID, -1), -1, null);
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private void handleError(android.content.Intent r12) {
                /*
                    r11 = this;
                    java.lang.String r0 = "com.sonyericsson.music.playerservice.playercallbacks.EXTRA_PLAYLIST_POSITION"
                    r1 = 0
                    int r5 = r12.getIntExtra(r0, r1)
                    java.lang.String r0 = "com.sonyericsson.music.playerservice.playercallbacks.EXTRA_TRACK_URI"
                    java.lang.String r6 = r12.getStringExtra(r0)
                    r0 = 0
                    if (r6 == 0) goto L15
                    android.net.Uri r2 = android.net.Uri.parse(r6)
                    goto L16
                L15:
                    r2 = r0
                L16:
                    com.sonyericsson.music.proxyservice.worker.Worker r3 = com.sonyericsson.music.proxyservice.worker.Worker.this
                    com.sonyericsson.music.common.Track r4 = r3.mCurrentTrack
                    java.lang.String r3 = "com.sonyericsson.music.playerservice.playercallbacks.EXTRA_ERROR_CODE"
                    int r8 = r12.getIntExtra(r3, r1)
                    com.sonyericsson.music.proxyservice.worker.Worker r3 = com.sonyericsson.music.proxyservice.worker.Worker.this
                    com.sonyericsson.music.common.Track r3 = r3.mCurrentTrack
                    r9 = -1
                    r10 = 1
                    if (r3 == 0) goto L37
                    if (r2 == 0) goto L37
                    boolean r3 = r3.isSame(r6)
                    if (r3 != 0) goto L37
                    r7 = 0
                L31:
                    r2 = r11
                    r3 = r12
                    r2.updateTrackAndPlayingState(r3, r4, r5, r6, r7)
                    goto L4c
                L37:
                    r3 = 10
                    if (r8 != r3) goto L45
                    com.sonyericsson.music.proxyservice.worker.Worker r3 = com.sonyericsson.music.proxyservice.worker.Worker.this
                    com.sonyericsson.music.common.Track r3 = r3.mCurrentTrack
                    if (r3 == 0) goto L45
                    if (r2 == 0) goto L45
                    r7 = 1
                    goto L31
                L45:
                    com.sonyericsson.music.proxyservice.worker.Worker r2 = com.sonyericsson.music.proxyservice.worker.Worker.this
                    com.sonyericsson.music.proxyservice.worker.MainThreadHandler r2 = r2.mMainThreadHandler
                    r2.postToMain(r10, r1, r9, r0)
                L4c:
                    com.sonyericsson.music.proxyservice.worker.Worker r1 = com.sonyericsson.music.proxyservice.worker.Worker.this
                    monitor-enter(r1)
                    com.sonyericsson.music.proxyservice.worker.Worker r2 = com.sonyericsson.music.proxyservice.worker.Worker.this     // Catch: java.lang.Throwable -> L70 android.os.RemoteException -> L72
                    com.sonyericsson.music.playerservice.PlayerService r2 = r2.mPlayer     // Catch: java.lang.Throwable -> L70 android.os.RemoteException -> L72
                    if (r2 == 0) goto L8d
                    java.lang.String r2 = r2.getPlayerId()     // Catch: java.lang.Throwable -> L70 android.os.RemoteException -> L72
                    boolean r2 = com.sonyericsson.music.proxyservice.ProxyServiceUtils.isLocalPlayer(r2)     // Catch: java.lang.Throwable -> L70 android.os.RemoteException -> L72
                    if (r2 != 0) goto L8d
                    if (r8 != r10) goto L8d
                    com.sonyericsson.music.proxyservice.worker.Worker r2 = com.sonyericsson.music.proxyservice.worker.Worker.this     // Catch: java.lang.Throwable -> L70 android.os.RemoteException -> L72
                    com.sonyericsson.music.proxyservice.worker.Worker.m479$$Nest$mreleasePlayer(r2)     // Catch: java.lang.Throwable -> L70 android.os.RemoteException -> L72
                    com.sonyericsson.music.proxyservice.worker.Worker r2 = com.sonyericsson.music.proxyservice.worker.Worker.this     // Catch: java.lang.Throwable -> L70 android.os.RemoteException -> L72
                    com.sonyericsson.music.proxyservice.worker.MainThreadHandler r2 = r2.mMainThreadHandler     // Catch: java.lang.Throwable -> L70 android.os.RemoteException -> L72
                    r3 = 9
                    r2.postToMain(r3, r9, r10, r0)     // Catch: java.lang.Throwable -> L70 android.os.RemoteException -> L72
                    goto L8d
                L70:
                    r12 = move-exception
                    goto Lb8
                L72:
                    r2 = move-exception
                    java.lang.String r3 = "SemcMusicPlayer"
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
                    r4.<init>()     // Catch: java.lang.Throwable -> L70
                    java.lang.String r5 = "Worker handleError: "
                    r4.append(r5)     // Catch: java.lang.Throwable -> L70
                    java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L70
                    r4.append(r2)     // Catch: java.lang.Throwable -> L70
                    java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L70
                    android.util.Log.e(r3, r2)     // Catch: java.lang.Throwable -> L70
                L8d:
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L70
                    java.lang.String r1 = "com.sonyericsson.music.playerservice.playercallbacks.EXTRA_ERROR_MESSAGE"
                    java.lang.String r1 = r12.getStringExtra(r1)
                    java.lang.String r2 = "com.sonyericsson.music.playerservice.playercallbacks.EXTRA_ERROR_TITLE"
                    java.lang.String r2 = r12.getStringExtra(r2)
                    java.lang.String r3 = "com.sonyericsson.music.playerservice.playercallbacks.EXTRA_ERROR_PLAYING"
                    boolean r12 = r12.getBooleanExtra(r3, r10)
                    com.sonyericsson.music.proxyservice.worker.Worker r3 = com.sonyericsson.music.proxyservice.worker.Worker.this
                    com.sonyericsson.music.proxyservice.worker.MainThreadHandler r3 = r3.mMainThreadHandler
                    com.sonyericsson.music.proxyservice.worker.WorkerInternalUpdate$PlaybackError r4 = new com.sonyericsson.music.proxyservice.worker.WorkerInternalUpdate$PlaybackError
                    r4.<init>(r8, r2, r1, r12)
                    r12 = 12
                    r3.postToMain(r12, r9, r9, r4)
                    com.sonyericsson.music.proxyservice.worker.Worker r12 = com.sonyericsson.music.proxyservice.worker.Worker.this
                    com.sonyericsson.music.proxyservice.worker.MainThreadHandler r12 = r12.mMainThreadHandler
                    r1 = 16
                    r12.postToMain(r1, r10, r9, r0)
                    return
                Lb8:
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L70
                    throw r12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.proxyservice.worker.Worker.AnonymousClass1.handleError(android.content.Intent):void");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void handlePlaybackIntent(Intent intent) {
                String action = intent.getAction();
                Worker worker = Worker.this;
                if (worker.mPlayer == null || worker.isShuttingDown() || !isCorrectPlayer(intent)) {
                    return;
                }
                if (!PlayerCallbacks.ACTION_PLAYER_STATE.equals(action)) {
                    if (!PlayerCallbacks.ACTION_PLAYBACK_INFO.equals(action)) {
                        if (PlayerCallbacksInternal.ACTION_AUDIO_SESSION_UPDATE.equals(action)) {
                            audioSessionUpdated(intent);
                            return;
                        }
                        return;
                    }
                    int intExtra = intent.getIntExtra(PlayerCallbacks.EXTRA_PLAYBACK_POSITION_CHANGED, -1);
                    if (intExtra > -1) {
                        playbackPosChanged(intExtra);
                        return;
                    }
                    return;
                }
                String stringExtra = intent.getStringExtra(PlayerCallbacks.EXTRA_STATE);
                String stringExtra2 = intent.getStringExtra(PlayerCallbacks.EXTRA_TRACK_URI);
                Uri parse = stringExtra2 != null ? Uri.parse(stringExtra2) : null;
                Track track = Worker.this.mCurrentTrack;
                if (track != null && parse != null && track.isSame(parse.toString()) && updateTrackWithDataUri(intent)) {
                    Worker worker2 = Worker.this;
                    worker2.mMainThreadHandler.postToMain(7, -1, -1, worker2.mCurrentTrack);
                }
                if (PlayerCallbacks.STATE_IDLE.equals(stringExtra)) {
                    trackCompleted(intent, parse);
                } else if (PlayerCallbacks.STATE_OPENED.equals(stringExtra) && parse != null) {
                    trackOpened(intent, parse);
                } else if (PlayerCallbacks.STATE_SKIPPED.equals(stringExtra) && parse != null) {
                    trackSkipped(intent, parse);
                } else if (PlayerCallbacks.STATE_PLAYING.equals(stringExtra) && parse != null) {
                    trackPlaying(intent, stringExtra2);
                } else if (PlayerCallbacks.STATE_PAUSED.equals(stringExtra) && parse != null) {
                    trackPaused(intent, stringExtra2);
                } else if (PlayerCallbacks.STATE_BUFFERING.equals(stringExtra) && parse != null) {
                    trackBuffering(intent, stringExtra2);
                } else if (PlayerCallbacks.STATE_SEEK_DONE.equals(stringExtra) && parse != null) {
                    trackSeekDone(intent, stringExtra2);
                } else if (PlayerCallbacks.STATE_ERROR.equals(stringExtra)) {
                    handleError(intent);
                } else if (PlayerCallbacks.STATE_RELEASED.equals(stringExtra)) {
                    synchronized (Worker.this) {
                        Worker.this.mPlayer = null;
                    }
                    Worker.this.notifyPlayerReleased(intent.getStringExtra(PlayerCallbacks.EXTRA_PLAYER_ID), 0, false, true);
                }
            }

            private boolean isCorrectPlayer(Intent intent) {
                String stringExtra = intent.getStringExtra(PlayerCallbacks.EXTRA_PLAYER_ID);
                return stringExtra != null && stringExtra.equals(Worker.this.mPlayer.getPlayerId());
            }

            private void logRecentlyPlayed(String str) {
                Track track = Worker.this.mCurrentTrack;
                if (track == null || track.getUri() == null) {
                    return;
                }
                String currentPlayingContainerUri = Worker.this.mPlayQueue.getCurrentPlayingContainerUri(Worker.this.mCurrentTrack.getPlayqueuePosition());
                if (replaceWithAlbumContainerUri(currentPlayingContainerUri)) {
                    currentPlayingContainerUri = ContentUris.withAppendedId(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, Worker.this.mCurrentTrack.getAlbumId()).toString();
                }
                String str2 = currentPlayingContainerUri;
                Worker worker = Worker.this;
                RecentlyPlayedLogger.buildRecentlyPlayedIntent(worker.mContext, worker.mCurrentTrack.getUri().toString(), Worker.this.mCurrentTrack.getId(), Worker.this.mCurrentTrack.getPlayqueuePosition(), str2, System.currentTimeMillis(), str, true);
            }

            private void playbackPosChanged(int i) {
                Worker.this.mMainThreadHandler.postToMain(2, i, -1, null);
                Worker worker = Worker.this;
                MainThreadHandler mainThreadHandler = worker.mMainThreadHandler;
                String trackSeekedIntent = PlaybackControlStateIntents.getTrackSeekedIntent(worker.mContext);
                Worker worker2 = Worker.this;
                mainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.SeekUpdate(trackSeekedIntent, worker2.mCurrentTrack, i, worker2.isPlaying(), null, true));
            }

            private void postSaveLastPlayed(int i) {
                Worker.this.removeMessages(15);
                Worker.this.obtainMessage(15, new SaveLastPlayedTask(i)).sendToTarget();
            }

            private boolean replaceWithAlbumContainerUri(String str) {
                return str == null || MediaStoreUriMatcher.getUriType(Uri.parse(str)) == 3;
            }

            private void trackBuffering(Intent intent, String str) {
                int intExtra = intent.getIntExtra(PlayerCallbacks.EXTRA_BUFFERING_PROGRESS, -1);
                Track track = Worker.this.mCurrentTrack;
                if (track == null || !track.isSame(str) || intExtra == -1) {
                    return;
                }
                Worker worker = Worker.this;
                worker.mMainThreadHandler.postToMain(8, intExtra, -1, worker.mCurrentTrack);
            }

            private void trackCompleted(Intent intent, Uri uri) {
                Track track;
                boolean booleanExtra = intent.getBooleanExtra(PlayerCallbacks.EXTRA_TRACK_COMPLETED, false);
                if (booleanExtra && uri != null && (track = Worker.this.mCurrentTrack) != null && track.isSame(uri.toString())) {
                    Worker.this.mMainThreadHandler.postToMain(1, 0, 100, null);
                    Worker worker = Worker.this;
                    MainThreadHandler mainThreadHandler = worker.mMainThreadHandler;
                    String trackCompletedIntent = PlaybackControlStateIntents.getTrackCompletedIntent(worker.mContext);
                    Track track2 = Worker.this.mCurrentTrack;
                    mainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(trackCompletedIntent, track2, track2.getDuration(), Worker.this.isPlaying(), null));
                    logRecentlyPlayed(PlaybackControlStateIntents.getTrackCompletedIntent(Worker.this.mContext));
                    Worker worker2 = Worker.this;
                    worker2.mPreviousTrack = worker2.mCurrentTrack;
                }
                if (booleanExtra) {
                    Worker.this.mPlayQueueOperatedOn = true;
                }
            }

            private void trackOpened(Intent intent, Uri uri) {
                Track createNonPlayqueueTrack;
                WorkerListener.NotificationInfo notificationInfo;
                String uri2 = uri.toString();
                int intExtra = intent.getIntExtra(PlayerCallbacks.EXTRA_PLAYLIST_POSITION, 0);
                Track track = Worker.this.mCurrentTrack;
                if (track == null || !track.isSame(uri2)) {
                    if (DBUtils.isPlayQueueModeUri(Worker.this.mContext, uri)) {
                        createNonPlayqueueTrack = TrackFactory.createTrackFromPlayqueue(Worker.this.mContext, intExtra);
                        if (createNonPlayqueueTrack == null || !createNonPlayqueueTrack.isSame(uri.toString())) {
                            return;
                        }
                    } else {
                        createNonPlayqueueTrack = TrackFactory.createNonPlayqueueTrack(Worker.this.mContext, uri);
                    }
                    Worker.this.mCurrentTrack = createNonPlayqueueTrack;
                    updateTrackWithDataUri(intent);
                } else if (Worker.this.mCurrentTrack.isSame(uri2)) {
                    Worker worker = Worker.this;
                    worker.mCurrentTrack = worker.mCurrentTrack.buildUpon().playqueuePosition(intExtra).build();
                }
                Worker.this.updateDuration(false);
                boolean isPlaying = Worker.this.isPlaying();
                int playbackPosition = Worker.this.mPlayer.getPlaybackPosition();
                Worker worker2 = Worker.this;
                worker2.mMainThreadHandler.postToMain(3, playbackPosition, isPlaying ? 1 : 0, worker2.mCurrentTrack);
                Bitmap bitmap = null;
                Worker.this.mMainThreadHandler.postToMain(2, playbackPosition, -1, null);
                if (isPlaying) {
                    bitmap = Worker.this.getAlbumArtFromCurrentTrack();
                    notificationInfo = new WorkerListener.NotificationInfo(Worker.this.mCurrentTrack.getTitle(), Worker.this.mCurrentTrack.getArtist(), bitmap, true);
                } else {
                    notificationInfo = null;
                }
                Worker.this.updateRemoteControlMetadata(bitmap);
                Worker worker3 = Worker.this;
                worker3.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackPreparedIntent(worker3.mContext), Worker.this.mCurrentTrack, 0, isPlaying, notificationInfo));
            }

            private void trackPaused(Intent intent, String str) {
                int intExtra = intent.getIntExtra(PlayerCallbacks.EXTRA_PAUSED_REASON, 0);
                Track track = Worker.this.mCurrentTrack;
                if (track != null && track.isSame(str)) {
                    Worker.this.mMainThreadHandler.postToMain(1, 0, intExtra, null);
                    int playbackPosition = Worker.this.getPlaybackPosition(false);
                    WorkerListener.NotificationInfo notificationInfo = new WorkerListener.NotificationInfo(Worker.this.mCurrentTrack.getTitle(), Worker.this.mCurrentTrack.getArtist(), Worker.this.getAlbumArtFromCurrentTrack(), false);
                    Worker worker = Worker.this;
                    worker.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackPausedIntent(worker.mContext), Worker.this.mCurrentTrack, playbackPosition, false, notificationInfo));
                    Worker.this.mMainThreadHandler.postToMain(16, intExtra != 2 ? 2 : 1, playbackPosition, null);
                }
                postSaveLastPlayed(Worker.this.mPlayer.getPlaybackPosition());
            }

            private void trackPlaying(Intent intent, String str) {
                Track track = Worker.this.mCurrentTrack;
                if (track == null || !track.isSame(str)) {
                    return;
                }
                Worker worker = Worker.this;
                worker.mPlayQueueOperatedOn = true;
                worker.updateDuration(true);
                int playbackPosition = Worker.this.mPlayer.getPlaybackPosition();
                Worker.this.mMainThreadHandler.postToMain(2, playbackPosition, -1, null);
                postSaveLastPlayed(playbackPosition);
                Bitmap albumArtFromCurrentTrack = Worker.this.getAlbumArtFromCurrentTrack();
                WorkerListener.NotificationInfo notificationInfo = new WorkerListener.NotificationInfo(Worker.this.mCurrentTrack.getTitle(), Worker.this.mCurrentTrack.getArtist(), albumArtFromCurrentTrack, Worker.this.isPlaying());
                Worker.this.updateRemoteControlMetadata(albumArtFromCurrentTrack);
                Worker worker2 = Worker.this;
                MainThreadHandler mainThreadHandler = worker2.mMainThreadHandler;
                String trackStartedIntent = PlaybackControlStateIntents.getTrackStartedIntent(worker2.mContext);
                Worker worker3 = Worker.this;
                mainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(trackStartedIntent, worker3.mCurrentTrack, worker3.getPlaybackPosition(false), Worker.this.isPlaying(), notificationInfo));
                logRecentlyPlayed(PlaybackControlStateIntents.getTrackStartedIntent(Worker.this.mContext));
                Worker.this.mMainThreadHandler.postToMain(16, 3, playbackPosition, null);
            }

            private void trackSeekDone(Intent intent, String str) {
                int intExtra = intent.getIntExtra(PlayerCallbacks.EXTRA_PLAYBACK_POSITION_CHANGED, -1);
                Track track = Worker.this.mCurrentTrack;
                if (track == null || !track.isSame(str) || intExtra <= -1) {
                    return;
                }
                Worker.this.mMainThreadHandler.postToMain(2, intExtra, -1, null);
            }

            private void trackSkipped(Intent intent, Uri uri) {
                Track createNonPlayqueueTrack;
                Worker.this.mPlayQueueOperatedOn = true;
                int intExtra = intent.getIntExtra(PlayerCallbacks.EXTRA_PLAYLIST_POSITION, 0);
                int intExtra2 = intent.getIntExtra(PlayerCallbacks.EXTRA_OLD_PLAYBACK_POSITION, 0);
                boolean isPlaying = Worker.this.isPlaying();
                Track track = Worker.this.mCurrentTrack;
                if (track == null || !track.isSame(uri.toString())) {
                    if (DBUtils.isPlayQueueModeUri(Worker.this.mContext, uri)) {
                        createNonPlayqueueTrack = TrackFactory.createTrackFromPlayqueue(Worker.this.mContext, intExtra);
                        if (createNonPlayqueueTrack == null || !createNonPlayqueueTrack.isSame(uri.toString())) {
                            return;
                        }
                    } else {
                        createNonPlayqueueTrack = TrackFactory.createNonPlayqueueTrack(Worker.this.mContext, uri);
                    }
                    Worker.this.mCurrentTrack = createNonPlayqueueTrack;
                    updateTrackWithDataUri(intent);
                }
                Worker.this.updateDuration(false);
                Worker worker = Worker.this;
                worker.mMainThreadHandler.postToMain(4, 0, isPlaying ? 1 : 0, worker.mCurrentTrack);
                Worker worker2 = Worker.this;
                if (worker2.mPreviousTrack != null) {
                    WorkerListener.NotificationInfo notificationInfo = new WorkerListener.NotificationInfo(Worker.this.mCurrentTrack.getTitle(), Worker.this.mCurrentTrack.getArtist(), worker2.getAlbumArtFromCurrentTrack(), Worker.this.isPlaying());
                    Worker worker3 = Worker.this;
                    MainThreadHandler mainThreadHandler = worker3.mMainThreadHandler;
                    String trackSkippedIntent = PlaybackControlStateIntents.getTrackSkippedIntent(worker3.mContext);
                    Worker worker4 = Worker.this;
                    mainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackSkippedUpdate(trackSkippedIntent, worker4.mPreviousTrack, worker4.mCurrentTrack, intExtra2, isPlaying, notificationInfo));
                }
            }

            private void updateTrackAndPlayingState(Intent intent, Track track, int i, String str, boolean z) {
                Track createTrackFromPlayqueue = TrackFactory.createTrackFromPlayqueue(Worker.this.mContext, i);
                if (createTrackFromPlayqueue == null || !createTrackFromPlayqueue.isSame(str)) {
                    return;
                }
                Worker.this.mCurrentTrack = createTrackFromPlayqueue;
                updateTrackWithDataUri(intent);
                Bitmap albumArtFromCurrentTrack = Worker.this.getAlbumArtFromCurrentTrack();
                WorkerListener.NotificationInfo notificationInfo = new WorkerListener.NotificationInfo(Worker.this.mCurrentTrack.getTitle(), Worker.this.mCurrentTrack.getArtist(), albumArtFromCurrentTrack, Worker.this.isPlaying());
                Worker worker = Worker.this;
                if (worker.mPreviousTrack == null && z) {
                    MainThreadHandler mainThreadHandler = worker.mMainThreadHandler;
                    boolean isPlaying = worker.isPlaying();
                    mainThreadHandler.postToMain(3, 0, isPlaying ? 1 : 0, Worker.this.mCurrentTrack);
                    Worker.this.updateRemoteControlMetadata(albumArtFromCurrentTrack);
                } else {
                    worker.mMainThreadHandler.postToMain(4, 0, 0, worker.mCurrentTrack);
                }
                Worker worker2 = Worker.this;
                worker2.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackSkippedUpdate(PlaybackControlStateIntents.getTrackSkippedIntent(worker2.mContext), track, Worker.this.mCurrentTrack, 0, false, notificationInfo));
            }

            private boolean updateTrackWithDataUri(Intent intent) {
                String stringExtra = intent.getStringExtra(PlayerCallbacks.EXTRA_DATA_URI);
                if (stringExtra != null) {
                    Worker worker = Worker.this;
                    worker.mCurrentTrack = worker.mCurrentTrack.buildUpon().dataUri(Uri.parse(stringExtra)).build();
                }
                return stringExtra != null;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, final Intent intent) {
                Worker.this.post(new Runnable() { // from class: com.sonyericsson.music.proxyservice.worker.Worker.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        handlePlaybackIntent(intent);
                    }
                });
            }
        };
        this.mContext = context;
        this.mArtDecoder = new ArtDecoder(this.mContext, false);
        this.mPlayQueue = new PlayQueue(this.mContext);
        this.mPlayqueueObserver = new PlayQueueObserver(this);
        this.mMainThreadHandler = MainThreadHandlerFactory.getMainThreadHandler(this.mContext, workerListener);
        setupPlaybackEventHandlers();
        this.mWindingTracker = new WindingTracker(looper);
        this.mLastPlayedInfo = new LastPlayedInfo(this.mContext);
        this.mPlayer = null;
        registerReceiver();
        this.mIsReleased = false;
        this.mCurrentArt = new CurrentArt(context);
    }

    private boolean allowSetRenderer(PlayerService playerService, PlayerService playerService2) {
        return (playerService == null && playerService2 == null) ? false : true;
    }

    private String getGaPlayType(Uri uri) {
        String scheme = uri.getScheme();
        return ("file".equals(scheme) || "http".equals(scheme) || "https".equals(scheme) || "dlna".equals(scheme)) ? scheme : MediaStoreUriMatcher.getUriType(uri) == 14 ? "drive" : MediaStoreUriMatcher.getUriType(uri) != -1 ? uri.getAuthority() : "other";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShuttingDown() {
        return hasMessages(TASK_WORKER_RELEASE);
    }

    private void next() {
        Track track = this.mCurrentTrack;
        if (track == null) {
            this.mPreviousTrack = null;
        } else {
            this.mPreviousTrack = track;
            boolean isPlaying = isPlaying();
            if (Track.isTrackPlayQueueSupported(this.mContext, this.mCurrentTrack)) {
                int playqueuePosition = this.mCurrentTrack.getPlayqueuePosition() + 1;
                int trackCountInPlayqueue = this.mPlayQueue.getTrackCountInPlayqueue();
                if (playqueuePosition >= trackCountInPlayqueue) {
                    playqueuePosition = trackCountInPlayqueue > 0 ? playqueuePosition % trackCountInPlayqueue : 0;
                }
                Track trackInQueue = this.mPlayQueue.getTrackInQueue(playqueuePosition);
                if (trackInQueue != null) {
                    this.mMainThreadHandler.postToMain(4, 0, isPlaying ? 1 : 0, trackInQueue);
                    this.mCurrentTrack = trackInQueue;
                    updateRemoteControlMetadata(null);
                    this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackToBePreparedIntent(this.mContext), trackInQueue, -1, this.mPreviousTrack.getUri(), getPlaybackPosition(false), isPlaying, null));
                    updateStatusBarForRemoteContent();
                }
            } else {
                this.mMainThreadHandler.postToMain(4, 0, isPlaying ? 1 : 0, this.mCurrentTrack);
                this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackToBePreparedIntent(this.mContext), this.mCurrentTrack, -1, this.mPreviousTrack.getUri(), getPlaybackPosition(false), isPlaying, null));
            }
        }
        this.mPlayer.next();
    }

    private void notifyPlayerPlayqueueUpdated(int i) {
        this.mPlayer.playQueueUpdated(i);
    }

    private void open(Uri uri, int i, int i2, boolean z, boolean z2, boolean z3, int i3) {
        int trackCountInPlayqueue;
        Uri uri2;
        ContentResolver contentResolver = this.mContext.getContentResolver();
        if (z2) {
            Pair<Integer, Integer> createPlayQueue = this.mPlayQueue.createPlayQueue(uri, contentResolver, i, z, i3);
            trackCountInPlayqueue = ((Integer) createPlayQueue.first).intValue();
            i = ((Integer) createPlayQueue.second).intValue();
            uri2 = PlayqueueProvider.getPlayqueueContentUri(this.mContext);
        } else {
            trackCountInPlayqueue = this.mPlayQueue.getTrackCountInPlayqueue();
            uri2 = uri;
        }
        if (uri2 == null || trackCountInPlayqueue == 0) {
            Log.e(Constants.LOG_TAG, "Worker open. Could not create play queue. tracks: " + trackCountInPlayqueue + " URI: " + uri2);
            return;
        }
        String gaPlayType = getGaPlayType(uri);
        if (z3) {
            sendGaPlay(gaPlayType);
        } else {
            this.mGaPlayType = gaPlayType;
        }
        this.mPlayQueueUri = uri2;
        if (z) {
            i = 0;
        }
        if (i < 0) {
            i = trackCountInPlayqueue - 1;
        } else if (i >= trackCountInPlayqueue) {
            i = 0;
        }
        Track track = this.mCurrentTrack;
        clearTracks();
        Track trackInQueue = this.mPlayQueue.getTrackInQueue(i);
        this.mCurrentTrack = trackInQueue;
        if (trackInQueue != null) {
            this.mMainThreadHandler.postToMain(4, i2, z3 ? 1 : 0, trackInQueue);
            this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackToBePreparedIntent(this.mContext), this.mCurrentTrack, 0, track != null ? track.getUri() : null, getPlaybackPosition(false), z3, null));
            this.mMainThreadHandler.postToMain(12, -1, -1, new WorkerListener.ShuffleChanged(this.mPlayQueue.isShuffled()));
        }
        openPlayer(uri2, i, i2, z3);
        this.mWindingTracker.stop();
    }

    private void openLastPlayed(String str, boolean z) {
        boolean z2 = Debug.DOLOGGING;
        if (!z || this.mPlayQueue.isEmpty()) {
            this.mLastPlayedInfo.getLastPlayed();
            this.mMainThreadHandler.postToMain(2, this.mLastPlayedInfo.getTrackPos(), -1, null);
            if (this.mLastPlayedInfo.getPlayQueuePos() != -1) {
                open(PlayqueueProvider.getPlayqueueContentUri(this.mContext), this.mLastPlayedInfo.getPlayQueuePos(), this.mLastPlayedInfo.getTrackPos(), false, false, false, 0);
                this.mPlayQueue.setShuffle(this.mLastPlayedInfo.getShuffled());
            } else if (PermissionUtils.isReadStoragePermissionGranted(this.mContext)) {
                openSmartPlaylist(3, 0, false, false, 50);
            }
            this.mRepeatMode = this.mLastPlayedInfo.getRepeatMode();
            this.mPlayer.setRepeatMode(this.mRepeatMode);
            this.mMainThreadHandler.postToMain(12, -1, -1, new WorkerListener.RepeatModeChanged(this.mRepeatMode));
            this.mMainThreadHandler.postToMain(12, -1, -1, new WorkerListener.ShuffleChanged(this.mPlayQueue.isShuffled()));
        }
    }

    private void openPlayer(Uri uri, int i, int i2, boolean z) {
        if (z) {
            requestAudioFocus();
        }
        this.mPlayer.open(uri, i, i2, z);
    }

    private void openSmartPlaylist(int i, int i2, boolean z, boolean z2, int i3) {
        Cursor allTracksCursor;
        Uri uri;
        Uri uri2;
        boolean z3;
        String str;
        int i4;
        Cursor smartPlaylistTracksCursor;
        Uri containerUri;
        String str2;
        ContentResolver contentResolver = this.mContext.getContentResolver();
        this.mWindingTracker.stop();
        switch (i) {
            case 3:
                allTracksCursor = DBUtils.getAllTracksCursor(contentResolver, DBUtils.getAllTracksProjection(true), i3, "title COLLATE NOCASE");
                uri = null;
                uri2 = null;
                z3 = false;
                str = "all_tracks";
                i4 = 0;
                break;
            case 4:
                SmartPlaylistUtils.SmartPlaylistProperties favouritesProperties = DBUtils.getFavouritesProperties(contentResolver);
                smartPlaylistTracksCursor = DBUtils.getSmartPlaylistTracksCursor(contentResolver, favouritesProperties);
                containerUri = favouritesProperties != null ? favouritesProperties.getContainerUri() : null;
                str2 = "favorites";
                z3 = true;
                uri2 = containerUri;
                allTracksCursor = smartPlaylistTracksCursor;
                str = str2;
                uri = null;
                i4 = 0;
                break;
            case 5:
                SmartPlaylistUtils.SmartPlaylistProperties playedPlaylistDescProperty = DBUtils.getPlayedPlaylistDescProperty(contentResolver, null, -1, SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED);
                smartPlaylistTracksCursor = DBUtils.getSmartPlaylistTracksCursor(contentResolver, playedPlaylistDescProperty);
                containerUri = playedPlaylistDescProperty != null ? playedPlaylistDescProperty.getContainerUri() : null;
                str2 = GoogleAnalyticsConstants.Labels.RECENTLY_PLAYED;
                z3 = true;
                uri2 = containerUri;
                allTracksCursor = smartPlaylistTracksCursor;
                str = str2;
                uri = null;
                i4 = 0;
                break;
            case 6:
                SmartPlaylistUtils.SmartPlaylistProperties newlyAddedDescProperty = DBUtils.getNewlyAddedDescProperty(null, -1);
                Cursor smartPlaylistTracksCursor2 = DBUtils.getSmartPlaylistTracksCursor(contentResolver, newlyAddedDescProperty);
                uri2 = newlyAddedDescProperty != null ? newlyAddedDescProperty.getContainerUri() : null;
                allTracksCursor = smartPlaylistTracksCursor2;
                i4 = 0;
                z3 = false;
                str = "newly_added";
                uri = null;
                break;
            case 7:
                SmartPlaylistUtils.SmartPlaylistProperties playedPlaylistDescProperty2 = DBUtils.getPlayedPlaylistDescProperty(contentResolver, null, -1, SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED);
                smartPlaylistTracksCursor = DBUtils.getSmartPlaylistTracksCursor(contentResolver, playedPlaylistDescProperty2);
                containerUri = playedPlaylistDescProperty2 != null ? playedPlaylistDescProperty2.getContainerUri() : null;
                str2 = GoogleAnalyticsConstants.Labels.MOST_PLAYED;
                z3 = true;
                uri2 = containerUri;
                allTracksCursor = smartPlaylistTracksCursor;
                str = str2;
                uri = null;
                i4 = 0;
                break;
            case 8:
                i4 = this.mPlayQueue.getTrackCountInPlayqueue();
                uri = PlayqueueProvider.getPlayqueueContentUri(this.mContext);
                str = PlayqueueStore.AUTHORITY;
                uri2 = null;
                allTracksCursor = null;
                z3 = false;
                break;
            default:
                return;
        }
        if (uri2 == null && uri == null && allTracksCursor == null) {
            return;
        }
        if (z2) {
            sendGaPlay(str);
        } else {
            this.mGaPlayType = str;
        }
        if (allTracksCursor != null) {
            try {
                i4 = this.mPlayQueue.createPlayQueueSmartPlaylist(allTracksCursor, contentResolver, z, z3, uri2);
                uri = PlayqueueProvider.getPlayqueueContentUri(this.mContext);
            } finally {
                allTracksCursor.close();
            }
        }
        if (uri == null || i4 == 0) {
            Log.e(Constants.LOG_TAG, "Worker openSmartPlaylist type: " + i + ". Could not create play queue. tracks: " + i4 + " URI: " + uri);
            return;
        }
        this.mPlayQueueUri = uri;
        int i5 = z ? 0 : i2;
        Track track = this.mCurrentTrack;
        Uri uri3 = track != null ? track.getUri() : null;
        int playbackPosition = getPlaybackPosition(false);
        clearTracks();
        Track trackInQueue = this.mPlayQueue.getTrackInQueue(i5);
        this.mCurrentTrack = trackInQueue;
        if (trackInQueue != null) {
            this.mMainThreadHandler.postToMain(4, 0, 0, trackInQueue);
            this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackToBePreparedIntent(this.mContext), this.mCurrentTrack, 0, uri3, playbackPosition, false, null));
            this.mMainThreadHandler.postToMain(12, -1, -1, new WorkerListener.ShuffleChanged(this.mPlayQueue.isShuffled()));
        }
        openPlayer(uri, i5, 0, z2);
    }

    private void openWithNoPlayQueue(Uri uri, String str, String str2, String str3, int i) {
        sendGaPlay(getGaPlayType(uri));
        saveLastPlayed(getPlaybackPosition(false));
        Track track = this.mCurrentTrack;
        Uri uri2 = track != null ? track.getUri() : null;
        clearTracks();
        this.mPlayQueueUri = null;
        this.mCurrentTrack = (str == null && str2 == null && str3 == null) ? TrackFactory.createNonPlayqueueTrack(this.mContext, uri) : TrackFactory.createNonPlayqueueTrackWithMetadata(this.mContext, uri, str, str2, str3);
        this.mMainThreadHandler.postToMain(4, 0, 0, this.mCurrentTrack);
        this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackToBePreparedIntent(this.mContext), this.mCurrentTrack, 0, uri2, getPlaybackPosition(false), false, null));
        openPlayer(uri, 0, i, true);
        this.mWindingTracker.stop();
    }

    private void pause(boolean z) {
        PlayerService playerService = this.mPlayer;
        if (playerService != null) {
            if (ProxyServiceUtils.isLocalPlayer(playerService.getPlayerId()) && z) {
                ((LocalPlayer) this.mPlayer).pauseWithFade();
            } else {
                this.mPlayer.pause();
            }
        }
    }

    private void play() {
        String str = this.mGaPlayType;
        if (str != null) {
            sendGaPlay(str);
        }
        requestAudioFocus();
        this.mPlayer.play();
    }

    private void prev() {
        Track track = this.mCurrentTrack;
        if (track == null) {
            this.mPreviousTrack = null;
        } else {
            this.mPreviousTrack = track;
            boolean isPlaying = isPlaying();
            if (Track.isTrackPlayQueueSupported(this.mContext, this.mCurrentTrack)) {
                int playqueuePosition = this.mCurrentTrack.getPlayqueuePosition() - 1;
                if (playqueuePosition < 0) {
                    int trackCountInPlayqueue = this.mPlayQueue.getTrackCountInPlayqueue();
                    playqueuePosition = trackCountInPlayqueue > 0 ? Math.abs(trackCountInPlayqueue - Math.abs(playqueuePosition)) % trackCountInPlayqueue : 0;
                }
                Track trackInQueue = this.mPlayQueue.getTrackInQueue(playqueuePosition);
                if (trackInQueue != null) {
                    this.mMainThreadHandler.postToMain(4, 0, isPlaying ? 1 : 0, trackInQueue);
                    this.mCurrentTrack = trackInQueue;
                    updateRemoteControlMetadata(null);
                    this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackToBePreparedIntent(this.mContext), trackInQueue, -1, this.mPreviousTrack.getUri(), getPlaybackPosition(false), isPlaying, null));
                    updateStatusBarForRemoteContent();
                }
            } else {
                this.mMainThreadHandler.postToMain(4, 0, isPlaying ? 1 : 0, this.mCurrentTrack);
                this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackToBePreparedIntent(this.mContext), this.mCurrentTrack, -1, this.mPreviousTrack.getUri(), getPlaybackPosition(false), isPlaying, null));
            }
        }
        this.mPlayer.previous();
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(PlayerCallbacks.ACTION_PLAYER_STATE);
        intentFilter.addAction(PlayerCallbacks.ACTION_PLAYBACK_INFO);
        intentFilter.addAction(PlayerCallbacksInternal.ACTION_AUDIO_SESSION_UPDATE);
        LocalBroadcastManagerFactory.getLocalBroadcastManager().registerReceiver(this.mContext, this.mBroadcastReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releasePlayer() throws RemoteException {
        this.mMainThreadHandler.postToMain(14, 0, -1, null);
        PlayerService playerService = this.mPlayer;
        if (playerService != null) {
            playerService.release();
        }
        this.mPlayer = null;
    }

    private void requestAudioFocus() {
        this.mMainThreadHandler.postToMain(14, 1, -1, null);
        this.mLastRemoteControlTrack = null;
    }

    private void saveLastPlayed(int i) {
        Track track = this.mCurrentTrack;
        if (track == null || !Track.isTrackPlayQueueSupported(this.mContext, track)) {
            return;
        }
        if (trackIsLastPlayedTrack(this.mCurrentTrack, this.mLastPlayedInfo) && !this.mPlayQueueOperatedOn && this.mRepeatMode == this.mLastPlayedInfo.getRepeatMode() && this.mPlayQueue.isShuffled() == this.mLastPlayedInfo.getShuffled()) {
            return;
        }
        this.mLastPlayedInfo.save(this.mCurrentTrack.getPlayqueuePosition(), this.mCurrentTrack.getUri(), i, this.mPlayQueue.isShuffled(), this.mRepeatMode);
    }

    private void sendGaPlay(String str) {
        FirebaseAnalyticsProxy.logEvent(this.mContext, "service_play", FirebaseConstants.EventParams.PLAY_CONTENT_TYPE, str);
        GoogleAnalyticsProxy.sendEvent(this.mContext, "play", "service_play", str, Long.valueOf((long) PLAYBACK_POSITION_DEFAULT_RETURN_VALUE));
        this.mGaPlayType = null;
    }

    private void setPlaybackPosition(int i) {
        if (this.mCurrentTrack != null) {
            this.mPlayQueueOperatedOn = true;
            int playbackPosition = getPlaybackPosition(false);
            this.mPlayer.setPlaybackPosition(i);
            this.mMainThreadHandler.postToMain(15, getPlaybackPosition(false), -1, null);
            this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.SeekUpdate(PlaybackControlStateIntents.getTrackSeekedIntent(this.mContext), this.mCurrentTrack, playbackPosition, isPlaying(), null, playbackPosition < i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setPlayerService(com.sonyericsson.music.proxyservice.worker.SetPlayerServiceTask r13) {
        /*
            r12 = this;
            boolean r8 = r13.getStartPlaying()
            com.sonyericsson.music.playerservice.PlayerService r0 = r13.getPlayer()
            int r13 = r13.getPlaybackPos()
            com.sonyericsson.music.playerservice.PlayerService r1 = r12.mPlayer
            boolean r1 = r12.allowSetRenderer(r0, r1)
            if (r1 != 0) goto L15
            return
        L15:
            com.sonyericsson.music.playerservice.PlayerService r1 = r12.mPlayer
            r2 = 0
            if (r1 == 0) goto L26
            int r1 = r1.getPlaybackPosition()
            com.sonyericsson.music.playerservice.PlayerService r3 = r12.mPlayer
            int r3 = r3.getPlayQueuePosition()
        L24:
            r9 = r3
            goto L32
        L26:
            com.sonyericsson.music.common.Track r1 = r12.mCurrentTrack
            if (r1 == 0) goto L30
            int r3 = r1.getPlayqueuePosition()
            r1 = r2
            goto L24
        L30:
            r1 = r2
            r9 = r1
        L32:
            if (r1 < 0) goto L36
            r13 = r1
            goto L3a
        L36:
            if (r13 < 0) goto L39
            goto L3a
        L39:
            r13 = r2
        L3a:
            if (r0 == 0) goto L3f
            r0.init()
        L3f:
            com.sonyericsson.music.playerservice.PlayerService r1 = r12.mPlayer
            boolean r1 = r12.switchPlayerServices(r0, r1)
            if (r1 == 0) goto L73
            com.sonyericsson.music.common.Track r0 = r12.mCurrentTrack
            if (r0 == 0) goto L78
            com.sonyericsson.music.playerservice.PlayerService r1 = r12.mPlayer
            if (r1 == 0) goto L78
            android.net.Uri r4 = r0.getUri()
            com.sonyericsson.music.proxyservice.worker.MainThreadHandler r10 = r12.mMainThreadHandler
            com.sonyericsson.music.proxyservice.worker.WorkerInternalUpdate$TrackUpdate r11 = new com.sonyericsson.music.proxyservice.worker.WorkerInternalUpdate$TrackUpdate
            android.content.Context r0 = r12.mContext
            java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackToBePreparedIntent(r0)
            com.sonyericsson.music.common.Track r2 = r12.mCurrentTrack
            r7 = 0
            r0 = r11
            r3 = r13
            r5 = r13
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0 = 11
            r1 = -1
            r10.postToMain(r0, r1, r1, r11)
            android.net.Uri r0 = r12.mPlayQueueUri
            r12.openPlayer(r0, r9, r13, r8)
            goto L78
        L73:
            if (r0 == 0) goto L78
            r0.release()
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.proxyservice.worker.Worker.setPlayerService(com.sonyericsson.music.proxyservice.worker.SetPlayerServiceTask):void");
    }

    private void setQueuePosition(int i, boolean z) {
        String str = this.mGaPlayType;
        if (str != null && z) {
            sendGaPlay(str);
        }
        Track trackInQueue = this.mPlayQueue.getTrackInQueue(i);
        if (trackInQueue != null) {
            this.mPreviousTrack = this.mCurrentTrack;
            this.mCurrentTrack = trackInQueue;
            updateRemoteControlMetadata(null);
            this.mMainThreadHandler.postToMain(4, 0, z ? 1 : 0, trackInQueue);
            Track track = this.mPreviousTrack;
            this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackToBePreparedIntent(this.mContext), trackInQueue, -1, track != null ? track.getUri() : null, getPlaybackPosition(false), z, null));
            if (z) {
                requestAudioFocus();
            }
            this.mPlayer.setPlayQueuePosition(i, z);
        }
    }

    private void setupPlaybackEventHandlers() {
        this.mPlaybackEventHandlers = new ArrayList();
        if (sIsTest) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("PlaybackEventThread");
        handlerThread.start();
        this.mPlaybackEventHandler = new Handler(handlerThread.getLooper());
        this.mPlaybackEventHandlers.add(new RecentlyPlayedLogger(this.mContext, this.mPlaybackEventHandler));
        this.mPlaybackEventHandlers.add(new PlayTimeLogger(this.mContext, this.mPlaybackEventHandler));
        this.mPlaybackEventHandlers.add(new DataPlatformHandler(this.mContext, this.mPlaybackEventHandler));
        for (HandlerBasedBroadcastReceiver handlerBasedBroadcastReceiver : this.mPlaybackEventHandlers) {
            handlerBasedBroadcastReceiver.start();
        }
    }

    private void startWinding(boolean z) {
        MainThreadHandler mainThreadHandler;
        int i;
        if (this.mWindingTracker.isWinding()) {
            return;
        }
        this.mWindingTracker.start(z);
        int playbackPosition = getPlaybackPosition(false);
        this.mPlayer.startWinding(z);
        this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.SeekUpdate(PlaybackControlStateIntents.getTrackSeekedIntent(this.mContext), this.mCurrentTrack, playbackPosition, isPlaying(), null, z));
        if (z) {
            mainThreadHandler = this.mMainThreadHandler;
            i = 4;
        } else {
            mainThreadHandler = this.mMainThreadHandler;
            i = 5;
        }
        mainThreadHandler.postToMain(16, i, playbackPosition, null);
    }

    private void stopPlaybackEventHandlers() {
        if (sIsTest) {
            return;
        }
        for (HandlerBasedBroadcastReceiver handlerBasedBroadcastReceiver : this.mPlaybackEventHandlers) {
            handlerBasedBroadcastReceiver.stop();
        }
        this.mPlaybackEventHandler.getLooper().quitSafely();
    }

    private void stopWinding() {
        MainThreadHandler mainThreadHandler;
        WorkerInternalUpdate.TrackUpdate trackUpdate;
        if (this.mWindingTracker.isWinding()) {
            this.mWindingTracker.stop();
            this.mPlayer.stopWinding();
            int playbackPosition = getPlaybackPosition(true);
            if (this.mPlayer.getState() == 6) {
                this.mMainThreadHandler.postToMain(16, 3, playbackPosition, null);
                mainThreadHandler = this.mMainThreadHandler;
                trackUpdate = new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackStartedIntent(this.mContext), this.mCurrentTrack, playbackPosition, true, null);
            } else {
                this.mMainThreadHandler.postToMain(16, 2, playbackPosition, null);
                mainThreadHandler = this.mMainThreadHandler;
                trackUpdate = new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackPausedIntent(this.mContext), this.mCurrentTrack, playbackPosition, false, null);
            }
            mainThreadHandler.postToMain(11, -1, -1, trackUpdate);
        }
    }

    private boolean switchPlayerServices(PlayerService playerService, PlayerService playerService2) {
        boolean z;
        int i;
        synchronized (this) {
            z = true;
            if (playerService2 != null) {
                try {
                    pause(false);
                    releasePlayer();
                } catch (RemoteException e) {
                    Log.e(Constants.LOG_TAG, "Worker switchPlayerServices: " + e.toString());
                } finally {
                }
            }
            this.mPlayer = null;
            if (ProxyServiceUtils.isSwitchToLocalPlayer(playerService)) {
                i = 0;
            } else if (ProxyServiceUtils.isSwitchToDlnaCastPlayer(playerService)) {
                i = 1;
            } else if (ProxyServiceUtils.isSwitchToGoogleCastPlayer(playerService)) {
                i = 2;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("Worker switchPlayerServices: Unknown PlayerService type: ");
                sb.append(playerService != null ? playerService.getPlayerId() : "null");
                Log.e(Constants.LOG_TAG, sb.toString());
                z = false;
                i = -1;
            }
            if (z) {
                this.mPlayer = playerService;
                playerService.setRepeatMode(this.mRepeatMode);
                this.mMainThreadHandler.postToMain(12, -1, -1, new WorkerListener.RepeatModeChanged(this.mRepeatMode));
                this.mMainThreadHandler.postToMain(0, i, -1, null);
            }
        }
        return z;
    }

    private void unregisterContentObserver() {
        if (this.mRegisteredPlayQueueObserver) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mPlayqueueObserver);
            this.mRegisteredPlayQueueObserver = false;
        }
    }

    private void updateCurrentTrack() {
        int findCurrentTrackPosition = this.mPlayQueue.findCurrentTrackPosition(this.mCurrentTrack);
        if (findCurrentTrackPosition < 0) {
            findCurrentTrackPosition = 0;
        }
        if (findCurrentTrackPosition != this.mCurrentTrack.getPlayqueuePosition()) {
            Track build = this.mCurrentTrack.buildUpon().playqueuePosition(findCurrentTrackPosition).build();
            this.mCurrentTrack = build;
            this.mMainThreadHandler.postToMain(5, build.getPlayqueuePosition(), -1, this.mCurrentTrack.getUri().toString());
        }
    }

    private void updateCurrentTrackMetadata() {
        Track track = this.mCurrentTrack;
        if (track != null) {
            int playqueuePosition = track.getPlayqueuePosition();
            Uri dataUri = this.mCurrentTrack.getDataUri();
            Track createTrackFromPlayqueue = TrackFactory.createTrackFromPlayqueue(this.mContext, playqueuePosition);
            if (createTrackFromPlayqueue == null || !this.mCurrentTrack.isSame(createTrackFromPlayqueue, true)) {
                return;
            }
            this.mCurrentTrack = createTrackFromPlayqueue.buildUpon().dataUri(dataUri).build();
            this.mCurrentArt.clear();
            Bitmap albumArtFromCurrentTrack = getAlbumArtFromCurrentTrack();
            updateRemoteControlMetadata(albumArtFromCurrentTrack);
            this.mMainThreadHandler.postToMain(7, -1, -1, this.mCurrentTrack);
            this.mMainThreadHandler.postToMain(13, -1, -1, new WorkerListener.NotificationInfo(this.mCurrentTrack.getTitle(), this.mCurrentTrack.getArtist(), albumArtFromCurrentTrack, isPlaying()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDuration(boolean z) {
        if (this.mCurrentTrack != null) {
            int duration = this.mPlayer.getDuration();
            if (duration > 0) {
                this.mCurrentTrack = this.mCurrentTrack.buildUpon().duration(duration).build();
            } else {
                duration = this.mCurrentTrack.getDuration();
            }
            if (z) {
                this.mMainThreadHandler.postToMain(6, duration, -1, this.mCurrentTrack.getUri().toString());
            }
        }
    }

    private void updateStatusBarForRemoteContent() {
        Track track = this.mCurrentTrack;
        if (track == null || DBUtils.isMediaStoreUri(track.getUri())) {
            return;
        }
        this.mMainThreadHandler.postToMain(13, -1, -1, new WorkerListener.NotificationInfo(this.mCurrentTrack.getTitle(), this.mCurrentTrack.getArtist(), null, isPlaying()));
    }

    private void updateTrackColor(Bitmap bitmap) {
        this.mMainThreadHandler.postToMain(18, bitmap != null ? PaletteUtils.getBackgroundColor(bitmap, this.mContext) : 0, -1, null);
    }

    void clearTracks() {
        this.mCurrentTrack = null;
        this.mPreviousTrack = null;
    }

    Bitmap getAlbumArtFromCurrentTrack() {
        String album;
        Track track = this.mCurrentTrack;
        if (track != null) {
            Uri uri = track.getUri();
            Bitmap bitmap = this.mCurrentArt.get(uri);
            if (bitmap == null) {
                int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.remote_album_art_size);
                if (DBUtils.isMediaStoreUri(uri)) {
                    bitmap = AlbumArtUtils.getDecodeAlbumArt(this.mContext, this.mCurrentTrack.getArtist(), this.mCurrentTrack.getAlbum(), dimensionPixelSize, Bitmap.Config.ARGB_8888);
                    if (bitmap == null && !TextUtils.isEmpty(this.mCurrentTrack.getAlbum())) {
                        album = this.mCurrentTrack.getAlbum();
                        bitmap = GawUtils.generateArtwork(album, dimensionPixelSize);
                    }
                    this.mCurrentArt.set(uri, bitmap);
                    return bitmap;
                }
                if (Track.isCloudFile(this.mCurrentTrack)) {
                    album = !TextUtils.isEmpty(this.mCurrentTrack.getAlbum()) ? this.mCurrentTrack.getAlbum() : this.mCurrentTrack.getTitle();
                    Bitmap decodeArt = AlbumArtUtils.getDecodeArt(this.mContext, MusicInfoStore.CloudFiles.getAlbumArtUri(this.mCurrentTrack.getUri()), dimensionPixelSize, Bitmap.Config.ARGB_8888, false);
                    if (decodeArt != null) {
                        bitmap = decodeArt;
                    }
                    bitmap = GawUtils.generateArtwork(album, dimensionPixelSize);
                }
                this.mCurrentArt.set(uri, bitmap);
                return bitmap;
            }
            return bitmap;
        }
        return null;
    }

    public int getAudioSessionId() {
        synchronized (this) {
            try {
                PlayerService playerService = this.mPlayer;
                if (playerService == null || !ProxyServiceUtils.isLocalPlayer(playerService.getPlayerId())) {
                    return -1;
                }
                return ((LocalPlayer) this.mPlayer).getAudioSessionId();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    int getPlaybackPosition(boolean z) {
        PlayerService playerService = this.mPlayer;
        int playbackPosition = playerService != null ? playerService.getPlaybackPosition() : 0;
        if (z) {
            this.mMainThreadHandler.postToMain(2, playbackPosition, -1, null);
        }
        return playbackPosition;
    }

    public int getRepeatMode() {
        synchronized (this) {
            try {
                if (this.mPlayer != null) {
                    return this.mRepeatMode;
                }
                return 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ad, code lost:
        if (r9.mPlayQueue.moveTrack(r0.getFrom(), r0.getTo()) > 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01af, code lost:
        updateCurrentTrack();
        notifyPlayerPlayqueueUpdated(r9.mCurrentTrack.getPlayqueuePosition());
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01d0, code lost:
        if (r9.mPlayQueue.dequeueTrack(((com.sonyericsson.music.proxyservice.worker.RemoveTrackFromPlayqueue) r0).getPosition()) > 0) goto L89;
     */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleMessage(android.os.Message r10) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.proxyservice.worker.Worker.handleMessage(android.os.Message):void");
    }

    public boolean iShuffled() {
        return this.mPlayQueue.isShuffled();
    }

    boolean isPlaying() {
        PlayerService playerService = this.mPlayer;
        return playerService != null && playerService.getState() == 6;
    }

    public boolean isPlayingNonPlayQueueSupportedTrack() {
        return (this.mCurrentTrack == null || !isPlaying() || Track.isTrackPlayQueueSupported(this.mContext, this.mCurrentTrack)) ? false : true;
    }

    boolean isReleased() {
        return this.mIsReleased;
    }

    void notifyPlayerReleased(String str, int i, boolean z, boolean z2) {
        this.mMainThreadHandler.postToMain(10, ProxyServiceUtils.isLocalPlayer(str) ? 1 : -1, z2 ? 1 : -1, null);
        this.mMainThreadHandler.postToMain(1, 0, -1, null);
        Track track = this.mCurrentTrack;
        if (track != null) {
            this.mMainThreadHandler.postToMain(11, -1, -1, new WorkerInternalUpdate.TrackUpdate(PlaybackControlStateIntents.getTrackPausedIntent(this.mContext), this.mCurrentTrack, i, false, new WorkerListener.NotificationInfo(track.getTitle(), this.mCurrentTrack.getArtist(), null, z)));
        }
        if (z) {
            this.mMainThreadHandler.postToMain(12, -1, -1, new WorkerInternalUpdate.PlaybackError(-1, null, null, z));
        }
        this.mMainThreadHandler.postToMain(19, -1, -1, null);
    }

    void registerContentObserver(Uri uri) {
        if (this.mRegisteredPlayQueueObserver || uri == null) {
            return;
        }
        this.mContext.getContentResolver().registerContentObserver(uri, false, this.mPlayqueueObserver);
        this.mRegisteredPlayQueueObserver = true;
    }

    public void release() {
        removeMessages(0);
        removeMessages(1);
        removeMessages(2);
        removeMessages(4);
        removeMessages(5);
        removeMessages(6);
        removeMessages(7);
        removeMessages(26);
        removeMessages(8);
        removeMessages(9);
        removeMessages(10);
        removeMessages(11);
        removeMessages(12);
        removeMessages(13);
        removeMessages(14);
        removeMessages(16);
        removeMessages(17);
        removeMessages(27);
        removeMessages(18);
        removeMessages(19);
        removeMessages(20);
        removeMessages(21);
        removeMessages(22);
        removeMessages(23);
        removeMessages(24);
        removeMessages(25);
        synchronized (this) {
            try {
                PlayerService playerService = this.mPlayer;
                if (playerService != null) {
                    if (ProxyServiceUtils.isLocalPlayer(playerService.getPlayerId())) {
                        ((LocalPlayer) this.mPlayer).contextDestroyed();
                    } else if (ProxyServiceUtils.isDlnaCastPlayer(this.mPlayer.getPlayerId())) {
                        ((DlnaPlayer) this.mPlayer).contextDestroyed();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LocalBroadcastManagerFactory.getLocalBroadcastManager().unregisterReceiver(this.mContext, this.mBroadcastReceiver);
        stopPlaybackEventHandlers();
        sendEmptyMessage(TASK_WORKER_RELEASE);
    }

    public void setListener(WorkerListener workerListener) {
        this.mMainThreadHandler.setWorkerListener(workerListener);
    }

    boolean trackIsLastPlayedTrack(Track track, LastPlayedInfo lastPlayedInfo) {
        if (track != null) {
            int playqueuePosition = track.getPlayqueuePosition();
            Uri uri = track.getUri();
            int playQueuePos = lastPlayedInfo.getPlayQueuePos();
            Uri trackUri = lastPlayedInfo.getTrackUri();
            if (uri != null && uri.equals(trackUri) && playqueuePosition == playQueuePos) {
                return true;
            }
        }
        return false;
    }

    void updateRemoteControlMetadata(Bitmap bitmap) {
        Track track = this.mCurrentTrack;
        if (track == null || this.mContext == null) {
            return;
        }
        Track track2 = this.mLastRemoteControlTrack;
        if (track2 == null || !track2.equalMetadata(track)) {
            Track track3 = this.mCurrentTrack;
            this.mLastRemoteControlTrack = track3;
            this.mMainThreadHandler.postToMain(17, -1, -1, new WorkerListener.TrackMetadata(StringUtils.replaceUnknownArtistWithLocalizedString(this.mContext, track3.getArtist()), StringUtils.replaceUnknownAlbumWithLocalizedString(this.mContext, this.mCurrentTrack.getAlbum()), this.mCurrentTrack.getTitle(), this.mCurrentTrack.getPlayqueuePosition(), this.mPlayQueue.getTrackCountInPlayqueue(), this.mCurrentTrack.getDuration(), (bitmap == null && (bitmap = getAlbumArtFromCurrentTrack()) == null) ? ((BitmapDrawable) this.mContext.getResources().getDrawable(R.drawable.musicplayer_library_default_album)).getBitmap() : bitmap));
            updateTrackColor(bitmap);
        }
    }
}
