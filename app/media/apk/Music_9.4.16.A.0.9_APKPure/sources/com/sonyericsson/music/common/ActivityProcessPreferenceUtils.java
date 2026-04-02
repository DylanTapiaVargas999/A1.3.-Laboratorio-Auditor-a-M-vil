package com.sonyericsson.music.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.sonyericsson.music.MusicApplication;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.QuickPlayUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseAnalyticsUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseCrashlyticsUtils;
import com.sonyericsson.music.dialogs.SleepTimerDialog;
import com.sonyericsson.music.settings.AppPermission;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.GoogleAnalyticsProxy;
import com.sonymobile.music.common.ProcessUtils;
import com.sonymobile.music.common.ThreadingUtils;
/* loaded from: classes.dex */
public final class ActivityProcessPreferenceUtils {
    public static final int ALBUMS_LAYOUT_DEFAULT_GRID = 0;
    public static final int ALBUMS_LAYOUT_GRID = 1;
    public static final int ALBUMS_LAYOUT_LIST = 2;
    static final String ARTIST_NAME_DELIMITER = "¤";
    public static final String KEY_CTA_READ_AUDIO_ALLOWED = "pref_key_cta_read_audio_allowed";
    public static final String KEY_IS_JUDGE_VERSION_UP = "pref_key_is_judge_version_up";
    public static final String KEY_PREF_ABOUT = "pref_key_music_settings_about";
    public static final String KEY_PREF_ACCESSIBILTY = "pref_key_accessibility";
    private static final String KEY_PREF_ALBUMS_LAYOUT = "pref_key_albums_layout";
    public static final String KEY_PREF_BETA = "pref_key_beta";
    private static final String KEY_PREF_CAST_DEVICES = "pref_key_cast_devices_v3";
    public static final String KEY_PREF_CATEGORY_CUSTOMIZE = "pref_key_music_settings_customize";
    public static final String KEY_PREF_CATEGORY_GENERAL = "pref_key_music_settings_general";
    public static final String KEY_PREF_CATEGORY_MUSIC_INFORMATION = "pref_key_music_settings_music_info";
    public static final String KEY_PREF_CATEGORY_MUSIC_QUALITY = "pref_key_music_settings_music_quality";
    public static final String KEY_PREF_CLEAR_AUDIO = "pref_key_clear_audio";
    public static final String KEY_PREF_CTA_DLG_SHOWN = "pref_key_cta_dialog_shown";
    public static final String KEY_PREF_CUSTOMIZE_MY_LIBRARY = "pref_key_customize_my_library";
    private static final String KEY_PREF_CUSTOMIZE_MY_LIBRARY_VALUE = "pref_key_customize_my_library_value";
    public static final String KEY_PREF_DEBUG_DATA_PLATFORM_TIMER = "pref_key_debug_data_platform_timer";
    public static final String KEY_PREF_DELETE_FILES = "pref_key_delete_data";
    public static final String KEY_PREF_EMPTY_CARD_DISMISSED = "empty_card_dismissed";
    public static final String KEY_PREF_EXTENSION = "pref_key_extension";
    private static final String KEY_PREF_GAF_DRIVE_CARD_FIRST_SEEN_REPORTED = "gaf_drive_card_first_seen_reported";
    private static final String KEY_PREF_GAF_EMPTY_CARD_FIRST_SEEN_REPORTED = "gaf_empty_card_first_seen_reported";
    private static final String KEY_PREF_GAF_UPDATE_CARD_FIRST_SEEN_REPORTED = "gaf_update_card_first_seen_reported";
    public static final String KEY_PREF_GOOGLE_DRIVE_CARD_DISMISSED = "google_drive_card_dismissed";
    private static final String KEY_PREF_GOOGLE_DRIVE_DISABLED = "google_drive_disabled";
    private static final String KEY_PREF_GOOGLE_DRIVE_USED = "google_drive_used";
    private static final String KEY_PREF_GOOGLE_PLAY_SERVICES_VERSION_CHECK_DATE = "pref_key_google_play_services_version_check_date";
    private static final String KEY_PREF_GOOGLE_PLAY_SERVICES_VERSION_CHECK_RESULT = "pref_key_google_play_services_version_check_result";
    private static final String KEY_PREF_GOOGLE_SIGN_IN_INTRO = "google_sign_in_intro_shown";
    public static final String KEY_PREF_ILLUMINATION_SETTING = "pref_key_illumination_setting";
    private static final String KEY_PREF_INTERACTION_COUNT = "pref_key_interaction_count";
    private static final String KEY_PREF_LANDING_PAGE_ZOOM_LEVEL = "key_zoom_level";
    public static final String KEY_PREF_MEDIA_SERVER = "pref_key_media_server";
    public static final String KEY_PREF_MUSIC_LIKE_DELETED = "key_pref_music_like_deleted";
    public static final String KEY_PREF_MU_FILES_DELETED = "key_pref_mu_files_deleted";
    public static final String KEY_PREF_OSS = "pref_key_oss";
    public static final String KEY_PREF_PERSONAL_DATA_COLLECTION_CARD_DISMISSED = "personal_data_collection_card_dismissed";
    public static final String KEY_PREF_PERSONAL_DATA_COLLECTION_CONSENT = "pref_key_personal_data_collection_consent";
    public static final String KEY_PREF_QUICK_PLAY = "pref_key_quick_play";
    public static final String KEY_PREF_QUICK_PLAY_SELECTED_PLAYLIST_NAME = "pref_key_quick_play_playlist_name";
    public static final String KEY_PREF_QUICK_PLAY_SELECTED_PLAYLIST_URI = "pref_key_quick_play_playlist_uri";
    public static final String KEY_PREF_QUICK_PLAY_TYPE = "pref_key_quick_play_type";
    public static final String KEY_PREF_SERVICE_SETTINGS_CATEGORY = "pref_key_service_settings";
    public static final String KEY_PREF_SHOW_DLNA_CAST_CONNECT_CHARGER_DLG = "pref_key_show_dlna_cast_connect_charger_dlg";
    public static final String KEY_PREF_SHOW_GOOGLE_CAST_CONNECT_CHARGER_DLG = "pref_key_show_google_cast_connect_charger_dlg";
    public static final String KEY_PREF_SLEEPTIMER_VALUE = "pref_key_sleeptimer_value";
    public static final String KEY_PREF_SLEEP_TIMER = "pref_key_sleep_timer";
    public static final String KEY_PREF_SOUND_ENHANCEMENTS = "pref_key_sound_enhancements";
    public static final String KEY_PREF_SUNSET_FILES_DELETED = "key_pref_sunset_files_deleted";
    public static final String KEY_PREF_THEME = "pref_key_theme";
    public static final String KEY_PREF_UPDATE_CARD_DISMISSED = "update_card_dismissed";
    public static final String KEY_PREF_VERSION = "pref_key_version";
    public static final String KEY_PREF_WALKMAN_SHAKE_CONTROL_SETTING = "pref_key_walkman_shake_control_setting";
    public static final int PERSONAL_DATA_COLLECTION_CONSENT_DISABLED = 0;
    public static final int PERSONAL_DATA_COLLECTION_CONSENT_ENABLED = 1;
    public static final int PERSONAL_DATA_COLLECTION_CONSENT_NOT_SET = -1;

    private ActivityProcessPreferenceUtils() {
    }

    public static void cleanupOfOldKeys(Context context) {
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.remove("ga_empty_card_seen_reported");
            edit.remove("ga_google_drive_card_seen_reported");
            edit.remove("ga_personal_data_collection_card_seen_reported");
            edit.remove("ga_update_card_seen_reported");
            edit.remove("ga_most_played_card_seen_reported");
            edit.remove("ga_user_learned_scroll_reported");
            edit.remove("pref_key_cast_devices_v2");
            edit.remove("pref_key_customize_my_library_drawer");
            edit.remove("wear_promo_dismissed");
            edit.remove("pref_key_analytics_cleanup_time");
            edit.remove("cloud_account");
            edit.remove("pref_key_cloud_startup_introduction").apply();
            edit.remove("pref_key_most_played_artists");
            edit.remove("pref_key_most_played_reset_value");
            edit.remove("pref_key_most_played_card_dismissed");
            edit.remove("pref_key_gracenote_emi_disabled");
            edit.remove("pref_update_as_you_play");
            edit.remove("pref_key_update_as_you_play_alert");
            edit.remove("pref_key_gracenote_disabled");
            edit.remove("pref_key_uayp_disabled");
            edit.remove("pref_key_uayp_data_saver_information");
        }
    }

    public static void clearCustomizedMyLibraryPages(Context context) {
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().remove(KEY_PREF_CUSTOMIZE_MY_LIBRARY_VALUE).apply();
        }
    }

    public static int getAlbumsLayout(Context context) {
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getInt(KEY_PREF_ALBUMS_LAYOUT, 0);
        }
        return 0;
    }

    public static AppPermission[] getAppPermissions(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            String[] stringArray = context.getResources().getStringArray(R.array.chinaTypeApprovalPermissions);
            String[] appPermissionsKeys = getAppPermissionsKeys(context);
            if (stringArray.length != appPermissionsKeys.length) {
                return new AppPermission[0];
            }
            AppPermission[] appPermissionArr = new AppPermission[stringArray.length];
            int length = stringArray.length;
            for (int i = 0; i < length; i++) {
                appPermissionArr[i] = new AppPermission(stringArray[i], defaultSharedPreferences.getBoolean(appPermissionsKeys[i], true));
            }
            return appPermissionArr;
        }
        return new AppPermission[0];
    }

    public static String[] getAppPermissionsKeys(Context context) {
        return context.getResources().getStringArray(R.array.chinaTypeApprovalPermissionSharedPrefsKeys);
    }

    private static boolean getBooleanPreference(Context context, String str) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getBoolean(str, false);
        }
        return false;
    }

    public static String getCastDevices(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getString(KEY_PREF_CAST_DEVICES, null);
        }
        return null;
    }

    public static String getCustomizedMyLibraryPages(Context context) {
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getString(KEY_PREF_CUSTOMIZE_MY_LIBRARY_VALUE, null);
        }
        return null;
    }

    private static SharedPreferences getDefaultSharedPreferences(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        return ((MusicApplication) context.getApplicationContext()).getDefaultSharedPreferences();
    }

    public static boolean getGoogleDriveDisabled(Context context) {
        return getBooleanPreference(context, KEY_PREF_GOOGLE_DRIVE_DISABLED);
    }

    public static Pair<Long, Integer> getGooglePlayServicesCheck(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        long j = 0;
        int i = 13;
        if (defaultSharedPreferences != null) {
            j = defaultSharedPreferences.getLong(KEY_PREF_GOOGLE_PLAY_SERVICES_VERSION_CHECK_DATE, 0L);
            i = defaultSharedPreferences.getInt(KEY_PREF_GOOGLE_PLAY_SERVICES_VERSION_CHECK_RESULT, 13);
        }
        return new Pair<>(Long.valueOf(j), Integer.valueOf(i));
    }

    public static int getInteractionCount(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getInt(KEY_PREF_INTERACTION_COUNT, 0);
        }
        return 0;
    }

    public static int getLandingPageZoomLevel(Context context, int i) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getInt(KEY_PREF_LANDING_PAGE_ZOOM_LEVEL, i);
        }
        return 1;
    }

    public static Uri getQuickPlayPlaylistUri(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            String string = defaultSharedPreferences.getString(KEY_PREF_QUICK_PLAY_SELECTED_PLAYLIST_URI, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return Uri.parse(string);
        }
        return null;
    }

    public static QuickPlayUtils.Type getQuickPlayType(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        QuickPlayUtils.Type type = QuickPlayUtils.Type.ALL_TRACKS;
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        return defaultSharedPreferences != null ? QuickPlayUtils.translateSharedPrefsValueToType(defaultSharedPreferences.getString(KEY_PREF_QUICK_PLAY_TYPE, type.getSharedPrefsValue())) : type;
    }

    public static long getSleepTimerValue(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        return defaultSharedPreferences != null ? defaultSharedPreferences.getLong(KEY_PREF_SLEEPTIMER_VALUE, SleepTimerDialog.SleepTimerOption.OFF.getSharedPrefsValue()) : SleepTimerDialog.SleepTimerOption.OFF.getSharedPrefsValue();
    }

    public static boolean isClearAudioPlusEnabled(Context context) {
        return getBooleanPreference(context, KEY_PREF_CLEAR_AUDIO);
    }

    public static boolean isCtaCtaReadAudioAllowed(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        return getBooleanPreference(context, KEY_CTA_READ_AUDIO_ALLOWED);
    }

    public static boolean isCtaDialogShown(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        return getBooleanPreference(context, KEY_PREF_CTA_DLG_SHOWN);
    }

    public static boolean isEmptyCardFirstSeenReported(Context context) {
        return getBooleanPreference(context, KEY_PREF_GAF_EMPTY_CARD_FIRST_SEEN_REPORTED);
    }

    public static boolean isEmptyPromoDismissed(Context context) {
        return getBooleanPreference(context, KEY_PREF_EMPTY_CARD_DISMISSED);
    }

    public static boolean isExtensionTileEnabled(Context context, String str) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getBoolean(str, true);
        }
        return true;
    }

    public static boolean isGoogleDriveCardDismissed(Context context) {
        return getBooleanPreference(context, KEY_PREF_GOOGLE_DRIVE_CARD_DISMISSED);
    }

    public static boolean isGoogleDriveCardFirstSeenReported(Context context) {
        return getBooleanPreference(context, KEY_PREF_GAF_DRIVE_CARD_FIRST_SEEN_REPORTED);
    }

    public static boolean isGoogleDriveUsed(Context context) {
        return getBooleanPreference(context, KEY_PREF_GOOGLE_DRIVE_USED);
    }

    public static boolean isGoogleSignInIntroductionShown(Context context) {
        return getBooleanPreference(context, KEY_PREF_GOOGLE_SIGN_IN_INTRO);
    }

    public static boolean isMUFilesCleared(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getBoolean(KEY_PREF_SUNSET_FILES_DELETED, false);
        }
        return true;
    }

    public static boolean isMusicLikeDBCleared(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getBoolean(KEY_PREF_MUSIC_LIKE_DELETED, false);
        }
        return true;
    }

    public static boolean isPersonalDataCollectionCardDismissed(Context context) {
        return getBooleanPreference(context, KEY_PREF_PERSONAL_DATA_COLLECTION_CARD_DISMISSED);
    }

    public static int isPersonalDataCollectionConsented(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getInt("pref_key_personal_data_collection_consent", -1);
        }
        return -1;
    }

    public static boolean isSettingsMusicInformationCategoryDisabled(Context context) {
        return MusicUtils.SUPPORT_SDK_S_API || !AvailabilityUtils.isSettingsMusicInformationCategoryShown(context);
    }

    public static boolean isShowCastConnectChargerDlg(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getBoolean(z ? KEY_PREF_SHOW_GOOGLE_CAST_CONNECT_CHARGER_DLG : KEY_PREF_SHOW_DLNA_CAST_CONNECT_CHARGER_DLG, true);
        }
        return true;
    }

    public static boolean isSunsetFilesCleared(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            return defaultSharedPreferences.getBoolean(KEY_PREF_SUNSET_FILES_DELETED, false);
        }
        return true;
    }

    public static boolean isUpdateCardDismissed(Context context, int i) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        return defaultSharedPreferences != null && defaultSharedPreferences.getInt(KEY_PREF_UPDATE_CARD_DISMISSED, 0) >= i;
    }

    public static boolean isUpdateCardFirstSeenReported(Context context, int i) {
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        return defaultSharedPreferences != null && i <= defaultSharedPreferences.getInt(KEY_PREF_GAF_UPDATE_CARD_FIRST_SEEN_REPORTED, 0);
    }

    public static boolean isWifiAndMobileDataAccepted(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        return getBooleanPreference(context, context.getString(R.string.pref_key_app_permission_wifi_mobile_data));
    }

    public static void setAlbumsLayout(Context context, int i) {
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putInt(KEY_PREF_ALBUMS_LAYOUT, i).apply();
        }
    }

    public static void setAppPermissions(Context context, AppPermission[] appPermissionArr) {
        SharedPreferences defaultSharedPreferences;
        ProcessUtils.validateCorrectProcessUsage(context, false);
        String[] appPermissionsKeys = getAppPermissionsKeys(context);
        if (appPermissionArr.length == appPermissionsKeys.length && (defaultSharedPreferences = getDefaultSharedPreferences(context)) != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            int length = appPermissionArr.length;
            for (int i = 0; i < length; i++) {
                edit.putBoolean(appPermissionsKeys[i], appPermissionArr[i].isEnabled());
            }
            edit.apply();
            FirebaseCrashlyticsUtils.handleFirebaseCrashlyticsSetup(context);
            FirebaseAnalyticsUtils.handleFirebaseAnalyticsSetup(context, false);
        }
    }

    private static void setBooleanPreference(Context context, String str, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putBoolean(str, z).apply();
        }
    }

    public static void setCastDevices(Context context, String str) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putString(KEY_PREF_CAST_DEVICES, str).apply();
        }
    }

    public static void setClearAudioPlusEnabled(Context context, boolean z) {
        setBooleanPreference(context, KEY_PREF_CLEAR_AUDIO, z);
    }

    public static void setCtaDialogShown(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.putBoolean(KEY_PREF_CTA_DLG_SHOWN, z);
            edit.apply();
        }
    }

    public static void setCtaReadAudioAllowed(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.putBoolean(KEY_CTA_READ_AUDIO_ALLOWED, z);
            edit.apply();
        }
    }

    public static void setCustomizedMyLibraryPages(Context context, String str) {
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putString(KEY_PREF_CUSTOMIZE_MY_LIBRARY_VALUE, str).apply();
        }
    }

    public static void setEmptyCardFirstSeenReported(Context context, boolean z) {
        setBooleanPreference(context, KEY_PREF_GAF_EMPTY_CARD_FIRST_SEEN_REPORTED, z);
    }

    public static void setEmptyPromoDismissed(Context context, boolean z) {
        setBooleanPreference(context, KEY_PREF_EMPTY_CARD_DISMISSED, z);
    }

    public static void setExtensionTileEnabled(Context context, String str, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        ThreadingUtils.throwIfMainDebug();
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.putBoolean(str, z);
            edit.apply();
        }
    }

    public static void setGoogleDriveCardDismissed(Context context) {
        setBooleanPreference(context, KEY_PREF_GOOGLE_DRIVE_CARD_DISMISSED, true);
    }

    public static void setGoogleDriveCardFirstSeenReported(Context context, boolean z) {
        setBooleanPreference(context, KEY_PREF_GAF_DRIVE_CARD_FIRST_SEEN_REPORTED, z);
    }

    public static void setGoogleDriveDisabled(Context context, boolean z) {
        setBooleanPreference(context, KEY_PREF_GOOGLE_DRIVE_DISABLED, z);
    }

    public static void setGoogleDriveUsed(Context context, boolean z) {
        setBooleanPreference(context, KEY_PREF_GOOGLE_DRIVE_USED, z);
    }

    public static void setGooglePlayServicesCheck(Context context, long j, int i) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            if (j != -1) {
                edit.putLong(KEY_PREF_GOOGLE_PLAY_SERVICES_VERSION_CHECK_DATE, j);
            }
            edit.putInt(KEY_PREF_GOOGLE_PLAY_SERVICES_VERSION_CHECK_RESULT, i);
            edit.apply();
        }
    }

    public static void setGoogleSignInIntroductionShown(Context context, boolean z) {
        setBooleanPreference(context, KEY_PREF_GOOGLE_SIGN_IN_INTRO, z);
    }

    public static void setInteractionCount(Context context, int i) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.putInt(KEY_PREF_INTERACTION_COUNT, i);
            edit.apply();
        }
    }

    public static void setLandingPageZoomLevel(Context context, int i) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putInt(KEY_PREF_LANDING_PAGE_ZOOM_LEVEL, i).apply();
        }
    }

    public static void setMUFilesCleared(Context context) {
        setBooleanPreference(context, KEY_PREF_MU_FILES_DELETED, true);
    }

    public static void setMusicLikeDBCleared(Context context) {
        setBooleanPreference(context, KEY_PREF_MUSIC_LIKE_DELETED, true);
    }

    public static void setPersonalDataCollectionCardDismissed(Context context, boolean z) {
        setBooleanPreference(context, KEY_PREF_PERSONAL_DATA_COLLECTION_CARD_DISMISSED, z);
    }

    public static void setPersonalDataCollectionConsented(Context context, int i) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.putInt("pref_key_personal_data_collection_consent", i);
            edit.apply();
            String str = i != 0 ? i != 1 ? GoogleAnalyticsConstants.CustomDimensions.PersonalDataCollectionSetting.NOT_SET : GoogleAnalyticsConstants.CustomDimensions.PersonalDataCollectionSetting.ENABLED : GoogleAnalyticsConstants.CustomDimensions.PersonalDataCollectionSetting.DISABLED;
            FirebaseAnalyticsUtils.handleFirebaseAnalyticsSetup(context, true);
            GoogleAnalyticsProxy.setCustomDimension(context, GoogleAnalyticsConstants.CustomDimensions.PERSONAL_DATA_COLLECTION, GoogleAnalyticsConstants.CustomDimensions.CustomDimensionVersion.addVersionPrefix(GoogleAnalyticsConstants.CustomDimensions.PERSONAL_DATA_COLLECTION, str));
            FirebaseCrashlyticsUtils.handleFirebaseCrashlyticsSetup(context);
        }
    }

    public static void setQuickPlayPlaylistUri(Context context, Uri uri) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putString(KEY_PREF_QUICK_PLAY_SELECTED_PLAYLIST_URI, uri.toString()).apply();
        }
    }

    public static void setQuickPlayType(Context context, String str) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putString(KEY_PREF_QUICK_PLAY_TYPE, str).apply();
        }
    }

    public static void setShowCastConnectChargerDlg(Context context, boolean z, boolean z2) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putBoolean(z2 ? KEY_PREF_SHOW_GOOGLE_CAST_CONNECT_CHARGER_DLG : KEY_PREF_SHOW_DLNA_CAST_CONNECT_CHARGER_DLG, z).apply();
        }
    }

    public static void setSleepTimerValue(Context context, long j) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putLong(KEY_PREF_SLEEPTIMER_VALUE, j).apply();
        }
    }

    public static void setSunsetFilesCleared(Context context) {
        setBooleanPreference(context, KEY_PREF_SUNSET_FILES_DELETED, true);
    }

    public static void setUpdateCardDismissed(Context context, int i) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.putInt(KEY_PREF_UPDATE_CARD_DISMISSED, i);
            edit.apply();
        }
    }

    public static void setUpdateCardFirstSeenReported(Context context, int i) {
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.edit().putInt(KEY_PREF_GAF_UPDATE_CARD_FIRST_SEEN_REPORTED, i).apply();
        }
    }

    public static void setWifiAndMobileDataAccepted(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, false);
        SharedPreferences defaultSharedPreferences = getDefaultSharedPreferences(context);
        if (defaultSharedPreferences != null) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.putBoolean(context.getString(R.string.pref_key_app_permission_wifi_mobile_data), z);
            edit.apply();
        }
    }
}
