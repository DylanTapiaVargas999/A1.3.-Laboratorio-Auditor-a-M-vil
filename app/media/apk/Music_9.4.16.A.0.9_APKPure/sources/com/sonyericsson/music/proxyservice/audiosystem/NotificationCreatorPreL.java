package com.sonyericsson.music.proxyservice.audiosystem;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.proxyservice.MediaButtonReceiver;
import com.sonyericsson.music.proxyservice.PlaybackService;
import com.sonymobile.music.common.MediaPlaybackInternalIntents;
/* loaded from: classes.dex */
class NotificationCreatorPreL extends NotificationCreator {
    NotificationCreatorPreL(Context context) {
        super(context);
    }

    private RemoteViews setUpNotificationExpandedView() {
        PendingIntent createInternalMediaButtonPendingIntent = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 88, 6);
        PendingIntent createInternalMediaButtonPendingIntent2 = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 127, 3);
        PendingIntent createInternalMediaButtonPendingIntent3 = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 87, 5);
        PendingIntent createInternalMediaButtonPendingIntent4 = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 126, 4);
        PendingIntent service = PendingIntent.getService(this.mContext, 9, new Intent(MediaPlaybackInternalIntents.PLAYER_SERVICE_INTERNAL_ACTION_DISMISS, null, this.mContext, PlaybackService.class), MusicUtils.SUPPORT_SDK_S_API ? 335544320 : 268435456);
        RemoteViews remoteViews = new RemoteViews(this.mContext.getPackageName(), R.layout.statusbar_notification_expand);
        remoteViews.setOnClickPendingIntent(R.id.prev, createInternalMediaButtonPendingIntent);
        remoteViews.setOnClickPendingIntent(R.id.pause, createInternalMediaButtonPendingIntent2);
        remoteViews.setOnClickPendingIntent(R.id.next, createInternalMediaButtonPendingIntent3);
        remoteViews.setOnClickPendingIntent(R.id.play, createInternalMediaButtonPendingIntent4);
        remoteViews.setOnClickPendingIntent(R.id.close, service);
        remoteViews.setOnClickPendingIntent(R.id.next_disabled, null);
        remoteViews.setOnClickPendingIntent(R.id.prev_disabled, null);
        return remoteViews;
    }

    private RemoteViews setUpNotificationView() {
        PendingIntent createInternalMediaButtonPendingIntent = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 127, 0);
        PendingIntent createInternalMediaButtonPendingIntent2 = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 87, 2);
        PendingIntent createInternalMediaButtonPendingIntent3 = MediaButtonReceiver.createInternalMediaButtonPendingIntent(this.mContext, 126, 1);
        PendingIntent service = PendingIntent.getService(this.mContext, 8, new Intent(MediaPlaybackInternalIntents.PLAYER_SERVICE_INTERNAL_ACTION_DISMISS, null, this.mContext, PlaybackService.class), MusicUtils.SUPPORT_SDK_S_API ? 335544320 : 268435456);
        RemoteViews remoteViews = new RemoteViews(this.mContext.getPackageName(), R.layout.statusbar_notification);
        remoteViews.setOnClickPendingIntent(R.id.pause, createInternalMediaButtonPendingIntent);
        remoteViews.setOnClickPendingIntent(R.id.next, createInternalMediaButtonPendingIntent2);
        remoteViews.setOnClickPendingIntent(R.id.play, createInternalMediaButtonPendingIntent3);
        remoteViews.setOnClickPendingIntent(R.id.close, service);
        remoteViews.setOnClickPendingIntent(R.id.next_disabled, null);
        return remoteViews;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sonyericsson.music.proxyservice.audiosystem.NotificationCreator
    public Notification getNotification(String str, String str2, Bitmap bitmap, boolean z) {
        String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(this.mContext, str2);
        if (bitmap == null) {
            bitmap = ((BitmapDrawable) this.mContext.getResources().getDrawable(R.drawable.musicplayer_library_default_album)).getBitmap();
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.mContext);
        RemoteViews upNotificationView = setUpNotificationView();
        upNotificationView.setTextViewText(R.id.artist, replaceUnknownArtistWithLocalizedString);
        upNotificationView.setTextViewText(R.id.title, str);
        upNotificationView.setViewVisibility(R.id.pause, z ? 0 : 8);
        upNotificationView.setViewVisibility(R.id.play, z ? 8 : 0);
        upNotificationView.setViewVisibility(R.id.next, z ? 0 : 8);
        upNotificationView.setViewVisibility(R.id.next_disabled, z ? 8 : 0);
        if (bitmap != null) {
            upNotificationView.setImageViewBitmap(R.id.image, bitmap);
        }
        builder.setContent(upNotificationView);
        builder.setAutoCancel(false);
        builder.setOngoing(z);
        builder.setSmallIcon(R.drawable.notification_music_logo);
        builder.setTicker(replaceUnknownArtistWithLocalizedString + " - " + str);
        builder.setContentIntent(getLaunchIntent());
        builder.setCategory("transport");
        builder.setPriority(-1);
        Notification build = builder.build();
        RemoteViews upNotificationExpandedView = setUpNotificationExpandedView();
        upNotificationExpandedView.setViewVisibility(R.id.pause, z ? 0 : 8);
        upNotificationExpandedView.setViewVisibility(R.id.play, z ? 8 : 0);
        upNotificationExpandedView.setViewVisibility(R.id.next, z ? 0 : 8);
        upNotificationExpandedView.setViewVisibility(R.id.prev, z ? 0 : 8);
        upNotificationExpandedView.setViewVisibility(R.id.next_disabled, z ? 8 : 0);
        upNotificationExpandedView.setViewVisibility(R.id.prev_disabled, z ? 8 : 0);
        build.bigContentView = upNotificationExpandedView;
        upNotificationExpandedView.setTextViewText(R.id.artist, str2);
        upNotificationExpandedView.setTextViewText(R.id.title, str);
        if (bitmap != null) {
            upNotificationExpandedView.setImageViewBitmap(R.id.image, bitmap);
        }
        return build;
    }
}
