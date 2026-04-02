package com.sonyericsson.music.proxyservice.playbackeventhandling;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.util.Pair;
import com.sonyericsson.music.common.HandlerBasedBroadcastReceiver;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseAnalyticsProxy;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
import com.sonyericsson.music.playbackcontrol.PlaybackControlStateIntents;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.GoogleAnalyticsProxy;
import com.sonymobile.music.common.ThreadingUtils;
/* loaded from: classes.dex */
public class PlayTimeLogger extends HandlerBasedBroadcastReceiver {
    static final String ACTION_SEND_PLAY_TIME = "com.sonyericsson.music.playtime.SEND_PLAY_TIME";
    private static final int CURRENT_DATA_VERSION = 2;
    private static final int DATA_VERSION_WHEN_TIMESTAMP_CHANGED = 2;
    static final String KEY_BUCKET_DATA = "bucket_data";
    static final String KEY_DATA_VERSION = "data_version";
    static final String KEY_PREF_LAST_BUCKET = "last_bucket";
    static final String SHARED_PREF_PLAY_TIME = "play_time";
    private static boolean sReportedToGAAndFirebase = false;

    /* loaded from: classes.dex */
    private static class PlayTimeRunnable implements Runnable {
        private static final int BUCKET_COUNT = 7;
        private static final long BUCKET_DURATION_IN_MS = 86400000;
        private static final long MILLISECONDS_PER_SECOND = 1000;
        private static final long ONE_HOUR_IN_SECONDS = 3600;
        private static final long ONE_MINUTE_IN_SECONDS = 60;
        private static long sPlayStart = Long.MIN_VALUE;
        private static PlayTimeCalculator sPlayTimeCalculator;
        private final Context mAppContext;
        private final Intent mIntent;

        PlayTimeRunnable(Context context, Intent intent) {
            this.mAppContext = context.getApplicationContext();
            this.mIntent = intent;
        }

        private String addPlayTime(long j) {
            SharedPreferences sharedPreferences = this.mAppContext.getSharedPreferences(PlayTimeLogger.SHARED_PREF_PLAY_TIME, 0);
            long currentTimeMillis = System.currentTimeMillis();
            if (sPlayTimeCalculator == null) {
                long[] deserialize = LongStringSerialization.deserialize(sharedPreferences.getString(PlayTimeLogger.KEY_BUCKET_DATA, null));
                long j2 = sharedPreferences.getLong(PlayTimeLogger.KEY_PREF_LAST_BUCKET, 0L);
                if (deserialize == null || deserialize.length != 7) {
                    deserialize = new long[7];
                }
                sPlayTimeCalculator = new PlayTimeCalculator(deserialize, BUCKET_DURATION_IN_MS, j2);
            }
            sPlayTimeCalculator.addPlay(currentTimeMillis, j);
            sharedPreferences.edit().putString(PlayTimeLogger.KEY_BUCKET_DATA, LongStringSerialization.serialize(sPlayTimeCalculator.getPlayTimeBuckets())).apply();
            sharedPreferences.edit().putLong(PlayTimeLogger.KEY_PREF_LAST_BUCKET, currentTimeMillis).apply();
            return getAveragePlayTimeBucket(sPlayTimeCalculator.getAveragePlayTimeInMs(currentTimeMillis));
        }

        private String getAveragePlayTimeBucket(long j) {
            long j2 = j / MILLISECONDS_PER_SECOND;
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            return i < 0 ? "Error < 0 seconds" : i == 0 ? "00h00m00s - 00h00m00s" : j2 < 10 ? "00h00m00s - 00h00m10s" : j2 < ONE_MINUTE_IN_SECONDS ? "00h00m10s - 00h01m00s" : j2 < 600 ? "00h01m00s - 00h10m00s" : j2 < 1800 ? "00h10m00s - 00h30m00s" : j2 < ONE_HOUR_IN_SECONDS ? "00h30m00s - 01h00m00s" : j2 < 7200 ? "01h00m00s - 02h00m00s" : j2 < 14400 ? "02h00m00s - 04h00m00s" : j2 < 86400 ? "04h00m00s - 24h00m00s" : "Error > 24 hours";
        }

        private void onPause(long j) {
            long j2 = sPlayStart;
            if (j2 != Long.MIN_VALUE) {
                String addPlayTime = addPlayTime(j - j2);
                sendAveragePlayTimeToGoogleAnalytics(addPlayTime);
                sendAveragePlayTimeToFirebase(addPlayTime);
                sPlayStart = Long.MIN_VALUE;
            }
        }

        private void onPlay(long j) {
            if (sPlayStart == Long.MIN_VALUE) {
                sPlayStart = j;
            }
        }

        private void sendAveragePlayTimeToFirebase(String str) {
            FirebaseAnalyticsProxy.setUserProperty(this.mAppContext, FirebaseConstants.UserProperties.PLAY_TIME, str);
        }

        private void sendAveragePlayTimeToGoogleAnalytics(String str) {
            GoogleAnalyticsProxy.setCustomDimension(this.mAppContext, GoogleAnalyticsConstants.CustomDimensions.PLAY_TIME, GoogleAnalyticsConstants.CustomDimensions.CustomDimensionVersion.addVersionPrefix(GoogleAnalyticsConstants.CustomDimensions.PLAY_TIME, str));
        }

        @Override // java.lang.Runnable
        public void run() {
            ThreadingUtils.throwIfMainDebug();
            Intent intent = this.mIntent;
            String action = intent != null ? intent.getAction() : null;
            if (PlayTimeLogger.ACTION_SEND_PLAY_TIME.equals(action)) {
                String addPlayTime = addPlayTime(0L);
                sendAveragePlayTimeToGoogleAnalytics(addPlayTime);
                sendAveragePlayTimeToFirebase(addPlayTime);
            } else if (PlaybackControlStateIntents.getTrackStartedIntent(this.mAppContext).equals(action)) {
                onPlay(this.mIntent.getLongExtra(PlaybackControlStateIntents.EXTRA_TIMESTAMP_MS, System.currentTimeMillis()));
            } else if (PlaybackControlStateIntents.getTrackPausedIntent(this.mAppContext).equals(action) || PlaybackControlStateIntents.getTrackSkippedIntent(this.mAppContext).equals(action) || PlaybackControlStateIntents.getTrackCompletedIntent(this.mAppContext).equals(action) || PlaybackControlStateIntents.getPlaybackErrorIntent(this.mAppContext).equals(action)) {
                onPause(this.mIntent.getLongExtra(PlaybackControlStateIntents.EXTRA_TIMESTAMP_MS, System.currentTimeMillis()));
            }
        }
    }

    public PlayTimeLogger(Context context, Handler handler) {
        super(context, handler);
    }

    private void checkDataVersion() {
        SharedPreferences sharedPreferences = this.mAppContext.getSharedPreferences(SHARED_PREF_PLAY_TIME, 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (sharedPreferences.getInt(KEY_DATA_VERSION, 0) < 2) {
            edit.remove(KEY_BUCKET_DATA).remove(KEY_PREF_LAST_BUCKET);
        }
        edit.putInt(KEY_DATA_VERSION, 2).apply();
    }

    private void reportToGAAndFirebase() {
        if (sReportedToGAAndFirebase || !isStarted()) {
            return;
        }
        Intent intent = new Intent(ACTION_SEND_PLAY_TIME);
        intent.setPackage(this.mAppContext.getPackageName());
        this.mAppContext.sendBroadcast(intent, PermissionUtils.BROADCAST_PERMISSION);
        sReportedToGAAndFirebase = true;
    }

    @Override // com.sonyericsson.music.common.HandlerBasedBroadcastReceiver
    protected Pair<Runnable, Integer> createDelayedRunnable(Intent intent) {
        return new Pair<>(new PlayTimeRunnable(this.mAppContext, intent), 0);
    }

    @Override // com.sonyericsson.music.common.HandlerBasedBroadcastReceiver
    protected boolean registerBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(PlaybackControlStateIntents.getTrackStartedIntent(this.mAppContext));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackPausedIntent(this.mAppContext));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackSkippedIntent(this.mAppContext));
        intentFilter.addAction(PlaybackControlStateIntents.getTrackCompletedIntent(this.mAppContext));
        intentFilter.addAction(PlaybackControlStateIntents.getPlaybackErrorIntent(this.mAppContext));
        intentFilter.addAction(ACTION_SEND_PLAY_TIME);
        if (Build.VERSION.SDK_INT >= 33) {
            this.mAppContext.registerReceiver(this, intentFilter, PermissionUtils.BROADCAST_PERMISSION, null, 4);
            return true;
        }
        this.mAppContext.registerReceiver(this, intentFilter, PermissionUtils.BROADCAST_PERMISSION, null);
        return true;
    }

    @Override // com.sonyericsson.music.common.HandlerBasedBroadcastReceiver
    public void start() {
        super.start();
        checkDataVersion();
        reportToGAAndFirebase();
    }
}
