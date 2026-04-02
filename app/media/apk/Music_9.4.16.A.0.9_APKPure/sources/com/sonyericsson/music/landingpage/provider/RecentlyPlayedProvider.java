package com.sonyericsson.music.landingpage.provider;

import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import android.util.SparseArray;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.Folder;
import com.sonyericsson.music.common.FolderUtils;
import com.sonyericsson.music.common.HDAudioUtils;
import com.sonyericsson.music.common.MediaStoreUriMatcher;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.landingpage.provider.RecentlyPlayedStore;
import com.sonyericsson.music.metadata.provider.FilterQueryParams;
import com.sonyericsson.music.metadata.provider.MediastorePlaylistUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class RecentlyPlayedProvider extends ContentProvider {
    private static RecentlyPlayedDatabaseHelper sTestDB;
    private RecentlyPlayedDatabaseHelper mDatabaseHelper;
    private boolean mMediaStoreReceiverRegistered;
    private boolean mRegisteredMediaExternalContentObserver;
    final Object mMediaContentObserverExternalLock = new Object();
    final MediaExternalContentObserver mMediaContentObserverExternal = new MediaExternalContentObserver();
    private final BroadcastReceiver mMediaStoreScannerReceiver = new BroadcastReceiver() { // from class: com.sonyericsson.music.landingpage.provider.RecentlyPlayedProvider.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.MEDIA_SCANNER_STARTED".equals(action)) {
                RecentlyPlayedProvider.this.unregisterMediaExternalContentObserver();
            } else if ("android.intent.action.MEDIA_SCANNER_FINISHED".equals(action)) {
                RecentlyPlayedProvider.this.registerMediaExternalContentObserver();
                RecentlyPlayedProvider.this.getContext().getContentResolver().notifyChange(RecentlyPlayedStore.getRecentlyPlayedContentUri(RecentlyPlayedProvider.this.getContext()), null);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.landingpage.provider.RecentlyPlayedProvider$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$landingpage$provider$RecentlyPlayedProvider$UriParseType;

        static {
            int[] iArr = new int[UriParseType.values().length];
            $SwitchMap$com$sonyericsson$music$landingpage$provider$RecentlyPlayedProvider$UriParseType = iArr;
            try {
                iArr[UriParseType.PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$provider$RecentlyPlayedProvider$UriParseType[UriParseType.GENRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$landingpage$provider$RecentlyPlayedProvider$UriParseType[UriParseType.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class MediaExternalContentObserver extends ContentObserver {
        public MediaExternalContentObserver() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            RecentlyPlayedProvider.this.getContext().getContentResolver().notifyChange(RecentlyPlayedStore.getRecentlyPlayedContentUri(RecentlyPlayedProvider.this.getContext()), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum RecentlyPlayedColumns {
        TYPE("type", 0),
        CONTAINER_URI("container_uri", 1),
        TIMESTAMP(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TIMESTAMP, 2),
        ID(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_ID, 3),
        TITLE(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TITLE, 4),
        HIGH_RES(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_IS_HIGH_RES_CONTAINER, 5),
        SUB_TITLE(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_SUB_TITLE, 6),
        SUB_ID(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_SUB_ID, 7),
        DATA(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA, 8);
        
        final String mColumn;
        final int mIndex;

        RecentlyPlayedColumns(String str, int i) {
            this.mColumn = str;
            this.mIndex = i;
        }

        public String getColumnName() {
            return this.mColumn;
        }

        public int getIndex() {
            return this.mIndex;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class RecentlyPlayedData {
        private final String mContainerUri;
        private final int mTimestamp;

        RecentlyPlayedData(String str, int i) {
            this.mContainerUri = str;
            this.mTimestamp = i;
        }

        String getContainerUri() {
            return this.mContainerUri;
        }

        int getTimestamp() {
            return this.mTimestamp;
        }
    }

    /* loaded from: classes.dex */
    private enum UriParseType {
        PLAYLIST,
        GENRE,
        DEFAULT
    }

    private ContentValues createContentValues(ContentValues contentValues) {
        ContentValues contentValues2 = new ContentValues();
        RecentlyPlayedColumns recentlyPlayedColumns = RecentlyPlayedColumns.TYPE;
        contentValues2.put(recentlyPlayedColumns.getColumnName(), contentValues.getAsInteger(recentlyPlayedColumns.getColumnName()));
        RecentlyPlayedColumns recentlyPlayedColumns2 = RecentlyPlayedColumns.CONTAINER_URI;
        contentValues2.put(recentlyPlayedColumns2.getColumnName(), contentValues.getAsString(recentlyPlayedColumns2.getColumnName()));
        RecentlyPlayedColumns recentlyPlayedColumns3 = RecentlyPlayedColumns.TIMESTAMP;
        if (contentValues.containsKey(recentlyPlayedColumns3.getColumnName())) {
            contentValues2.put(recentlyPlayedColumns3.getColumnName(), contentValues.getAsInteger(recentlyPlayedColumns3.getColumnName()));
        } else {
            contentValues2.put(recentlyPlayedColumns3.getColumnName(), Long.valueOf(System.currentTimeMillis() / 1000));
        }
        return contentValues2;
    }

    private Object[] createNewRow(int i, String str, int i2, long j, String str2, long j2, String str3, boolean z, String str4) {
        Object[] objArr = new Object[RecentlyPlayedColumns.values().length];
        objArr[RecentlyPlayedColumns.TYPE.getIndex()] = Integer.valueOf(i);
        objArr[RecentlyPlayedColumns.CONTAINER_URI.getIndex()] = str;
        objArr[RecentlyPlayedColumns.TIMESTAMP.getIndex()] = Integer.valueOf(i2);
        objArr[RecentlyPlayedColumns.ID.getIndex()] = Long.valueOf(j);
        objArr[RecentlyPlayedColumns.TITLE.getIndex()] = str2;
        objArr[RecentlyPlayedColumns.SUB_ID.getIndex()] = Long.valueOf(j2);
        objArr[RecentlyPlayedColumns.SUB_TITLE.getIndex()] = str3;
        objArr[RecentlyPlayedColumns.HIGH_RES.getIndex()] = Integer.valueOf(z ? 1 : 0);
        objArr[RecentlyPlayedColumns.DATA.getIndex()] = str4;
        return objArr;
    }

    private Pair<String, String[]> createSelectionStringWithIds(String str, HashMap<Long, RecentlyPlayedData> hashMap) {
        Pair<String, String[]> pair = new Pair<>(null, null);
        if (hashMap == null || hashMap.size() <= 0) {
            return pair;
        }
        StringBuilder sb = new StringBuilder();
        String str2 = str + "=?";
        String[] strArr = new String[hashMap.size()];
        Iterator<Long> it = hashMap.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = String.valueOf(it.next());
            sb.append(str2);
            if (it.hasNext()) {
                sb.append(" OR ");
            }
            i++;
        }
        return new Pair<>(sb.toString(), strArr);
    }

    private void deleteMediaStorePlaylistContentUri(String str) {
        Uri convertMusicInfoPlaylistUriToMediaStorePlaylistUri;
        if (str != null) {
            if ((MediaStoreUriMatcher.getUriType(Uri.parse(str)) == 10 || MediaStoreUriMatcher.getUriType(Uri.parse(str)) == 9) && (convertMusicInfoPlaylistUriToMediaStorePlaylistUri = MediastorePlaylistUtils.convertMusicInfoPlaylistUriToMediaStorePlaylistUri(getContext().getContentResolver(), Uri.parse(str))) != null) {
                this.mDatabaseHelper.getWritableDatabase().delete(GoogleAnalyticsConstants.Labels.RECENTLY_PLAYED, RecentlyPlayedColumns.CONTAINER_URI.name() + DBUtils.WHERE_QUESTION, new String[]{convertMusicInfoPlaylistUriToMediaStorePlaylistUri.toString()});
            }
        }
    }

    private ArrayList<Object[]> getAlbumData(Context context, HashMap<Long, RecentlyPlayedData> hashMap) {
        ArrayList<Object[]> arrayList = null;
        arrayList = null;
        arrayList = null;
        Cursor cursor = null;
        arrayList = null;
        if (hashMap != null && hashMap.size() > 0) {
            HashSet<String> hDContent = HDAudioUtils.getHDContent(context, MusicInfoStore.HighResMedia.Source.MEDIA_STORE, MusicInfoStore.HighResMedia.Type.ALBUM);
            String[] strArr = {"_id", "album", "artist_id", "artist"};
            Pair<String, String[]> createSelectionStringWithIds = createSelectionStringWithIds("_id", hashMap);
            try {
                Cursor query = context.getContentResolver().query(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, strArr, (String) createSelectionStringWithIds.first, (String[]) createSelectionStringWithIds.second, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            arrayList = new ArrayList<>();
                            int columnIndex = query.getColumnIndex("_id");
                            int columnIndex2 = query.getColumnIndex("album");
                            int columnIndex3 = query.getColumnIndex("artist_id");
                            int columnIndex4 = query.getColumnIndex("artist");
                            while (true) {
                                String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(context, query.getString(columnIndex4));
                                String replaceUnknownAlbumWithLocalizedString = StringUtils.replaceUnknownAlbumWithLocalizedString(context, query.getString(columnIndex2));
                                long j = query.getLong(columnIndex);
                                boolean isHighResContent = HDAudioUtils.isHighResContent(j, hDContent);
                                RecentlyPlayedData recentlyPlayedData = hashMap.get(Long.valueOf(j));
                                if (recentlyPlayedData.getContainerUri() != null) {
                                    arrayList.add(createNewRow(2, recentlyPlayedData.getContainerUri(), recentlyPlayedData.getTimestamp(), j, replaceUnknownAlbumWithLocalizedString, query.getLong(columnIndex3), replaceUnknownArtistWithLocalizedString, isHighResContent, null));
                                }
                                if (!query.moveToNext()) {
                                    break;
                                }
                            }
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
        return arrayList;
    }

    private ArrayList<Object[]> getArtistData(Context context, HashMap<Long, RecentlyPlayedData> hashMap) {
        ArrayList<Object[]> arrayList = null;
        arrayList = null;
        arrayList = null;
        Cursor cursor = null;
        arrayList = null;
        if (hashMap != null && hashMap.size() > 0) {
            String[] strArr = {"_id", "artist"};
            Pair<String, String[]> createSelectionStringWithIds = createSelectionStringWithIds("_id", hashMap);
            try {
                Cursor query = context.getContentResolver().query(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, strArr, (String) createSelectionStringWithIds.first, (String[]) createSelectionStringWithIds.second, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            arrayList = new ArrayList<>();
                            int columnIndex = query.getColumnIndex("_id");
                            int columnIndex2 = query.getColumnIndex("artist");
                            while (true) {
                                String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(context, query.getString(columnIndex2));
                                long j = query.getLong(columnIndex);
                                RecentlyPlayedData recentlyPlayedData = hashMap.get(Long.valueOf(j));
                                if (recentlyPlayedData.getContainerUri() != null) {
                                    arrayList.add(createNewRow(3, recentlyPlayedData.getContainerUri(), recentlyPlayedData.getTimestamp(), j, replaceUnknownArtistWithLocalizedString, -1L, null, false, null));
                                }
                                if (!query.moveToNext()) {
                                    break;
                                }
                            }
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
        return arrayList;
    }

    private static String[] getColumns() {
        RecentlyPlayedColumns[] values = RecentlyPlayedColumns.values();
        String[] strArr = new String[values.length];
        for (RecentlyPlayedColumns recentlyPlayedColumns : values) {
            strArr[recentlyPlayedColumns.getIndex()] = recentlyPlayedColumns.getColumnName();
        }
        return strArr;
    }

    private ArrayList<Object[]> getFolderData(Context context, HashMap<Long, RecentlyPlayedData> hashMap) {
        Set<Folder> folderSet;
        ArrayList<Object[]> arrayList = null;
        if (hashMap != null && hashMap.size() > 0 && (folderSet = FolderUtils.getFolderSet(context)) != null && folderSet.size() > 0) {
            for (Folder folder : folderSet) {
                long id = folder.getId();
                if (hashMap.get(Long.valueOf(id)) != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    RecentlyPlayedData recentlyPlayedData = hashMap.get(Long.valueOf(id));
                    if (recentlyPlayedData.getContainerUri() != null) {
                        arrayList.add(createNewRow(4, recentlyPlayedData.getContainerUri(), recentlyPlayedData.getTimestamp(), id, folder.getName(), -1L, null, false, folder.getPathDisplayName()));
                    }
                }
            }
        }
        return arrayList;
    }

    private ArrayList<Object[]> getGenreData(Context context, HashMap<Long, RecentlyPlayedData> hashMap) {
        ArrayList<Object[]> arrayList = null;
        arrayList = null;
        arrayList = null;
        Cursor cursor = null;
        arrayList = null;
        if (hashMap != null && hashMap.size() > 0) {
            String[] strArr = {"_id", "name"};
            Pair<String, String[]> createSelectionStringWithIds = createSelectionStringWithIds("_id", hashMap);
            try {
                Cursor query = context.getContentResolver().query(MusicInfoStore.Audio.Genres.EXTERNAL_CONTENT_URI, strArr, (String) createSelectionStringWithIds.first, (String[]) createSelectionStringWithIds.second, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            arrayList = new ArrayList<>();
                            int columnIndex = query.getColumnIndex("_id");
                            int columnIndex2 = query.getColumnIndex("name");
                            while (true) {
                                long j = query.getLong(columnIndex);
                                RecentlyPlayedData recentlyPlayedData = hashMap.get(Long.valueOf(j));
                                if (recentlyPlayedData.getContainerUri() != null) {
                                    arrayList.add(createNewRow(5, recentlyPlayedData.getContainerUri(), recentlyPlayedData.getTimestamp(), j, query.getString(columnIndex2), -1L, null, false, null));
                                }
                                if (!query.moveToNext()) {
                                    break;
                                }
                            }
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
        return arrayList;
    }

    private HashMap<Long, RecentlyPlayedData> getIds(List<RecentlyPlayedData> list, UriParseType uriParseType) {
        if (list != null) {
            HashMap<Long, RecentlyPlayedData> hashMap = new HashMap<>();
            for (RecentlyPlayedData recentlyPlayedData : list) {
                if (recentlyPlayedData.getContainerUri() != null) {
                    String containerUri = recentlyPlayedData.getContainerUri();
                    int i = AnonymousClass2.$SwitchMap$com$sonyericsson$music$landingpage$provider$RecentlyPlayedProvider$UriParseType[uriParseType.ordinal()];
                    hashMap.put(Long.valueOf(i != 1 ? i != 2 ? Long.parseLong(Uri.parse(containerUri).getLastPathSegment()) : DBUtils.parseMembersContainerId(containerUri) : MusicInfoStore.Playlists.getPlaylistIdParam(Uri.parse(containerUri))), recentlyPlayedData);
                }
            }
            return hashMap;
        }
        return null;
    }

    private ArrayList<Object[]> getPlaylistData(Context context, HashMap<Long, RecentlyPlayedData> hashMap) {
        ArrayList<Object[]> arrayList = null;
        arrayList = null;
        arrayList = null;
        Cursor cursor = null;
        arrayList = null;
        if (hashMap != null && hashMap.size() > 0) {
            String[] strArr = {"_id", "name", "path", "mediastore_id"};
            try {
                String[] strArr2 = new String[hashMap.keySet().size()];
                int i = 0;
                for (Long l : hashMap.keySet()) {
                    strArr2[i] = String.valueOf(l);
                    i++;
                }
                Cursor query = context.getContentResolver().query(FilterQueryParams.appendParams(MusicInfoStore.Playlists.getContentUri(false), FilterQueryParams.Filter.FILTER_PLAYLIST_IDS, strArr2), strArr, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            arrayList = new ArrayList<>();
                            int columnIndex = query.getColumnIndex("_id");
                            int columnIndex2 = query.getColumnIndex("name");
                            int columnIndex3 = query.getColumnIndex("path");
                            int columnIndex4 = query.getColumnIndex("mediastore_id");
                            do {
                                long j = query.getLong(columnIndex);
                                RecentlyPlayedData recentlyPlayedData = hashMap.get(Long.valueOf(j));
                                if (recentlyPlayedData != null && recentlyPlayedData.getContainerUri() != null) {
                                    arrayList.add(createNewRow(1, recentlyPlayedData.getContainerUri(), recentlyPlayedData.getTimestamp(), j, query.getString(columnIndex2), query.getInt(columnIndex4), null, false, query.getString(columnIndex3)));
                                }
                            } while (query.moveToNext());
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
        return arrayList;
    }

    private MatrixCursor getReturnCursorFromSortedMap(SortedMap<Integer, List<Object[]>> sortedMap, int i) {
        MatrixCursor matrixCursor = new MatrixCursor(getColumns(), i);
        Iterator<List<Object[]>> it = sortedMap.values().iterator();
        int i2 = 0;
        while (it.hasNext() && i2 < i) {
            Iterator<Object[]> it2 = it.next().iterator();
            while (it2.hasNext() && i2 < i) {
                Object[] next = it2.next();
                if (next != null) {
                    matrixCursor.addRow(next);
                    i2++;
                }
            }
        }
        return matrixCursor;
    }

    private ArrayList<Object[]> getSmartPlaylistData(Context context, List<RecentlyPlayedData> list) {
        SmartPlaylistUtils.SmartPlaylistType smartPlaylistType;
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList<Object[]> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        for (RecentlyPlayedData recentlyPlayedData : list) {
            if (recentlyPlayedData.getContainerUri() != null && (smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.getSmartPlaylistType(Uri.parse(recentlyPlayedData.getContainerUri()))) != null) {
                arrayList2.add(String.valueOf(smartPlaylistType.getProviderTypeId()));
                sparseArray.put(smartPlaylistType.getProviderTypeId(), new Pair(smartPlaylistType, recentlyPlayedData));
            }
        }
        int size = arrayList2.size();
        if (size > 0) {
            Cursor query = context.getContentResolver().query(FilterQueryParams.appendParams(MusicInfoStore.Playlists.getContentUri(false), FilterQueryParams.Filter.FILTER_PLAYLIST_TYPE, (String[]) arrayList2.toArray(new String[size])), new String[]{"smart_playlist_type"}, null, null, null);
            if (query != null) {
                try {
                    int columnIndex = query.getColumnIndex("smart_playlist_type");
                    if (!query.moveToFirst()) {
                        query.close();
                        return arrayList;
                    }
                    do {
                        Pair pair = (Pair) sparseArray.get(query.getInt(columnIndex));
                        if (pair != null) {
                            arrayList.add(createNewRow(1, ((RecentlyPlayedData) pair.second).getContainerUri(), ((RecentlyPlayedData) pair.second).getTimestamp(), -1L, context.getString(((SmartPlaylistUtils.SmartPlaylistType) pair.first).getNameResourceId()), -1L, null, false, null));
                        }
                    } while (query.moveToNext());
                    query.close();
                    return arrayList;
                } catch (Throwable th) {
                    query.close();
                    throw th;
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    private String[] ignoredContentValueKeys(ContentValues contentValues) {
        ArrayList arrayList = new ArrayList();
        if (contentValues != null) {
            for (String str : contentValues.keySet()) {
                if (!str.equals(RecentlyPlayedColumns.TYPE.getColumnName()) && !str.equals(RecentlyPlayedColumns.CONTAINER_URI.getColumnName()) && !str.equals(RecentlyPlayedColumns.TIMESTAMP.getColumnName())) {
                    arrayList.add(str);
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerMediaExternalContentObserver() {
        synchronized (this.mMediaContentObserverExternalLock) {
            try {
                if (!this.mRegisteredMediaExternalContentObserver) {
                    ContentResolver contentResolver = getContext().getContentResolver();
                    contentResolver.registerContentObserver(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, false, this.mMediaContentObserverExternal);
                    contentResolver.registerContentObserver(MusicInfoStore.Playlists.getContentUri(), false, this.mMediaContentObserverExternal);
                    contentResolver.registerContentObserver(MusicInfoStore.HighResMedia.getContentUri(), false, this.mMediaContentObserverExternal);
                    this.mRegisteredMediaExternalContentObserver = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void registerObservers() {
        synchronized (this.mMediaContentObserverExternalLock) {
            try {
                Context context = getContext();
                if (!this.mMediaStoreReceiverRegistered) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.MEDIA_SCANNER_FINISHED");
                    intentFilter.addAction("android.intent.action.MEDIA_SCANNER_STARTED");
                    intentFilter.addDataScheme("file");
                    if (Build.VERSION.SDK_INT >= 33) {
                        context.registerReceiver(this.mMediaStoreScannerReceiver, intentFilter, 2);
                    } else {
                        context.registerReceiver(this.mMediaStoreScannerReceiver, intentFilter);
                    }
                    this.mMediaStoreReceiverRegistered = true;
                }
                if (!DBUtils.isMediaScannerScanning(context.getContentResolver(), context)) {
                    registerMediaExternalContentObserver();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void setTestDb(RecentlyPlayedDatabaseHelper recentlyPlayedDatabaseHelper) {
        sTestDB = recentlyPlayedDatabaseHelper;
    }

    private void sortItemsDescending(SortedMap<Integer, List<Object[]>> sortedMap, List<Object[]> list) {
        if (sortedMap == null || list == null || list.size() <= 0) {
            return;
        }
        for (Object[] objArr : list) {
            Integer num = (Integer) objArr[RecentlyPlayedColumns.TIMESTAMP.getIndex()];
            List<Object[]> list2 = sortedMap.get(num);
            if (list2 == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(objArr);
                sortedMap.put(num, arrayList);
            } else {
                list2.add(objArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterMediaExternalContentObserver() {
        synchronized (this.mMediaContentObserverExternalLock) {
            try {
                if (this.mRegisteredMediaExternalContentObserver) {
                    getContext().getContentResolver().unregisterContentObserver(this.mMediaContentObserverExternal);
                    this.mRegisteredMediaExternalContentObserver = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void unregisterObservers() {
        synchronized (this.mMediaContentObserverExternalLock) {
            try {
                Context context = getContext();
                if (this.mMediaStoreReceiverRegistered) {
                    context.unregisterReceiver(this.mMediaStoreScannerReceiver);
                    this.mMediaStoreReceiverRegistered = false;
                }
                unregisterMediaExternalContentObserver();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.net.Uri updateMediaStorePlaylistContentUri(java.lang.String r14) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L94
            android.net.Uri r1 = android.net.Uri.parse(r14)
            int r1 = com.sonyericsson.music.common.MediaStoreUriMatcher.getUriType(r1)
            r2 = 4
            if (r1 == r2) goto L19
            android.net.Uri r1 = android.net.Uri.parse(r14)
            int r1 = com.sonyericsson.music.common.MediaStoreUriMatcher.getUriType(r1)
            r2 = 5
            if (r1 != r2) goto L94
        L19:
            android.content.Context r1 = r13.getContext()
            android.content.ContentResolver r1 = r1.getContentResolver()
            android.net.Uri r2 = android.net.Uri.parse(r14)
            android.net.Uri r1 = com.sonyericsson.music.metadata.provider.MediastorePlaylistUtils.convertMediaStorePlaylistUriToMusicInfoPlaylistUri(r1, r2)
            if (r1 == 0) goto L94
            android.content.ContentValues r2 = new android.content.ContentValues
            r2.<init>()
            com.sonyericsson.music.landingpage.provider.RecentlyPlayedProvider$RecentlyPlayedColumns r3 = com.sonyericsson.music.landingpage.provider.RecentlyPlayedProvider.RecentlyPlayedColumns.CONTAINER_URI
            java.lang.String r4 = r3.getColumnName()
            java.lang.String r5 = r1.toString()
            r2.put(r4, r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r3 = r3.getColumnName()
            r4.append(r3)
            java.lang.String r3 = " = ?"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String[] r14 = new java.lang.String[]{r14}
            com.sonyericsson.music.landingpage.provider.RecentlyPlayedDatabaseHelper r4 = r13.mDatabaseHelper     // Catch: java.lang.Throwable -> L8d
            android.database.sqlite.SQLiteDatabase r4 = r4.getWritableDatabase()     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "recently_played"
            r5 = 1
            java.lang.String[] r9 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L8d
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L8d
            r7 = 0
            r9[r7] = r5     // Catch: java.lang.Throwable -> L8d
            r11 = 0
            r12 = 0
            r7 = 0
            r10 = 0
            r5 = r4
            r8 = r3
            android.database.Cursor r5 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "recently_played"
            if (r5 == 0) goto L83
            int r7 = r5.getCount()     // Catch: java.lang.Throwable -> L80
            if (r7 <= 0) goto L83
            r4.delete(r6, r3, r14)     // Catch: java.lang.Throwable -> L80
            goto L87
        L80:
            r14 = move-exception
            r0 = r5
            goto L8e
        L83:
            r4.update(r6, r2, r3, r14)     // Catch: java.lang.Throwable -> L80
            r0 = r1
        L87:
            if (r5 == 0) goto L8c
            r5.close()
        L8c:
            return r0
        L8d:
            r14 = move-exception
        L8e:
            if (r0 == 0) goto L93
            r0.close()
        L93:
            throw r14
        L94:
            if (r14 == 0) goto L9a
            android.net.Uri r0 = android.net.Uri.parse(r14)
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.landingpage.provider.RecentlyPlayedProvider.updateMediaStorePlaylistContentUri(java.lang.String):android.net.Uri");
    }

    private boolean verifyContentValueKeys(ContentValues contentValues) {
        return contentValues.containsKey(RecentlyPlayedColumns.TYPE.getColumnName()) && contentValues.containsKey(RecentlyPlayedColumns.CONTAINER_URI.getColumnName());
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        if (uri.getQueryParameter(RecentlyPlayedStore.QUERY_PARAMETER_OBSERVER_REGISTRATION) != null) {
            unregisterObservers();
            return 0;
        }
        int delete = this.mDatabaseHelper.getWritableDatabase().delete(GoogleAnalyticsConstants.Labels.RECENTLY_PLAYED, str, strArr);
        if (delete != 0) {
            getContext().getContentResolver().notifyChange(RecentlyPlayedStore.getRecentlyPlayedContentUri(getContext()), null);
        }
        return delete;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (uri.getQueryParameter(RecentlyPlayedStore.QUERY_PARAMETER_OBSERVER_REGISTRATION) != null) {
            registerObservers();
            return null;
        } else if (verifyContentValueKeys(contentValues)) {
            RecentlyPlayedColumns recentlyPlayedColumns = RecentlyPlayedColumns.CONTAINER_URI;
            if (contentValues.containsKey(recentlyPlayedColumns.getColumnName())) {
                deleteMediaStorePlaylistContentUri(contentValues.getAsString(recentlyPlayedColumns.getColumnName()));
            }
            if (this.mDatabaseHelper.getWritableDatabase().insertWithOnConflict(GoogleAnalyticsConstants.Labels.RECENTLY_PLAYED, null, createContentValues(contentValues), 5) != -1) {
                Uri recentlyPlayedContentUri = RecentlyPlayedStore.getRecentlyPlayedContentUri(getContext());
                getContext().getContentResolver().notifyChange(recentlyPlayedContentUri, null);
                return recentlyPlayedContentUri;
            }
            return null;
        } else {
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        RecentlyPlayedDatabaseHelper recentlyPlayedDatabaseHelper = sTestDB;
        if (recentlyPlayedDatabaseHelper == null) {
            recentlyPlayedDatabaseHelper = new RecentlyPlayedDatabaseHelper(getContext());
        }
        this.mDatabaseHelper = recentlyPlayedDatabaseHelper;
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        MatrixCursor matrixCursor = null;
        try {
            String queryParameter = uri.getQueryParameter(RecentlyPlayedStore.QUERY_PARAMETER_MAX_NUMBER_OF_ITEMS);
            int parseInt = queryParameter != null ? Integer.parseInt(queryParameter) : 30;
            Cursor query = this.mDatabaseHelper.getReadableDatabase().query(GoogleAnalyticsConstants.Labels.RECENTLY_PLAYED, strArr, str, strArr2, null, null, str2);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        int columnIndex = query.getColumnIndex("type");
                        int columnIndex2 = query.getColumnIndex("container_uri");
                        int columnIndex3 = query.getColumnIndex(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TIMESTAMP);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        while (true) {
                            int i = query.getInt(columnIndex);
                            int i2 = query.getInt(columnIndex3);
                            String string = query.getString(columnIndex2);
                            int i3 = columnIndex;
                            if (i != 1) {
                                if (i == 2) {
                                    arrayList.add(new RecentlyPlayedData(string, i2));
                                } else if (i == 3) {
                                    arrayList2.add(new RecentlyPlayedData(string, i2));
                                } else if (i == 4) {
                                    arrayList3.add(new RecentlyPlayedData(string, i2));
                                } else if (i == 5) {
                                    arrayList6.add(new RecentlyPlayedData(string, i2));
                                }
                            } else if (SmartPlaylistUtils.SmartPlaylistType.getSmartPlaylistType(Uri.parse(string)) != null) {
                                arrayList5.add(new RecentlyPlayedData(string, i2));
                            } else {
                                Uri updateMediaStorePlaylistContentUri = updateMediaStorePlaylistContentUri(string);
                                if (updateMediaStorePlaylistContentUri != null) {
                                    arrayList4.add(new RecentlyPlayedData(updateMediaStorePlaylistContentUri.toString(), i2));
                                }
                            }
                            if (!query.moveToNext()) {
                                break;
                            }
                            columnIndex = i3;
                        }
                        Context context = getContext();
                        UriParseType uriParseType = UriParseType.DEFAULT;
                        ArrayList<Object[]> albumData = getAlbumData(context, getIds(arrayList, uriParseType));
                        ArrayList<Object[]> artistData = getArtistData(getContext(), getIds(arrayList2, uriParseType));
                        ArrayList<Object[]> folderData = getFolderData(getContext(), getIds(arrayList3, uriParseType));
                        ArrayList<Object[]> playlistData = getPlaylistData(getContext(), getIds(arrayList4, UriParseType.PLAYLIST));
                        ArrayList<Object[]> smartPlaylistData = getSmartPlaylistData(getContext(), arrayList5);
                        ArrayList<Object[]> genreData = getGenreData(getContext(), getIds(arrayList6, UriParseType.GENRE));
                        TreeMap treeMap = new TreeMap(Collections.reverseOrder());
                        sortItemsDescending(treeMap, albumData);
                        sortItemsDescending(treeMap, artistData);
                        sortItemsDescending(treeMap, folderData);
                        sortItemsDescending(treeMap, playlistData);
                        sortItemsDescending(treeMap, smartPlaylistData);
                        sortItemsDescending(treeMap, genreData);
                        matrixCursor = getReturnCursorFromSortedMap(treeMap, parseInt);
                    }
                } catch (Throwable th) {
                    th = th;
                    matrixCursor = query;
                    if (matrixCursor != null) {
                        matrixCursor.close();
                    }
                    throw th;
                }
            }
            if (query != 0) {
                query.close();
            }
            if (matrixCursor != null) {
                matrixCursor.setNotificationUri(getContext().getContentResolver(), uri);
            }
            return matrixCursor;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        this.mDatabaseHelper.close();
        super.shutdown();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("Update not supported");
    }
}
