package com.sonyericsson.music;

import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.common.ActivityProcessPreferenceUtils;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.dialogs.SleepTimerDialog;
import com.sonyericsson.music.fullplayer.CenterCropDrawable;
import com.sonyericsson.music.fullplayer.PlayerFragment;
import com.sonyericsson.music.library.BaseFragment;
import com.sonyericsson.music.player.PlayerArtDecoder;
import com.sonyericsson.music.player.PlayerController;
import com.sonyericsson.music.player.PlayerState;
import com.sonyericsson.music.player.PlayerStateListener;
import com.sonyericsson.music.ui.MiniPlayerImageView;
import com.sonyericsson.music.ui.MiniPlayerInfoLayout;
import com.sonyericsson.music.ui.NextDrawable;
import com.sonyericsson.music.ui.PlayControlDrawable;
import com.sonyericsson.music.ui.PlayPauseButton;
import com.sonyericsson.music.ui.PreviousDrawable;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public class MiniPlayerFragment extends BaseFragment implements View.OnClickListener, View.OnFocusChangeListener, MusicActivity.ArtResetListener, SleepTimerDialog.SleepTimerController {
    private static final long BUFFERING_SPINNER_SHOW_DELAY = 750;
    private static final int COUNTDOWN_TIMER_INTERVAL_MS = 30000;
    private static final int NBR_OF_MILLISECONDS_PER_MINUTE = 60000;
    private static final long PENDING_ART_DELAY = 500;
    private static final int PROGRESS_BAR_UNKNOWN_MAX = 1000;
    private static final String RETAIN_KEY = "MiniPlayerFragment";
    private static final long SHOW_NO_CONTENT_DELAY = 500;
    private MiniPlayerImageView mAlbumArtImage;
    private TextView mArtistName;
    private ProgressBar mBufferingSpinner;
    private Drawable mDefaultAlbumIcon;
    private ImageView mHighlightAlbumArt;
    private int mImageSize;
    private MiniPlayerInfoLayout mInfoLayout;
    private boolean mIsInteractive;
    private View mMiniPlayer;
    private ImageButton mNextButton;
    private PlayerState.SkipDirection mPendingArtDirection;
    private PlayPauseButton mPlayPauseButton;
    private ProgressBar mPlaybackProgress;
    private PlayerArtDecoder.OnPlayerArtListener mPlayerArtListener;
    private ImageButton mPrevButton;
    private BroadcastReceiver mScreenReceiver;
    private CountDownTimer mTimer;
    private View mTimerBanner;
    private TextView mTimerCountdownText;
    private View mTimerSetting;
    private TextView mTrackName;
    private final PlayerStateListener mPlayerStateListener = new PlayerStateListener.PlayerStateAdapter() { // from class: com.sonyericsson.music.MiniPlayerFragment.1
        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onCurrentTrackChanged(PlayerState playerState) {
            MiniPlayerFragment.this.updateTrack(playerState, false);
        }

        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onDelayedPauseEndMillisChanged(PlayerState playerState) {
            long delayedPauseEndMillis = playerState.getDelayedPauseEndMillis();
            if (delayedPauseEndMillis != -1) {
                MiniPlayerFragment.this.setTimer(delayedPauseEndMillis - System.currentTimeMillis(), MiniPlayerFragment.this.getPlayerController());
                MiniPlayerFragment.this.showTimerBanner();
                return;
            }
            MiniPlayerFragment.this.hideTimerBanner();
            MiniPlayerFragment.this.cancelTimer();
        }

        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onIsPlayingChanged(PlayerState playerState) {
            MiniPlayerFragment.this.mPlayPauseButton.setPlaying(playerState.isPlaying(), true);
            MiniPlayerFragment.this.updateIsPlaying(playerState);
        }

        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onLoadingStateChanged(PlayerState playerState) {
            MiniPlayerFragment.this.showBufferingSpinner(playerState.getLoadingState() != PlayerState.LoadingState.IDLE);
        }

        @Override // com.sonyericsson.music.player.PlayerStateListener.PlayerStateAdapter, com.sonyericsson.music.player.PlayerStateListener
        public void onPlaybackPositionChanged(PlayerState playerState) {
            if (MiniPlayerFragment.this.mIsInteractive) {
                MiniPlayerFragment.this.mPlaybackProgress.setProgress(playerState.getPlaybackPosition());
            }
        }
    };
    private final Handler mHandler = new Handler();
    private final Runnable mShowNoContent = new Runnable() { // from class: com.sonyericsson.music.MiniPlayerFragment.2
        @Override // java.lang.Runnable
        public void run() {
            String string = MiniPlayerFragment.this.getString(R.string.no_content_message_line1);
            MiniPlayerFragment.this.mInfoLayout.startTransition(PlayerState.SkipDirection.NONE);
            MiniPlayerFragment.this.mTrackName.setText(string);
            MiniPlayerFragment.this.mArtistName.setText(GoogleAnalyticsConstants.EMPTY_LABEL);
            MiniPlayerFragment.this.setControlsEnabled(false);
        }
    };
    private final Runnable mPendingArtRunnable = new Runnable() { // from class: com.sonyericsson.music.MiniPlayerFragment.3
        @Override // java.lang.Runnable
        public void run() {
            MiniPlayerFragment.this.mAlbumArtImage.setImageDrawableWithAnimation(MiniPlayerFragment.this.mDefaultAlbumIcon, MiniPlayerFragment.this.mPendingArtDirection);
            MiniPlayerFragment.this.mPendingArtDirection = PlayerState.SkipDirection.NONE;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class RetainObject {
        Drawable mDrawable;
        Uri mUri;

        public RetainObject(Uri uri, Drawable drawable) {
            this.mDrawable = drawable;
            this.mUri = uri;
        }

        public Drawable getDrawable() {
            return this.mDrawable;
        }

        public Uri getUri() {
            return this.mUri;
        }
    }

    /* loaded from: classes.dex */
    private class ScreenReceiver extends BroadcastReceiver {
        private ScreenReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MiniPlayerFragment miniPlayerFragment;
            boolean z;
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_ON".equals(action)) {
                miniPlayerFragment = MiniPlayerFragment.this;
                z = true;
            } else if (!"android.intent.action.SCREEN_OFF".equals(action)) {
                return;
            } else {
                miniPlayerFragment = MiniPlayerFragment.this;
                z = false;
            }
            miniPlayerFragment.mIsInteractive = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SloppyClickListener implements View.OnTouchListener {
        private boolean mAborted;
        private final int mMaximumFlingVelocity;
        private final int mMinimumFlingVelocity;
        VelocityTracker mVelocityTracker;

        SloppyClickListener(Context context) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.mMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
            this.mMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        }

        private void beginDrag() {
            if (this.mVelocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
        }

        private void drag(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        private void endDrag() {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.mVelocityTracker = null;
            }
        }

        private float getVelocityY() {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(MiniPlayerFragment.PROGRESS_BAR_UNKNOWN_MAX, this.mMaximumFlingVelocity);
                return this.mVelocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        private boolean isSwipingUp() {
            return (-getVelocityY()) >= ((float) this.mMinimumFlingVelocity);
        }

        private boolean pointInView(View view, MotionEvent motionEvent) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            return x >= 0.0f && x < ((float) view.getWidth()) && y >= 0.0f && y < ((float) view.getHeight());
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0016, code lost:
            if (r4.mAborted != false) goto L11;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onTouch(android.view.View r5, android.view.MotionEvent r6) {
            /*
                r4 = this;
                r4.drag(r6)
                int r0 = r6.getActionMasked()
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L4b
                if (r0 == r2) goto L32
                r3 = 2
                if (r0 == r3) goto L1f
                r6 = 3
                if (r0 == r6) goto L14
                goto L53
            L14:
                boolean r6 = r4.mAborted
                if (r6 != 0) goto L53
            L18:
                r4.endDrag()
                r5.setPressed(r1)
                goto L53
            L1f:
                boolean r0 = r4.mAborted
                if (r0 != 0) goto L53
                boolean r6 = r4.pointInView(r5, r6)
                if (r6 != 0) goto L53
                boolean r6 = r4.isSwipingUp()
                if (r6 != 0) goto L53
                r4.mAborted = r2
                goto L18
            L32:
                boolean r6 = r4.mAborted
                if (r6 != 0) goto L53
                android.content.Context r6 = r5.getContext()
                if (r6 == 0) goto L41
                java.lang.String r0 = "player_open"
                com.sonyericsson.music.datacollection.firebase.FirebaseAnalyticsProxy.logEvent(r6, r0)
            L41:
                r4.endDrag()
                r5.setPressed(r1)
                r5.performClick()
                goto L53
            L4b:
                r4.beginDrag()
                r5.setPressed(r2)
                r4.mAborted = r1
            L53:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.MiniPlayerFragment.SloppyClickListener.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    private Drawable createDefaultDrawable(Resources resources) {
        return new CenterCropDrawable(((BitmapDrawable) resources.getDrawable(R.drawable.miniplayer_default_album_art)).getBitmap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PlayerController getPlayerController() {
        return getMusicActivity().getPlayerController();
    }

    private PlayerState getPlayerState() {
        return getPlayerController().getPlayerState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAlbumArt(final Track track, final MiniPlayerImageView miniPlayerImageView, PlayerState.SkipDirection skipDirection) {
        final RetainManager retainManager = RetainManager.getInstance();
        RetainObject retainObject = (RetainObject) retainManager.get(RETAIN_KEY);
        if (retainObject != null && retainObject.getUri().equals(track.getUri())) {
            miniPlayerImageView.setImageDrawableWithAnimation(retainObject.getDrawable(), skipDirection);
            return;
        }
        PlayerArtDecoder playerArtDecoder = getPlayerController().getPlayerArtDecoder();
        if (playerArtDecoder == null || playerArtDecoder.isDestroyed()) {
            return;
        }
        this.mPendingArtDirection = skipDirection;
        this.mHandler.postDelayed(this.mPendingArtRunnable, 500L);
        PlayerArtDecoder.OnPlayerArtAdapter onPlayerArtAdapter = new PlayerArtDecoder.OnPlayerArtAdapter() { // from class: com.sonyericsson.music.MiniPlayerFragment.8
            @Override // com.sonyericsson.music.player.PlayerArtDecoder.OnPlayerArtAdapter, com.sonyericsson.music.player.PlayerArtDecoder.OnPlayerArtListener
            public void onDecoded(Bitmap bitmap) {
                if (this != MiniPlayerFragment.this.mPlayerArtListener) {
                    return;
                }
                MiniPlayerFragment.this.mHandler.removeCallbacks(MiniPlayerFragment.this.mPendingArtRunnable);
                MiniPlayerFragment.this.mPlayerArtListener = null;
                if (bitmap == null) {
                    miniPlayerImageView.setImageDrawableWithAnimation(MiniPlayerFragment.this.mDefaultAlbumIcon, MiniPlayerFragment.this.mPendingArtDirection);
                    retainManager.put(MiniPlayerFragment.RETAIN_KEY, null);
                    return;
                }
                CenterCropDrawable centerCropDrawable = new CenterCropDrawable(bitmap);
                miniPlayerImageView.setImageDrawableWithAnimation(centerCropDrawable, MiniPlayerFragment.this.mPendingArtDirection);
                retainManager.put(MiniPlayerFragment.RETAIN_KEY, new RetainObject(track.getUri(), centerCropDrawable));
            }
        };
        this.mPlayerArtListener = onPlayerArtAdapter;
        playerArtDecoder.decodeArt(track, this.mImageSize, onPlayerArtAdapter);
    }

    private void loadState(PlayerState playerState) {
        this.mPlayPauseButton.setPlaying(playerState.isPlaying(), false);
        updateIsPlaying(playerState);
        showBufferingSpinner(playerState.getLoadingState() != PlayerState.LoadingState.IDLE);
        updateTrack(playerState, true);
        this.mPlaybackProgress.setProgress(playerState.getPlaybackPosition());
    }

    private void openPlayerFragmentWithTransition() {
        MusicActivity musicActivity = getMusicActivity();
        if (musicActivity == null || !musicActivity.isFragmentTransactionAllowed()) {
            return;
        }
        FragmentManager supportFragmentManager = musicActivity.getSupportFragmentManager();
        if (supportFragmentManager.findFragmentByTag(PlayerFragment.TAG) != null) {
            supportFragmentManager.popBackStack(PlayerFragment.TAG, 0);
            return;
        }
        Drawable drawable = this.mAlbumArtImage.getDrawable();
        int width = this.mAlbumArtImage.getWidth();
        int height = this.mAlbumArtImage.getHeight();
        boolean z = (width == 0 || height == 0) ? false : true;
        if (!(drawable instanceof CenterCropDrawable) && z) {
            MusicUtils.openPlayerFragment(getActivity(), true);
            return;
        }
        int[] iArr = new int[2];
        this.mAlbumArtImage.getLocationInWindow(iArr);
        Rect rect = new Rect(0, 0, width, height);
        rect.offset(iArr[0], iArr[1]);
        MusicUtils.openPlayerFragment(getActivity(), true, PlayerFragment.newInstance(rect, ((CenterCropDrawable) drawable).getBitmap(), drawable == this.mDefaultAlbumIcon), PlayerFragment.TAG);
    }

    private void refreshMiniPlayerUI(final Track track, final PlayerState.SkipDirection skipDirection) {
        final MusicActivity musicActivity = getMusicActivity();
        if (musicActivity == null || musicActivity.isFinishing()) {
            return;
        }
        musicActivity.doAsync(new Runnable() { // from class: com.sonyericsson.music.MiniPlayerFragment.6
            @Override // java.lang.Runnable
            public void run() {
                Cursor cursor = null;
                try {
                    cursor = DBUtils.getTrackInfo(musicActivity.getContentResolver(), track.getId());
                    if (cursor != null && cursor.moveToFirst()) {
                        final String string = cursor.getString(cursor.getColumnIndex("artist"));
                        final String string2 = cursor.getString(cursor.getColumnIndex("title"));
                        final String string3 = cursor.getString(cursor.getColumnIndex("album"));
                        final Uri albumArtUri = AlbumArtUtils.getAlbumArtUri(track.getArtist(), track.getAlbum());
                        final Uri albumArtUri2 = AlbumArtUtils.getAlbumArtUri(string, string3);
                        musicActivity.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.MiniPlayerFragment.6.1
                            @Override // java.lang.Runnable
                            public void run() {
                                MiniPlayerFragment miniPlayerFragment;
                                Track track2;
                                if (!string2.equals(track.getTitle())) {
                                    MiniPlayerFragment.this.mTrackName.setText(MiniPlayerFragment.replaceUnknown(string2));
                                }
                                if (!string.equals(track.getArtist())) {
                                    MiniPlayerFragment.this.mArtistName.setText(StringUtils.replaceUnknownArtistWithLocalizedString(musicActivity, string));
                                }
                                Uri uri = albumArtUri;
                                if (uri == null || uri.equals(albumArtUri2)) {
                                    AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                    miniPlayerFragment = MiniPlayerFragment.this;
                                    track2 = track;
                                } else {
                                    AnonymousClass6 anonymousClass62 = AnonymousClass6.this;
                                    track2 = MiniPlayerFragment.this.trackUpdatedFromPlayState(track, string2, string3, string);
                                    MiniPlayerFragment.removeRetainedArt();
                                    miniPlayerFragment = MiniPlayerFragment.this;
                                }
                                miniPlayerFragment.loadAlbumArt(track2, miniPlayerFragment.mAlbumArtImage, skipDirection);
                            }
                        });
                    }
                } catch (Exception unused) {
                }
                if (cursor != null) {
                    cursor.close();
                }
            }
        });
    }

    public static void removeRetainedArt() {
        RetainManager.getInstance().remove(RETAIN_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String replaceUnknown(String str) {
        return str.equals(DBUtils.DEFAULT_UNKNOWN_LABEL) ? GoogleAnalyticsConstants.EMPTY_LABEL : str;
    }

    private void setUpMiniPlayerView(Resources resources, View view) {
        this.mMiniPlayer = view.findViewById(R.id.miniplayer);
        this.mPlayPauseButton = (PlayPauseButton) view.findViewById(R.id.pause);
        this.mArtistName = (TextView) view.findViewById(R.id.artist);
        this.mTrackName = (TextView) view.findViewById(R.id.title);
        this.mInfoLayout = (MiniPlayerInfoLayout) view.findViewById(R.id.info);
        this.mNextButton = (ImageButton) view.findViewById(R.id.next);
        this.mPrevButton = (ImageButton) view.findViewById(R.id.prev);
        this.mAlbumArtImage = (MiniPlayerImageView) view.findViewById(R.id.image);
        this.mHighlightAlbumArt = (ImageView) view.findViewById(R.id.image_highlight);
        this.mBufferingSpinner = (ProgressBar) view.findViewById(R.id.loading_spinner);
        this.mPlaybackProgress = (ProgressBar) view.findViewById(R.id.playback_progress);
        this.mTimerBanner = view.findViewById(R.id.timer_banner);
        View findViewById = view.findViewById(R.id.timer_setting);
        this.mTimerSetting = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.sonyericsson.music.MiniPlayerFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(final View view2) {
                MusicActivity musicActivity = MiniPlayerFragment.this.getMusicActivity();
                if (musicActivity == null || !musicActivity.isFragmentTransactionAllowed()) {
                    return;
                }
                view2.setEnabled(false);
                view2.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MiniPlayerFragment.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        view2.setEnabled(true);
                    }
                }, 200L);
                FragmentManager supportFragmentManager = musicActivity.getSupportFragmentManager();
                SleepTimerDialog newInstance = SleepTimerDialog.newInstance();
                newInstance.setSleepTimerController(MiniPlayerFragment.this);
                newInstance.show(supportFragmentManager, SleepTimerDialog.TAG);
            }
        });
        this.mTimerCountdownText = (TextView) view.findViewById(R.id.timer_countdown);
        ((FrameLayout) view.findViewById(R.id.timer_cancel_button)).setOnClickListener(new View.OnClickListener() { // from class: com.sonyericsson.music.MiniPlayerFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                MusicActivity musicActivity = MiniPlayerFragment.this.getMusicActivity();
                if (musicActivity != null) {
                    ActivityProcessPreferenceUtils.setSleepTimerValue(musicActivity, SleepTimerDialog.SleepTimerOption.OFF.getSharedPrefsValue());
                    MiniPlayerFragment.this.hideTimerBanner();
                    MiniPlayerFragment.this.cancelTimer();
                    MiniPlayerFragment.this.getPlayerController().pauseDelayed(0L);
                }
            }
        });
        this.mDefaultAlbumIcon = createDefaultDrawable(resources);
        this.mImageSize = resources.getDimensionPixelSize(R.dimen.miniplayer_image_size);
        setupPlayControl(this.mPrevButton, new PreviousDrawable(this.mPrevButton.getContext()));
        setupPlayControl(this.mNextButton, new NextDrawable(this.mNextButton.getContext()));
        this.mMiniPlayer.setOnFocusChangeListener(this);
        this.mMiniPlayer.setOnTouchListener(new SloppyClickListener(view.getContext()));
        this.mMiniPlayer.setOnClickListener(this);
        this.mPlayPauseButton.setOnClickListener(this);
        this.mNextButton.setOnClickListener(this);
        this.mPrevButton.setOnClickListener(this);
    }

    private void setupPlayControl(ImageButton imageButton, PlayControlDrawable playControlDrawable) {
        playControlDrawable.setStateful(imageButton.getBackground() == null);
        imageButton.setImageDrawable(playControlDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBufferingSpinner(boolean z) {
        if (!z) {
            this.mAlbumArtImage.animate().alpha(1.0f);
            this.mBufferingSpinner.animate().alpha(0.0f).withEndAction(new Runnable() { // from class: com.sonyericsson.music.MiniPlayerFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    MiniPlayerFragment.this.mBufferingSpinner.setVisibility(4);
                }
            });
            return;
        }
        this.mAlbumArtImage.animate().alpha(0.5f).setStartDelay(BUFFERING_SPINNER_SHOW_DELAY);
        this.mBufferingSpinner.setVisibility(0);
        this.mBufferingSpinner.setAlpha(0.0f);
        this.mBufferingSpinner.animate().alpha(1.0f).setStartDelay(BUFFERING_SPINNER_SHOW_DELAY);
    }

    private void startTimerBannerAnimation(final View view, final boolean z) {
        MusicActivity musicActivity = getMusicActivity();
        if (musicActivity == null || musicActivity.isFinishing()) {
            return;
        }
        int dimension = (int) musicActivity.getResources().getDimension(R.dimen.timer_banner_height);
        int i = z ? 0 : dimension;
        final int i2 = z ? dimension : 0;
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.sonyericsson.music.MiniPlayerFragment.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                view.setLayoutParams(layoutParams);
                if (layoutParams.height == i2) {
                    MiniPlayerFragment.this.setBannerVisibility(z);
                }
            }
        });
        ofInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIsPlaying(PlayerState playerState) {
        if (playerState.getCurrentTrack() != null) {
            setControlsEnabled(true);
        } else {
            this.mHandler.postDelayed(this.mShowNoContent, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTrack(PlayerState playerState, boolean z) {
        Track currentTrack = playerState.getCurrentTrack();
        if (currentTrack == null) {
            this.mAlbumArtImage.setImageDrawableWithAnimation(this.mDefaultAlbumIcon, playerState.getSkipDirection());
            this.mInfoLayout.startTransition(playerState.getSkipDirection());
            this.mArtistName.setText(GoogleAnalyticsConstants.EMPTY_LABEL);
            this.mTrackName.setText(GoogleAnalyticsConstants.EMPTY_LABEL);
            this.mPlaybackProgress.setMax(PROGRESS_BAR_UNKNOWN_MAX);
            this.mHandler.postDelayed(this.mShowNoContent, 500L);
            return;
        }
        String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(getActivity(), currentTrack.getArtist());
        this.mInfoLayout.startTransition(playerState.getSkipDirection());
        this.mArtistName.setText(replaceUnknownArtistWithLocalizedString);
        this.mTrackName.setText(currentTrack.getTitle());
        this.mPlaybackProgress.setMax(currentTrack.getDuration());
        this.mHandler.removeCallbacks(this.mShowNoContent);
        setControlsEnabled(true);
        if (!z || DBUtils.isUriCloudFileType(currentTrack.getUri())) {
            loadAlbumArt(currentTrack, this.mAlbumArtImage, playerState.getSkipDirection());
        } else {
            refreshMiniPlayerUI(currentTrack, playerState.getSkipDirection());
        }
    }

    @Override // com.sonyericsson.music.dialogs.SleepTimerDialog.SleepTimerController
    public void activateDelayedPause(long j) {
        if (getPlayerController() != null) {
            getPlayerController().pauseDelayed(j);
        }
    }

    void cancelTimer() {
        CountDownTimer countDownTimer = this.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.sonyericsson.music.dialogs.SleepTimerDialog.SleepTimerController
    public long getDelayedPausedEndMillis() {
        if (getPlayerController() != null) {
            return getPlayerController().getPlayerState().getDelayedPauseEndMillis();
        }
        return -1L;
    }

    public void hidePlayerArt(boolean z) {
        this.mAlbumArtImage.setVisibility(z ? 4 : 0);
    }

    void hideTimerBanner() {
        startTimerBannerAnimation(this.mTimerBanner, false);
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected boolean isContentFragment() {
        return false;
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected boolean isTargetForBackgroundColor() {
        return false;
    }

    @Override // com.sonyericsson.music.MusicActivity.ArtResetListener
    public void onArtReset(boolean z, boolean z2) {
        if (z) {
            removeRetainedArt();
            Track currentTrack = getPlayerState().getCurrentTrack();
            if (currentTrack != null) {
                loadAlbumArt(currentTrack, this.mAlbumArtImage, PlayerState.SkipDirection.NONE);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(final View view) {
        int id = view.getId();
        if (id == R.id.pause) {
            getPlayerController().playPause();
        } else if (id == R.id.next) {
            getPlayerController().next();
        } else if (id == R.id.prev) {
            getPlayerController().previous();
        } else if (id != R.id.miniplayer && id != R.id.mini_player_fragment) {
            throw new IllegalStateException();
        } else {
            view.setEnabled(false);
            view.postDelayed(new Runnable() { // from class: com.sonyericsson.music.MiniPlayerFragment.9
                @Override // java.lang.Runnable
                public void run() {
                    view.setEnabled(true);
                }
            }, 200L);
            openPlayerFragmentWithTransition();
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mIsInteractive = UIUtils.isInteractive(getContext());
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        this.mScreenReceiver = new ScreenReceiver();
        if (Build.VERSION.SDK_INT >= 33) {
            getActivity().registerReceiver(this.mScreenReceiver, intentFilter, 2);
        } else {
            getActivity().registerReceiver(this.mScreenReceiver, intentFilter);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.mini_player, viewGroup, false);
        ((MusicActivity) getActivity()).addOnArtResetListener(this);
        setUpMiniPlayerView(getResources(), inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.mScreenReceiver != null) {
            getActivity().unregisterReceiver(this.mScreenReceiver);
            this.mScreenReceiver = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ((MusicActivity) getActivity()).removeOnArtResetListener(this);
        super.onDestroyView();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        getPlayerController().registerPlayerStateListener(this.mPlayerStateListener);
        loadState(getPlayerState());
        long delayedPauseEndMillis = getPlayerController().getPlayerState().getDelayedPauseEndMillis();
        if (delayedPauseEndMillis == -1) {
            setBannerVisibility(false);
            cancelTimer();
            return;
        }
        setTimer(delayedPauseEndMillis - System.currentTimeMillis(), getPlayerController());
        setBannerVisibility(true);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        getPlayerController().unregisterPlayerStateListener(this.mPlayerStateListener);
        cancelTimer();
        this.mHandler.removeCallbacks(this.mShowNoContent);
        this.mHandler.removeCallbacks(this.mPendingArtRunnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void refreshTimerBanner(com.sonyericsson.music.player.PlayerController r5) {
        /*
            r4 = this;
            boolean r0 = r4.isAdded()
            if (r0 != 0) goto L7
            return
        L7:
            if (r5 == 0) goto L29
            com.sonyericsson.music.player.PlayerState r5 = r5.getPlayerState()
            long r0 = r5.getDelayedPauseEndMillis()
            r2 = -1
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L1e
            r4.cancelTimer()
            r4.hideTimerBanner()
            goto L29
        L1e:
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r2
            r2 = 60000(0xea60, double:2.9644E-319)
            long r0 = r0 / r2
            int r5 = (int) r0
            goto L2a
        L29:
            r5 = 0
        L2a:
            if (r5 != 0) goto L33
            int r5 = com.sonyericsson.music.R.string.sleep_timer_less_than_one_minute_remaining
        L2e:
            java.lang.String r5 = r4.getString(r5)
            goto L47
        L33:
            r0 = 1
            if (r5 != r0) goto L39
            int r5 = com.sonyericsson.music.R.string.sleep_timer_one_minute_remaining
            goto L2e
        L39:
            int r0 = com.sonyericsson.music.R.string.sleep_timer_remaining
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = r4.getString(r0, r5)
        L47:
            android.widget.TextView r0 = r4.mTimerCountdownText
            r0.setText(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.MiniPlayerFragment.refreshTimerBanner(com.sonyericsson.music.player.PlayerController):void");
    }

    void setBannerVisibility(boolean z) {
        this.mTimerBanner.setVisibility(z ? 0 : 8);
    }

    protected void setControlsEnabled(boolean z) {
        float f = z ? 1.0f : 0.2f;
        this.mNextButton.setClickable(z);
        this.mNextButton.setFocusable(z);
        this.mNextButton.setAlpha(f);
        this.mPrevButton.setClickable(z);
        this.mPrevButton.setFocusable(z);
        this.mPrevButton.setAlpha(f);
        this.mAlbumArtImage.setEnabled(z);
        this.mPlayPauseButton.setClickable(z);
        this.mPlayPauseButton.setFocusable(z);
        this.mPlayPauseButton.setAlpha(f);
    }

    void setTimer(long j, final PlayerController playerController) {
        CountDownTimer countDownTimer = this.mTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        refreshTimerBanner(playerController);
        CountDownTimer countDownTimer2 = new CountDownTimer(j, 30000L) { // from class: com.sonyericsson.music.MiniPlayerFragment.11
            @Override // android.os.CountDownTimer
            public void onFinish() {
                MiniPlayerFragment.this.hideTimerBanner();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                MiniPlayerFragment.this.refreshTimerBanner(playerController);
            }
        };
        this.mTimer = countDownTimer2;
        countDownTimer2.start();
    }

    void showTimerBanner() {
        if (this.mTimerBanner.getVisibility() != 0) {
            setBannerVisibility(true);
            startTimerBannerAnimation(this.mTimerBanner, true);
        }
    }

    public Track trackUpdatedFromPlayState(Track track, String str, String str2, String str3) {
        return new Track.TrackBuilder(track.getUri()).title(str).album(str2).artist(str3).duration(track.getDuration()).trackId(track.getId()).albumId(track.getAlbumId()).artistId(track.getArtistId()).playqueuePosition(track.getPlayqueuePosition()).build();
    }
}
