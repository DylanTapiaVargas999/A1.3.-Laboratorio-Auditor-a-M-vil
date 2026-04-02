package com.sonyericsson.music.metadata.provider;

import android.net.Uri;
import android.text.TextUtils;
import com.sonyericsson.music.Constants;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
/* loaded from: classes.dex */
public class FilterQueryParams {
    private static final String DELIMITER = ",";
    static final String[] MEDIASTORE_WHERE_ARGS_MYPLAYLISTS = {Constants.MOST_PLAYED_PLAYLIST_NAME, Constants.RECENTLY_PLAYED_PLAYLIST_NAME, Constants.FAVOURITES_PLAYLIST_NAME, Constants.MUSIC_MOST_PLAYED_PLAYLIST_NAME, Constants.MUSIC_RECENTLY_PLAYED_PLAYLIST_NAME, Constants.MUSIC_NEWLY_ADDED_PLAYLIST_NAME, Constants.MUSIC_FAVOURITES_PLAYLIST_NAME};
    static final String[] MEDIASTORE_WHERE_ARGS_MY_EDITABLE_PLAYLISTS;
    static final String[] MEDIASTORE_WHERE_ARGS_MY_EDITABLE_PLAYLISTS_FROM_R;
    static final String MEDIASTORE_WHERE_MYPLAYLISTS = "name NOT IN (?,?,?,?,?,?,?) ";
    static final String MEDIASTORE_WHERE_MY_EDITABLE_PLAYLISTS = "name NOT IN (?,?,?,?,?,?,?)  AND _data NOT NULL AND _data LIKE ?";
    static final String[] MUSICINFOSTORE_WHERE_ARGS_MYPLAYLISTS;
    static final String[] MUSICINFOSTORE_WHERE_ARGS_MY_EDITABLE_PLAYLISTS;
    static final String[] MUSICINFOSTORE_WHERE_ARGS_MY_EDITABLE_PLAYLISTS_FROM_R;
    static final String MUSICINFOSTORE_WHERE_MYPLAYLISTS = "smart_playlist_type = ?";
    static final String MUSICINFOSTORE_WHERE_MY_EDITABLE_PLAYLISTS = "smart_playlist_type = ? AND path NOT NULL AND path LIKE ?";
    static final String MUSICINFOSTORE_WHERE_MY_EDITABLE_PLAYLISTS_FROM_R = "smart_playlist_type = ? AND path NOT NULL AND path LIKE ?  OR smart_playlist_type = ? AND path NOT NULL AND path LIKE ?";

    /* renamed from: com.sonyericsson.music.metadata.provider.FilterQueryParams$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter;

        static {
            int[] iArr = new int[Filter.values().length];
            $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter = iArr;
            try {
                iArr[Filter.FILTER_PLAYLIST_IDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_AUDIO_IDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_MEMBER_IDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_MEMBER_EXCLUDE_IDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_PLAYLIST_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_EXCLUDE_NAME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_MEDIASTORE_IDS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_DATE_ADDED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_DATE_MODIFIED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_PATH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_PLAYLIST_TYPE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_PLAYLIST_SET.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_IS_HIDDEN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_PLAYLIST_NAME_LIKE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$provider$FilterQueryParams$Filter[Filter.FILTER_IS_MUSIC.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum Filter {
        FILTER_PLAYLIST_IDS("playlist_ids", "_id", "_id", true),
        FILTER_AUDIO_IDS("audio_ids", null, "audio_id", true),
        FILTER_MEMBER_IDS("member_ids", null, "_id", true),
        FILTER_MEMBER_EXCLUDE_IDS("exclude_audio_ids", null, "_id", false),
        FILTER_IS_MUSIC("is_music", null, "is_music", false),
        FILTER_PLAYLIST_NAME("name", "name", "name", true),
        FILTER_EXCLUDE_NAME("exclude_name", "name", "name", false),
        FILTER_PLAYLIST_SET("playlist_set", null, null, true),
        FILTER_PLAYLIST_TYPE(PlaylistArtStore.Columns.TYPE, "smart_playlist_type", null, true),
        FILTER_IS_HIDDEN("is_hidden", "is_hidden", null, true),
        FILTER_PATH("path", "path", "_data", true),
        FILTER_MEDIASTORE_IDS("mediastore_id", "mediastore_id", "_id", true),
        FILTER_PLAYLIST_NAME_LIKE("name_like", "name", "name", true),
        FILTER_DATE_ADDED(MusicInfoStore.HighResMedia.Columns.DATE_ADDED, "date_created", MusicInfoStore.HighResMedia.Columns.DATE_ADDED, true),
        FILTER_DATE_MODIFIED("date_modified", "date_updated", "date_modified", true);
        
        private final boolean mIsInclusive;
        private final String mMediaStoreColumnName;
        private final String mMusicInfoColumnName;
        private final String mParam;

        Filter(String str, String str2, String str3, boolean z) {
            this.mParam = str;
            this.mMusicInfoColumnName = str2;
            this.mMediaStoreColumnName = str3;
            this.mIsInclusive = z;
        }

        public static Filter getFilterType(String str) {
            Filter[] values;
            for (Filter filter : values()) {
                if (filter.getParameter().equals(str)) {
                    return filter;
                }
            }
            return null;
        }

        public String getMediaStoreColumnName() {
            return this.mMediaStoreColumnName;
        }

        public String getMusicInfoColumnName() {
            return this.mMusicInfoColumnName;
        }

        public String getParameter() {
            return this.mParam;
        }

        boolean isInclusive() {
            return this.mIsInclusive;
        }
    }

    /* loaded from: classes.dex */
    public enum PlaylistSet {
        PLAYLIST_TYPE_EDITABLE_ONLY("editable"),
        PLAYLIST_TYPE_ALL_NOT_SMART("not_smart");
        
        private String mParam;

        PlaylistSet(String str) {
            this.mParam = str;
        }

        public String getParameter() {
            return this.mParam;
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        String str = Constants.USER_CREATED_PLAYLIST_DATA_PATH;
        sb.append(str);
        sb.append("%");
        MEDIASTORE_WHERE_ARGS_MY_EDITABLE_PLAYLISTS = new String[]{Constants.MOST_PLAYED_PLAYLIST_NAME, Constants.RECENTLY_PLAYED_PLAYLIST_NAME, Constants.FAVOURITES_PLAYLIST_NAME, Constants.MUSIC_MOST_PLAYED_PLAYLIST_NAME, Constants.MUSIC_RECENTLY_PLAYED_PLAYLIST_NAME, Constants.MUSIC_NEWLY_ADDED_PLAYLIST_NAME, Constants.MUSIC_FAVOURITES_PLAYLIST_NAME, sb.toString()};
        StringBuilder sb2 = new StringBuilder();
        String str2 = Constants.USER_CREATED_PLAYLIST_DATA_PATH_FROM_R;
        sb2.append(str2);
        sb2.append("%.m3u");
        MEDIASTORE_WHERE_ARGS_MY_EDITABLE_PLAYLISTS_FROM_R = new String[]{Constants.MOST_PLAYED_PLAYLIST_NAME, Constants.RECENTLY_PLAYED_PLAYLIST_NAME, Constants.FAVOURITES_PLAYLIST_NAME, Constants.MUSIC_MOST_PLAYED_PLAYLIST_NAME, Constants.MUSIC_RECENTLY_PLAYED_PLAYLIST_NAME, Constants.MUSIC_NEWLY_ADDED_PLAYLIST_NAME, Constants.MUSIC_FAVOURITES_PLAYLIST_NAME, sb2.toString()};
        MusicInfoStore.Playlists.PlaylistProviderTypeIndex playlistProviderTypeIndex = MusicInfoStore.Playlists.PlaylistProviderTypeIndex.SMART_PLAYLIST_TYPE_NONE;
        MUSICINFOSTORE_WHERE_ARGS_MYPLAYLISTS = new String[]{String.valueOf(playlistProviderTypeIndex.getId())};
        MUSICINFOSTORE_WHERE_ARGS_MY_EDITABLE_PLAYLISTS = new String[]{String.valueOf(playlistProviderTypeIndex.getId()), str + "%"};
        MUSICINFOSTORE_WHERE_ARGS_MY_EDITABLE_PLAYLISTS_FROM_R = new String[]{String.valueOf(playlistProviderTypeIndex.getId()), str + "%", String.valueOf(playlistProviderTypeIndex.getId()), str2 + "%.m3u"};
    }

    private static void addLike(StringBuilder sb, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(" AND ");
        }
        sb.append(str + " LIKE ?");
    }

    private static void addNot(StringBuilder sb, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(" AND ");
        }
        sb.append(str + " <> ?");
    }

    private static void addNotNull(StringBuilder sb, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(" AND ");
        }
        sb.append(str + " NOT NULL");
    }

    private static void addRawStatement(StringBuilder sb, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(" AND ");
        }
        sb.append(str);
    }

    private static void addToWhereString(StringBuilder sb, String str, int i, boolean z) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(" AND ");
        }
        if (i == 1) {
            str2 = str + DBUtils.WHERE_QUESTION;
        } else if (i <= 1) {
            return;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(z ? " IN " : " NOT IN ");
            sb2.append("(");
            sb.append(sb2.toString());
            for (int i2 = 0; i2 < i - 1; i2++) {
                sb.append("?,");
            }
            str2 = "?)";
        }
        sb.append(str2);
    }

    public static Uri appendParams(Uri uri, Filter filter, String[] strArr) {
        Uri.Builder buildUpon = uri.buildUpon();
        String concatParamsValue = concatParamsValue(strArr);
        if (concatParamsValue.length() > 0) {
            buildUpon.appendQueryParameter(filter.getParameter(), concatParamsValue);
        }
        return buildUpon.build();
    }

    public static String concatParamsValue(String[] strArr) {
        if (strArr != null) {
            return strArr.length == 1 ? strArr[0] : TextUtils.join(DELIMITER, strArr);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0015, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<java.lang.String, java.lang.String[]> getMediastoreWhereParams(android.net.Uri r10) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.provider.FilterQueryParams.getMediastoreWhereParams(android.net.Uri):android.util.Pair");
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0016, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<java.lang.String, java.lang.String[]> getMusicInfoWhereParams(android.net.Uri r15) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.provider.FilterQueryParams.getMusicInfoWhereParams(android.net.Uri):android.util.Pair");
    }

    public static String[] getParamsValue(Uri uri, Filter filter) {
        String queryParameter;
        if (uri == null || filter == null || (queryParameter = uri.getQueryParameter(filter.getParameter())) == null) {
            return null;
        }
        return queryParameter.split(DELIMITER);
    }
}
