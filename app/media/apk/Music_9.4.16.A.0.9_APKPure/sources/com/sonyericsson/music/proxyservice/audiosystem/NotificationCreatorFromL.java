package com.sonyericsson.music.proxyservice.audiosystem;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.core.app.NotificationCompat;
import com.sonyericsson.music.NotificationChannels;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.proxyservice.MediaButtonReceiver;
import com.sonyericsson.music.proxyservice.PlaybackService;
import com.sonymobile.music.common.MediaPlaybackInternalIntents;
/* loaded from: classes.dex */
class NotificationCreatorFromL extends NotificationCreator {
    private static final int NEXT_ACTION_INDEX = 2;
    private static final int PLAY_PAUSE_ACTION_INDEX = 1;
    private static final int PREV_ACTION_INDEX = 0;
    private MediaSessionCompat mMediaSession;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NotificationCreatorFromL(Context context, MediaSessionCompat mediaSessionCompat) {
        super(context);
        this.mMediaSession = mediaSessionCompat;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.core.app.NotificationCompat$Style, androidx.media.app.NotificationCompat$MediaStyle] */
    @Override // com.sonyericsson.music.proxyservice.audiosystem.NotificationCreator
    @TargetApi(21)
    Notification getNotification(String str, String str2, Bitmap bitmap, boolean z) {
        String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(this.mContext, str2);
        ?? r4 = new NotificationCompat.Style() { // from class: androidx.media.app.NotificationCompat$MediaStyle
            int[] mActionsToShowInCompact = null;
            MediaSessionCompat.Token mToken;

            @Override // androidx.core.app.NotificationCompat.Style
            public void apply(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
                NotificationCompat$Api21Impl.setMediaStyle(notificationBuilderWithBuilderAccessor.getBuilder(), NotificationCompat$Api21Impl.fillInMediaStyle(NotificationCompat$Api21Impl.createMediaStyle(), this.mActionsToShowInCompact, this.mToken));
            }

            @Override // androidx.core.app.NotificationCompat.Style
            public RemoteViews makeBigContentView(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
                return null;
            }

            @Override // androidx.core.app.NotificationCompat.Style
            public RemoteViews makeContentView(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
                return null;
            }

            public NotificationCompat$MediaStyle setMediaSession(MediaSessionCompat.Token token) {
                this.mToken = token;
                return this;
            }

            public NotificationCompat$MediaStyle setShowActionsInCompactView(int... iArr) {
                this.mActionsToShowInCompact = iArr;
                return this;
            }
        };
        r4.setMediaSession(this.mMediaSession.getSessionToken());
        PendingIntent createInternalMediaButtonPendingIntent = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 88, 6);
        PendingIntent createInternalMediaButtonPendingIntent2 = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 127, 3);
        PendingIntent createInternalMediaButtonPendingIntent3 = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 87, 5);
        PendingIntent createInternalMediaButtonPendingIntent4 = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 126, 4);
        PendingIntent service = PendingIntent.getService(this.mContext, 9, new Intent(MediaPlaybackInternalIntents.PLAYER_SERVICE_INTERNAL_ACTION_DISMISS, null, this.mContext, PlaybackService.class), MusicUtils.SUPPORT_SDK_S_API ? 335544320 : 268435456);
        Resources resources = this.mContext.getResources();
        NotificationCompat.Action action = new NotificationCompat.Action(R.drawable.notification_backward_normal, resources.getString(R.string.description_prev_button), createInternalMediaButtonPendingIntent);
        NotificationCompat.Action action2 = z ? new NotificationCompat.Action(R.drawable.notification_pause_normal, resources.getString(R.string.description_pause_button), createInternalMediaButtonPendingIntent2) : new NotificationCompat.Action(R.drawable.notification_play_normal, resources.getString(R.string.description_play_button), createInternalMediaButtonPendingIntent4);
        NotificationCompat.Action action3 = new NotificationCompat.Action(R.drawable.notification_forward_normal, resources.getString(R.string.description_next_button), createInternalMediaButtonPendingIntent3);
        r4.setShowActionsInCompactView(0, 1, 2);
        NotificationCompat.Builder category = new NotificationCompat.Builder(this.mContext, NotificationChannels.ID_PLAYBACK).setSmallIcon(R.drawable.notification_music_logo).setContentTitle(str).setContentText(replaceUnknownArtistWithLocalizedString).setLargeIcon(bitmap == null ? ((BitmapDrawable) this.mContext.getResources().getDrawable(R.drawable.musicplayer_library_default_album)).getBitmap() : bitmap).setStyle(r4).setCategory("transport");
        return category.setTicker(replaceUnknownArtistWithLocalizedString + " - " + str).setAutoCancel(false).setOngoing(z).addAction(action).addAction(action2).addAction(action3).setContentIntent(getLaunchIntent()).setShowWhen(false).setWhen(0L).setVisibility(1).setDeleteIntent(service).setColorized(false).setPriority(-1).build();
    }
}
