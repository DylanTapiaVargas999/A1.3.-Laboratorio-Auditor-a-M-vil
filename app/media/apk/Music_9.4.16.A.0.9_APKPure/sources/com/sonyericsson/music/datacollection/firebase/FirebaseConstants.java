package com.sonyericsson.music.datacollection.firebase;
/* loaded from: classes.dex */
public final class FirebaseConstants {

    /* loaded from: classes.dex */
    public static class EventParams {
        public static final String LANDINGPAGE_CONTENT = "content";
        public static final String PLAY_CONTENT_TYPE = "content_type";
        public static final String PLAY_ROUTE_TO_TRACK = "route_to_track";

        private EventParams() {
        }
    }

    /* loaded from: classes.dex */
    public static class Events {
        public static final String CONNECT_CAST = "connect_cast";
        public static final String CONNECT_DLNA = "connect_dlna";
        public static final String CONNECT_LIVE_AUDIO = "connect_live_audio";
        public static final String DRIVE_CARD_DISMISS = "drive_card_dismiss";
        public static final String DRIVE_CARD_FIRST_SEEN = "drive_card_first_seen";
        public static final String DRIVE_CARD_GOT_IT = "drive_card_got_it";
        public static final String DRIVE_CARD_SHOW_ME = "drive_card_show_me";
        public static final String DRIVE_DOWNLOAD = "drive_download";
        public static final String DRIVE_LOCAL_PLAY = "drive_local_play";
        public static final String DRIVE_REMOTE_PLAY = "drive_remote_play";
        public static final String EMPTY_CARD_DISMISS = "empty_card_dismiss";
        public static final String EMPTY_CARD_FIRST_SEEN = "empty_card_first_seen";
        public static final String EMPTY_CARD_GOT_IT = "empty_card_got_it";
        public static final String EMPTY_CARD_LEARN_HOW = "empty_card_learn_how";
        public static final String LANDINGPAGE_PLAY = "landingpage_play";
        public static final String MORA_CHARTS = "mora_charts";
        public static final String MORA_NEW_RELEASES = "mora_new_releases";
        public static final String PLAYER_ADD_TO_PLAYLIST = "player_add_to_playlist";
        public static final String PLAYER_CLOSE = "player_close";
        public static final String PLAYER_OPEN = "player_open";
        public static final String PLAYER_SHUFFLE_ON = "player_shuffle_on";
        public static final String PLAY_TRACK = "play_track";
        public static final String QUICK_PLAY = "quick_play";
        public static final String SERVICE_PLAY = "service_play";
        public static final String UPDATE_CARD_DISMISS = "update_card_dismiss";
        public static final String UPDATE_CARD_FIRST_SEEN = "update_card_first_seen";
        public static final String UPDATE_CARD_NOT_NOW = "update_card_not_now";
        public static final String UPDATE_CARD_UPDATE = "update_card_update";

        private Events() {
        }
    }

    /* loaded from: classes.dex */
    public static class PrivateMacros {
        public static final String FIREBASE_CRASHLYTICS_DISABLER = "firebaseCrashlyticsDisabler";
        public static final String GAF_DISABLER = "gafDisabler";
        public static final String GOOGLE_DRIVE_DISABLER = "googleDriveDisabler";
        public static final String LATEST_AVAILABLE_VERSION_CODE = "latestAvailableVersionCode";
        public static final String MORA_DISABLER = "moraDisabler";

        private PrivateMacros() {
        }
    }

    /* loaded from: classes.dex */
    public static class UserProperties {
        public static final String DEVICE_BUILD_ID = "deviceBuildId";
        public static final String DEVICE_BUILD_TYPE = "deviceBuildType";
        public static final String DRIVE_USAGE = "music_driveUsage";
        public static final String HIRES_TRACK_COUNT = "music_hiresTrackCount";
        public static final String LOCAL_TRACK_COUNT = "music_localTrackCount";
        public static final String PLAYLIST_COUNT = "music_playlistCount";
        public static final String PLAY_TIME = "music_playTime";
        public static final String QUICK_PLAY_SETTING = "music_quickPlaySetting";
        public static final String REPEAT_MODE = "music_repeatMode";
        public static final String SHARE_PERSONAL_DATA = "music_sharePersonalData";
        public static final String THEME_SETTING = "music_themeSetting";

        private UserProperties() {
        }
    }

    private FirebaseConstants() {
    }
}
