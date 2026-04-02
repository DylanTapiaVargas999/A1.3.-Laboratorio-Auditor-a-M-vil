package com.sonyericsson.music.proxyservice.worker;

import android.app.Notification;
import android.net.Uri;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.musicwidget.MusicWidgetManager;
import com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents;
import com.sonyericsson.music.proxyservice.Notifier;
import com.sonyericsson.music.proxyservice.worker.WorkerListener;
/* loaded from: classes.dex */
public class WorkerInternalUpdate {

    /* loaded from: classes.dex */
    static class Enqueued extends WorkerListener.WorkerUpdate {
        private int mEnqueueType;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Enqueued(int i) {
            this.mEnqueueType = i;
        }

        @Override // com.sonyericsson.music.proxyservice.worker.WorkerListener.WorkerUpdate
        public void notify(MusicWidgetManager musicWidgetManager, Notifier notifier, Notification notification) {
            notifier.notifyEnqueued(this.mEnqueueType);
        }
    }

    /* loaded from: classes.dex */
    static class PlaybackError extends WorkerListener.WorkerUpdate {
        private String mErrorMsg;
        private boolean mErrorPlaying;
        private String mErrorTitle;
        private int mErrorType;

        /* JADX INFO: Access modifiers changed from: package-private */
        public PlaybackError(int i, String str, String str2, boolean z) {
            this.mErrorType = i;
            this.mErrorTitle = str;
            this.mErrorMsg = str2;
            this.mErrorPlaying = z;
        }

        @Override // com.sonyericsson.music.proxyservice.worker.WorkerListener.WorkerUpdate
        public void notify(MusicWidgetManager musicWidgetManager, Notifier notifier, Notification notification) {
            musicWidgetManager.handlePlaybackIntent(notifier.notifyPlaybackError(this.mErrorType, this.mErrorTitle, this.mErrorMsg, this.mErrorPlaying), null, false);
        }
    }

    /* loaded from: classes.dex */
    static class SeekUpdate extends TrackUpdate {
        private boolean mSeekForward;

        /* JADX INFO: Access modifiers changed from: package-private */
        public SeekUpdate(String str, Track track, int i, boolean z, WorkerListener.NotificationInfo notificationInfo, boolean z2) {
            super(str, track, i, z, notificationInfo);
            this.mSeekForward = z2;
        }

        @Override // com.sonyericsson.music.proxyservice.worker.WorkerInternalUpdate.TrackUpdate, com.sonyericsson.music.proxyservice.worker.WorkerListener.WorkerUpdate
        public void notify(MusicWidgetManager musicWidgetManager, Notifier notifier, Notification notification) {
            if (PlaybackControlStateIntents.getTrackSeekedIntent(notifier.getContext()).equals(this.mIntentAction)) {
                notifier.notifyTrackSeeked(this.mTrack, this.mPlaybackPosition, this.mSeekForward, this.mTime);
            }
        }
    }

    /* loaded from: classes.dex */
    static class TrackSkippedUpdate extends TrackUpdate {
        private Track mPreviousTrack;

        /* JADX INFO: Access modifiers changed from: package-private */
        public TrackSkippedUpdate(String str, Track track, Track track2, int i, boolean z, WorkerListener.NotificationInfo notificationInfo) {
            super(str, track2, i, z, notificationInfo);
            this.mPreviousTrack = track;
        }

        @Override // com.sonyericsson.music.proxyservice.worker.WorkerInternalUpdate.TrackUpdate, com.sonyericsson.music.proxyservice.worker.WorkerListener.WorkerUpdate
        public void notify(MusicWidgetManager musicWidgetManager, Notifier notifier, Notification notification) {
            if (PlaybackControlStateIntents.getTrackSkippedIntent(notifier.getContext()).equals(this.mIntentAction)) {
                notifier.notifyTrackSkipped(this.mPreviousTrack, this.mPlaybackPosition, this.mTime);
            }
            if (notification != null) {
                notifier.sendNotification(notification, false);
            }
            musicWidgetManager.handlePlaybackIntent(this.mIntentAction, this.mTrack, this.mIsPlaying);
        }
    }

    /* loaded from: classes.dex */
    static class TrackUpdate extends WorkerListener.WorkerUpdate {
        protected String mIntentAction;
        protected boolean mIsPlaying;
        protected WorkerListener.NotificationInfo mNotificationInfo;
        protected int mPlaybackPosition;
        protected int mPreviousTrackPlaybackPosition;
        protected Uri mPreviousTrackUri;
        protected long mTime;
        protected Track mTrack;

        /* JADX INFO: Access modifiers changed from: package-private */
        public TrackUpdate(String str, Track track, int i, Uri uri, int i2, boolean z, WorkerListener.NotificationInfo notificationInfo) {
            this(str, track, i, z, notificationInfo);
            this.mPreviousTrackUri = uri;
            this.mPreviousTrackPlaybackPosition = i2;
            this.mTime = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public TrackUpdate(String str, Track track, int i, boolean z, WorkerListener.NotificationInfo notificationInfo) {
            this.mIntentAction = str;
            this.mTrack = track;
            this.mPlaybackPosition = i;
            this.mIsPlaying = z;
            this.mNotificationInfo = notificationInfo;
            this.mTime = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public WorkerListener.NotificationInfo getNotificationInfo() {
            return this.mNotificationInfo;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isPlaying() {
            return this.mIsPlaying;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
        @Override // com.sonyericsson.music.proxyservice.worker.WorkerListener.WorkerUpdate
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void notify(com.sonyericsson.music.musicwidget.MusicWidgetManager r9, com.sonyericsson.music.proxyservice.Notifier r10, android.app.Notification r11) {
            /*
                r8 = this;
                android.content.Context r0 = r10.getContext()
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackToBePreparedIntent(r0)
                java.lang.String r2 = r8.mIntentAction
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L1d
                com.sonyericsson.music.common.Track r3 = r8.mTrack
                android.net.Uri r4 = r8.mPreviousTrackUri
                int r5 = r8.mPreviousTrackPlaybackPosition
                long r6 = r8.mTime
                r2 = r10
                r2.notifyTrackToBePrepared(r3, r4, r5, r6)
                goto L71
            L1d:
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackPreparedIntent(r0)
                java.lang.String r2 = r8.mIntentAction
                boolean r1 = r1.equals(r2)
                r2 = 1
                if (r1 == 0) goto L32
                com.sonyericsson.music.common.Track r0 = r8.mTrack
                long r3 = r8.mTime
                r10.notifyTrackPrepared(r0, r3)
                goto L72
            L32:
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackCompletedIntent(r0)
                java.lang.String r3 = r8.mIntentAction
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L48
                com.sonyericsson.music.common.Track r0 = r8.mTrack
                int r1 = r8.mPlaybackPosition
                long r2 = r8.mTime
                r10.notifyTrackCompleted(r0, r1, r2)
                goto L71
            L48:
                java.lang.String r1 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackStartedIntent(r0)
                java.lang.String r3 = r8.mIntentAction
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L5c
                com.sonyericsson.music.common.Track r0 = r8.mTrack
                long r3 = r8.mTime
                r10.notifyTrackStarted(r0, r3)
                goto L72
            L5c:
                java.lang.String r0 = com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents.getTrackPausedIntent(r0)
                java.lang.String r1 = r8.mIntentAction
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L71
                com.sonyericsson.music.common.Track r0 = r8.mTrack
                int r1 = r8.mPlaybackPosition
                long r2 = r8.mTime
                r10.notifyTrackPaused(r0, r1, r2)
            L71:
                r2 = 0
            L72:
                if (r11 == 0) goto L77
                r10.sendNotification(r11, r2)
            L77:
                java.lang.String r10 = r8.mIntentAction
                com.sonyericsson.music.common.Track r11 = r8.mTrack
                boolean r0 = r8.mIsPlaying
                r9.handlePlaybackIntent(r10, r11, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.proxyservice.worker.WorkerInternalUpdate.TrackUpdate.notify(com.sonyericsson.music.musicwidget.MusicWidgetManager, com.sonyericsson.music.proxyservice.Notifier, android.app.Notification):void");
        }
    }
}
