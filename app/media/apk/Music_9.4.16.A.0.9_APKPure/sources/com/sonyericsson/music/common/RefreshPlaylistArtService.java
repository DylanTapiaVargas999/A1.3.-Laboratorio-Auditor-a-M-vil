package com.sonyericsson.music.common;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.SparseArrayCompat;
import androidx.core.app.JobIntentService;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class RefreshPlaylistArtService extends JobIntentService {
    private static final String PLAYLIST_ART_UPDATE = "com.sonyericsson.music.PLAYLIST_ART_UPDATE";
    public static final String PLAYLIST_ART_UPDATED = "com.sonyericsson.music.PLAYLIST_ART_UPDATED";
    public static final String PLAYLIST_ART_UPDATED_ALL = "com.sonyericsson.music.PLAYLIST_ART_UPDATED_ALL";
    private static final String PLAYLIST_ART_UPDATED_TYPE = "com.sonyericsson.music.PLAYLIST_ART_UPDATED_TYPE";
    private static final String PLAYLIST_ART_UPDATE_ALL = "com.sonyericsson.music.PLAYLIST_ART_UPDATE_ALL";
    private static final String PLAYLIST_ART_UPDATE_TYPE = "com.sonyericsson.music.PLAYLIST_ART_UPDATE_TYPE";
    private static final String PLAYLIST_ART_UPDATE_TYPE_EXTRA = "com.sonyericsson.music.PLAYLIST_ART_UPDATE_TYPE_EXTRA";
    private static final String[] LOCAL_PLAYLISTS_PROJECTION = {"_id", "date_updated", "date_created", "smart_playlist_type"};
    private static final String[] LOCAL_PLAYLIST_TRACKS_COLUMNS = {"_id", "album", "artist", "album_id"};
    private static final String[] GENRE_TRACKS_COLUMNS = {"_id", "album", "artist", "album_id"};
    private static final SparseArrayCompat sPlaylistArtUpdateDates = new SparseArrayCompat();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.common.RefreshPlaylistArtService$1  reason: invalid class name */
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
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.FAVOURITES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum PlaylistArtUpdateType {
        PLAYLISTS(1),
        SMARTPLAYLIST(2),
        FOLDERS(4),
        GENRES(8);
        
        private final int mPlaylistArtType;

        PlaylistArtUpdateType(int i) {
            this.mPlaylistArtType = i;
        }

        public int getPlaylistArtTypeValue() {
            return this.mPlaylistArtType;
        }

        public boolean isTypeSet(int i) {
            int i2 = this.mPlaylistArtType;
            return (i & i2) == i2;
        }
    }

    private void cleanupGenreIds(HashMap<Integer, String> hashMap) {
        if (hashMap == null || hashMap.size() <= 0) {
            return;
        }
        for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
            getContentResolver().delete(PlaylistArtStore.GenreArtUri.getUriWithId(this, entry.getKey().intValue()), null, null);
        }
    }

    private void cleanupPlaylistIds(HashMap<Integer, String> hashMap) {
        if (hashMap == null || hashMap.size() <= 0) {
            return;
        }
        for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
            getContentResolver().delete(PlaylistArtStore.LocalPlaylistArtUri.getUriWithId(this, entry.getKey().intValue()), null, null);
        }
    }

    private static void enqueueWork(Context context, Intent intent) {
        JobIntentService.enqueueWork(context, RefreshPlaylistArtService.class, 1, intent);
    }

    private HashMap<Integer, String> getAllArtUris(Uri uri) {
        Throwable th;
        Cursor cursor;
        HashMap<Integer, String> hashMap;
        Cursor cursor2 = null;
        if (uri != null) {
            try {
                cursor = getContentResolver().query(uri, null, null, null, null);
                if (cursor != null) {
                    try {
                        if (cursor.moveToFirst()) {
                            int columnIndex = cursor.getColumnIndex("playlist_id");
                            int columnIndex2 = cursor.getColumnIndex(PlaylistArtStore.Columns.ART_URI);
                            hashMap = new HashMap<>();
                            do {
                                hashMap.put(Integer.valueOf(cursor.getInt(columnIndex)), cursor.getString(columnIndex2));
                            } while (cursor.moveToNext());
                            cursor2 = cursor;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                hashMap = null;
                cursor2 = cursor;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } else {
            hashMap = null;
        }
        if (cursor2 != null) {
            cursor2.close();
        }
        return hashMap;
    }

    private String getArtUri(Uri uri) {
        Cursor query = getContentResolver().query(uri, null, null, null, null);
        String str = GoogleAnalyticsConstants.EMPTY_LABEL;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    str = query.getString(query.getColumnIndex(PlaylistArtStore.Columns.ART_URI));
                }
            } finally {
                query.close();
            }
        }
        return str;
    }

    private String getResponseAction(String str) {
        if (str != null) {
            if (str.equals(PLAYLIST_ART_UPDATE_ALL)) {
                return "com.sonyericsson.music.PLAYLIST_ART_UPDATED_ALL";
            }
            if (str.equals(PLAYLIST_ART_UPDATE)) {
                return "com.sonyericsson.music.PLAYLIST_ART_UPDATED";
            }
            if (str.equals("com.sonyericsson.music.PLAYLIST_ART_UPDATE_TYPE")) {
                return PLAYLIST_ART_UPDATED_TYPE;
            }
            return null;
        }
        return null;
    }

    private boolean refreshFolderArt(Uri uri, HashMap<Integer, List<Integer>> hashMap, HashMap<Integer, List<Object>> hashMap2, HashMap<Integer, String> hashMap3) {
        Context applicationContext = getApplicationContext();
        if (uri != null) {
            String lastPathSegment = uri.getLastPathSegment();
            Uri uriWithId = PlaylistArtStore.FolderArtUri.getUriWithId(applicationContext, Integer.parseInt(lastPathSegment));
            String str = GoogleAnalyticsConstants.EMPTY_LABEL;
            String str2 = hashMap3 != null ? hashMap3.get(Integer.valueOf(Integer.parseInt(lastPathSegment))) : GoogleAnalyticsConstants.EMPTY_LABEL;
            Uri createFolderBitmapUri = AlbumArtUtils.createFolderBitmapUri(applicationContext, hashMap, hashMap2, lastPathSegment);
            if (!TextUtils.equals(str2, createFolderBitmapUri != null ? createFolderBitmapUri.toString() : null)) {
                ContentValues contentValues = new ContentValues();
                if (createFolderBitmapUri != null) {
                    str = createFolderBitmapUri.toString();
                }
                contentValues.put(PlaylistArtStore.Columns.ART_URI, str);
                if (getContentResolver().update(uriWithId, contentValues, null, null) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean refreshFoldersArt() {
        Context applicationContext = getApplicationContext();
        Set<Folder> folderSet = FolderUtils.getFolderSet(applicationContext);
        boolean z = false;
        if (folderSet != null) {
            ArrayList arrayList = new ArrayList();
            Uri uri = PlaylistArtStore.FolderArtUri.getUri(applicationContext);
            for (Folder folder : folderSet) {
                arrayList.add(Integer.valueOf(folder.getId()));
            }
            Cursor cursor = null;
            try {
                Cursor query = getContentResolver().query(uri, new String[]{"playlist_id"}, null, null, null);
                if (query != null) {
                    boolean z2 = false;
                    while (query.moveToNext()) {
                        try {
                            int i = query.getInt(query.getColumnIndex("playlist_id"));
                            if (!arrayList.contains(Integer.valueOf(i))) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("playlist_id=");
                                sb.append(i);
                                z2 |= getContentResolver().delete(uri, sb.toString(), null) > 0;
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
                    HashMap<Integer, List<Integer>> folderTracksIds = FolderUtils.getFolderTracksIds(getContentResolver(), null);
                    HashMap<Integer, List<Object>> allTracksIds = FolderUtils.getAllTracksIds(getContentResolver());
                    HashMap<Integer, String> allArtUris = getAllArtUris(PlaylistArtStore.FolderArtUri.getUri(getApplicationContext()));
                    for (Folder folder2 : folderSet) {
                        z2 |= refreshFolderArt(MusicInfoStore.Files.getContentUri(DBUtils.EXTERNAL_MEDIA, folder2.getId()), folderTracksIds, allTracksIds, allArtUris);
                    }
                    z = z2;
                }
                if (query != null) {
                    query.close();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return z;
    }

    private boolean refreshGenre(Uri uri) {
        long parseLong;
        if (uri == null) {
            return false;
        }
        if (7 == MediaStoreUriMatcher.getUriType(uri)) {
            parseLong = DBUtils.parseMembersContainerId(uri.toString());
        } else {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                try {
                    parseLong = Long.parseLong(lastPathSegment);
                } catch (NumberFormatException unused) {
                }
            }
            parseLong = -1;
        }
        if (parseLong != -1) {
            return refreshGenreArt(parseLong);
        }
        return false;
    }

    private boolean refreshGenreArt(long j) {
        Cursor query = getContentResolver().query(MusicInfoStore.Audio.Genres.Members.getContentUri(DBUtils.EXTERNAL_MEDIA, j), GENRE_TRACKS_COLUMNS, null, null, "title_key");
        if (query != null) {
            try {
                r1 = query.getCount() > 0 ? updateArtUriFromCursor(query, "artist", "album", "album_id", PlaylistArtStore.GenreArtUri.getUriWithId(this, j)) : false;
            } finally {
                query.close();
            }
        }
        return r1;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean refreshGenres() {
        /*
            r10 = this;
            java.lang.String r0 = "_id"
            r1 = 0
            android.content.Context r2 = r10.getApplicationContext()     // Catch: java.lang.Throwable -> L3f
            android.net.Uri r2 = com.sonyericsson.music.playlist.provider.PlaylistArtStore.GenreArtUri.getUri(r2)     // Catch: java.lang.Throwable -> L3f
            java.util.HashMap r2 = r10.getAllArtUris(r2)     // Catch: java.lang.Throwable -> L3f
            r3 = 1
            java.lang.String[] r6 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L3f
            r3 = 0
            r6[r3] = r0     // Catch: java.lang.Throwable -> L3f
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L3f
            android.net.Uri r5 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Audio.Genres.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L3f
            r8 = 0
            r9 = 0
            r7 = 0
            android.database.Cursor r1 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L4c
            boolean r4 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L3f
            if (r4 == 0) goto L4c
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L3f
            r4 = -1
            if (r0 == r4) goto L4c
        L31:
            long r4 = r1.getLong(r0)     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L41
            java.lang.Long r6 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L3f
            r2.remove(r6)     // Catch: java.lang.Throwable -> L3f
            goto L41
        L3f:
            r0 = move-exception
            goto L55
        L41:
            boolean r4 = r10.refreshGenreArt(r4)     // Catch: java.lang.Throwable -> L3f
            r3 = r3 | r4
            boolean r4 = r1.moveToNext()     // Catch: java.lang.Throwable -> L3f
            if (r4 != 0) goto L31
        L4c:
            if (r1 == 0) goto L51
            r1.close()
        L51:
            r10.cleanupGenreIds(r2)
            return r3
        L55:
            if (r1 == 0) goto L5a
            r1.close()
        L5a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.RefreshPlaylistArtService.refreshGenres():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean refreshLocalPlaylist(android.net.Uri r7) {
        /*
            r6 = this;
            android.content.ContentResolver r0 = r6.getContentResolver()
            java.lang.String[] r2 = com.sonyericsson.music.common.RefreshPlaylistArtService.LOCAL_PLAYLISTS_PROJECTION
            r4 = 0
            r5 = 0
            r3 = 0
            r1 = r7
            android.database.Cursor r7 = r0.query(r1, r2, r3, r4, r5)
            if (r7 == 0) goto L20
            boolean r0 = r7.moveToFirst()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L20
            boolean r0 = r6.refreshPlaylist(r7)     // Catch: java.lang.Throwable -> L1b
            goto L21
        L1b:
            r0 = move-exception
            r7.close()
            throw r0
        L20:
            r0 = 0
        L21:
            if (r7 == 0) goto L26
            r7.close()
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.RefreshPlaylistArtService.refreshLocalPlaylist(android.net.Uri):boolean");
    }

    private boolean refreshLocalPlaylistArt(int i) {
        Cursor query = getContentResolver().query(MusicInfoStore.Playlists.Members.getContentUri(i), LOCAL_PLAYLIST_TRACKS_COLUMNS, null, null, "play_order");
        if (query != null) {
            try {
                r1 = query.getCount() > 0 ? updateArtUriFromCursor(query, "artist", "album", "album_id", PlaylistArtStore.LocalPlaylistArtUri.getUriWithId(this, i)) : false;
            } finally {
                query.close();
            }
        }
        return r1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean refreshLocalPlaylists() {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.getApplicationContext()     // Catch: java.lang.Throwable -> L41
            android.net.Uri r1 = com.sonyericsson.music.playlist.provider.PlaylistArtStore.LocalPlaylistArtUri.getUri(r1)     // Catch: java.lang.Throwable -> L41
            java.util.HashMap r1 = r9.getAllArtUris(r1)     // Catch: java.lang.Throwable -> L41
            com.sonyericsson.music.metadata.provider.FilterQueryParams$PlaylistSet r2 = com.sonyericsson.music.metadata.provider.FilterQueryParams.PlaylistSet.PLAYLIST_TYPE_ALL_NOT_SMART     // Catch: java.lang.Throwable -> L41
            android.net.Uri r4 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Playlists.getContentUri(r2)     // Catch: java.lang.Throwable -> L41
            android.content.ContentResolver r3 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L41
            java.lang.String[] r5 = com.sonyericsson.music.common.RefreshPlaylistArtService.LOCAL_PLAYLISTS_PROJECTION     // Catch: java.lang.Throwable -> L41
            java.lang.String r8 = "COALESCE (date_updated, date_created, date_played) DESC "
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L41
            r2 = 0
            if (r0 == 0) goto L4e
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L41
            if (r3 == 0) goto L4e
            java.lang.String r3 = "_id"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L41
            r4 = -1
            if (r3 == r4) goto L4e
        L33:
            if (r1 == 0) goto L43
            int r4 = r0.getInt(r3)     // Catch: java.lang.Throwable -> L41
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L41
            r1.remove(r4)     // Catch: java.lang.Throwable -> L41
            goto L43
        L41:
            r1 = move-exception
            goto L57
        L43:
            boolean r4 = r9.refreshPlaylist(r0)     // Catch: java.lang.Throwable -> L41
            r2 = r2 | r4
            boolean r4 = r0.moveToNext()     // Catch: java.lang.Throwable -> L41
            if (r4 != 0) goto L33
        L4e:
            if (r0 == 0) goto L53
            r0.close()
        L53:
            r9.cleanupPlaylistIds(r1)
            return r2
        L57:
            if (r0 == 0) goto L5c
            r0.close()
        L5c:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.RefreshPlaylistArtService.refreshLocalPlaylists():boolean");
    }

    private synchronized boolean refreshPlaylist(Cursor cursor) {
        boolean z;
        try {
            int columnIndex = cursor.getColumnIndex("smart_playlist_type");
            int columnIndex2 = cursor.getColumnIndex("date_updated");
            int columnIndex3 = cursor.getColumnIndex("date_created");
            int columnIndex4 = cursor.getColumnIndex("_id");
            z = false;
            boolean z2 = cursor.getInt(columnIndex) != MusicInfoStore.Playlists.PlaylistProviderTypeIndex.SMART_PLAYLIST_TYPE_NONE.getId();
            int i = cursor.getInt(columnIndex4);
            long j = cursor.getLong(columnIndex2);
            long j2 = cursor.getLong(columnIndex3);
            SparseArrayCompat sparseArrayCompat = sPlaylistArtUpdateDates;
            Long l = (Long) sparseArrayCompat.get(i);
            if (!z2) {
                if (l != null) {
                    if (Math.max(j, j2) > l.longValue()) {
                    }
                }
                sparseArrayCompat.put(i, Long.valueOf(System.currentTimeMillis() / 1000));
                z = refreshLocalPlaylistArt(i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean refreshSmartPlaylistArt(com.sonyericsson.music.common.SmartPlaylistUtils.SmartPlaylistType r18) {
        /*
            r17 = this;
            android.content.ContentResolver r0 = r17.getContentResolver()
            int[] r1 = com.sonyericsson.music.common.RefreshPlaylistArtService.AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType
            int r2 = r18.ordinal()
            r1 = r1[r2]
            r2 = 1
            r3 = -1
            r4 = 0
            if (r1 == r2) goto L3b
            r2 = 2
            if (r1 == r2) goto L30
            r2 = 3
            if (r1 == r2) goto L27
            r2 = 4
            if (r1 == r2) goto L1d
            r0 = r4
            r10 = r0
            goto L42
        L1d:
            android.net.Uri r1 = com.sonyericsson.music.playlist.provider.PlaylistArtStore.SmartPlaylistArtUri.getFavouritesUri(r17)
            com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistProperties r0 = com.sonyericsson.music.common.DBUtils.getFavouritesProperties(r0)
        L25:
            r10 = r1
            goto L42
        L27:
            android.net.Uri r1 = com.sonyericsson.music.playlist.provider.PlaylistArtStore.SmartPlaylistArtUri.getNewlyAddedUri(r17)
            com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistProperties r0 = com.sonyericsson.music.common.DBUtils.getNewlyAddedDescProperty(r4, r3)
            goto L25
        L30:
            android.net.Uri r1 = com.sonyericsson.music.playlist.provider.PlaylistArtStore.SmartPlaylistArtUri.getRecentlyPlayedUri(r17)
            com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistType r2 = com.sonyericsson.music.common.SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED
        L36:
            com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistProperties r0 = com.sonyericsson.music.common.DBUtils.getPlayedPlaylistDescProperty(r0, r4, r3, r2)
            goto L25
        L3b:
            android.net.Uri r1 = com.sonyericsson.music.playlist.provider.PlaylistArtStore.SmartPlaylistArtUri.getMostPlayedUri(r17)
            com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistType r2 = com.sonyericsson.music.common.SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED
            goto L36
        L42:
            if (r0 == 0) goto L4a
            android.net.Uri r1 = r0.getTracksUri()
            r12 = r1
            goto L4b
        L4a:
            r12 = r4
        L4b:
            if (r10 == 0) goto Lb6
            if (r12 == 0) goto Lb6
            if (r0 == 0) goto Lb6
            boolean r1 = r0.hasLimit()
            if (r1 == 0) goto L7f
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r1 < r2) goto L7f
            android.content.ContentResolver r1 = r17.getContentResolver()
            java.lang.String[] r2 = r0.getProjection()
            java.lang.String r3 = r0.getWhere()
            java.lang.String[] r5 = r0.getWhereArgs()
            java.lang.String r6 = r0.getOrderBy()
            int r0 = r0.getLimit()
            android.os.Bundle r0 = com.sonyericsson.music.common.DBUtils.createSqlQueryBundle(r3, r5, r6, r0)
            android.database.Cursor r0 = r1.query(r12, r2, r0, r4)
        L7d:
            r1 = r0
            goto L98
        L7f:
            android.content.ContentResolver r11 = r17.getContentResolver()
            java.lang.String[] r13 = r0.getProjection()
            java.lang.String r14 = r0.getWhere()
            java.lang.String[] r15 = r0.getWhereArgs()
            java.lang.String r16 = r0.getOrderBy()
            android.database.Cursor r0 = r11.query(r12, r13, r14, r15, r16)
            goto L7d
        L98:
            if (r1 == 0) goto Lb6
            java.lang.String r7 = com.sonyericsson.music.common.SmartPlaylistUtils.getArtistColumn(r18)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r8 = com.sonyericsson.music.common.SmartPlaylistUtils.getAlbumColumn(r18)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r9 = com.sonyericsson.music.common.SmartPlaylistUtils.getAlbumIdColumn(r18)     // Catch: java.lang.Throwable -> Lb1
            r5 = r17
            r6 = r1
            boolean r0 = r5.updateArtUriFromCursor(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lb1
            r1.close()
            goto Lb7
        Lb1:
            r0 = move-exception
            r1.close()
            throw r0
        Lb6:
            r0 = 0
        Lb7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.RefreshPlaylistArtService.refreshSmartPlaylistArt(com.sonyericsson.music.common.SmartPlaylistUtils$SmartPlaylistType):boolean");
    }

    private boolean refreshSmartPlaylists() {
        return refreshSmartPlaylistArt(SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED) | refreshSmartPlaylistArt(SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED) | refreshSmartPlaylistArt(SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED) | refreshSmartPlaylistArt(SmartPlaylistUtils.SmartPlaylistType.FAVOURITES);
    }

    public static void update(Context context, int i) {
        if (MusicUtils.SUPPORT_SDK_O_API) {
            RefreshPlaylistArtWorker.update(context, i);
            return;
        }
        Intent intent = new Intent("com.sonyericsson.music.PLAYLIST_ART_UPDATE_TYPE", null, context.getApplicationContext(), RefreshPlaylistArtService.class);
        intent.putExtra("com.sonyericsson.music.PLAYLIST_ART_UPDATE_TYPE_EXTRA", i);
        enqueueWork(context, intent);
    }

    public static void update(Context context, Uri uri) {
        if (MusicUtils.SUPPORT_SDK_O_API) {
            RefreshPlaylistArtWorker.update(context, uri);
        } else {
            enqueueWork(context, new Intent(PLAYLIST_ART_UPDATE, uri, context.getApplicationContext(), RefreshPlaylistArtService.class));
        }
    }

    public static void updateAll(Context context) {
        if (MusicUtils.SUPPORT_SDK_O_API) {
            RefreshPlaylistArtWorker.updateAll(context);
        } else {
            enqueueWork(context, new Intent(PLAYLIST_ART_UPDATE_ALL, null, context.getApplicationContext(), RefreshPlaylistArtService.class));
        }
    }

    private boolean updateArtUriFromCursor(Cursor cursor, String str, String str2, String str3, Uri uri) {
        List<Pair<String, String>> unique2by2Images = AlbumArtUtils.getUnique2by2Images(cursor, str, str2, str3);
        if (unique2by2Images.size() == 0) {
            return getContentResolver().delete(uri, null, null) > 0;
        }
        Uri playlistArtUri = PlaylistArtStore.PlaylistArt.getPlaylistArtUri(this, unique2by2Images);
        String artUri = getArtUri(uri);
        String uri2 = playlistArtUri.toString();
        if (artUri.equals(uri2)) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(PlaylistArtStore.Columns.ART_URI, uri2);
        return getContentResolver().update(uri, contentValues, null, null) > 0;
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(Intent intent) {
        boolean refreshGenres;
        if (PermissionUtils.isReadStoragePermissionGranted(this)) {
            String action = intent != null ? intent.getAction() : null;
            Uri data = intent != null ? intent.getData() : null;
            String responseAction = getResponseAction(action);
            if (action == null || responseAction == null) {
                return;
            }
            if (!action.equals(PLAYLIST_ART_UPDATE_ALL) && !action.equals("com.sonyericsson.music.PLAYLIST_ART_UPDATE_TYPE")) {
                if (action.equals(PLAYLIST_ART_UPDATE) && data != null) {
                    switch (MediaStoreUriMatcher.getUriType(data)) {
                        case 6:
                            refreshGenres = refreshFolderArt(data, FolderUtils.getFolderTracksIds(getContentResolver(), null), FolderUtils.getAllTracksIds(getContentResolver()), getAllArtUris(PlaylistArtStore.FolderArtUri.getUri(getApplicationContext())));
                            break;
                        case 7:
                        case 8:
                            refreshGenres = refreshGenre(data);
                            break;
                        case 9:
                        case 10:
                            refreshGenres = refreshLocalPlaylist(data);
                            break;
                        default:
                            SmartPlaylistUtils.SmartPlaylistType smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.getSmartPlaylistType(data);
                            if (smartPlaylistType != null) {
                                int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[smartPlaylistType.ordinal()];
                                if (i == 1 || i == 2 || i == 3 || i == 4) {
                                    refreshGenres = refreshSmartPlaylistArt(smartPlaylistType);
                                    break;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                            break;
                    }
                } else {
                    return;
                }
            } else {
                int playlistArtTypeValue = action.equals(PLAYLIST_ART_UPDATE_ALL) ? PlaylistArtUpdateType.PLAYLISTS.getPlaylistArtTypeValue() | PlaylistArtUpdateType.SMARTPLAYLIST.getPlaylistArtTypeValue() | PlaylistArtUpdateType.FOLDERS.getPlaylistArtTypeValue() | PlaylistArtUpdateType.GENRES.getPlaylistArtTypeValue() : intent.getIntExtra("com.sonyericsson.music.PLAYLIST_ART_UPDATE_TYPE_EXTRA", 0);
                boolean refreshLocalPlaylists = PlaylistArtUpdateType.PLAYLISTS.isTypeSet(playlistArtTypeValue) ? refreshLocalPlaylists() : false;
                if (PlaylistArtUpdateType.SMARTPLAYLIST.isTypeSet(playlistArtTypeValue)) {
                    refreshLocalPlaylists |= refreshSmartPlaylists();
                }
                if (PlaylistArtUpdateType.FOLDERS.isTypeSet(playlistArtTypeValue)) {
                    refreshLocalPlaylists |= refreshFoldersArt();
                }
                refreshGenres = PlaylistArtUpdateType.GENRES.isTypeSet(playlistArtTypeValue) ? refreshGenres() | refreshLocalPlaylists : refreshLocalPlaylists;
            }
            if (refreshGenres) {
                LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(responseAction));
            }
        }
    }
}
