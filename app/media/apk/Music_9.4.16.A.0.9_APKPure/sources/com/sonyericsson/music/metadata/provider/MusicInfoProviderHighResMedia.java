package com.sonyericsson.music.metadata.provider;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.sonyericsson.music.common.AudioMimeTypes;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.ServiceProcessPreferenceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MusicInfoProviderHighResMedia {
    private static final int MAX_NBR_SQL_VARIABLES = 50;
    static final String WHERE_SOURCE_AND_TYPE = "source = ? AND type = ?";

    /* loaded from: classes.dex */
    static class HighResMediaInternalColums extends MusicInfoStore.HighResMedia.Columns {
        public static final String IS_AVAILABLE = "is_available";
        public static final String IS_HIGH_RES = "is_high_res";

        HighResMediaInternalColums() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class TrackInfo {
        final String albumId;
        final String dataPath;
        final int dateAdded;
        final String id;
        final String mimeType;
        final String title;

        TrackInfo(String str, String str2, String str3, String str4, String str5, int i) {
            this.id = str;
            this.title = str2;
            this.albumId = str3;
            this.mimeType = str4;
            this.dataPath = str5;
            this.dateAdded = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class VerifiedMedia {
        final List<String> hiResAlbums;
        final Map<String, TrackInfo> tracksToBeParsed;
        final List<String> tracksToBeRemovedFromMusicInfo;
        final List<String> tracksUnavailableInMediaStore;

        VerifiedMedia(Map<String, TrackInfo> map, List<String> list, List<String> list2, List<String> list3) {
            this.tracksToBeParsed = map;
            this.tracksToBeRemovedFromMusicInfo = list;
            this.tracksUnavailableInMediaStore = list2;
            this.hiResAlbums = list3;
        }
    }

    private MusicInfoProviderHighResMedia() {
    }

    private static String addSelection(String str, String str2) throws IllegalArgumentException {
        String str3 = str2 + DBUtils.WHERE_QUESTION;
        if (str != null) {
            if (str.contains(str2)) {
                throw new IllegalArgumentException();
            }
            return str + " AND " + str3;
        }
        return str3;
    }

    private static String[] addSelectionArg(String[] strArr, String str) {
        String[] strArr2 = {str};
        if (strArr == null || strArr.length <= 0) {
            return strArr2;
        }
        String[] strArr3 = new String[strArr.length + 1];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        strArr3[strArr.length] = strArr2[0];
        return strArr3;
    }

    private static Map<String, TrackInfo> convertTracksCursorToMap(Cursor cursor) {
        Cursor cursor2 = cursor;
        HashMap hashMap = new HashMap();
        try {
            int columnIndex = cursor2.getColumnIndex("_id");
            int columnIndex2 = cursor2.getColumnIndex("title");
            int columnIndex3 = cursor2.getColumnIndex("album_id");
            int columnIndex4 = cursor2.getColumnIndex("mime_type");
            int columnIndex5 = cursor2.getColumnIndex("_data");
            int columnIndex6 = cursor2.getColumnIndex(MusicInfoStore.HighResMedia.Columns.DATE_ADDED);
            while (cursor.moveToNext()) {
                String valueOf = String.valueOf(cursor2.getInt(columnIndex));
                String string = cursor2.getString(columnIndex2);
                String valueOf2 = String.valueOf(cursor2.getLong(columnIndex3));
                String string2 = cursor2.getString(columnIndex4);
                String string3 = cursor2.getString(columnIndex5);
                hashMap.put(string3, new TrackInfo(valueOf, string, valueOf2, string2, string3, cursor2.getInt(columnIndex6)));
                cursor2 = cursor;
            }
        } catch (Exception unused) {
        }
        return hashMap;
    }

    private static ContentValues createAlbumContentValues(MusicInfoStore.HighResMedia.Source source, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("source", Integer.valueOf(source.getId()));
        contentValues.put("type", Integer.valueOf(MusicInfoStore.HighResMedia.Type.ALBUM.getId()));
        contentValues.put(MusicInfoStore.HighResMedia.Columns.SOURCE_ID, str);
        contentValues.put("path", GoogleAnalyticsConstants.EMPTY_LABEL);
        contentValues.put(MusicInfoStore.HighResMedia.Columns.DATE_ADDED, (Integer) 0);
        contentValues.put("is_high_res", (Integer) 1);
        return contentValues;
    }

    private static ContentValues createTrackContentValues(MusicInfoStore.HighResMedia.Source source, TrackInfo trackInfo, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("source", Integer.valueOf(source.getId()));
        contentValues.put("type", Integer.valueOf(MusicInfoStore.HighResMedia.Type.TRACK.getId()));
        contentValues.put(MusicInfoStore.HighResMedia.Columns.SOURCE_ID, String.valueOf(trackInfo.id));
        contentValues.put("path", trackInfo.dataPath);
        contentValues.put(MusicInfoStore.HighResMedia.Columns.DATE_ADDED, Integer.valueOf(trackInfo.dateAdded));
        contentValues.put("is_high_res", Integer.valueOf(z ? 1 : 0));
        return contentValues;
    }

    static Pair createWhereAndWhereArgs(List<String> list) {
        if (list != null) {
            int size = list.size();
            list.add(0, String.valueOf(MusicInfoStore.HighResMedia.Source.MEDIA_STORE.getId()));
            list.add(1, String.valueOf(MusicInfoStore.HighResMedia.Type.TRACK.getId()));
            String[] strArr = (String[]) list.toArray(new String[size + 2]);
            StringBuilder sb = new StringBuilder();
            sb.append("source = ? AND type = ? AND ");
            sb.append("source_id IN (");
            for (int i = 0; i < size - 1; i++) {
                sb.append("?,");
            }
            sb.append("?)");
            return new Pair(sb.toString(), strArr);
        }
        return null;
    }

    static int delete(Context context, MusicInfoDatabaseHelper musicInfoDatabaseHelper, String str, String[] strArr) {
        int delete = musicInfoDatabaseHelper.getWritableDatabase().delete("high_res_media", str, strArr);
        if (delete > 0) {
            context.getContentResolver().notifyChange(MusicInfoStore.HighResMedia.getContentUri(), null);
        }
        return delete;
    }

    static long insert(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        return sQLiteDatabase.insert("high_res_media", null, contentValues);
    }

    private static boolean isHighResMimeType(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        for (String str2 : AudioMimeTypes.NON_HIGH_RES_MIME_TYPES) {
            if (str2.equals(lowerCase)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isSameTrack(TrackInfo trackInfo, String str, String str2, int i) {
        return trackInfo != null && trackInfo.id.equals(str) && trackInfo.dataPath.equals(str2) && trackInfo.dateAdded == i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor query(Context context, MusicInfoDatabaseHelper musicInfoDatabaseHelper, Uri uri, String[] strArr, String str, String[] strArr2, String str2, boolean z, boolean z2) {
        String addSelection;
        String[] addSelectionArg;
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("high_res_media");
        String[] allColumns = strArr == null ? MusicInfoStore.HighResMedia.getAllColumns() : strArr;
        if (z2) {
            try {
                addSelection = addSelection(str, "is_high_res");
                addSelectionArg = addSelectionArg(strArr2, "1");
            } catch (IllegalArgumentException unused) {
                throw new IllegalArgumentException("Having IS_HIGH_RES column in selection string is not allowed when onlyHighRes param is true");
            }
        } else {
            addSelection = str;
            addSelectionArg = strArr2;
        }
        try {
            Cursor query = sQLiteQueryBuilder.query(musicInfoDatabaseHelper.getReadableDatabase(), allColumns, addSelection(addSelection, "is_available"), addSelectionArg(addSelectionArg, "1"), null, null, str2);
            if (z && query != null) {
                query.setNotificationUri(context.getContentResolver(), uri);
            }
            return query;
        } catch (IllegalArgumentException unused2) {
            throw new IllegalArgumentException("Having IS_AVAILABLE column in selection is not allowed. This is an internal column.");
        }
    }

    static List<List<String>> splitListIntoSublists(List<String> list, int i) {
        int size;
        ArrayList arrayList = new ArrayList();
        if (list != null && (size = list.size()) > 0) {
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + i;
                arrayList.add(list.subList(i2, Math.min(i3, size)));
                i2 = i3;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x014f A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0136 A[Catch: all -> 0x0098, TryCatch #2 {all -> 0x0098, blocks: (B:13:0x005b, B:14:0x007c, B:16:0x0082, B:18:0x008e, B:21:0x009c, B:22:0x00a4, B:24:0x00aa, B:26:0x00b9, B:27:0x00c5, B:29:0x00c9, B:32:0x00dd, B:42:0x010a, B:55:0x012b, B:57:0x0136, B:59:0x013e, B:46:0x0118, B:51:0x0121, B:50:0x011e, B:63:0x0153, B:65:0x0159, B:66:0x0160, B:99:0x0229, B:67:0x0167, B:69:0x016d, B:71:0x0173, B:98:0x0226, B:76:0x017d, B:78:0x01a6, B:80:0x01b3, B:82:0x01c6, B:83:0x01d3, B:84:0x01d8, B:85:0x01e4, B:87:0x01ec, B:89:0x01fa, B:90:0x01fd, B:91:0x0201, B:93:0x0207, B:95:0x0215, B:97:0x021a), top: B:121:0x005b, inners: #0, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void sync(android.content.Context r22, com.sonyericsson.music.metadata.provider.MusicInfoDatabaseHelper r23) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.provider.MusicInfoProviderHighResMedia.sync(android.content.Context, com.sonyericsson.music.metadata.provider.MusicInfoDatabaseHelper):void");
    }

    static long update(SQLiteDatabase sQLiteDatabase, ContentValues contentValues, String str, String[] strArr) {
        return sQLiteDatabase.update("high_res_media", contentValues, str, strArr);
    }

    private static long updateTracksAvailability(SQLiteDatabase sQLiteDatabase, List<String> list) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_available", (Integer) 1);
        long update = update(sQLiteDatabase, contentValues, WHERE_SOURCE_AND_TYPE, new String[]{String.valueOf(MusicInfoStore.HighResMedia.Source.MEDIA_STORE.getId()), String.valueOf(MusicInfoStore.HighResMedia.Type.TRACK.getId())});
        if (list != null && !list.isEmpty()) {
            contentValues.put("is_available", (Integer) 0);
            List<List<String>> splitListIntoSublists = splitListIntoSublists(list, 50);
            int size = splitListIntoSublists.size();
            for (int i = 0; i < size; i++) {
                Pair createWhereAndWhereArgs = createWhereAndWhereArgs(new ArrayList(splitListIntoSublists.get(i)));
                if (createWhereAndWhereArgs != null) {
                    update += update(sQLiteDatabase, contentValues, (String) createWhereAndWhereArgs.first, (String[]) createWhereAndWhereArgs.second);
                }
            }
        }
        return update;
    }

    private static VerifiedMedia verifyDatabaseAgainstMediaStore(Context context, MusicInfoDatabaseHelper musicInfoDatabaseHelper, Cursor cursor) {
        if (Build.VERSION.SDK_INT == 30 && !ServiceProcessPreferenceUtils.isClearHighResMediaTable(context)) {
            musicInfoDatabaseHelper.getWritableDatabase().delete("high_res_media", null, null);
            ServiceProcessPreferenceUtils.setClearHighResMediaTable(context, true);
        }
        Map<String, TrackInfo> convertTracksCursorToMap = convertTracksCursorToMap(cursor);
        Cursor query = query(context, musicInfoDatabaseHelper, null, new String[]{MusicInfoStore.HighResMedia.Columns.SOURCE_ID, "path", MusicInfoStore.HighResMedia.Columns.DATE_ADDED, "is_high_res"}, WHERE_SOURCE_AND_TYPE, new String[]{String.valueOf(MusicInfoStore.HighResMedia.Source.MEDIA_STORE.getId()), String.valueOf(MusicInfoStore.HighResMedia.Type.TRACK.getId())}, null, false, false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        if (query != null) {
            try {
                int columnIndex = query.getColumnIndex(MusicInfoStore.HighResMedia.Columns.SOURCE_ID);
                int columnIndex2 = query.getColumnIndex("path");
                int columnIndex3 = query.getColumnIndex(MusicInfoStore.HighResMedia.Columns.DATE_ADDED);
                int columnIndex4 = query.getColumnIndex("is_high_res");
                while (query.moveToNext()) {
                    String string = query.getString(columnIndex);
                    String string2 = query.getString(columnIndex2);
                    int i = query.getInt(columnIndex3);
                    boolean z = query.getInt(columnIndex4) == 1;
                    TrackInfo trackInfo = convertTracksCursorToMap.get(string2);
                    if (trackInfo == null) {
                        arrayList2.add(string);
                    } else if (isSameTrack(trackInfo, string, string2, i)) {
                        convertTracksCursorToMap.remove(string2);
                        if (z) {
                            hashSet.add(trackInfo.albumId);
                        }
                    } else {
                        arrayList.add(string);
                    }
                }
                query.close();
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        return new VerifiedMedia(convertTracksCursorToMap, arrayList, arrayList2, new ArrayList(hashSet));
    }
}
