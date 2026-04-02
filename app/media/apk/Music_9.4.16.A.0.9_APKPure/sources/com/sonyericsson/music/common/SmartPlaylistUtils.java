package com.sonyericsson.music.common;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.sonyericsson.music.Constants;
import com.sonyericsson.music.R;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class SmartPlaylistUtils {
    static final int MAX_NBR_OF_SMARTPLAYLIST_ITEMS = 50;
    public static final String SMART_PLAYLIST_AUTHORITY = "com.sonymobile.music.smartplaylist";
    static final String[] PLAYED_AND_FAVOURITE_TRACKS_COLUMNS = {"_id", "title", "album", "album_id", "artist", "artist_id", "duration", "audio_id", "_data"};
    static final String[] NEWLY_ADDED_TRACKS_COLUMNS = {"_id", "title", "album", "album_id", "artist", "artist_id", "duration", "_data"};

    /* renamed from: com.sonyericsson.music.common.SmartPlaylistUtils$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType;

        static {
            int[] iArr = new int[SmartPlaylistType.values().length];
            $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType = iArr;
            try {
                iArr[SmartPlaylistType.RECENTLY_PLAYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistType.MOST_PLAYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistType.NEWLY_ADDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistType.FAVOURITES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class SmartPlaylistProperties {
        private final Uri mContainerUri;
        private final int mLimit;
        private final String mOrderBy;
        private final String[] mProjection;
        private final Uri mTracksUri;
        private final String mWhere;
        private final String[] mWhereArgs;

        public SmartPlaylistProperties(Uri uri, String[] strArr, String str, String[] strArr2, String str2, int i, Uri uri2) {
            this.mTracksUri = uri;
            this.mProjection = strArr;
            this.mWhere = str;
            this.mWhereArgs = strArr2;
            this.mOrderBy = str2;
            this.mLimit = i;
            this.mContainerUri = uri2;
        }

        public SmartPlaylistProperties(Uri uri, String[] strArr, String str, String[] strArr2, String str2, Uri uri2) {
            this(uri, strArr, str, strArr2, str2, 0, uri2);
        }

        public Uri getContainerUri() {
            return this.mContainerUri;
        }

        public int getLimit() {
            return this.mLimit;
        }

        public String getOrderBy() {
            if (!hasLimit() || Build.VERSION.SDK_INT >= 29) {
                return this.mOrderBy;
            }
            return this.mOrderBy + " LIMIT " + this.mLimit;
        }

        public String[] getProjection() {
            return this.mProjection;
        }

        public Uri getTracksUri() {
            return this.mTracksUri;
        }

        public String getWhere() {
            return this.mWhere;
        }

        public String[] getWhereArgs() {
            return this.mWhereArgs;
        }

        public boolean hasLimit() {
            return this.mLimit > 0;
        }
    }

    /* loaded from: classes.dex */
    public enum SmartPlaylistType {
        RECENTLY_PLAYED(GoogleAnalyticsConstants.Labels.RECENTLY_PLAYED, R.string.music_recently_played_playlist, R.drawable.music_lib_recently_played_playlist, Constants.MUSIC_RECENTLY_PLAYED_PLAYLIST_NAME, 5, MusicInfoStore.Playlists.PlaylistProviderTypeIndex.SMART_PLAYLIST_TYPE_RECENTLY_PLAYED),
        NEWLY_ADDED("newly_added", R.string.music_playlist_newly_added_txt, R.drawable.music_lib_newly_added_playlist, Constants.MUSIC_NEWLY_ADDED_PLAYLIST_NAME, 6, MusicInfoStore.Playlists.PlaylistProviderTypeIndex.SMART_PLAYLIST_TYPE_NEWLY_ADDED),
        MOST_PLAYED(GoogleAnalyticsConstants.Labels.MOST_PLAYED, R.string.music_playlist_most_played_txt, R.drawable.music_lib_most_played_playlist, Constants.MUSIC_MOST_PLAYED_PLAYLIST_NAME, 7, MusicInfoStore.Playlists.PlaylistProviderTypeIndex.SMART_PLAYLIST_TYPE_MOST_PLAYED),
        FAVOURITES("favorites", R.string.music_playlist_music_favourites, R.drawable.music_lib_playlist_favourites, Constants.MUSIC_FAVOURITES_PLAYLIST_NAME, 4, MusicInfoStore.Playlists.PlaylistProviderTypeIndex.SMART_PLAYLIST_TYPE_FAVORITES);
        
        private static final String SMART_PLAYLIST_URI_COMMON_PART = "content://com.sonymobile.music.smartplaylist/";
        private final int mDefaultArtResourceId;
        private final String mId;
        private final int mMediaPlaybackConstant;
        private final String mMediaProviderName;
        private final int mNameResourceId;
        private final MusicInfoStore.Playlists.PlaylistProviderTypeIndex mProviderType;

        SmartPlaylistType(String str, int i, int i2, String str2, int i3, MusicInfoStore.Playlists.PlaylistProviderTypeIndex playlistProviderTypeIndex) {
            this.mId = str;
            this.mNameResourceId = i;
            this.mDefaultArtResourceId = i2;
            this.mMediaProviderName = str2;
            this.mMediaPlaybackConstant = i3;
            this.mProviderType = playlistProviderTypeIndex;
        }

        public static SmartPlaylistType getSmartPlaylistType(int i) {
            SmartPlaylistType[] values;
            for (SmartPlaylistType smartPlaylistType : values()) {
                if (smartPlaylistType.getProviderTypeId() == i) {
                    return smartPlaylistType;
                }
            }
            return null;
        }

        public static SmartPlaylistType getSmartPlaylistType(Uri uri) {
            SmartPlaylistType[] values;
            for (SmartPlaylistType smartPlaylistType : values()) {
                if (smartPlaylistType.getContainerUri().equals(uri)) {
                    return smartPlaylistType;
                }
            }
            return null;
        }

        public static SmartPlaylistType getSmartPlaylistType(String str) {
            SmartPlaylistType[] values;
            if (str != null) {
                for (SmartPlaylistType smartPlaylistType : values()) {
                    if (str.equals(smartPlaylistType.getMediaProviderName())) {
                        return smartPlaylistType;
                    }
                }
                return null;
            }
            return null;
        }

        public Uri getContainerUri() {
            return Uri.parse(SMART_PLAYLIST_URI_COMMON_PART + this.mId);
        }

        public int getDefaultArtResourceId() {
            return this.mDefaultArtResourceId;
        }

        public String getId() {
            return this.mId;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
            if (r0.equals("favorites") == false) goto L7;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int getMediaBaseID() {
            /*
                r7 = this;
                boolean r0 = com.sonyericsson.music.common.MusicUtils.SUPPORT_SDK_R_API
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                java.lang.String r0 = r7.mId
                r0.hashCode()
                int r2 = r0.hashCode()
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = -1
                switch(r2) {
                    case -1785238953: goto L39;
                    case -1031717522: goto L2e;
                    case 511660490: goto L23;
                    case 1689056015: goto L18;
                    default: goto L16;
                }
            L16:
                r1 = r6
                goto L42
            L18:
                java.lang.String r1 = "most_played"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L21
                goto L16
            L21:
                r1 = r3
                goto L42
            L23:
                java.lang.String r1 = "recently_played"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L2c
                goto L16
            L2c:
                r1 = r4
                goto L42
            L2e:
                java.lang.String r1 = "newly_added"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L37
                goto L16
            L37:
                r1 = r5
                goto L42
            L39:
                java.lang.String r2 = "favorites"
                boolean r0 = r0.equals(r2)
                if (r0 != 0) goto L42
                goto L16
            L42:
                switch(r1) {
                    case 0: goto L62;
                    case 1: goto L60;
                    case 2: goto L63;
                    case 3: goto L5e;
                    default: goto L45;
                }
            L45:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Unexpected value: "
                r1.append(r2)
                java.lang.String r2 = r7.mId
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L5e:
                r3 = r4
                goto L63
            L60:
                r3 = r5
                goto L63
            L62:
                r3 = 4
            L63:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.SmartPlaylistUtils.SmartPlaylistType.getMediaBaseID():int");
        }

        public int getMediaPlaybackConstant() {
            return this.mMediaPlaybackConstant;
        }

        public String getMediaProviderName() {
            return this.mMediaProviderName;
        }

        public int getNameResourceId() {
            return this.mNameResourceId;
        }

        public int getProviderTypeId() {
            return this.mProviderType.getId();
        }
    }

    private SmartPlaylistUtils() {
    }

    public static String getAlbumColumn(SmartPlaylistType smartPlaylistType) {
        isPlaylist(smartPlaylistType);
        return "album";
    }

    public static String getAlbumIdColumn(SmartPlaylistType smartPlaylistType) {
        isPlaylist(smartPlaylistType);
        return "album_id";
    }

    public static String getArtistColumn(SmartPlaylistType smartPlaylistType) {
        isPlaylist(smartPlaylistType);
        return "artist";
    }

    public static String getArtistIdColumn(SmartPlaylistType smartPlaylistType) {
        isPlaylist(smartPlaylistType);
        return "artist_id";
    }

    public static String getDurationColumn(SmartPlaylistType smartPlaylistType) {
        isPlaylist(smartPlaylistType);
        return "duration";
    }

    public static SmartPlaylistProperties getSmartPlaylistProperties(Context context, SmartPlaylistType smartPlaylistType) {
        SmartPlaylistType smartPlaylistType2;
        ContentResolver contentResolver = context.getContentResolver();
        int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[smartPlaylistType.ordinal()];
        if (i == 1) {
            smartPlaylistType2 = SmartPlaylistType.RECENTLY_PLAYED;
        } else if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    return DBUtils.getFavouritesProperties(contentResolver);
                }
                throw new IllegalArgumentException("Unknown SmartPlaylist type " + smartPlaylistType);
            }
            return DBUtils.getNewlyAddedDescProperty(null, -1);
        } else {
            smartPlaylistType2 = SmartPlaylistType.MOST_PLAYED;
        }
        return DBUtils.getPlayedPlaylistDescProperty(contentResolver, null, -1, smartPlaylistType2);
    }

    public static String getTitleColumn(SmartPlaylistType smartPlaylistType) {
        isPlaylist(smartPlaylistType);
        return "title";
    }

    public static String getTrackIdColumn(SmartPlaylistType smartPlaylistType) {
        return isPlaylist(smartPlaylistType) ? "audio_id" : "_id";
    }

    private static boolean isPlaylist(SmartPlaylistType smartPlaylistType) {
        return smartPlaylistType == SmartPlaylistType.MOST_PLAYED || smartPlaylistType == SmartPlaylistType.RECENTLY_PLAYED || smartPlaylistType == SmartPlaylistType.FAVOURITES;
    }
}
