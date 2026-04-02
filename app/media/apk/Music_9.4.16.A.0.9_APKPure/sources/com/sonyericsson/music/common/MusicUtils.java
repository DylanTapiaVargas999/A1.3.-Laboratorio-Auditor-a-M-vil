package com.sonyericsson.music.common;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.sonyericsson.music.BuildConfig;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.MusicFragmentManager;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.DrmUtils;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.fullplayer.PlayerFragment;
import com.sonyericsson.music.metadata.provider.FilterQueryParams;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
import com.sonyericsson.music.proxyservice.PlaybackService;
import com.sonyericsson.music.proxyservice.aidl.MediaPlaybackConstants;
import com.sonymobile.music.common.FragmentUtil;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.GoogleAnalyticsProvider;
import com.sonymobile.music.common.ProcessUtils;
import com.sonymobile.music.common.ServiceProcessPreferenceUtils;
import com.sonymobile.music.common.ThreadingUtils;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class MusicUtils {
    public static final String ACTION_SHOW_LANDING_PAGE = "com.sonyericsson.music.action.SHOW_LANDING_PAGE";
    private static final String MU_DATABASE_NAME_CACHE = "mu_cache.db";
    private static final String MU_DATABASE_NAME_METERING = "metering.db";
    private static final String MU_DATABASE_NAME_SMART_PLAYLISTS = "smartplaylist_pattern.db";
    private static final String MU_OFFLINE_SESSION_CONFIG_FILE = "offline_session_config.dat";
    private static final String MU_ONLINE_SESSION_CONFIG_FILE = "online_session_config.dat";
    public static final String MU_TRACK_CACHE_DIR = "TRACK_CACHE";
    private static final String SUNSET_FLAG_FILE_NAME = "flag.json";
    private static final String SUNSET_MESSAGE_FILE_NAME = "message.json";
    public static final boolean SUPPORT_SDK_O_API;
    public static final boolean SUPPORT_SDK_Q_API;
    public static final boolean SUPPORT_SDK_R_API;
    public static final boolean SUPPORT_SDK_S_API;
    public static final boolean SUPPORT_SDK_T_API;
    public static final boolean SUPPORT_SDK_V_API;
    public static final boolean SUPPORT_SDK_W_API;

    /* renamed from: com.sonyericsson.music.common.MusicUtils$3  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult;

        static {
            int[] iArr = new int[DrmUtils.RightsCheckResult.values().length];
            $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult = iArr;
            try {
                iArr[DrmUtils.RightsCheckResult.HAS_DRM_RIGHTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult[DrmUtils.RightsCheckResult.HAS_NO_DRM_RIGHTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        SUPPORT_SDK_O_API = true;
        SUPPORT_SDK_Q_API = i >= 29;
        SUPPORT_SDK_R_API = i >= 30;
        SUPPORT_SDK_S_API = i >= 31;
        SUPPORT_SDK_T_API = i >= 33;
        SUPPORT_SDK_V_API = i >= 35;
        SUPPORT_SDK_W_API = i >= 36;
    }

    private MusicUtils() {
    }

    private static void clearMUTrackFiles(Context context) {
        File externalFilesDir = context.getExternalFilesDir(MU_TRACK_CACHE_DIR);
        if (externalFilesDir == null || !externalFilesDir.exists()) {
            return;
        }
        FileUtils.deleteRecursive(externalFilesDir);
    }

    private static void clearPlaylistArtStore(Context context) {
        context.getContentResolver().delete(PlaylistArtStore.SmartPlaylistArtUri.getUri(context), null, null);
    }

    public static void deleteMUFiles(Context context) {
        ThreadingUtils.throwIfMainDebug();
        if (context != null) {
            context.deleteDatabase(MU_DATABASE_NAME_CACHE);
            context.deleteDatabase(MU_DATABASE_NAME_METERING);
            context.deleteDatabase(MU_DATABASE_NAME_SMART_PLAYLISTS);
            context.deleteFile(MU_ONLINE_SESSION_CONFIG_FILE);
            context.deleteFile(MU_OFFLINE_SESSION_CONFIG_FILE);
            clearMUTrackFiles(context);
            clearPlaylistArtStore(context);
        }
    }

    public static void deleteSunsetFiles(Context context) {
        ThreadingUtils.throwIfMainDebug();
        if (context != null) {
            context.deleteFile(SUNSET_FLAG_FILE_NAME);
            context.deleteFile(SUNSET_MESSAGE_FILE_NAME);
        }
    }

    public static int discAndTrackNumberToMediaStoreTrackNumber(int i, int i2) {
        if (i2 <= 0) {
            if (i <= 0) {
                return 0;
            }
            i2 = 0;
        } else if (i <= 0) {
            i = 0;
        }
        return (i * 1000) + i2;
    }

    public static int discAndTrackNumberToMediaStoreTrackNumber(String str, String str2) {
        int i;
        int i2 = 0;
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            i = 0;
        }
        try {
            i2 = Integer.parseInt(str2);
        } catch (NumberFormatException unused2) {
        }
        return discAndTrackNumberToMediaStoreTrackNumber(i, i2);
    }

    public static void finishAndStopPlaybackService(Activity activity) {
        if (activity == null) {
            return;
        }
        activity.stopService(new Intent(activity, PlaybackService.class));
        activity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    public static String getApplicationName(Context context, String str, String str2) {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(str, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            str2 = packageManager.getApplicationLabel(applicationInfo);
        }
        return (String) str2;
    }

    public static int getErrorText(int i) {
        if (i != 10 && i != 20 && i != 30) {
            if (i == 40) {
                return R.string.music_playback_service_error_media_security_txt;
            }
            if (i != 50) {
                if (i == 60) {
                    return R.string.music_playback_service_error_no_server_connection;
                }
                if (i == 70) {
                    return R.string.music_content_not_available;
                }
            }
        }
        return R.string.music_playback_service_error_generic_failure_txt;
    }

    private static String getSwVariant() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object newInstance = declaredConstructor.newInstance(new Object[0]);
            Method declaredMethod = cls.getDeclaredMethod("get", String.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(newInstance, "ro.semc.version.sw_variant");
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return GoogleAnalyticsConstants.EMPTY_LABEL;
        }
    }

    public static String getUserAgent() {
        return System.getProperty("http.agent") + " Music/" + VersionUtils.getVersionName();
    }

    public static boolean isDebugBuild() {
        try {
            return GoogleAnalyticsProvider.Extras.DEBUG.equals(BuildConfig.class.getField("BUILD_TYPE").get(null));
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException unused) {
            return false;
        }
    }

    public static boolean isExternalStorageMounted() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static boolean isFavorite(Context context, int i) {
        ContentResolver contentResolver;
        int smartPlaylistId;
        Cursor query;
        if (i != -1 && PermissionUtils.isReadStoragePermissionGranted(context) && (smartPlaylistId = DBUtils.getSmartPlaylistId((contentResolver = context.getContentResolver()), SmartPlaylistUtils.SmartPlaylistType.FAVOURITES)) != -1 && (query = contentResolver.query(MusicInfoStore.Playlists.Members.getContentUri(smartPlaylistId).buildUpon().appendQueryParameter(FilterQueryParams.Filter.FILTER_AUDIO_IDS.getParameter(), Integer.toString(i)).build(), null, null, null, "play_order")) != null) {
            try {
                r0 = query.getCount() > 0;
            } finally {
                query.close();
            }
        }
        return r0;
    }

    public static boolean isImBuild() {
        try {
            return "im".equals(BuildConfig.class.getField("BUILD_TYPE").get(null));
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException unused) {
            return false;
        }
    }

    public static boolean isJpVariant() {
        String swVariant = getSwVariant();
        return swVariant.toLowerCase().contains("docomo") || swVariant.toLowerCase().contains("kddi") || swVariant.toLowerCase().contains("softbank") || swVariant.toLowerCase().contains("rakuten") || swVariant.toLowerCase().contains("jptrade") || swVariant.toLowerCase().contains("jpmvno");
    }

    @TargetApi(18)
    public static boolean isRestrictedUser(Context context) {
        if (context == null) {
            return true;
        }
        return !(!((UserManager) context.getSystemService("user")).getUserRestrictions().getBoolean("no_modify_accounts", false));
    }

    public static boolean isUsVariant() {
        String serviceProvider = new ServiceProviderChecker().getServiceProvider();
        return TextUtils.equals(serviceProvider, "4431") || TextUtils.equals(serviceProvider, "9055") || getSwVariant().startsWith("US-");
    }

    public static Pair<Integer, Integer> mediaStoreTrackNumberToDiscAndTrackNumber(int i) {
        if (i < 0) {
            return new Pair<>(0, 0);
        }
        return new Pair<>(Integer.valueOf(i / 1000), Integer.valueOf(i % 1000));
    }

    public static boolean mlcUserNotAllowedReadAudio(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return AvailabilityUtils.isCtaPackageInstalled(context) && !(ProcessUtils.isRunningInServiceProcess(context) ? ServiceProcessPreferenceUtils.isAllowReadAudio(context) : ActivityProcessPreferenceUtils.isCtaCtaReadAudioAllowed(context));
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
        if (r0.addTrackToPlaylist(r1, (int) r10) != false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean modifyFavoritesPlaylist(boolean r8, android.content.Context r9, long r10, boolean r12) {
        /*
            boolean r0 = com.sonyericsson.music.common.PermissionUtils.isStoragePermissionGranted(r9)
            if (r0 != 0) goto L8
            r8 = 0
            return r8
        L8:
            com.sonyericsson.music.playlist.PlaylistOperation r0 = new com.sonyericsson.music.playlist.PlaylistOperation
            r0.<init>(r9)
            android.content.ContentResolver r1 = r9.getContentResolver()
            com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistType r2 = com.sonyericsson.music.common.SmartPlaylistUtils.SmartPlaylistType.FAVOURITES
            int r1 = com.sonyericsson.music.common.DBUtils.getSmartPlaylistId(r1, r2)
            if (r8 == 0) goto L3f
            boolean r8 = com.sonyericsson.music.common.MusicUtils.SUPPORT_SDK_R_API
            if (r8 == 0) goto L23
            boolean r2 = r0.removeTrackToFavorite(r1, r10)
            if (r2 != 0) goto L37
        L23:
            if (r8 != 0) goto La2
            java.lang.Long r8 = java.lang.Long.valueOf(r10)
            java.lang.Long[] r8 = new java.lang.Long[]{r8}
            java.util.List r8 = java.util.Arrays.asList(r8)
            boolean r8 = r0.removeFromPlaylistWithAudioId(r1, r8)
            if (r8 == 0) goto La2
        L37:
            if (r12 == 0) goto La2
            int r8 = com.sonyericsson.music.R.string.toast_removed_from_favourites
            showToastOnUiThread(r9, r8)
            goto La2
        L3f:
            r8 = -1
            if (r1 <= r8) goto La2
            r2 = -1
            int r8 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r8 <= 0) goto La2
            android.net.Uri r8 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Playlists.Members.getContentUri(r1)
            android.net.Uri$Builder r8 = r8.buildUpon()
            com.sonyericsson.music.metadata.provider.FilterQueryParams$Filter r2 = com.sonyericsson.music.metadata.provider.FilterQueryParams.Filter.FILTER_AUDIO_IDS
            java.lang.String r2 = r2.getParameter()
            java.lang.String r3 = java.lang.String.valueOf(r10)
            android.net.Uri$Builder r8 = r8.appendQueryParameter(r2, r3)
            android.net.Uri r3 = r8.build()
            android.content.ContentResolver r2 = r9.getContentResolver()
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r8 = r2.query(r3, r4, r5, r6, r7)
            if (r8 == 0) goto L9d
            int r2 = r8.getCount()     // Catch: java.lang.Throwable -> L81
            if (r2 != 0) goto L94
            boolean r2 = com.sonyericsson.music.common.MusicUtils.SUPPORT_SDK_R_API     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L83
            boolean r3 = r0.addTrackToFavorite(r1, r10)     // Catch: java.lang.Throwable -> L81
            if (r3 != 0) goto L8c
            goto L83
        L81:
            r9 = move-exception
            goto L99
        L83:
            if (r2 != 0) goto L9d
            int r10 = (int) r10     // Catch: java.lang.Throwable -> L81
            boolean r10 = r0.addTrackToPlaylist(r1, r10)     // Catch: java.lang.Throwable -> L81
            if (r10 == 0) goto L9d
        L8c:
            if (r12 == 0) goto L9d
            int r10 = com.sonyericsson.music.R.string.toast_added_to_favourites     // Catch: java.lang.Throwable -> L81
        L90:
            showToastOnUiThread(r9, r10)     // Catch: java.lang.Throwable -> L81
            goto L9d
        L94:
            if (r12 == 0) goto L9d
            int r10 = com.sonyericsson.music.R.string.toast_already_in_favourites     // Catch: java.lang.Throwable -> L81
            goto L90
        L99:
            r8.close()
            throw r9
        L9d:
            if (r8 == 0) goto La2
            r8.close()
        La2:
            r8 = 1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.MusicUtils.modifyFavoritesPlaylist(boolean, android.content.Context, long, boolean):boolean");
    }

    public static void openPlayerFragment(Activity activity, boolean z) {
        openPlayerFragment(activity, z, new PlayerFragment(), PlayerFragment.TAG);
    }

    public static void openPlayerFragment(final Activity activity, final boolean z, final Fragment fragment, final String str) {
        activity.runOnUiThread(new Runnable() { // from class: com.sonyericsson.music.common.MusicUtils.1
            @Override // java.lang.Runnable
            public void run() {
                Activity activity2 = activity;
                if (activity2 instanceof MusicActivity) {
                    MusicActivity musicActivity = (MusicActivity) activity2;
                    if (FragmentUtil.isFragmentTransactionAllowed(activity2)) {
                        MusicFragmentManager musicFragmentManager = musicActivity.getMusicFragmentManager();
                        Fragment fragment2 = fragment;
                        String str2 = str;
                        boolean z2 = z;
                        musicFragmentManager.openFragment(fragment2, str2, !z2, z2);
                    }
                }
            }
        });
    }

    public static void openPlayerLauncherFragment(Activity activity) {
        MusicActivity musicActivity = (MusicActivity) activity;
        if (musicActivity == null || PlayerFragment.TAG.equals(musicActivity.getMusicFragmentManager().getTopFragmentTag())) {
            return;
        }
        openPlayerFragment(musicActivity, true, PlayerFragment.newInstance(true), PlayerFragment.TAG);
    }

    public static void restartMusicActivity(MusicActivity musicActivity) {
        Intent intent = new Intent(musicActivity, musicActivity.getClass());
        intent.addFlags(65536);
        musicActivity.finish();
        musicActivity.startActivity(intent);
    }

    public static void showEnqueueToast(Context context, int i) {
        int i2;
        if (i == 0) {
            i2 = R.string.music_toast_enqueue_track;
        } else if (i == 1) {
            i2 = R.string.music_toast_enqueue_album;
        } else if (i == 2) {
            i2 = R.string.music_toast_enqueue_artist;
        } else if (i == 3) {
            i2 = R.string.music_toast_enqueue_playlist;
        } else if (i == 4) {
            i2 = R.string.music_toast_enqueue_folder;
        } else if (i != 5) {
            return;
        } else {
            i2 = R.string.music_toast_enqueue_genre;
        }
        MusicToast.show(context, i2, 1);
    }

    private static void showToastOnUiThread(Context context, final int i) {
        final Context applicationContext = context.getApplicationContext();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.sonyericsson.music.common.MusicUtils.2
            @Override // java.lang.Runnable
            public void run() {
                MusicToast.show(applicationContext, i, 0);
            }
        });
    }

    public static boolean startAndBindMediaPlaybackService(Context context, ServiceConnection serviceConnection, boolean z) {
        if (context == null || serviceConnection == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setComponent(new ComponentName(context, PlaybackService.class));
        intent.putExtra(MediaPlaybackConstants.EXTRA_GRAB_MEDIA_BUTTON_FOCUS, z);
        return context.bindService(intent, serviceConnection, 1);
    }

    public static boolean validatePlaybackRights(Uri uri, MusicActivity musicActivity) {
        DrmUtils drmUtils = musicActivity.getDrmUtils();
        int i = AnonymousClass3.$SwitchMap$com$sonyericsson$music$common$DrmUtils$RightsCheckResult[drmUtils.hasValidRights(uri).ordinal()];
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            drmUtils.renewRights(musicActivity, uri);
            return false;
        }
        return true;
    }
}
