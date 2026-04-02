package com.sonyericsson.music.playerservice.localplayer;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.sonyericsson.music.common.ApiAvailabilityManager;
import com.sonyericsson.music.common.AvailabilityUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.Debug;
import com.sonyericsson.music.common.DrmUtils;
import com.sonyericsson.music.common.DrmUtilsImpl;
import com.sonyericsson.music.common.DrmUtilsStub;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.common.TrackFactory;
import com.sonyericsson.music.metadata.cloud.DriveAnalytics;
import com.sonyericsson.music.metadata.cloud.GoogleDrive;
import com.sonyericsson.music.metadata.cloud.db.AccountTable;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playerservice.BasePlayer;
import com.sonyericsson.music.playerservice.PlayerServiceState;
import com.sonyericsson.music.playerservice.PrepareOperation;
import com.sonyericsson.music.playqueue.provider.PlayqueueProvider;
import com.sonyericsson.music.ui.ShadowLayout;
import com.sonymobile.audioeffect.DseeHxSettings;
import com.sonymobile.music.audioplayer.AudioPlayer;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.NetworkConnectivityUtil;
import com.sonymobile.music.common.ServiceProcessPreferenceUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public class LocalPlayer extends BasePlayer implements AudioPlayer.AudioPlayerListener<Track> {
    static final int DELAY_CLEAR_ERRORS = 5000;
    static final int DELAY_RELEASE_TIMEOUT = 30000;
    static final int SEEK_HANDLER_MSG_SEEK_BACKWARD = 20;
    static final int SEEK_HANDLER_MSG_SEEK_FORWARD = 10;
    private static boolean TEST_RUNNING = false;
    static final int WAITING_TIME_FOR_PLAY_AFTER_PHF_UNPLUG = 1000;
    private boolean SUPPORT_SDK_S_API;
    private AudioEffectsControl mAudioEffectsControl;
    AudioPlayer<Track> mAudioPlayer;
    private AudioSettingsIntentsReceiver mAudioSettingsIntentsReceiver;
    Runnable mClearErrorsRunnable;
    final Context mContext;
    boolean mContextDestroyed;
    private AtomicReference<DrmUtils> mDrmUtils;
    LocalPlayerEventHandler mEventHandler;
    int mGoToDirection;
    boolean mIsInContinuousPlayingState;
    int mNbrOfErrorsInARow;
    private PHFIntentsReceiver mPHFIntentsReceiver;
    int mPausedReason;
    long mPhfUnplugTime;
    private AudioPlayer.PlayerState mPlayerState;
    private PrepareOperation mPrepareOperation;
    boolean mReleasedToSavePower;
    boolean mResumePlayback;
    int mSavedPlaybackPosition;
    SeekHandler mSeekHandler;
    boolean mStartPlayingAfterWinding;
    boolean mStopOnError;
    private boolean mUsePlayQueue;
    VolumeControl mVolumeControl;
    boolean mWinding;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.playerservice.localplayer.LocalPlayer$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp;
        static final /* synthetic */ int[] $SwitchMap$com$sonymobile$music$audioplayer$AudioPlayer$PlayerState;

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
            int[] iArr2 = new int[AudioPlayer.PlayerState.values().length];
            $SwitchMap$com$sonymobile$music$audioplayer$AudioPlayer$PlayerState = iArr2;
            try {
                iArr2[AudioPlayer.PlayerState.PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$sonymobile$music$audioplayer$AudioPlayer$PlayerState[AudioPlayer.PlayerState.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$sonymobile$music$audioplayer$AudioPlayer$PlayerState[AudioPlayer.PlayerState.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$sonymobile$music$audioplayer$AudioPlayer$PlayerState[AudioPlayer.PlayerState.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class AudioEffectsControl {
        private boolean mOpen = false;

        AudioEffectsControl() {
        }

        private void broadcastEqualizerCloseIntent() {
            if (LocalPlayer.this.mAudioPlayer != null) {
                Intent intent = new Intent();
                String packageName = LocalPlayer.this.mContext.getPackageName();
                intent.setAction("android.media.action.CLOSE_AUDIO_EFFECT_CONTROL_SESSION");
                intent.putExtra("android.media.extra.PACKAGE_NAME", packageName);
                intent.putExtra("android.media.extra.AUDIO_SESSION", LocalPlayer.this.mAudioPlayer.getAudioSessionId());
                intent.putExtra("android.media.extra.CONTENT_TYPE", 0);
                LocalPlayer.this.mContext.sendBroadcast(intent);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void broadcastEqualizerOpenIntent() {
            if (LocalPlayer.this.mAudioPlayer != null) {
                Intent intent = new Intent();
                String packageName = LocalPlayer.this.mContext.getPackageName();
                intent.setAction("android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION");
                intent.putExtra("android.media.extra.PACKAGE_NAME", packageName);
                intent.putExtra("android.media.extra.AUDIO_SESSION", LocalPlayer.this.mAudioPlayer.getAudioSessionId());
                intent.putExtra("android.media.extra.CONTENT_TYPE", 0);
                if (ApiAvailabilityManager.isApiAvailable(ApiAvailabilityManager.Api.CLEAR_AUDIO_PLUS) && !AvailabilityUtils.getAudioGlobalSetting(LocalPlayer.this.mContext)) {
                    intent.putExtra("com.sonymobile.audioeffect.intent.extra.CLEARAUDIO_PLUS_STATUS", LocalPlayer.TEST_RUNNING ? 0 : ServiceProcessPreferenceUtils.isClearAudioPlusEnabled(LocalPlayer.this.mContext));
                }
                LocalPlayer.this.mContext.sendBroadcast(intent);
            }
        }

        public void close() {
            if (this.mOpen) {
                this.mOpen = false;
                broadcastEqualizerCloseIntent();
            }
        }

        public void open() {
            if (LocalPlayer.this.SUPPORT_SDK_S_API) {
                if (this.mOpen) {
                    broadcastEqualizerCloseIntent();
                }
            } else if (this.mOpen) {
                return;
            }
            this.mOpen = true;
            broadcastEqualizerOpenIntent();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class AudioSettingsIntentsReceiver extends BroadcastReceiver {
        AudioSettingsIntentsReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (ApiAvailabilityManager.isApiAvailable(ApiAvailabilityManager.Api.DSEE_HX_AUDIO) && "com.sonymobile.audioeffect.intent.action.MUSIC_RESTART_REQUEST".equals(action) && new DseeHxSettings(context).isSettingAvailable() && LocalPlayer.this.mPlayerState != AudioPlayer.PlayerState.END) {
                boolean isPlaying = LocalPlayer.this.isPlaying();
                int playbackPosition = LocalPlayer.this.getPlaybackPosition();
                LocalPlayer.this.pause();
                LocalPlayer.this.releaseAudioPlayer(true, false);
                LocalPlayer.this.openCurrentTrack(playbackPosition, isPlaying, PrepareOperation.PrepareOp.NONE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class LocalPlayerEventHandler extends Handler {
        static final int DELAY_EVENT_HANDLER_MSG_AUDIO_FOCUS_EVENT = 4;
        static final int DELAY_EVENT_HANDLER_MSG_DELAY_PLAY_EVENT = 5;
        static final int DELAY_EVENT_HANDLER_MSG_DELAY_RELEASE = 2;
        static final int DELAY_EVENT_HANDLER_MSG_ERROR = 3;
        private boolean mDisabled = false;

        LocalPlayerEventHandler() {
        }

        private void handleAudioFocusEvent(int i) {
            VolumeControl volumeControl;
            float f;
            VolumeControl.Fade fade;
            if (i == -3) {
                volumeControl = LocalPlayer.this.mVolumeControl;
                if (volumeControl == null) {
                    return;
                }
                f = 0.15f;
                fade = VolumeControl.Fade.FAST;
            } else if (i == -2) {
                LocalPlayer localPlayer = LocalPlayer.this;
                localPlayer.mPausedReason = 1;
                VolumeControl volumeControl2 = localPlayer.mVolumeControl;
                if (volumeControl2 != null) {
                    volumeControl2.setVolume(0.0f, VolumeControl.Fade.NONE);
                }
                pausePlayer(true, false);
                return;
            } else if (i == -1) {
                LocalPlayer.this.mPausedReason = 2;
                pausePlayer(false, true);
                return;
            } else if (i != 1) {
                return;
            } else {
                LocalPlayer.this.mPausedReason = 0;
                resumePlayer();
                volumeControl = LocalPlayer.this.mVolumeControl;
                if (volumeControl == null) {
                    return;
                }
                f = 1.0f;
                fade = VolumeControl.Fade.SLOW;
            }
            volumeControl.setVolume(f, fade);
        }

        private void handleDelayedRelease() {
            AudioPlayer.PlayerState playerState = LocalPlayer.this.mPlayerState;
            if (playerState == AudioPlayer.PlayerState.IDLE || playerState == AudioPlayer.PlayerState.PREPARED || playerState == AudioPlayer.PlayerState.COMPLETED || (playerState == AudioPlayer.PlayerState.PAUSED && !LocalPlayer.this.mWinding)) {
                LocalPlayer.this.releaseToSavePower();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00e0  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void handleError(com.sonyericsson.music.playerservice.BasePlayer.ErrorMessage r19) {
            /*
                Method dump skipped, instructions count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.playerservice.localplayer.LocalPlayer.LocalPlayerEventHandler.handleError(com.sonyericsson.music.playerservice.BasePlayer$ErrorMessage):void");
        }

        private void pausePlayer(boolean z, boolean z2) {
            if (LocalPlayer.this.isPlaying() || (LocalPlayer.this.mPlayerState == AudioPlayer.PlayerState.PREPARING && LocalPlayer.this.mPrepareOperation.shouldStartPlaying())) {
                LocalPlayer.this.mResumePlayback = z;
            }
            LocalPlayer.this.internalPause(z2);
        }

        private void resumePlayer() {
            if (LocalPlayer.this.isPlaying()) {
                return;
            }
            LocalPlayer localPlayer = LocalPlayer.this;
            if (localPlayer.mResumePlayback) {
                localPlayer.mResumePlayback = false;
                localPlayer.internalPlay(false);
            }
        }

        public void disable() {
            this.mDisabled = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.mDisabled) {
                return;
            }
            int i = message.what;
            if (i == 2) {
                handleDelayedRelease();
            } else if (i == 3) {
                handleError((BasePlayer.ErrorMessage) message.obj);
            } else if (i == 4) {
                handleAudioFocusEvent(message.arg1);
            } else if (i != 5) {
            } else {
                LocalPlayer localPlayer = LocalPlayer.this;
                localPlayer.mPhfUnplugTime = -1L;
                localPlayer.play();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class PHFIntentsReceiver extends BroadcastReceiver {
        PHFIntentsReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                LocalPlayer localPlayer = LocalPlayer.this;
                localPlayer.mResumePlayback = false;
                localPlayer.mIsInContinuousPlayingState = false;
                localPlayer.discardWinding();
                if (LocalPlayer.this.mPlayerState != AudioPlayer.PlayerState.END) {
                    LocalPlayer localPlayer2 = LocalPlayer.this;
                    AudioPlayer<Track> audioPlayer = localPlayer2.mAudioPlayer;
                    if (audioPlayer != null) {
                        localPlayer2.mSavedPlaybackPosition = audioPlayer.getCurrentPosition();
                        LocalPlayer.this.mAudioPlayer.pause();
                    } else {
                        localPlayer2.mSavedPlaybackPosition = 0;
                    }
                    LocalPlayer.this.stopReleaseTimer();
                    LocalPlayer.this.releaseAudioPlayer(true, false);
                    LocalPlayer.this.mReleasedToSavePower = true;
                }
                if (((BasePlayer) LocalPlayer.this).mCurrentTrack != null) {
                    LocalPlayer localPlayer3 = LocalPlayer.this;
                    String trackDataUriString = localPlayer3.getTrackDataUriString(((BasePlayer) localPlayer3).mCurrentTrack);
                    ((BasePlayer) LocalPlayer.this).mPlayerServiceState.notifyPaused(((BasePlayer) LocalPlayer.this).mCurrentTrack.getUri().toString(), trackDataUriString, ((BasePlayer) LocalPlayer.this).mCurrentTrack.getPlayqueuePosition(), true, 0);
                    ((BasePlayer) LocalPlayer.this).mPlayerServiceState.notifyBuffering(((BasePlayer) LocalPlayer.this).mCurrentTrack.getUri().toString(), trackDataUriString, -1, -102);
                } else {
                    ((BasePlayer) LocalPlayer.this).mPlayerServiceState.notifyPaused(null, null, 0, false, 0);
                    ((BasePlayer) LocalPlayer.this).mPlayerServiceState.notifyBuffering(null, null, -1, -102);
                }
                LocalPlayer.this.mPhfUnplugTime = SystemClock.elapsedRealtime();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"HandlerLeak"})
    /* loaded from: classes.dex */
    public class SeekHandler extends Handler {
        private static final int SEEK_AMOUNT = 5000;
        private static final int SEEK_DELAY = 500;
        static final int SEEK_SAFETY_MARGIN = 1000;

        SeekHandler() {
        }

        private boolean internalSeek(int i) {
            LocalPlayer localPlayer = LocalPlayer.this;
            if (localPlayer.mAudioPlayer != null) {
                int playbackPosition = localPlayer.getPlaybackPosition();
                int duration = LocalPlayer.this.getDuration();
                int i2 = i + playbackPosition;
                if (i2 + SEEK_SAFETY_MARGIN >= duration) {
                    if (LocalPlayer.this.isPlaying()) {
                        LocalPlayer.this.mAudioPlayer.pause();
                        LocalPlayer.this.mStartPlayingAfterWinding = true;
                    } else {
                        LocalPlayer.this.mStartPlayingAfterWinding = false;
                    }
                    LocalPlayer.this.setPlaybackPosition(duration);
                    return false;
                } else if (i2 <= 0) {
                    if (LocalPlayer.this.isPlaying()) {
                        LocalPlayer.this.mAudioPlayer.pause();
                        LocalPlayer.this.mStartPlayingAfterWinding = true;
                    } else {
                        LocalPlayer.this.mStartPlayingAfterWinding = false;
                    }
                    LocalPlayer.this.setPlaybackPosition(0);
                    return false;
                } else {
                    LocalPlayer.this.setPlaybackPosition(i2);
                }
            }
            return true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (LocalPlayer.this.mWinding) {
                int i = message.what;
                int i2 = 20;
                if (i != 20) {
                    i2 = 10;
                    if (i != 10 || !internalSeek(5000)) {
                        return;
                    }
                } else if (!internalSeek(-5000)) {
                    return;
                }
                LocalPlayer.this.postNextSeek(i2, 500L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class VolumeControl extends Handler {
        private static final float ADJUST_SLOPE = 0.2f;
        private static final float VOLUME_MIN_STEP = 0.05f;
        private static final int VOLUME_STEP_MESSAGE = 1;
        private VolumeControlListener mListener;
        private final AudioPlayer<Track> mPlayer;
        private float mMinStep = VOLUME_MIN_STEP;
        private float mCurrentVolume = 1.0f;
        private float mTargetVolume = 1.0f;

        /* loaded from: classes.dex */
        public enum Fade {
            NONE(0),
            FAST(20),
            SLOW(100),
            SUPER_SLOW(ShadowLayout.SHADOW_ANIMATION_DURATION);
            
            public final int delayMillis;

            Fade(int i) {
                this.delayMillis = i;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public interface VolumeControlListener {
            void onDone(float f);
        }

        public VolumeControl(AudioPlayer<Track> audioPlayer) {
            this.mPlayer = audioPlayer;
        }

        private void scheduleVolume(float f, float f2, int i) {
            float f3 = f2 - f;
            if (Math.abs(f3) < this.mMinStep) {
                removeMessages(1);
                updateVolume(f2);
                VolumeControlListener volumeControlListener = this.mListener;
                if (volumeControlListener != null) {
                    volumeControlListener.onDone(f2);
                    return;
                }
                return;
            }
            updateVolume(f + (f3 * ADJUST_SLOPE));
            removeMessages(1);
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.arg1 = i;
            sendMessageDelayed(obtain, i);
        }

        private void updateVolume(float f) {
            if (this.mPlayer.hasPlayer()) {
                this.mPlayer.setVolume(f, f);
            }
            this.mCurrentVolume = f;
        }

        public void cancel() {
            removeMessages(1);
            updateVolume(this.mTargetVolume);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                scheduleVolume(this.mCurrentVolume, this.mTargetVolume, message.arg1);
                return;
            }
            throw new IllegalArgumentException("unknown message " + message);
        }

        public void setVolume(float f, Fade fade) {
            setVolume(f, fade, null);
        }

        public void setVolume(float f, Fade fade, VolumeControlListener volumeControlListener) {
            this.mTargetVolume = f;
            int i = fade.delayMillis;
            float f2 = VOLUME_MIN_STEP;
            if (i >= 100) {
                f2 = (VOLUME_MIN_STEP / i) * 10.0f;
            }
            this.mMinStep = f2;
            if (i > 0) {
                scheduleVolume(this.mCurrentVolume, f, i);
                this.mListener = volumeControlListener;
                return;
            }
            removeMessages(1);
            updateVolume(this.mTargetVolume);
            if (volumeControlListener != null) {
                volumeControlListener.onDone(f);
            }
        }
    }

    public LocalPlayer(Context context, String str) {
        super(context, str);
        this.mClearErrorsRunnable = new Runnable() { // from class: com.sonyericsson.music.playerservice.localplayer.LocalPlayer.1
            @Override // java.lang.Runnable
            public void run() {
                LocalPlayer.this.mNbrOfErrorsInARow = 0;
            }
        };
        this.mContextDestroyed = false;
        this.mReleasedToSavePower = false;
        this.mWinding = false;
        this.mPausedReason = 0;
        this.mGoToDirection = 0;
        this.mIsInContinuousPlayingState = false;
        this.mStartPlayingAfterWinding = false;
        AtomicReference<DrmUtils> atomicReference = new AtomicReference<>();
        this.mDrmUtils = atomicReference;
        this.mUsePlayQueue = false;
        this.mAudioEffectsControl = null;
        this.mPhfUnplugTime = -1L;
        this.mPlayerState = AudioPlayer.PlayerState.END;
        this.SUPPORT_SDK_S_API = Build.VERSION.SDK_INT == 31;
        this.mContext = context;
        this.mNbrOfErrorsInARow = 0;
        atomicReference.set(new DrmUtilsStub());
    }

    private void cleanUp() {
        SeekHandler seekHandler = this.mSeekHandler;
        if (seekHandler != null) {
            seekHandler.removeMessages(10);
            this.mSeekHandler.removeMessages(20);
            this.mSeekHandler = null;
        }
        LocalPlayerEventHandler localPlayerEventHandler = this.mEventHandler;
        if (localPlayerEventHandler != null) {
            localPlayerEventHandler.removeMessages(2);
            this.mEventHandler.removeMessages(3);
            this.mEventHandler.removeMessages(4);
            this.mEventHandler.removeMessages(5);
            this.mEventHandler.disable();
        }
        this.mCurrentTrack = null;
        this.mPrepareOperation = null;
        this.mSavedPlaybackPosition = 0;
        this.mNbrOfErrorsInARow = 0;
        this.mPhfUnplugTime = -1L;
        this.mPlayQueueInfo.reset();
        if (this.mDrmUtils.get() != null) {
            this.mDrmUtils.get().close();
        }
    }

    private void createAudioPlayer() {
        if (this.mAudioPlayer != null) {
            Debug.DEBUG.logW(getClass(), "About to create a new player. There shouldn't exist any old player here, but it does. Release it.");
            releaseAudioPlayer(false, false);
        }
        this.mAudioPlayer = AudioPlayer.Factory.newAudioPlayer(this.mContext, this, null);
        this.mVolumeControl = new VolumeControl(this.mAudioPlayer);
        this.mPhfUnplugTime = -1L;
        this.mReleasedToSavePower = false;
        stopReleaseTimer();
        this.mPlayerServiceState.notifyIdle(false, null, null, 0, this.mAudioPlayer.getAudioSessionId());
    }

    private int getInternalErrorCode(int i) {
        int i2;
        String str;
        if (i == 1) {
            i2 = 10;
            str = "PLAYBACK_SERVICE_ERROR_MEDIA_UNKNOWN";
        } else if (i == 100) {
            i2 = 30;
            str = "MEDIA_ERROR_SERVER_DIED";
        } else if (i != 200) {
            Debug debug = Debug.DEBUG;
            Class<?> cls = getClass();
            debug.logE(cls, i + " errortype is not recognized.");
            i2 = 50;
            str = GoogleAnalyticsConstants.EMPTY_LABEL;
        } else {
            i2 = 20;
            str = "MEDIA_ERROR_NOT_VALID_FOR_PROGRESSIVE_PLAYBACK";
        }
        Debug debug2 = Debug.DEBUG;
        Class<?> cls2 = getClass();
        debug2.logE(cls2, "Error occured in MediaPlayer: " + str + ": (" + i2 + "), " + i);
        return i2;
    }

    private Track getNextPrefetchableTrack(int i) {
        int nextPrefetchableTrackPos = getNextPrefetchableTrackPos(i);
        if (nextPrefetchableTrackPos > -1) {
            return createTrackFromPlayqueuePos(nextPrefetchableTrackPos);
        }
        return null;
    }

    private int getNextPrefetchableTrackPos(int i) {
        int i2 = this.mRepeatMode;
        if (i2 != 0) {
            if (i2 != 1) {
                return -1;
            }
            return getNextValidTrackPosInPlayQueue(i);
        }
        int nextValidTrackPosInPlayQueue = getNextValidTrackPosInPlayQueue(i);
        if (nextValidTrackPosInPlayQueue == 0) {
            return -1;
        }
        return nextValidTrackPosInPlayQueue;
    }

    private int getNextValidTrackPosInPlayQueue(int i) {
        Cursor cursor = this.mPlayQueueInfo.getCursor();
        if (cursor != null && cursor.getCount() > 0) {
            int position = cursor.getPosition();
            r1 = findNextPlayableTrack(i, this.mIsInContinuousPlayingState ^ true) ? cursor.getPosition() : -1;
            cursor.moveToPosition(position);
        }
        return r1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTrackDataUriString(Track track) {
        if (track == null || track.getDataUri() == null) {
            return null;
        }
        return track.getDataUri().toString();
    }

    private void handleNextInNonPlayQueueMode() {
        if (!hasValidRightsToPlaySong(this.mCurrentTrack)) {
            triggerReleaseTimer();
            return;
        }
        this.mGoToDirection = 0;
        openCurrentTrack(0, this.mPlayerState == AudioPlayer.PlayerState.STARTED || this.mIsInContinuousPlayingState, PrepareOperation.PrepareOp.SKIP);
    }

    private void handleNextInPlayQueueMode() {
        if (!validatePlayQueue()) {
            triggerReleaseTimer();
            return;
        }
        Cursor cursor = this.mPlayQueueInfo.getCursor();
        this.mStopOnError = false;
        AudioPlayer.PlayerState playerState = this.mPlayerState;
        AudioPlayer.PlayerState playerState2 = AudioPlayer.PlayerState.STARTED;
        boolean z = true;
        boolean z2 = playerState == playerState2 || this.mIsInContinuousPlayingState;
        PrepareOperation.PrepareOp prepareOp = PrepareOperation.PrepareOp.SKIP;
        if (switchMediaPlayer(z2, 0, prepareOp)) {
            return;
        }
        if (!findNextPlayableTrack(-1, !this.mIsInContinuousPlayingState)) {
            triggerReleaseTimer();
            return;
        }
        int position = cursor.getPosition();
        this.mGoToDirection = 0;
        if (this.mPlayerState != playerState2 && !this.mIsInContinuousPlayingState) {
            z = false;
        }
        openTrackFromPlayqueue(position, 0, z, prepareOp);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleOnPrepared(boolean r10, boolean r11) {
        /*
            r9 = this;
            r9.stopReleaseTimer()
            com.sonyericsson.music.playerservice.PrepareOperation r0 = r9.mPrepareOperation
            if (r0 == 0) goto La4
            com.sonyericsson.music.common.Track r0 = r0.getTrack()
            if (r0 == 0) goto La4
            com.sonyericsson.music.playerservice.PrepareOperation r0 = r9.mPrepareOperation
            com.sonyericsson.music.common.Track r0 = r0.getTrack()
            com.sonyericsson.music.common.Track r1 = r9.mCurrentTrack
            r2 = 1
            boolean r0 = r0.isSame(r1, r2)
            if (r0 != 0) goto L1e
            goto La4
        L1e:
            com.sonyericsson.music.playerservice.PrepareOperation r0 = r9.mPrepareOperation
            com.sonyericsson.music.playerservice.PrepareOperation$PrepareOp r0 = r0.getOperation()
            int[] r1 = com.sonyericsson.music.playerservice.localplayer.LocalPlayer.AnonymousClass3.$SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp
            int r3 = r0.ordinal()
            r1 = r1[r3]
            r3 = 0
            if (r1 == r2) goto L3b
            r4 = 2
            if (r1 == r4) goto L3b
            r4 = 3
            if (r1 == r4) goto L39
            r4 = 4
            if (r1 == r4) goto L39
            goto L42
        L39:
            r1 = r2
            goto L43
        L3b:
            com.sonyericsson.music.playerservice.PrepareOperation r1 = r9.mPrepareOperation
            com.sonyericsson.music.common.Track r4 = r9.mCurrentTrack
            r9.notifyOpenAndSkipAtPrepare(r1, r4)
        L42:
            r1 = r3
        L43:
            com.sonyericsson.music.playerservice.PrepareOperation r4 = r9.mPrepareOperation
            int r4 = r4.getPlaybackPos()
            com.sonymobile.music.audioplayer.AudioPlayer<com.sonyericsson.music.common.Track> r5 = r9.mAudioPlayer
            int r5 = r5.getDuration()
            if (r4 <= r5) goto L52
            r4 = r5
        L52:
            if (r4 <= 0) goto L57
            r9.setPlaybackPosition(r4)
        L57:
            com.sonyericsson.music.playerservice.PrepareOperation r4 = r9.mPrepareOperation
            boolean r4 = r4.shouldStartPlaying()
            if (r4 == 0) goto L63
            r9.internalPlay()
            goto L8f
        L63:
            if (r1 == 0) goto L6f
            com.sonyericsson.music.playerservice.PrepareOperation$PrepareOp r1 = com.sonyericsson.music.playerservice.PrepareOperation.PrepareOp.FAST_FORWARD
            if (r0 != r1) goto L6a
            goto L6b
        L6a:
            r2 = r3
        L6b:
            r9.startWinding(r2)
            goto L8f
        L6f:
            com.sonyericsson.music.playerservice.PlayerServiceState r3 = r9.mPlayerServiceState
            com.sonyericsson.music.common.Track r0 = r9.mCurrentTrack
            android.net.Uri r0 = r0.getUri()
            java.lang.String r4 = r0.toString()
            com.sonyericsson.music.common.Track r0 = r9.mCurrentTrack
            java.lang.String r5 = r9.getTrackDataUriString(r0)
            com.sonyericsson.music.common.Track r0 = r9.mCurrentTrack
            int r6 = r0.getPlayqueuePosition()
            r7 = 0
            r8 = 0
            r3.notifyPaused(r4, r5, r6, r7, r8)
            r9.triggerReleaseTimer()
        L8f:
            r0 = 0
            r9.mPrepareOperation = r0
            if (r10 == 0) goto L9c
            r10 = -1
            com.sonyericsson.music.common.Track r10 = r9.getNextPrefetchableTrack(r10)
            r9.prefetchNext(r10)
        L9c:
            if (r11 == 0) goto La4
            r9.stopReleaseTimer()
            r9.releaseToSavePower()
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.playerservice.localplayer.LocalPlayer.handleOnPrepared(boolean, boolean):void");
    }

    private void handlePrevInNonPlayQueueMode() {
        if (!hasValidRightsToPlaySong(this.mCurrentTrack)) {
            triggerReleaseTimer();
            return;
        }
        boolean z = true;
        this.mGoToDirection = 1;
        if (this.mPlayerState != AudioPlayer.PlayerState.STARTED && !this.mIsInContinuousPlayingState) {
            z = false;
        }
        openCurrentTrack(0, z, PrepareOperation.PrepareOp.SKIP);
    }

    private void handlePrevInPlayQueueMode() {
        if (!validatePlayQueue()) {
            triggerReleaseTimer();
            return;
        }
        Cursor cursor = this.mPlayQueueInfo.getCursor();
        this.mStopOnError = false;
        boolean z = true;
        if (!findPreviousPlayableTrack(!this.mIsInContinuousPlayingState)) {
            triggerReleaseTimer();
            return;
        }
        int position = cursor.getPosition();
        this.mGoToDirection = 1;
        if (this.mPlayerState != AudioPlayer.PlayerState.STARTED && !this.mIsInContinuousPlayingState) {
            z = false;
        }
        openTrackFromPlayqueue(position, 0, z, PrepareOperation.PrepareOp.SKIP);
    }

    private boolean hasValidRightsToPlaySong(Track track) {
        if (track != null) {
            return isTrackPlayable(track.getUri());
        }
        return false;
    }

    private boolean isCloudPlaybackAllowed(Context context, Track track) {
        int connectedNetworkType = NetworkConnectivityUtil.getConnectedNetworkType(context);
        boolean z = true;
        if (connectedNetworkType == 1 || connectedNetworkType == 0) {
            return true;
        }
        Cursor cursor = null;
        try {
            cursor = context.getContentResolver().query(MusicInfoStore.CloudFiles.getContentUri(), new String[]{MusicInfoStore.CloudFiles.Columns.DOWNLOAD_STATE}, AccountTable.WHERE_CLOUD_ACCOUNT_FOR_ACCOUNT_ID, new String[]{track.getDataUri().getLastPathSegment()}, null);
            if (cursor != null && cursor.moveToFirst()) {
                if (cursor.getInt(cursor.getColumnIndex(MusicInfoStore.CloudFiles.Columns.DOWNLOAD_STATE)) != 3) {
                    z = false;
                }
            }
            return z;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private Boolean isCloudTrackDownloaded(Track track) {
        Bundle call = this.mContext.getContentResolver().call(track.getUri(), MusicInfoStore.CloudFiles.CallMethods.GET_PLAYBACK_URI, track.getUri().toString(), (Bundle) null);
        Uri uri = call != null ? (Uri) call.getParcelable(MusicInfoStore.CloudFiles.CallMethods.PLAYBACK_URI_EXTRA) : null;
        if (uri != null) {
            return uri.toString().startsWith("https") ? Boolean.FALSE : Boolean.TRUE;
        }
        return null;
    }

    private boolean isPlayerPreparedAndReady() {
        AudioPlayer.PlayerState playerState = this.mPlayerState;
        return playerState == AudioPlayer.PlayerState.PREPARED || playerState == AudioPlayer.PlayerState.STARTED || playerState == AudioPlayer.PlayerState.PAUSED || playerState == AudioPlayer.PlayerState.COMPLETED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openCurrentTrack(int i, boolean z, PrepareOperation.PrepareOp prepareOp) {
        this.mSavedPlaybackPosition = i;
        discardWinding();
        stopReleaseTimer();
        Track track = this.mCurrentTrack;
        if (track != null) {
            if (track.getDataUri() == null) {
                notifyOpenAndSkipAtPrepare(new PrepareOperation(this.mCurrentTrack, false, 0, getPlaybackPosition(), prepareOp), this.mCurrentTrack);
                pause();
                releaseAudioPlayer(true, false);
                this.mPlayerServiceState.notifyError(Track.isTrackMediaStoreContent(this.mCurrentTrack) ? 50 : 70, null, z, null, null, this.mCurrentTrack.getPlayqueuePosition());
                return;
            } else if (prepareAudioPlayer(this.mCurrentTrack, z, i, prepareOp)) {
                return;
            }
        }
        triggerReleaseTimer();
    }

    private void openTrackFromPlayqueue(int i, int i2, boolean z, PrepareOperation.PrepareOp prepareOp) {
        if (openTrackFromPlayQueuePos(i) == null) {
            triggerReleaseTimer();
        } else if (switchMediaPlayer(z, i2, prepareOp)) {
        } else {
            openCurrentTrack(i2, z, prepareOp);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean prepareAudioPlayer(Track track, boolean z, int i, PrepareOperation.PrepareOp prepareOp) {
        Uri uri;
        Map map;
        boolean z2 = this.mIsInContinuousPlayingState;
        int playbackPosition = getPlaybackPosition();
        if (this.mPlayerState == AudioPlayer.PlayerState.PREPARING) {
            releaseAudioPlayer(false, false);
        } else {
            resetAudioPlayer();
        }
        if (track != null && Track.isTrackMediaStoreContent(track) && !PermissionUtils.isReadStoragePermissionGranted(this.mContext)) {
            stopReleaseTimer();
            releaseToSavePower();
            return false;
        }
        if (this.mPlayerState == AudioPlayer.PlayerState.END || this.mAudioPlayer == null || this.mReleasedToSavePower) {
            createAudioPlayer();
        }
        this.mPrepareOperation = null;
        this.mIsInContinuousPlayingState = z2;
        try {
            this.mPrepareOperation = new PrepareOperation(this.mCurrentTrack, z, i, playbackPosition, prepareOp);
            if (track != null) {
                if (Track.isTrackMediaStoreContent(track)) {
                    uri = MusicUtils.SUPPORT_SDK_R_API ? Uri.parse(track.getUri().toString().replace(MusicInfoStore.AUTHORITY, "media")) : track.getUri();
                } else if (Track.isCloudFile(track)) {
                    Pair<Uri, Map<String, String>> prepareCloudTrackForPlayback = prepareCloudTrackForPlayback(track);
                    if (prepareCloudTrackForPlayback == null) {
                        this.mPrepareOperation = null;
                        sendInternalErrorMessage(0, null, this.mCurrentTrack, z);
                        stopReleaseTimer();
                        releaseToSavePower();
                        return false;
                    }
                    Uri uri2 = (Uri) prepareCloudTrackForPlayback.first;
                    map = (Map) prepareCloudTrackForPlayback.second;
                    if (!isCloudPlaybackAllowed(this.mContext, track)) {
                        sendInternalErrorMessage(60, null, this.mCurrentTrack, false);
                        stopReleaseTimer();
                        releaseToSavePower();
                        return false;
                    }
                    uri = uri2;
                } else {
                    uri = track.getDataUri();
                }
                map = null;
            } else {
                uri = null;
                map = null;
            }
            if (!z && prepareOp != PrepareOperation.PrepareOp.FAST_FORWARD && prepareOp != PrepareOperation.PrepareOp.REWIND) {
                handleOnPrepared(false, true);
                return true;
            }
            AudioEffectsControl audioEffectsControl = this.mAudioEffectsControl;
            if (audioEffectsControl != null) {
                audioEffectsControl.open();
            }
            this.mAudioPlayer.prepareCurrent(this.mContext, uri, ApiAvailabilityManager.isApiAvailable(ApiAvailabilityManager.Api.LOW_POWER_AUDIO), map);
            triggerReleaseTimer();
            return true;
        } catch (AudioPlayer.AudioPlayerException e) {
            this.mPrepareOperation = null;
            sendInternalErrorMessage(0, e.getMessage(), this.mCurrentTrack, z);
            return false;
        }
    }

    private Pair<Uri, Map<String, String>> prepareCloudTrackForPlayback(Track track) {
        String str;
        Uri uri;
        HashMap hashMap = null;
        Bundle call = this.mContext.getContentResolver().call(track.getUri(), MusicInfoStore.CloudFiles.CallMethods.GET_PLAYBACK_URI_AND_TOKEN, track.getUri().toString(), (Bundle) null);
        if (call != null) {
            uri = (Uri) call.getParcelable(MusicInfoStore.CloudFiles.CallMethods.PLAYBACK_URI_EXTRA);
            str = call.getString(MusicInfoStore.CloudFiles.CallMethods.PLAYBACK_TOKEN_EXTRA);
        } else {
            str = null;
            uri = null;
        }
        boolean startsWith = uri != null ? uri.toString().startsWith("https") : false;
        if (uri == null || (startsWith && TextUtils.isEmpty(str))) {
            return null;
        }
        boolean startsWith2 = uri.toString().startsWith(GoogleDrive.BASE_URL);
        if (startsWith && startsWith2) {
            hashMap = new HashMap();
            hashMap.put("Authorization", "Bearer " + str);
        }
        return new Pair<>(uri, hashMap);
    }

    private void registerForAudioSettingsIntents() {
        if (ApiAvailabilityManager.isApiAvailable(ApiAvailabilityManager.Api.DSEE_HX_AUDIO) && this.mAudioSettingsIntentsReceiver == null) {
            this.mAudioSettingsIntentsReceiver = new AudioSettingsIntentsReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.sonymobile.audioeffect.intent.action.MUSIC_RESTART_REQUEST");
            if (Build.VERSION.SDK_INT >= 33) {
                this.mContext.registerReceiver(this.mAudioSettingsIntentsReceiver, intentFilter, null, this.mEventHandler, 2);
            } else {
                this.mContext.registerReceiver(this.mAudioSettingsIntentsReceiver, intentFilter, null, this.mEventHandler);
            }
        }
    }

    private void registerForPHFIntents() {
        if (this.mPHFIntentsReceiver == null) {
            this.mPHFIntentsReceiver = new PHFIntentsReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
            if (Build.VERSION.SDK_INT >= 33) {
                this.mContext.registerReceiver(this.mPHFIntentsReceiver, intentFilter, null, this.mEventHandler, 2);
            } else {
                this.mContext.registerReceiver(this.mPHFIntentsReceiver, intentFilter, null, this.mEventHandler);
            }
        }
    }

    private void resetAudioPlayer() {
        AudioPlayer<Track> audioPlayer = this.mAudioPlayer;
        if (audioPlayer != null) {
            audioPlayer.reset();
        }
        this.mIsInContinuousPlayingState = false;
    }

    private void setPlayQueuePosition(int i, boolean z, boolean z2) {
        this.mStopOnError = true;
        openTrackFromPlayqueue(i, 0, z, z2 ? PrepareOperation.PrepareOp.SKIP : PrepareOperation.PrepareOp.NONE);
    }

    private boolean switchMediaPlayer(boolean z, int i, PrepareOperation.PrepareOp prepareOp) {
        Track nextPreparedTrack;
        AudioPlayer<Track> audioPlayer = this.mAudioPlayer;
        if (audioPlayer == null || (nextPreparedTrack = audioPlayer.getNextPreparedTrack()) == null || !nextPreparedTrack.isSame(this.mCurrentTrack, true)) {
            return false;
        }
        this.mPrepareOperation = new PrepareOperation(this.mCurrentTrack, z, i, this.mAudioPlayer.getCurrentPosition(), prepareOp);
        return this.mAudioPlayer.switchMediaPlayer();
    }

    private void updateDriveAnalytics() {
        Boolean isCloudTrackDownloaded;
        Track track = this.mCurrentTrack;
        if (track == null || !Track.isCloudFile(track) || (isCloudTrackDownloaded = isCloudTrackDownloaded(this.mCurrentTrack)) == null) {
            return;
        }
        if (isCloudTrackDownloaded.booleanValue()) {
            DriveAnalytics.sendLocalPlayEvent(this.mContext);
        } else {
            DriveAnalytics.sendRemotePlayEvent(this.mContext);
        }
    }

    public void contextDestroyed() {
        synchronized (this) {
            try {
                this.mContextDestroyed = true;
                PHFIntentsReceiver pHFIntentsReceiver = this.mPHFIntentsReceiver;
                if (pHFIntentsReceiver != null) {
                    this.mContext.unregisterReceiver(pHFIntentsReceiver);
                }
                this.mPHFIntentsReceiver = null;
                AudioSettingsIntentsReceiver audioSettingsIntentsReceiver = this.mAudioSettingsIntentsReceiver;
                if (audioSettingsIntentsReceiver != null) {
                    this.mContext.unregisterReceiver(audioSettingsIntentsReceiver);
                }
                this.mAudioSettingsIntentsReceiver = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void discardWinding() {
        if (this.mWinding) {
            SeekHandler seekHandler = this.mSeekHandler;
            if (seekHandler != null) {
                seekHandler.removeMessages(10);
                this.mSeekHandler.removeMessages(20);
            }
            this.mWinding = false;
        }
        this.mStartPlayingAfterWinding = false;
    }

    void extendReleaseTimer() {
        if (this.mEventHandler.hasMessages(2)) {
            triggerReleaseTimer();
        }
    }

    public int getAudioSessionId() {
        AudioPlayer<Track> audioPlayer = this.mAudioPlayer;
        if (audioPlayer != null) {
            return audioPlayer.getAudioSessionId();
        }
        return -1;
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public int getDuration() {
        super.getDuration();
        if (this.mCurrentTrack != null) {
            if (this.mAudioPlayer == null || !isPlayerPreparedAndReady()) {
                return this.mCurrentTrack.getDuration();
            }
            int duration = this.mAudioPlayer.getDuration();
            this.mCurrentTrack = this.mCurrentTrack.buildUpon().duration(duration).build();
            return duration;
        }
        return 0;
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public int getPlaybackPosition() {
        PrepareOperation.PrepareOp operation;
        super.getPlaybackPosition();
        PrepareOperation prepareOperation = this.mPrepareOperation;
        boolean z = prepareOperation != null && ((operation = prepareOperation.getOperation()) == PrepareOperation.PrepareOp.FAST_FORWARD || operation == PrepareOperation.PrepareOp.REWIND);
        AudioPlayer.PlayerState playerState = this.mPlayerState;
        if (this.mReleasedToSavePower || z) {
            return this.mSavedPlaybackPosition;
        }
        AudioPlayer<Track> audioPlayer = this.mAudioPlayer;
        if (audioPlayer == null || playerState == AudioPlayer.PlayerState.IDLE || playerState == AudioPlayer.PlayerState.PREPARING || playerState == AudioPlayer.PlayerState.ERROR || playerState == AudioPlayer.PlayerState.END) {
            return 0;
        }
        try {
            return audioPlayer.getCurrentPosition();
        } catch (IllegalStateException unused) {
            Debug.DEBUG.logW(getClass(), "IllegalState when getting current position");
            return 0;
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void init() {
        super.init();
        synchronized (this) {
            try {
                if (!this.mContextDestroyed) {
                    this.mDrmUtils.set(new DrmUtilsImpl(this.mContext));
                    this.mEventHandler = new LocalPlayerEventHandler();
                    registerForPHFIntents();
                    registerForAudioSettingsIntents();
                    this.mSeekHandler = new SeekHandler();
                    this.mPlayerServiceState.notifyIdle(false, null, null, -1, -1);
                    this.mAudioEffectsControl = new AudioEffectsControl();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void internalPause(boolean z) {
        discardWinding();
        boolean z2 = false;
        this.mIsInContinuousPlayingState = false;
        PrepareOperation prepareOperation = this.mPrepareOperation;
        if (prepareOperation != null) {
            prepareOperation.setStartPlaying(false);
            z2 = true;
        }
        if (isPlaying() || this.mPlayerState == AudioPlayer.PlayerState.PAUSED) {
            this.mAudioPlayer.pause();
        } else if (!z2) {
            return;
        }
        Track track = this.mCurrentTrack;
        if (track != null) {
            String trackDataUriString = getTrackDataUriString(track);
            this.mPlayerServiceState.notifyPaused(this.mCurrentTrack.getUri().toString(), trackDataUriString, this.mCurrentTrack.getPlayqueuePosition(), true, this.mPausedReason);
            this.mPlayerServiceState.notifyBuffering(this.mCurrentTrack.getUri().toString(), trackDataUriString, -1, -102);
        } else {
            this.mPlayerServiceState.notifyPaused(null, null, 0, false, this.mPausedReason);
        }
        if (z) {
            triggerReleaseTimer();
        }
    }

    public void internalPlay() {
        internalPlay(true);
    }

    public void internalPlay(boolean z) {
        PrepareOperation prepareOperation;
        VolumeControl volumeControl;
        discardWinding();
        if (!hasValidRightsToPlaySong(this.mCurrentTrack)) {
            triggerReleaseTimer();
            this.mStopOnError = false;
            sendInternalErrorMessage(0, null, this.mCurrentTrack, false);
            return;
        }
        Track track = this.mCurrentTrack;
        if (track != null && Track.isCloudFile(track) && !isCloudPlaybackAllowed(this.mContext, this.mCurrentTrack)) {
            sendInternalErrorMessage(60, null, this.mCurrentTrack, false);
            return;
        }
        AudioPlayer.PlayerState playerState = this.mPlayerState;
        if ((this.mReleasedToSavePower || playerState == AudioPlayer.PlayerState.ERROR || playerState == AudioPlayer.PlayerState.END) && this.mCurrentTrack != null) {
            openCurrentTrack(this.mSavedPlaybackPosition, true, PrepareOperation.PrepareOp.NONE);
        } else if (!isPlaying() && (playerState == AudioPlayer.PlayerState.PREPARED || playerState == AudioPlayer.PlayerState.STARTED || playerState == AudioPlayer.PlayerState.COMPLETED || playerState == AudioPlayer.PlayerState.PAUSED || playerState == AudioPlayer.PlayerState.IDLE)) {
            stopReleaseTimer();
            if (z && (volumeControl = this.mVolumeControl) != null) {
                volumeControl.setVolume(1.0f, VolumeControl.Fade.NONE);
            }
            updateDriveAnalytics();
            this.mAudioPlayer.start();
            this.mIsInContinuousPlayingState = true;
            this.mEventHandler.postDelayed(this.mClearErrorsRunnable, 5000L);
            this.mPlayerServiceState.notifyPlaying(this.mCurrentTrack.getUri().toString(), getTrackDataUriString(this.mCurrentTrack), this.mCurrentTrack.getPlayqueuePosition(), this.mAudioPlayer.getAudioSessionId());
        } else if (!isPlaying() && playerState == AudioPlayer.PlayerState.PREPARING && (prepareOperation = this.mPrepareOperation) != null) {
            prepareOperation.setStartPlaying(true);
        } else {
            Debug debug = Debug.DEBUG;
            Class<?> cls = getClass();
            debug.logE(cls, "LocalPlayer:internalPlay ignored play command. mReleasedToSavePower: " + this.mReleasedToSavePower + "; mMediaPlayserState: " + this.mPlayerState);
        }
    }

    public boolean isPlaying() {
        return this.mAudioPlayer != null && this.mPlayerState == AudioPlayer.PlayerState.STARTED;
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer
    protected boolean isTrackPlayable(Uri uri) {
        if (DBUtils.isMediaStoreUri(uri)) {
            return this.mDrmUtils.get() != null && this.mDrmUtils.get().hasValidRights(uri) == DrmUtils.RightsCheckResult.HAS_DRM_RIGHTS;
        }
        return true;
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void next() {
        super.next();
        if (this.mUsePlayQueue) {
            handleNextInPlayQueueMode();
        } else {
            handleNextInNonPlayQueueMode();
        }
    }

    void notifyOpenAndSkipAtPrepare(PrepareOperation prepareOperation, Track track) {
        int i = AnonymousClass3.$SwitchMap$com$sonyericsson$music$playerservice$PrepareOperation$PrepareOp[prepareOperation.getOperation().ordinal()];
        if (i == 1) {
            this.mPlayerServiceState.notifySkipped(track.getUri().toString(), getTrackDataUriString(track), prepareOperation.getOldPlaybackPos(), track.getPlayqueuePosition());
        } else if (i != 2) {
        } else {
            this.mPlayerServiceState.notifyOpened(track.getUri().toString(), getTrackDataUriString(track), track.getPlayqueuePosition());
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void onAudioFocusChange(int i) {
        super.onAudioFocusChange(i);
        this.mEventHandler.obtainMessage(4, i, -1).sendToTarget();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.mStopOnError = false;
        this.mSavedPlaybackPosition = 0;
        String trackDataUriString = getTrackDataUriString(this.mCurrentTrack);
        Track track = this.mCurrentTrack;
        if (track == null || track.getUri() == null) {
            return;
        }
        PlayerServiceState playerServiceState = this.mPlayerServiceState;
        String uri = this.mCurrentTrack.getUri().toString();
        int playqueuePosition = this.mCurrentTrack.getPlayqueuePosition();
        AudioPlayer<Track> audioPlayer = this.mAudioPlayer;
        playerServiceState.notifyIdle(true, uri, trackDataUriString, playqueuePosition, audioPlayer != null ? audioPlayer.getAudioSessionId() : -1);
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
                        this.mPlayerServiceState.notifySkipped(this.mCurrentTrack.getUri().toString(), trackDataUriString, 0, 0);
                        this.mPlayerServiceState.notifyPaused(this.mCurrentTrack.getUri().toString(), trackDataUriString, this.mCurrentTrack.getPlayqueuePosition(), true, 0);
                        this.mIsInContinuousPlayingState = false;
                    } else if (cursor.isLast()) {
                        this.mIsInContinuousPlayingState = false;
                        this.mPlayerServiceState.notifyPaused(this.mCurrentTrack.getUri().toString(), trackDataUriString, this.mCurrentTrack.getPlayqueuePosition(), true, 0);
                    }
                }
            }
            next();
            return;
        }
        triggerReleaseTimer();
    }

    @Override // com.sonymobile.music.audioplayer.AudioPlayer.AudioPlayerListener
    public void onDataSourceSet(MediaPlayer mediaPlayer) {
        if (ApiAvailabilityManager.isApiAvailable(ApiAvailabilityManager.Api.DSEE_HX_AUDIO)) {
            DseeHxSettings dseeHxSettings = new DseeHxSettings(this.mContext);
            if (dseeHxSettings.isSettingAvailable()) {
                dseeHxSettings.setDseeHxMode(mediaPlayer);
            }
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        if (this.mCurrentTrack != null) {
            Debug debug = Debug.DEBUG;
            Class<?> cls = getClass();
            debug.logE(cls, "onError received for song: " + this.mCurrentTrack.getUri() + " what: " + i + " extra: " + i2);
        }
        AudioEffectsControl audioEffectsControl = this.mAudioEffectsControl;
        if (audioEffectsControl != null) {
            audioEffectsControl.close();
        }
        sendInternalErrorMessage(getInternalErrorCode(i), null, this.mCurrentTrack, isPlaying() || (this.mPlayerState == AudioPlayer.PlayerState.PREPARING && this.mPrepareOperation.shouldStartPlaying()));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        PlayerServiceState playerServiceState;
        String uri;
        int playqueuePosition;
        int i3;
        Track track = this.mCurrentTrack;
        if (track == null || this.mPlayerServiceState == null) {
            return false;
        }
        String trackDataUriString = getTrackDataUriString(track);
        if (i == 701) {
            playerServiceState = this.mPlayerServiceState;
            uri = this.mCurrentTrack.getUri().toString();
            playqueuePosition = this.mCurrentTrack.getPlayqueuePosition();
            i3 = -101;
        } else if (i != 702) {
            return true;
        } else {
            playerServiceState = this.mPlayerServiceState;
            uri = this.mCurrentTrack.getUri().toString();
            playqueuePosition = this.mCurrentTrack.getPlayqueuePosition();
            i3 = -102;
        }
        playerServiceState.notifyBuffering(uri, trackDataUriString, playqueuePosition, i3);
        return true;
    }

    @Override // com.sonymobile.music.audioplayer.AudioPlayer.AudioPlayerListener
    public void onNextMediaPlayer(Track track, int i) {
        PlayerServiceState playerServiceState = this.mPlayerServiceState;
        String uri = this.mCurrentTrack.getUri().toString();
        String trackDataUriString = getTrackDataUriString(this.mCurrentTrack);
        int playqueuePosition = this.mCurrentTrack.getPlayqueuePosition();
        AudioPlayer<Track> audioPlayer = this.mAudioPlayer;
        playerServiceState.notifyIdle(true, uri, trackDataUriString, playqueuePosition, audioPlayer != null ? audioPlayer.getAudioSessionId() : -1);
        this.mCurrentTrack = track;
        int playqueuePosition2 = track.getPlayqueuePosition();
        this.mGoToDirection = 0;
        Cursor cursor = this.mPlayQueueInfo.getCursor();
        if (cursor != null) {
            cursor.moveToPosition(playqueuePosition2);
        }
        AudioPlayer.PlayerState playerState = this.mPlayerState;
        if (playerState == AudioPlayer.PlayerState.PREPARING) {
            this.mPrepareOperation = new PrepareOperation(track, true, 0, i, PrepareOperation.PrepareOp.SKIP);
        } else if (playerState == AudioPlayer.PlayerState.PREPARED) {
            String uri2 = track.getUri().toString();
            String trackDataUriString2 = getTrackDataUriString(this.mCurrentTrack);
            this.mPlayerServiceState.notifySkipped(uri2, trackDataUriString2, i, playqueuePosition2);
            AudioPlayer<Track> audioPlayer2 = this.mAudioPlayer;
            if (audioPlayer2 != null && audioPlayer2.isPlaying()) {
                updateDriveAnalytics();
                this.mAudioPlayer.start();
                this.mPlayerServiceState.notifyPlaying(uri2, trackDataUriString2, playqueuePosition2, this.mAudioPlayer.getAudioSessionId());
            }
            prefetchNext(getNextPrefetchableTrack(-1));
        }
    }

    @Override // com.sonymobile.music.audioplayer.AudioPlayer.AudioPlayerListener
    public void onPlayerStateChanged(AudioPlayer.PlayerState playerState) {
        this.mPlayerState = playerState;
        if (this.SUPPORT_SDK_S_API && this.mAudioEffectsControl != null) {
            int i = AnonymousClass3.$SwitchMap$com$sonymobile$music$audioplayer$AudioPlayer$PlayerState[playerState.ordinal()];
            if (i == 1) {
                this.mAudioEffectsControl.open();
            } else if (i == 2 || i == 3 || i == 4) {
                this.mAudioEffectsControl.close();
            }
        }
        if (this.mPlayerState == AudioPlayer.PlayerState.STARTED) {
            this.mStopOnError = false;
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        handleOnPrepared(true, false);
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        PlayerServiceState playerServiceState;
        Track track = this.mCurrentTrack;
        if (track == null || (playerServiceState = this.mPlayerServiceState) == null) {
            return;
        }
        playerServiceState.notifySeekDone(track.getUri().toString(), this.mCurrentTrack.getPlayqueuePosition(), getPlaybackPosition());
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void open(Uri uri, int i, int i2, boolean z) {
        super.open(uri, i, i2, z);
        if (uri == null) {
            Debug.DEBUG.logE(getClass(), "Cannot open null uri.");
            return;
        }
        this.mNbrOfErrorsInARow = 0;
        this.mStopOnError = true;
        if (!uri.equals(PlayqueueProvider.getPlayqueueContentUri(this.mContext))) {
            this.mUsePlayQueue = false;
            this.mPlayQueueInfo.reset();
            this.mCurrentTrack = TrackFactory.createNonPlayqueueTrack(this.mContext, uri);
            openCurrentTrack(i2, z, PrepareOperation.PrepareOp.OPEN);
            return;
        }
        int openPlayQueue = openPlayQueue(uri, i);
        this.mUsePlayQueue = true;
        if (openPlayQueue > -1) {
            openTrackFromPlayqueue(openPlayQueue, i2, z, PrepareOperation.PrepareOp.OPEN);
        } else {
            triggerReleaseTimer();
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void pause() {
        super.pause();
        this.mPausedReason = 0;
        this.mResumePlayback = false;
        internalPause(true);
    }

    public void pauseWithFade() {
        VolumeControl volumeControl = this.mVolumeControl;
        if (volumeControl != null) {
            volumeControl.setVolume(0.0f, VolumeControl.Fade.SUPER_SLOW, new VolumeControl.VolumeControlListener() { // from class: com.sonyericsson.music.playerservice.localplayer.LocalPlayer.2
                @Override // com.sonyericsson.music.playerservice.localplayer.LocalPlayer.VolumeControl.VolumeControlListener
                public void onDone(float f) {
                    LocalPlayer.this.pause();
                }
            });
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void play() {
        super.play();
        this.mPausedReason = 0;
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.mPhfUnplugTime;
        this.mEventHandler.removeMessages(5);
        if (elapsedRealtime <= 1000) {
            this.mEventHandler.sendEmptyMessageDelayed(5, 1000 - elapsedRealtime);
            return;
        }
        this.mPhfUnplugTime = -1L;
        this.mStopOnError = true;
        internalPlay();
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer
    protected void playQueueUpdated(boolean z, int i) {
        if (!z) {
            Track nextPrefetchableTrack = getNextPrefetchableTrack(-1);
            AudioPlayer<Track> audioPlayer = this.mAudioPlayer;
            if (audioPlayer == null || audioPlayer.updateNext(nextPrefetchableTrack)) {
                return;
            }
            prefetchNext(nextPrefetchableTrack);
            return;
        }
        pause();
        this.mCurrentTrack = null;
        this.mPlayerServiceState.notifyError(50, null, false, null, null, i);
        AudioPlayer<Track> audioPlayer2 = this.mAudioPlayer;
        if (audioPlayer2 != null) {
            audioPlayer2.cancelNext();
        }
    }

    void postNextSeek(int i, long j) {
        SeekHandler seekHandler = this.mSeekHandler;
        if (seekHandler != null) {
            try {
                seekHandler.sendEmptyMessageDelayed(i, j);
            } catch (RuntimeException unused) {
                Debug.DEBUG.logE(getClass(), "Error sending message to SeekHandler.");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void prefetchNext(Track track) {
        Uri dataUri;
        Map map;
        Uri uri;
        AudioPlayer<Track> audioPlayer = this.mAudioPlayer;
        if (audioPlayer != null) {
            audioPlayer.cancelNext();
        }
        if (track == null || this.mAudioPlayer == null) {
            return;
        }
        if (Track.isTrackMediaStoreContent(track)) {
            dataUri = MusicUtils.SUPPORT_SDK_R_API ? Uri.parse(track.getUri().toString().replace(MusicInfoStore.AUTHORITY, "media")) : track.getUri();
        } else if (Track.isCloudFile(track)) {
            Pair<Uri, Map<String, String>> prepareCloudTrackForPlayback = prepareCloudTrackForPlayback(track);
            if (prepareCloudTrackForPlayback == null) {
                return;
            }
            map = (Map) prepareCloudTrackForPlayback.second;
            uri = (Uri) prepareCloudTrackForPlayback.first;
            this.mAudioPlayer.prepareNext(this.mContext, track, uri, ApiAvailabilityManager.isApiAvailable(ApiAvailabilityManager.Api.LOW_POWER_AUDIO), map);
        } else {
            dataUri = track.getDataUri();
        }
        uri = dataUri;
        map = null;
        this.mAudioPlayer.prepareNext(this.mContext, track, uri, ApiAvailabilityManager.isApiAvailable(ApiAvailabilityManager.Api.LOW_POWER_AUDIO), map);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void previous() {
        super.previous();
        if (this.mUsePlayQueue) {
            handlePrevInPlayQueueMode();
        } else {
            handlePrevInNonPlayQueueMode();
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void release() {
        super.release();
        cleanUp();
        releaseAudioPlayer(false, true);
    }

    void releaseAudioPlayer(boolean z, boolean z2) {
        AudioPlayer.PlayerState playerState;
        AudioPlayer<Track> audioPlayer = this.mAudioPlayer;
        if (audioPlayer != null) {
            if (z && (playerState = this.mPlayerState) != AudioPlayer.PlayerState.ERROR && playerState != AudioPlayer.PlayerState.END && playerState != AudioPlayer.PlayerState.IDLE) {
                this.mSavedPlaybackPosition = audioPlayer.getCurrentPosition();
            } else if (!z) {
                this.mSavedPlaybackPosition = 0;
            }
            resetAudioPlayer();
            AudioEffectsControl audioEffectsControl = this.mAudioEffectsControl;
            if (audioEffectsControl != null) {
                audioEffectsControl.close();
            }
            this.mAudioPlayer.release();
        } else {
            this.mSavedPlaybackPosition = 0;
        }
        this.mAudioPlayer = null;
        VolumeControl volumeControl = this.mVolumeControl;
        if (volumeControl != null) {
            volumeControl.cancel();
        }
        this.mVolumeControl = null;
        this.mNbrOfErrorsInARow = 0;
        if (z2) {
            this.mPlayerServiceState.notifyReleased();
        }
        this.mPlayerServiceState.notifyAudioSessionUpdated(-1);
    }

    void releaseToSavePower() {
        this.mReleasedToSavePower = true;
        releaseAudioPlayer(true, false);
    }

    void sendInternalErrorMessage(int i, String str, Track track, boolean z) {
        this.mEventHandler.obtainMessage(3, new BasePlayer.ErrorMessage(i, str, track, z)).sendToTarget();
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void setPlayQueuePosition(int i, boolean z) {
        super.setPlayQueuePosition(i, z);
        setPlayQueuePosition(i, z, true);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void setPlaybackPosition(int i) {
        super.setPlaybackPosition(i);
        PrepareOperation prepareOperation = this.mPrepareOperation;
        if (prepareOperation != null) {
            prepareOperation.setPlaybackPos(i);
        }
        AudioPlayer.PlayerState playerState = this.mPlayerState;
        if (this.mReleasedToSavePower && this.mCurrentTrack != null) {
            openCurrentTrack(i, false, PrepareOperation.PrepareOp.NONE);
        } else if (this.mAudioPlayer != null) {
            if (playerState == AudioPlayer.PlayerState.PREPARED || playerState == AudioPlayer.PlayerState.STARTED || playerState == AudioPlayer.PlayerState.PAUSED || playerState == AudioPlayer.PlayerState.COMPLETED) {
                int duration = getDuration();
                if (duration > 0 && i + WAITING_TIME_FOR_PLAY_AFTER_PHF_UNPLUG >= duration) {
                    i = duration;
                }
                extendReleaseTimer();
                this.mSavedPlaybackPosition = i;
                this.mAudioPlayer.seekTo(i);
            }
        }
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void setRepeatMode(int i) {
        Track nextPrefetchableTrack;
        AudioPlayer<Track> audioPlayer;
        super.setRepeatMode(i);
        if (i == 0) {
            nextPrefetchableTrack = getNextPrefetchableTrack(-1);
            AudioPlayer<Track> audioPlayer2 = this.mAudioPlayer;
            if (audioPlayer2 == null || audioPlayer2.updateNext(nextPrefetchableTrack)) {
                return;
            }
        } else if (i != 1) {
            if (i == 2 && (audioPlayer = this.mAudioPlayer) != null) {
                audioPlayer.cancelNext();
                return;
            }
            return;
        } else {
            nextPrefetchableTrack = getNextPrefetchableTrack(-1);
            AudioPlayer<Track> audioPlayer3 = this.mAudioPlayer;
            if (audioPlayer3 == null || audioPlayer3.updateNext(nextPrefetchableTrack)) {
                return;
            }
        }
        prefetchNext(nextPrefetchableTrack);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void startWinding(boolean z) {
        super.startWinding(z);
        if (this.mCurrentTrack == null) {
            return;
        }
        if (this.mReleasedToSavePower) {
            openCurrentTrack(this.mSavedPlaybackPosition, false, z ? PrepareOperation.PrepareOp.FAST_FORWARD : PrepareOperation.PrepareOp.REWIND);
            return;
        }
        AudioPlayer.PlayerState playerState = this.mPlayerState;
        if (this.mWinding) {
            return;
        }
        if (playerState == AudioPlayer.PlayerState.PREPARED || playerState == AudioPlayer.PlayerState.STARTED || playerState == AudioPlayer.PlayerState.PAUSED || playerState == AudioPlayer.PlayerState.COMPLETED) {
            this.mWinding = true;
            stopReleaseTimer();
            postNextSeek(z ? 10 : 20, 0L);
        }
    }

    void stopReleaseTimer() {
        this.mEventHandler.removeMessages(2);
    }

    @Override // com.sonyericsson.music.playerservice.BasePlayer, com.sonyericsson.music.playerservice.PlayerService
    public void stopWinding() {
        AudioPlayer<Track> audioPlayer;
        super.stopWinding();
        if (this.mWinding) {
            SeekHandler seekHandler = this.mSeekHandler;
            if (seekHandler != null) {
                seekHandler.removeMessages(10);
                this.mSeekHandler.removeMessages(20);
            }
            this.mWinding = false;
            AudioPlayer.PlayerState playerState = this.mPlayerState;
            if (!this.mStartPlayingAfterWinding || (audioPlayer = this.mAudioPlayer) == null || playerState == AudioPlayer.PlayerState.IDLE || playerState == AudioPlayer.PlayerState.PREPARING || playerState == AudioPlayer.PlayerState.END) {
                triggerReleaseTimer();
            } else {
                audioPlayer.start();
                this.mStartPlayingAfterWinding = false;
            }
        }
        this.mWinding = false;
    }

    void triggerReleaseTimer() {
        if (this.mAudioPlayer == null) {
            return;
        }
        stopReleaseTimer();
        this.mEventHandler.sendEmptyMessageDelayed(2, 30000L);
    }
}
