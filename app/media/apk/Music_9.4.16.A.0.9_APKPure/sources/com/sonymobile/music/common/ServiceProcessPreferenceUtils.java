package com.sonymobile.music.common;

import android.content.Context;
import android.content.SharedPreferences;
/* loaded from: classes.dex */
public final class ServiceProcessPreferenceUtils {
    private static final String KEY_CTA_READ_AUDIO_ALLOWED = "pref_key_cta_read_audio_allowed_for_service";
    private static final String KEY_PREF_CLEAR_AUDIO_ENABLED = "key_pref_clear_audio_enabled";
    public static final String KEY_PREF_CLEAR_HIGH_RES_MEDIA_TABLE = "key_pref_clear_high_res_media_table";
    public static final String KEY_PREF_IS_LEGACY_MEDIA_DATA_COPY_COMPLETED = "pref_legacy_media_data_copy_completed";
    public static final String KEY_PREF_IS_WIFI_AND_MOBILE_DATA_ACCEPTED = "pref_wifi_and_mobile_data_accepted";
    private static final String KEY_PREF_MEDIA_STORE_GENERATION_CODE = "pref_media_store_generation_code";
    private static final String KEY_PREF_MEDIA_STORE_VERSION_CODE = "pref_media_store_version_code";
    public static final String KEY_PREF_PERSONAL_DATA_COLLECTION_CONSENT = "pref_key_personal_data_collection_consent";
    public static final String KEY_PREF_PLAY_DATA_REPORT_TIME = "pref_key_play_data_report_time";
    private static final String KEY_PREF_SHOW_SYNC_USER_NOTICE_DIALOG = "pref_show_sync_user_notice_dialog";
    public static final String KEY_PREF_USER_DATA_REPORT_TIME = "pref_key_user_data_report_time";
    private static final String SERVICE_SHARED_PREFS = "service_process_prefs";

    /* loaded from: classes.dex */
    public enum WifiAndMobileDataAccepted {
        NOT_SET,
        ACCEPTED,
        DECLINED
    }

    private ServiceProcessPreferenceUtils() {
    }

    public static long getGenerationCode(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            return serviceSharedPreferences.getLong(KEY_PREF_MEDIA_STORE_GENERATION_CODE, 0L);
        }
        return 0L;
    }

    public static String getMediaVersionCode(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            return serviceSharedPreferences.getString(KEY_PREF_MEDIA_STORE_VERSION_CODE, null);
        }
        return null;
    }

    private static SharedPreferences getServiceSharedPreferences(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        return context.getSharedPreferences(SERVICE_SHARED_PREFS, 0);
    }

    public static long getUserDataReportTime(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            return serviceSharedPreferences.getLong(KEY_PREF_USER_DATA_REPORT_TIME, 0L);
        }
        return 0L;
    }

    public static boolean isAllowReadAudio(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            return serviceSharedPreferences.getBoolean(KEY_CTA_READ_AUDIO_ALLOWED, false);
        }
        return false;
    }

    public static boolean isClearAudioPlusEnabled(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            return serviceSharedPreferences.getBoolean(KEY_PREF_CLEAR_AUDIO_ENABLED, false);
        }
        return false;
    }

    public static boolean isClearHighResMediaTable(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            return serviceSharedPreferences.getBoolean(KEY_PREF_CLEAR_HIGH_RES_MEDIA_TABLE, false);
        }
        return false;
    }

    public static boolean isLegacyDataCopyCompleted(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            return serviceSharedPreferences.getBoolean(KEY_PREF_IS_LEGACY_MEDIA_DATA_COPY_COMPLETED, false);
        }
        return false;
    }

    public static boolean isPersonalDataCollectionConsented(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            return serviceSharedPreferences.getBoolean("pref_key_personal_data_collection_consent", false);
        }
        return false;
    }

    public static WifiAndMobileDataAccepted isWifiAndMobileDataAccepted(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null && serviceSharedPreferences.contains(KEY_PREF_IS_WIFI_AND_MOBILE_DATA_ACCEPTED)) {
            return serviceSharedPreferences.getBoolean(KEY_PREF_IS_WIFI_AND_MOBILE_DATA_ACCEPTED, true) ? WifiAndMobileDataAccepted.ACCEPTED : WifiAndMobileDataAccepted.DECLINED;
        }
        return WifiAndMobileDataAccepted.NOT_SET;
    }

    public static void setAllowReadAudio(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            serviceSharedPreferences.edit().putBoolean(KEY_CTA_READ_AUDIO_ALLOWED, z).apply();
        }
    }

    public static void setClearAudioPlusEnabled(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            serviceSharedPreferences.edit().putBoolean(KEY_PREF_CLEAR_AUDIO_ENABLED, z).apply();
        }
    }

    public static void setClearHighResMediaTable(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            serviceSharedPreferences.edit().putBoolean(KEY_PREF_CLEAR_HIGH_RES_MEDIA_TABLE, z).apply();
        }
    }

    public static void setGenerationCode(Context context, long j) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            SharedPreferences.Editor edit = serviceSharedPreferences.edit();
            edit.putLong(KEY_PREF_MEDIA_STORE_GENERATION_CODE, j);
            edit.apply();
        }
    }

    public static void setLegacyDataCopyCompleted(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            SharedPreferences.Editor edit = serviceSharedPreferences.edit();
            edit.putBoolean(KEY_PREF_IS_LEGACY_MEDIA_DATA_COPY_COMPLETED, z);
            edit.apply();
        }
    }

    public static void setMediaVersionCode(Context context, String str) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            SharedPreferences.Editor edit = serviceSharedPreferences.edit();
            edit.putString(KEY_PREF_MEDIA_STORE_VERSION_CODE, str);
            edit.apply();
        }
    }

    public static void setPersonalDataCollectionConsented(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            serviceSharedPreferences.edit().putBoolean("pref_key_personal_data_collection_consent", z).apply();
        }
    }

    public static void setShowSyncUserNoticeDialog(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            SharedPreferences.Editor edit = serviceSharedPreferences.edit();
            edit.putBoolean(KEY_PREF_SHOW_SYNC_USER_NOTICE_DIALOG, z);
            edit.apply();
        }
    }

    public static void setUserDataReportTime(Context context, long j) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            SharedPreferences.Editor edit = serviceSharedPreferences.edit();
            edit.putLong(KEY_PREF_USER_DATA_REPORT_TIME, j);
            edit.apply();
        }
    }

    public static void setWifiAndMobileDataAccepted(Context context, boolean z) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            SharedPreferences.Editor edit = serviceSharedPreferences.edit();
            edit.putBoolean(KEY_PREF_IS_WIFI_AND_MOBILE_DATA_ACCEPTED, z);
            edit.apply();
        }
    }

    public static boolean shouldShowSyncUserNoticeDialog(Context context) {
        ProcessUtils.validateCorrectProcessUsage(context, true);
        SharedPreferences serviceSharedPreferences = getServiceSharedPreferences(context);
        if (serviceSharedPreferences != null) {
            return serviceSharedPreferences.getBoolean(KEY_PREF_SHOW_SYNC_USER_NOTICE_DIALOG, false);
        }
        return false;
    }
}
