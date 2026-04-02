package com.sonyericsson.music.playqueue.provider;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.text.TextUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.FolderUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playqueue.provider.PlayqueueProvider;
import com.sonyericsson.music.playqueue.provider.PlayqueueStoreInternal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class PlayqueueProviderUtils {
    private static final String[] PROJECTION = {"_id", "album", "album_id", "artist", "artist_id", "duration", "title", "_data"};
    private static final String[] CLOUD_PROJECTION = {"_id", "album", "artist", "duration", "title", MusicInfoStore.CloudFiles.Columns.FILE_PATH, "art_path", MusicInfoStore.CloudFiles.Columns.METADATA_STATUS};
    static AtomicInteger sMemCacheIdCounter = new AtomicInteger();
    static AtomicInteger sInsertIdCounter = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.playqueue.provider.PlayqueueProviderUtils$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$playqueue$provider$PlayqueueProvider$TableType;

        static {
            int[] iArr = new int[PlayqueueProvider.TableType.values().length];
            $SwitchMap$com$sonyericsson$music$playqueue$provider$PlayqueueProvider$TableType = iArr;
            try {
                iArr[PlayqueueProvider.TableType.MEMCACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$playqueue$provider$PlayqueueProvider$TableType[PlayqueueProvider.TableType.INSERTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private PlayqueueProviderUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addEntryToMemCache(List<MemCacheEntry> list, ContentValues contentValues, int i, List<PlayqueueProvider.CacheInsertMapEntry> list2, PlayqueueProvider.InsertEntry insertEntry) {
        if (contentValues != null) {
            MemCacheEntry memCacheEntry = new MemCacheEntry();
            int andIncrement = sMemCacheIdCounter.getAndIncrement();
            long j = andIncrement;
            memCacheEntry.mId = j;
            memCacheEntry.mPlayOrder = i;
            memCacheEntry.mBackupPlayOrder = andIncrement;
            memCacheEntry.mAlbum = contentValues.getAsString("album");
            memCacheEntry.mArtist = contentValues.getAsString("artist");
            memCacheEntry.mTrackUri = contentValues.getAsString("track_uri");
            memCacheEntry.mTitle = contentValues.getAsString("title");
            memCacheEntry.mData = contentValues.getAsString("_data");
            memCacheEntry.mDuration = contentValues.getAsLong("duration").longValue();
            boolean z = true;
            memCacheEntry.mAvailable = !contentValues.containsKey("available") || contentValues.getAsLong("available").longValue() == 1;
            memCacheEntry.mAlbumId = contentValues.containsKey("album_id") ? contentValues.getAsLong("album_id").longValue() : -1L;
            memCacheEntry.mArtistId = contentValues.containsKey("artist_id") ? contentValues.getAsLong("artist_id").longValue() : -1L;
            if (!contentValues.containsKey(PlayqueueStoreInternal.Columns.HD_AUDIO) || contentValues.getAsInteger(PlayqueueStoreInternal.Columns.HD_AUDIO).intValue() != 1) {
                z = false;
            }
            memCacheEntry.mHDAudio = z;
            list.add(memCacheEntry);
            if (insertEntry != null) {
                list2.add(new PlayqueueProvider.CacheInsertMapEntry(j, insertEntry.mId, contentValues.containsKey(PlayqueueStoreInternal.Columns.SOURCE_PLAY_ORDER) ? contentValues.getAsInteger(PlayqueueStoreInternal.Columns.SOURCE_PLAY_ORDER).intValue() : 0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void correctPlayOrder(List<MemCacheEntry> list) {
        int i = 0;
        for (MemCacheEntry memCacheEntry : list) {
            memCacheEntry.mPlayOrder = i;
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<PlayqueueProvider.IdEntry> createListOfCloudItemsInPlayqueue(List<MemCacheEntry> list) {
        ArrayList arrayList = new ArrayList();
        for (MemCacheEntry memCacheEntry : list) {
            if (!TextUtils.isEmpty(memCacheEntry.mTrackUri) && DBUtils.isUriCloudFileType(memCacheEntry.mTrackUri)) {
                int trackIdFromTrackUri = getTrackIdFromTrackUri(memCacheEntry.mTrackUri);
                PlayqueueProvider.IdEntry idEntry = new PlayqueueProvider.IdEntry();
                idEntry.mId = memCacheEntry.mId;
                idEntry.mTrackId = trackIdFromTrackUri;
                arrayList.add(idEntry);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<PlayqueueProvider.IdEntry> createListOfMediaStoreItemsInPlayqueue(List<MemCacheEntry> list) {
        ArrayList arrayList = new ArrayList();
        String uri = MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI.toString();
        for (MemCacheEntry memCacheEntry : list) {
            if (memCacheEntry.mTrackUri.startsWith(uri)) {
                int trackIdFromTrackUri = getTrackIdFromTrackUri(memCacheEntry.mTrackUri);
                PlayqueueProvider.IdEntry idEntry = new PlayqueueProvider.IdEntry();
                idEntry.mId = memCacheEntry.mId;
                idEntry.mTrackId = trackIdFromTrackUri;
                arrayList.add(idEntry);
            }
        }
        return arrayList;
    }

    public static List<MemCacheEntry> createMemCache(List<MemCacheEntry> list, int i) {
        return (list == null || list.size() == 0) ? new ArrayList(i) : new ArrayList(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int findPositionForId(int i, List<MemCacheEntry> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).mId == i) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int findPositionForIdBinarySearch(int i, List<MemCacheEntry> list) {
        MemCacheEntry memCacheEntry = new MemCacheEntry();
        memCacheEntry.mId = i;
        return Collections.binarySearch(list, memCacheEntry, MemCacheEntry.sIdComparator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor getCloudItemsWithIds(Context context, List<String> list) {
        StringBuilder sb = new StringBuilder("_id IN (");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append("'");
            sb.append(it.next());
            sb.append("'");
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        sb.append(")");
        return context.getContentResolver().query(MusicInfoStore.CloudFiles.getContentUri(), CLOUD_PROJECTION, sb.toString(), null, "_id");
    }

    public static Cursor getInsertInfo(long j, String[] strArr, List<PlayqueueProvider.InsertEntry> list, List<PlayqueueProvider.CacheInsertMapEntry> list2) {
        String str;
        int i;
        int binarySearch = Collections.binarySearch(list2, new PlayqueueProvider.CacheInsertMapEntry(j, -1, -1), PlayqueueProvider.CacheInsertMapEntry.sIdComparator);
        MatrixCursor matrixCursor = null;
        if (binarySearch > -1) {
            PlayqueueProvider.CacheInsertMapEntry cacheInsertMapEntry = list2.get(binarySearch);
            int i2 = cacheInsertMapEntry.mInsertId;
            Iterator<PlayqueueProvider.InsertEntry> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                PlayqueueProvider.InsertEntry next = it.next();
                if (next.mId == i2) {
                    str = next.mUri;
                    break;
                }
            }
            i = cacheInsertMapEntry.mSourcePlayOrder;
        } else {
            str = null;
            i = -1;
        }
        if (str != null && i > -1) {
            matrixCursor = new MatrixCursor(strArr);
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArr) {
                if ("uri".equals(str2)) {
                    arrayList.add(str);
                } else if ("play_order".equals(str2)) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            matrixCursor.addRow(arrayList);
        }
        return matrixCursor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor getMediaStoreItemsWithIds(Context context, List<String> list) {
        StringBuilder sb = new StringBuilder("_id IN (");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append("'");
            sb.append(it.next());
            sb.append("'");
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        sb.append(")");
        try {
            return context.getContentResolver().query(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, PROJECTION, sb.toString(), null, "_id");
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    static int getTrackIdFromTrackUri(String str) {
        return Integer.parseInt(str.substring(str.lastIndexOf(FolderUtils.SLASH) + 1, str.length()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void insertAtPosition(int i, List<MemCacheEntry> list, List<MemCacheEntry> list2, ContentValues[] contentValuesArr, List<PlayqueueProvider.CacheInsertMapEntry> list3, PlayqueueProvider.InsertEntry insertEntry) {
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                list.add(list2.get(i2));
            }
        }
        for (ContentValues contentValues : contentValuesArr) {
            addEntryToMemCache(list, contentValues, list.size(), list3, insertEntry);
        }
        while (i < list2.size()) {
            MemCacheEntry memCacheEntry = list2.get(i);
            memCacheEntry.mPlayOrder = list.size();
            list.add(memCacheEntry);
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void resetIdCounter(PlayqueueProvider.TableType tableType, int i) {
        AtomicInteger atomicInteger;
        int i2 = AnonymousClass1.$SwitchMap$com$sonyericsson$music$playqueue$provider$PlayqueueProvider$TableType[tableType.ordinal()];
        if (i2 == 1) {
            atomicInteger = sMemCacheIdCounter;
        } else if (i2 != 2) {
            return;
        } else {
            atomicInteger = sInsertIdCounter;
        }
        atomicInteger.set(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int updateValues(int i, ContentValues contentValues, List<MemCacheEntry> list, Context context) {
        if (i >= 0 && i < list.size()) {
            MemCacheEntry memCacheEntry = list.get(i);
            MemCacheEntry memCacheEntry2 = new MemCacheEntry(memCacheEntry);
            memCacheEntry2.mAlbum = contentValues.getAsString("album");
            memCacheEntry2.mArtist = contentValues.getAsString("artist");
            memCacheEntry2.mTitle = contentValues.getAsString("title");
            Long asLong = contentValues.getAsLong("duration");
            memCacheEntry2.mDuration = asLong != null ? asLong.longValue() : 0L;
            memCacheEntry2.mAlbumId = contentValues.containsKey("album_id") ? contentValues.getAsLong("album_id").longValue() : -1L;
            memCacheEntry2.mArtistId = contentValues.containsKey("artist_id") ? contentValues.getAsLong("artist_id").longValue() : -1L;
            if (!memCacheEntry2.equals(memCacheEntry)) {
                list.set(i, memCacheEntry2);
                return 1;
            }
        }
        return 0;
    }
}
