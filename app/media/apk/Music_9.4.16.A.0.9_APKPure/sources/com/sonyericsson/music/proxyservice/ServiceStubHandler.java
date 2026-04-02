package com.sonyericsson.music.proxyservice;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.proxyservice.mediabrowser.MediaBrowserId;
import com.sonyericsson.music.proxyservice.mediasession.MediaSessionCallback;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public class ServiceStubHandler extends Handler {
    private static final int LOCKS_VALUES = 9;
    static final int LOCK_ALBUM_NAME = 4;
    static final int LOCK_ARTIST_NAME = 3;
    static final int LOCK_DURATION = 1;
    static final int LOCK_GET_QUEUE_POS = 7;
    static final int LOCK_IS_PLAYING = 2;
    static final int LOCK_IS_PLAYQUEUE_MODE = 8;
    static final int LOCK_POSITION = 0;
    static final int LOCK_TRACK = 6;
    static final int LOCK_TRACK_NAME = 5;
    static final int MSG_GET_ALBUM_NAME = 90;
    static final int MSG_GET_ARTIST_NAME = 80;
    static final int MSG_GET_DURATION = 110;
    static final int MSG_GET_POS = 60;
    static final int MSG_GET_QUEUE_POS = 120;
    static final int MSG_GET_TRACK = 70;
    static final int MSG_GET_TRACK_NAME = 100;
    static final int MSG_IS_PLAYING = 10;
    static final int MSG_IS_PLAYQUEUE_MODE = 140;
    static final int MSG_NEXT = 40;
    static final int MSG_PAUSE = 30;
    static final int MSG_PLAY = 20;
    static final int MSG_PREV = 50;
    static final int MSG_SET_QUEUE_POS = 130;
    static final int MSG_SHUFFLE_NEXT = 150;
    static final String QUEUE_POSITION = "queue_position";
    static final String START_PLAYING = "start_playing";
    private String mAlbumName;
    private String mArtistName;
    private long mDuration;
    private boolean mIsInPlayqueueMode;
    private boolean mIsPlaying;
    final Object mLock;
    private final boolean[] mLockValues;
    private MediaControllerWrapper mMediaController;
    private MediaPlayback mMediaPlayback;
    private int mPlayqueuePos;
    private long mPos;
    private Track mTrack;
    private String mTrackName;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class MediaControllerWrapper {
        private final MediaControllerCompat mMediaController;

        /* JADX INFO: Access modifiers changed from: package-private */
        public MediaControllerWrapper(MediaControllerCompat mediaControllerCompat) {
            this.mMediaController = mediaControllerCompat;
        }

        MediaMetadataCompat getMetadata() {
            MediaControllerCompat mediaControllerCompat = this.mMediaController;
            if (mediaControllerCompat != null) {
                return mediaControllerCompat.getMetadata();
            }
            return null;
        }

        PlaybackStateCompat getPlaybackState() {
            MediaControllerCompat mediaControllerCompat = this.mMediaController;
            if (mediaControllerCompat != null) {
                return mediaControllerCompat.getPlaybackState();
            }
            return null;
        }

        void next() {
            MediaControllerCompat mediaControllerCompat = this.mMediaController;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.getTransportControls().skipToNext();
            }
        }

        void pause() {
            MediaControllerCompat mediaControllerCompat = this.mMediaController;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.getTransportControls().pause();
            }
        }

        void play() {
            MediaControllerCompat mediaControllerCompat = this.mMediaController;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.getTransportControls().play();
            }
        }

        void playFromMediaId(Uri uri) {
            if (this.mMediaController != null) {
                this.mMediaController.getTransportControls().playFromMediaId(MediaBrowserId.build(uri, 0).toString(), null);
            }
        }

        void prev() {
            MediaControllerCompat mediaControllerCompat = this.mMediaController;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.getTransportControls().skipToPrevious();
            }
        }

        void sendCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
            MediaControllerCompat mediaControllerCompat = this.mMediaController;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.sendCommand(str, bundle, resultReceiver);
            }
        }

        void setPlayQueuePos(long j) {
            MediaControllerCompat mediaControllerCompat = this.mMediaController;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.getTransportControls().skipToQueueItem(j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceStubHandler() {
        this.mLock = new Object();
        this.mLockValues = new boolean[9];
        this.mIsPlaying = false;
        this.mPos = -1L;
        this.mDuration = -1L;
        this.mArtistName = GoogleAnalyticsConstants.EMPTY_LABEL;
        this.mAlbumName = GoogleAnalyticsConstants.EMPTY_LABEL;
        this.mTrackName = GoogleAnalyticsConstants.EMPTY_LABEL;
        this.mPlayqueuePos = -1;
        this.mIsInPlayqueueMode = false;
    }

    ServiceStubHandler(Looper looper) {
        super(looper);
        this.mLock = new Object();
        this.mLockValues = new boolean[9];
        this.mIsPlaying = false;
        this.mPos = -1L;
        this.mDuration = -1L;
        this.mArtistName = GoogleAnalyticsConstants.EMPTY_LABEL;
        this.mAlbumName = GoogleAnalyticsConstants.EMPTY_LABEL;
        this.mTrackName = GoogleAnalyticsConstants.EMPTY_LABEL;
        this.mPlayqueuePos = -1;
        this.mIsInPlayqueueMode = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getAlbumId() {
        Track track = this.mTrack;
        if (track != null) {
            return track.getAlbumId();
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getAlbumName() {
        return this.mAlbumName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getArtistId() {
        Track track = this.mTrack;
        if (track != null) {
            return track.getArtistId();
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getArtistName() {
        return this.mArtistName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getDuration() {
        return this.mDuration;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getPath() {
        Uri dataUri;
        Track track = this.mTrack;
        if (track == null || (dataUri = track.getDataUri()) == null) {
            return null;
        }
        return dataUri.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getPosition() {
        return this.mPos;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getQueuePosition() {
        return this.mPlayqueuePos;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getTrackId() {
        Track track = this.mTrack;
        if (track != null) {
            return track.getId();
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getTrackName() {
        return this.mTrackName;
    }

    Uri getTrackUri() {
        Track track = this.mTrack;
        if (track != null) {
            return track.getUri();
        }
        return null;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        MediaPlayback mediaPlayback;
        boolean z = true;
        switch (message.what) {
            case 10:
                synchronized (this.mLock) {
                    try {
                        MediaControllerWrapper mediaControllerWrapper = this.mMediaController;
                        if (mediaControllerWrapper != null) {
                            PlaybackStateCompat playbackState = mediaControllerWrapper.getPlaybackState();
                            if (playbackState == null || playbackState.getState() != 3) {
                                z = false;
                            }
                            this.mIsPlaying = z;
                        }
                        this.mLockValues[2] = false;
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case 20:
                MediaControllerWrapper mediaControllerWrapper2 = this.mMediaController;
                if (mediaControllerWrapper2 != null) {
                    mediaControllerWrapper2.play();
                    return;
                }
                return;
            case 30:
                MediaControllerWrapper mediaControllerWrapper3 = this.mMediaController;
                if (mediaControllerWrapper3 != null) {
                    mediaControllerWrapper3.pause();
                    return;
                }
                return;
            case 40:
                MediaControllerWrapper mediaControllerWrapper4 = this.mMediaController;
                if (mediaControllerWrapper4 != null) {
                    mediaControllerWrapper4.next();
                    return;
                }
                return;
            case 50:
                MediaControllerWrapper mediaControllerWrapper5 = this.mMediaController;
                if (mediaControllerWrapper5 != null) {
                    mediaControllerWrapper5.prev();
                    return;
                }
                return;
            case 60:
                synchronized (this.mLock) {
                    try {
                        if (this.mMediaPlayback != null) {
                            this.mPos = mediaPlayback.getPlaybackPosition();
                        }
                        this.mLockValues[0] = false;
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case 70:
                synchronized (this.mLock) {
                    try {
                        MediaPlayback mediaPlayback2 = this.mMediaPlayback;
                        if (mediaPlayback2 != null) {
                            Track track = mediaPlayback2.getPlaybackState().getTrack();
                            this.mTrack = track != null ? track.buildUpon().build() : null;
                        }
                        this.mLockValues[6] = false;
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case MSG_GET_ARTIST_NAME /* 80 */:
                synchronized (this.mLock) {
                    try {
                        MediaControllerWrapper mediaControllerWrapper6 = this.mMediaController;
                        if (mediaControllerWrapper6 != null) {
                            MediaMetadataCompat metadata = mediaControllerWrapper6.getMetadata();
                            this.mArtistName = metadata != null ? metadata.getString("android.media.metadata.ARTIST") : null;
                        }
                        this.mLockValues[3] = false;
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case MSG_GET_ALBUM_NAME /* 90 */:
                synchronized (this.mLock) {
                    try {
                        MediaControllerWrapper mediaControllerWrapper7 = this.mMediaController;
                        if (mediaControllerWrapper7 != null) {
                            MediaMetadataCompat metadata2 = mediaControllerWrapper7.getMetadata();
                            this.mAlbumName = metadata2 != null ? metadata2.getString("android.media.metadata.ALBUM") : null;
                        }
                        this.mLockValues[4] = false;
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case 100:
                synchronized (this.mLock) {
                    try {
                        MediaControllerWrapper mediaControllerWrapper8 = this.mMediaController;
                        if (mediaControllerWrapper8 != null) {
                            MediaMetadataCompat metadata3 = mediaControllerWrapper8.getMetadata();
                            this.mTrackName = metadata3 != null ? metadata3.getString("android.media.metadata.TITLE") : null;
                        }
                        this.mLockValues[5] = false;
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case MSG_GET_DURATION /* 110 */:
                synchronized (this.mLock) {
                    try {
                        MediaControllerWrapper mediaControllerWrapper9 = this.mMediaController;
                        if (mediaControllerWrapper9 != null) {
                            MediaMetadataCompat metadata4 = mediaControllerWrapper9.getMetadata();
                            this.mDuration = metadata4 != null ? metadata4.getLong("android.media.metadata.DURATION") : 0L;
                        }
                        this.mLockValues[1] = false;
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case MSG_GET_QUEUE_POS /* 120 */:
                synchronized (this.mLock) {
                    try {
                        MediaControllerWrapper mediaControllerWrapper10 = this.mMediaController;
                        if (mediaControllerWrapper10 != null) {
                            MediaMetadataCompat metadata5 = mediaControllerWrapper10.getMetadata();
                            this.mPlayqueuePos = metadata5 != null ? ((int) metadata5.getLong("android.media.metadata.TRACK_NUMBER")) - 1 : 0;
                        }
                        this.mLockValues[7] = false;
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case MSG_SET_QUEUE_POS /* 130 */:
                synchronized (this.mLock) {
                    try {
                        if (this.mMediaController != null) {
                            this.mMediaController.setPlayQueuePos(message.getData().getInt(QUEUE_POSITION));
                        }
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case 140:
                synchronized (this.mLock) {
                    try {
                        MediaPlayback mediaPlayback3 = this.mMediaPlayback;
                        if (mediaPlayback3 != null) {
                            this.mIsInPlayqueueMode = mediaPlayback3.getPlaybackState().isInPlayQueueMode();
                        }
                        this.mLockValues[8] = false;
                        this.mLock.notifyAll();
                    } finally {
                    }
                }
                return;
            case MSG_SHUFFLE_NEXT /* 150 */:
                MediaControllerWrapper mediaControllerWrapper11 = this.mMediaController;
                if (mediaControllerWrapper11 != null) {
                    mediaControllerWrapper11.sendCommand(MediaSessionCallback.MEDIA_SESSION_CUSTOM_COMMAND_SHUFFLE_NEXT, null, null);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isInPlayqueueMode() {
        return this.mIsInPlayqueueMode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isInitiated() {
        return (this.mMediaController == null || this.mMediaPlayback == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isLocked(int i) {
        return this.mLockValues[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isPlaying() {
        return this.mIsPlaying;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendMessageAndLock(int i, int i2) {
        this.mLockValues[i2] = true;
        sendEmptyMessage(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setMediaController(MediaControllerWrapper mediaControllerWrapper) {
        this.mMediaController = mediaControllerWrapper;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setMediaPlayback(MediaPlayback mediaPlayback) {
        this.mMediaPlayback = mediaPlayback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void shutdown() {
        setMediaController(null);
        setMediaPlayback(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void startPlayback(Uri uri) {
        MediaControllerWrapper mediaControllerWrapper = this.mMediaController;
        if (mediaControllerWrapper != null) {
            mediaControllerWrapper.playFromMediaId(uri);
        }
    }
}
