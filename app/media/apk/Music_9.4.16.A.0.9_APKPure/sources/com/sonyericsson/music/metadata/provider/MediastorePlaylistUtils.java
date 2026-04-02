package com.sonyericsson.music.metadata.provider;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.util.Log;
import com.sonyericsson.music.Constants;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.MediaStoreUriMatcher;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.metadata.cloud.db.AccountTable;
import com.sonyericsson.music.metadata.provider.FilterQueryParams;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public class MediastorePlaylistUtils {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.metadata.provider.MediastorePlaylistUtils$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType;

        static {
            int[] iArr = new int[SmartPlaylistUtils.SmartPlaylistType.values().length];
            $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType = iArr;
            try {
                iArr[SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.FAVOURITES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class MediaStorePlaylistCreatedData {
        int mDateCreated;
        int mDateModified;
        int mId;
        String mPath;

        MediaStorePlaylistCreatedData(int i, String str, int i2, int i3) {
            this.mPath = str;
            this.mId = i;
            this.mDateCreated = i2;
            this.mDateModified = i3;
        }
    }

    private MediastorePlaylistUtils() {
    }

    public static Uri convertMediaStorePlaylistUriToMusicInfoPlaylistUri(ContentResolver contentResolver, Uri uri) {
        Object[] objArr;
        int i;
        Uri uri2 = null;
        uri2 = null;
        uri2 = null;
        Cursor cursor = null;
        uri2 = null;
        uri2 = null;
        uri2 = null;
        if (contentResolver != null && uri != null && DBUtils.isMediaStoreUri(uri)) {
            int uriType = MediaStoreUriMatcher.getUriType(uri);
            if (uriType == 4) {
                i = Integer.parseInt(uri.getLastPathSegment());
                objArr = null;
            } else if (uriType == 5) {
                i = (int) DBUtils.parseMembersContainerId(uri.toString());
                objArr = 1;
            } else {
                objArr = null;
                i = -1;
            }
            if (i != -1) {
                try {
                    Cursor query = contentResolver.query(MusicInfoStore.Playlists.getContentUri().buildUpon().appendQueryParameter(FilterQueryParams.Filter.FILTER_MEDIASTORE_IDS.getParameter(), String.valueOf(i)).build(), new String[]{"_id"}, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                int i2 = query.getInt(query.getColumnIndex("_id"));
                                uri2 = objArr != null ? MusicInfoStore.Playlists.Members.getContentUri(i2) : MusicInfoStore.Playlists.getContentUri(i2);
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = query;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    if (query != null) {
                        query.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return uri2;
    }

    public static Uri convertMusicInfoPlaylistUriToMediaStorePlaylistUri(ContentResolver contentResolver, Uri uri) {
        Object[] objArr;
        int i;
        Uri uri2 = null;
        uri2 = null;
        uri2 = null;
        Cursor cursor = null;
        uri2 = null;
        uri2 = null;
        uri2 = null;
        if (contentResolver != null && uri != null && DBUtils.isMusicInfoStoreUri(uri)) {
            int uriType = MediaStoreUriMatcher.getUriType(uri);
            if (uriType == 9) {
                i = Integer.parseInt(uri.getLastPathSegment());
                objArr = null;
            } else if (uriType == 10) {
                i = (int) DBUtils.parseMembersContainerId(uri.toString());
                objArr = 1;
            } else {
                objArr = null;
                i = -1;
            }
            if (i != -1) {
                try {
                    Cursor query = contentResolver.query(MusicInfoStore.Playlists.getContentUri().buildUpon().appendQueryParameter(FilterQueryParams.Filter.FILTER_PLAYLIST_IDS.getParameter(), String.valueOf(i)).build(), new String[]{"mediastore_id"}, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                int i2 = query.getInt(query.getColumnIndex("mediastore_id"));
                                uri2 = objArr != null ? MusicInfoStore.Audio.Playlists.Members.getContentUri(DBUtils.EXTERNAL_MEDIA, i2) : Uri.withAppendedPath(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, String.valueOf(i2));
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = query;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    if (query != null) {
                        query.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return uri2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaStorePlaylistCreatedData createOrGetPlaylistData(ContentResolver contentResolver, String str) {
        StringBuilder sb;
        Uri uri = null;
        if (str == null) {
            return null;
        }
        if (MusicUtils.SUPPORT_SDK_R_API) {
            char c = 65535;
            switch (str.hashCode()) {
                case -1279977449:
                    if (str.equals(Constants.MUSIC_RECENTLY_PLAYED_PLAYLIST_NAME)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1221182414:
                    if (str.equals(Constants.MUSIC_MOST_PLAYED_PLAYLIST_NAME)) {
                        c = 1;
                        break;
                    }
                    break;
                case 1600020637:
                    if (str.equals(Constants.MUSIC_FAVOURITES_PLAYLIST_NAME)) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                    return null;
            }
        }
        MediaStorePlaylistCreatedData playlistData = getPlaylistData(contentResolver, str);
        if (playlistData == null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            try {
                uri = contentResolver.insert(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, contentValues);
            } catch (SQLiteException e) {
                Log.e(Constants.LOG_TAG, "Error inserting playlist into " + MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                sb = new StringBuilder();
                sb.append("Error inserting playlist into ");
                sb.append(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI);
                Log.i(Constants.LOG_TAG, sb.toString(), e);
            } catch (UnsupportedOperationException e3) {
                e = e3;
                sb = new StringBuilder();
                sb.append("Error inserting playlist into ");
                sb.append(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI);
                Log.i(Constants.LOG_TAG, sb.toString(), e);
            }
            return uri != null ? getPlaylistData(contentResolver, str) : playlistData;
        }
        return playlistData;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int createSmartPlaylist(android.content.ContentResolver r3, com.sonyericsson.music.common.SmartPlaylistUtils.SmartPlaylistType r4) {
        /*
            int[] r0 = com.sonyericsson.music.metadata.provider.MediastorePlaylistUtils.AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L25
            r1 = 2
            if (r0 == r1) goto L1e
            r1 = 3
            if (r0 == r1) goto L14
            r4 = 0
            r0 = r4
            goto L2c
        L14:
            java.lang.String r4 = r4.getMediaProviderName()
            java.lang.String r0 = "WALKMAN favorites"
        L1a:
            r2 = r0
            r0 = r4
            r4 = r2
            goto L2c
        L1e:
            java.lang.String r4 = r4.getMediaProviderName()
            java.lang.String r0 = "WALKMAN recently played tracks"
            goto L1a
        L25:
            java.lang.String r4 = r4.getMediaProviderName()
            java.lang.String r0 = "WALKMAN most played tracks"
            goto L1a
        L2c:
            r1 = -1
            if (r4 == 0) goto L36
            if (r0 == 0) goto L36
            int r4 = renameSmartPlaylist(r3, r4, r0)
            goto L37
        L36:
            r4 = r1
        L37:
            if (r4 != r1) goto L42
            com.sonyericsson.music.metadata.provider.MediastorePlaylistUtils$MediaStorePlaylistCreatedData r3 = createOrGetPlaylistData(r3, r0)
            if (r3 == 0) goto L41
            int r1 = r3.mId
        L41:
            r4 = r1
        L42:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.provider.MediastorePlaylistUtils.createSmartPlaylist(android.content.ContentResolver, com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistType):int");
    }

    private static MediaStorePlaylistCreatedData getPlaylistData(ContentResolver contentResolver, String str) {
        if (str != null) {
            Cursor query = contentResolver.query(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", MusicInfoStore.HighResMedia.Columns.DATE_ADDED, "date_modified"}, AccountTable.WHERE_CLOUD_ACCOUNT_FOR_ACCOUNT_NAME, new String[]{str}, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        return new MediaStorePlaylistCreatedData(query.getInt(query.getColumnIndex("_id")), query.getString(query.getColumnIndex("_data")), query.getInt(query.getColumnIndex(MusicInfoStore.HighResMedia.Columns.DATE_ADDED)), query.getInt(query.getColumnIndex("date_modified")));
                    }
                    return null;
                } finally {
                    query.close();
                }
            }
            return null;
        }
        return null;
    }

    static String getPlaylistName(ContentResolver contentResolver, int i) {
        if (i > -1) {
            Cursor query = contentResolver.query(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, new String[]{"name"}, AccountTable.WHERE_CLOUD_ACCOUNT_FOR_ACCOUNT_ID, new String[]{Integer.toString(i)}, null);
            if (query != null) {
                try {
                    r1 = query.moveToFirst() ? query.getString(query.getColumnIndex("name")) : null;
                } finally {
                    query.close();
                }
            }
        }
        return r1;
    }

    static int renameSmartPlaylist(ContentResolver contentResolver, String str, String str2) {
        StringBuilder sb;
        String str3 = "Error renaming playlist [";
        MediaStorePlaylistCreatedData playlistData = getPlaylistData(contentResolver, str2);
        MediaStorePlaylistCreatedData playlistData2 = getPlaylistData(contentResolver, str);
        if (playlistData2 == null) {
            return -1;
        }
        if (playlistData != null) {
            contentResolver.delete(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, AccountTable.WHERE_CLOUD_ACCOUNT_FOR_ACCOUNT_ID, new String[]{String.valueOf(playlistData2.mId)});
            return -1;
        }
        int i = playlistData2.mId;
        if (i > -1) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str2);
            try {
                contentResolver.update(Uri.withAppendedPath(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, String.valueOf(i)), contentValues, null, null);
            } catch (SQLiteException e) {
                Log.e(Constants.LOG_TAG, "Error renaming playlist [" + str + "] " + MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                sb = new StringBuilder();
                str3 = "Error inserting playlist [";
                sb.append(str3);
                sb.append(str);
                sb.append("] ");
                sb.append(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI);
                Log.i(Constants.LOG_TAG, sb.toString(), e);
            } catch (UnsupportedOperationException e3) {
                e = e3;
                sb = new StringBuilder();
                sb.append(str3);
                sb.append(str);
                sb.append("] ");
                sb.append(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI);
                Log.i(Constants.LOG_TAG, sb.toString(), e);
            }
        }
        return i;
    }
}
