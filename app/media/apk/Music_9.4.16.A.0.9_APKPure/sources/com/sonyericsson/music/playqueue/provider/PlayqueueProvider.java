package com.sonyericsson.music.playqueue.provider;

import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.UriMatcher;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.sonyericsson.music.Constants;
import com.sonyericsson.music.MusicApplication;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.SettingsStore;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playqueue.PlayqueueStore;
import com.sonyericsson.music.playqueue.provider.PlayqueueStoreInternal;
import com.sonyericsson.music.playqueue.provider.UpdatePlayQueueItems;
import com.sonymobile.music.common.ProcessUtils;
import com.sonymobile.music.common.ServiceProcessPreferenceUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
/* loaded from: classes.dex */
public class PlayqueueProvider extends ContentProvider {
    private static final int MATCH_ENTRY_SOURCE_ID = 20;
    private static final int MATCH_LAST_PLAYED_INFO = 10;
    private static final int MATCH_PATH_PLAYQUEUE = 0;
    private static final int MATCH_PATH_PLAYQUEUE_ID = 1;
    private static final String PATH_PLAYQUEUE = "playqueue";
    private static final String PATH_PLAYQUEUE_ID = "playqueue/#";
    private static final String QUERY_PARAMETER_OBSERVER_REGISTRATION = "register_observer";
    private static final int REGISTER_OBSERVERS = 8;
    private static final int SAVE_CACHE = 1;
    public static final String START_UPDATE_CACHE_AND_OBSERVER_REGISTRATION = "start_update_cache_and_register_observer";
    private static final int SYNC_PLAYQUEUE_ALL = 7;
    private static final int SYNC_PLAYQUEUE_CLOUD = 5;
    private static final int SYNC_PLAYQUEUE_CLOUD_FORCED = 6;
    private static final int SYNC_PLAYQUEUE_MEDIASTORE = 3;
    private static final int SYNC_PLAYQUEUE_MEDIASTORE_FORCED = 4;
    private static final int UNREGISTER_OBSERVERS = 9;
    private static final int UPDATE_CACHE = 2;
    public static final String UPDATE_READ_AUDIO_ALLOWED = "update_read_audio_allowed";
    List<CacheInsertMapEntry> mCacheInsertMap;
    volatile PlayqueueDatabaseHelper mDatabaseHelper;
    List<InsertEntry> mInserts;
    List<MemCacheEntry> mMemCache;
    private static final String[] ENTRY_SOURCE_PROJECTION = {"_id", "uri", "play_order"};
    private static volatile boolean sTestMode = false;
    private UriMatcher mUriMatcher = new UriMatcher(-1);
    private volatile boolean mTestMode = false;
    final Object mMemCacheLock = new Object();
    final Object mMediaContentObserverExternalLock = new Object();
    final Object mCloudContentObserverExternalLock = new Object();
    final MediaExternalContentObserver mMediaContentObserverExternal = new MediaExternalContentObserver();
    private boolean mRegisteredMediaExternalContentObserver = false;
    private final CloudContentObserver mCloudContentObserver = new CloudContentObserver();
    private boolean mRegisteredCloudContentObserver = false;
    private boolean mMediaStoreReceiverRegistered = false;
    final CountDownLatch mLatch = new CountDownLatch(1);
    private final BroadcastReceiver mMediaStoreScannerReceiver = new BroadcastReceiver() { // from class: com.sonyericsson.music.playqueue.provider.PlayqueueProvider.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.MEDIA_SCANNER_STARTED".equals(action)) {
                PlayqueueProvider.this.unregisterMediaExternalContentObserver();
            } else if ("android.intent.action.MEDIA_SCANNER_FINISHED".equals(action)) {
                PlayqueueProvider.this.registerMediaExternalContentObserver();
                if (PlayqueueProvider.this.mSyncHandler.hasMessages(4)) {
                    return;
                }
                PlayqueueProvider.this.mSyncHandler.removeMessages(3);
                PlayqueueProvider.this.mSyncHandler.sendMessageDelayed(PlayqueueProvider.this.mSyncHandler.obtainMessage(3), 300L);
            }
        }
    };
    final PlayQueueProviderHandler mSyncHandler = PlayQueueProviderHandler.createPlayQueueProviderHandler(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class CacheInsertMapEntry {
        static final Comparator<CacheInsertMapEntry> sIdComparator = new Comparator<CacheInsertMapEntry>() { // from class: com.sonyericsson.music.playqueue.provider.PlayqueueProvider.CacheInsertMapEntry.1
            @Override // java.util.Comparator
            public int compare(CacheInsertMapEntry cacheInsertMapEntry, CacheInsertMapEntry cacheInsertMapEntry2) {
                return (int) (cacheInsertMapEntry.mId - cacheInsertMapEntry2.mId);
            }
        };
        final long mId;
        int mInsertId;
        int mSourcePlayOrder;

        /* JADX INFO: Access modifiers changed from: package-private */
        public CacheInsertMapEntry(long j, int i, int i2) {
            this.mId = j;
            this.mInsertId = i;
            this.mSourcePlayOrder = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CacheInsertMapEntry) && ((CacheInsertMapEntry) obj).mId == this.mId;
        }

        public int hashCode() {
            return (int) this.mId;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class CloudContentObserver extends ContentObserver {
        private static final long CONSECUTIVE_CALLS_LIMIT = 10;
        private static final long POST_DELAY_MS = 300;
        private int mNbrOfCalls;

        public CloudContentObserver() {
            super(null);
            this.mNbrOfCalls = 0;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            PlayqueueProvider.this.mSyncHandler.removeMessages(5);
            if (PlayqueueProvider.this.mSyncHandler.hasMessages(6)) {
                return;
            }
            int i = this.mNbrOfCalls + 1;
            this.mNbrOfCalls = i;
            if (i % CONSECUTIVE_CALLS_LIMIT == 0) {
                PlayqueueProvider.this.mSyncHandler.sendMessage(PlayqueueProvider.this.mSyncHandler.obtainMessage(6));
                return;
            }
            PlayqueueProvider.this.mSyncHandler.sendMessageDelayed(PlayqueueProvider.this.mSyncHandler.obtainMessage(5), POST_DELAY_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class IdEntry implements Comparable<IdEntry> {
        long mId;
        int mTrackId;

        @Override // java.lang.Comparable
        public int compareTo(IdEntry idEntry) {
            return this.mTrackId - idEntry.mTrackId;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class InsertEntry {
        final int mId;
        final String mUri;

        InsertEntry(int i, String str) {
            this.mId = i;
            this.mUri = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class MediaExternalContentObserver extends ContentObserver {
        private static final long CONSECUTIVE_CALLS_LIMIT = 10;
        private static final long POST_DELAY_MS = 300;
        private int mNbrOfCalls;
        private long mStart;

        public MediaExternalContentObserver() {
            super(null);
            this.mStart = 0L;
            this.mNbrOfCalls = 0;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            PlayqueueProvider.this.mSyncHandler.removeMessages(3);
            if (PlayqueueProvider.this.mSyncHandler.hasMessages(4)) {
                return;
            }
            int i = this.mNbrOfCalls + 1;
            this.mNbrOfCalls = i;
            if (i % CONSECUTIVE_CALLS_LIMIT == 0) {
                PlayqueueProvider.this.mSyncHandler.sendMessage(PlayqueueProvider.this.mSyncHandler.obtainMessage(4));
                return;
            }
            PlayqueueProvider.this.mSyncHandler.sendMessageDelayed(PlayqueueProvider.this.mSyncHandler.obtainMessage(3), POST_DELAY_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class PlayQueueProviderHandler extends Handler {
        private final PlayqueueProvider mPlayQueueProvider;

        private PlayQueueProviderHandler(Looper looper, PlayqueueProvider playqueueProvider) {
            super(looper);
            this.mPlayQueueProvider = playqueueProvider;
        }

        public static PlayQueueProviderHandler createPlayQueueProviderHandler(PlayqueueProvider playqueueProvider) {
            HandlerThread handlerThread = new HandlerThread("PlayqueueProvider:SyncHandler", 10);
            handlerThread.start();
            return new PlayQueueProviderHandler(handlerThread.getLooper(), playqueueProvider);
        }

        private void readPersistentData() {
            PlayqueueProvider playqueueProvider;
            int i;
            SQLiteDatabase sQLiteDatabase;
            ArrayList arrayList;
            ArrayList arrayList2;
            int i2;
            ArrayList arrayList3;
            PlayqueueProvider playqueueProvider2 = this.mPlayQueueProvider;
            SystemClock.elapsedRealtime();
            SQLiteDatabase tryGetReadableDatabase = tryGetReadableDatabase();
            Cursor query = tryGetReadableDatabase != null ? tryGetReadableDatabase.query("playqueue", null, null, null, null, null, "play_order ASC") : null;
            if (query != null) {
                try {
                    ArrayList arrayList4 = new ArrayList(query.getCount());
                    int columnIndex = query.getColumnIndex("_id");
                    int columnIndex2 = query.getColumnIndex("album");
                    int columnIndex3 = query.getColumnIndex("artist");
                    int columnIndex4 = query.getColumnIndex("duration");
                    int columnIndex5 = query.getColumnIndex("play_order");
                    int columnIndex6 = query.getColumnIndex("title");
                    int columnIndex7 = query.getColumnIndex("_data");
                    int columnIndex8 = query.getColumnIndex("track_uri");
                    int columnIndex9 = query.getColumnIndex("backup_play_order");
                    int columnIndex10 = query.getColumnIndex("album_id");
                    int columnIndex11 = query.getColumnIndex("artist_id");
                    int columnIndex12 = query.getColumnIndex(PlayqueueStoreInternal.Columns.HD_AUDIO);
                    playqueueProvider = playqueueProvider2;
                    i = 0;
                    while (query.moveToNext()) {
                        SQLiteDatabase sQLiteDatabase2 = tryGetReadableDatabase;
                        MemCacheEntry memCacheEntry = new MemCacheEntry();
                        ArrayList arrayList5 = arrayList4;
                        int i3 = query.getInt(columnIndex);
                        int i4 = columnIndex10;
                        memCacheEntry.mId = i3;
                        i = Math.max(i, i3);
                        memCacheEntry.mAlbum = query.getString(columnIndex2);
                        memCacheEntry.mArtist = query.getString(columnIndex3);
                        memCacheEntry.mDuration = query.getLong(columnIndex4);
                        memCacheEntry.mPlayOrder = query.getInt(columnIndex5);
                        memCacheEntry.mTitle = query.getString(columnIndex6);
                        memCacheEntry.mData = query.getString(columnIndex7);
                        memCacheEntry.mTrackUri = query.getString(columnIndex8);
                        memCacheEntry.mBackupPlayOrder = query.getInt(columnIndex9);
                        memCacheEntry.mAvailable = true;
                        memCacheEntry.mAlbumId = query.getLong(i4);
                        int i5 = columnIndex;
                        columnIndex11 = columnIndex11;
                        memCacheEntry.mArtistId = query.getLong(columnIndex11);
                        memCacheEntry.mHDAudio = query.getInt(columnIndex12) == 1;
                        arrayList5.add(memCacheEntry);
                        arrayList4 = arrayList5;
                        columnIndex = i5;
                        tryGetReadableDatabase = sQLiteDatabase2;
                        columnIndex10 = i4;
                    }
                    sQLiteDatabase = tryGetReadableDatabase;
                    query.close();
                    arrayList = arrayList4;
                } finally {
                }
            } else {
                playqueueProvider = playqueueProvider2;
                sQLiteDatabase = tryGetReadableDatabase;
                arrayList = new ArrayList(0);
                i = 0;
            }
            if (sQLiteDatabase != null) {
                query = sQLiteDatabase.query("inserts", null, null, null, null, null, "_id ASC");
            }
            if (query != null) {
                try {
                    ArrayList arrayList6 = new ArrayList(query.getCount());
                    int columnIndex13 = query.getColumnIndex("_id");
                    int columnIndex14 = query.getColumnIndex("uri");
                    int i6 = 0;
                    while (query.moveToNext()) {
                        int i7 = query.getInt(columnIndex13);
                        i6 = Math.max(i6, i7);
                        arrayList6.add(new InsertEntry(i7, query.getString(columnIndex14)));
                    }
                    query.close();
                    arrayList2 = arrayList6;
                    i2 = i6;
                } finally {
                }
            } else {
                arrayList2 = new ArrayList(0);
                i2 = 0;
            }
            if (sQLiteDatabase != null) {
                query = sQLiteDatabase.query("playqueue_inserts_map", null, null, null, null, null, "_id ASC");
            }
            if (query != null) {
                try {
                    arrayList3 = new ArrayList(query.getCount());
                    int columnIndex15 = query.getColumnIndex("_id");
                    int columnIndex16 = query.getColumnIndex("insert_id");
                    int columnIndex17 = query.getColumnIndex("play_order");
                    while (query.moveToNext()) {
                        arrayList3.add(new CacheInsertMapEntry(query.getInt(columnIndex15), query.getInt(columnIndex16), query.getInt(columnIndex17)));
                    }
                } finally {
                }
            } else {
                arrayList3 = new ArrayList(0);
            }
            PlayqueueProvider playqueueProvider3 = playqueueProvider;
            synchronized (playqueueProvider3.mMemCacheLock) {
                playqueueProvider3.mMemCache = arrayList;
                playqueueProvider3.mCacheInsertMap = arrayList3;
                playqueueProvider3.mInserts = arrayList2;
                PlayqueueProviderUtils.resetIdCounter(TableType.MEMCACHE, i + 1);
                PlayqueueProviderUtils.resetIdCounter(TableType.INSERTS, i2 + 1);
            }
            playqueueProvider3.mLatch.countDown();
        }

        private void saveCache(Message message) {
            PlayqueueProvider playqueueProvider = this.mPlayQueueProvider;
            SystemClock.elapsedRealtime();
            SQLiteDatabase writableDatabase = playqueueProvider.mDatabaseHelper.getWritableDatabase();
            writableDatabase.beginTransaction();
            SaveObject saveObject = (SaveObject) message.obj;
            List<MemCacheEntry> list = saveObject.mMemCache;
            List<InsertEntry> list2 = saveObject.mInserts;
            List<CacheInsertMapEntry> list3 = saveObject.mCacheInsertMap;
            try {
                writableDatabase.execSQL("DELETE FROM playqueue");
                writableDatabase.execSQL("DELETE FROM inserts");
                writableDatabase.execSQL("DELETE FROM playqueue_inserts_map");
                for (MemCacheEntry memCacheEntry : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_id", Long.valueOf(memCacheEntry.mId));
                    contentValues.put("album", memCacheEntry.mAlbum);
                    contentValues.put("artist", memCacheEntry.mArtist);
                    contentValues.put("duration", Long.valueOf(memCacheEntry.mDuration));
                    contentValues.put("play_order", Integer.valueOf(memCacheEntry.mPlayOrder));
                    contentValues.put("title", memCacheEntry.mTitle);
                    contentValues.put("_data", memCacheEntry.mData);
                    contentValues.put("track_uri", memCacheEntry.mTrackUri);
                    contentValues.put("backup_play_order", Integer.valueOf(memCacheEntry.mBackupPlayOrder));
                    contentValues.put("album_id", Long.valueOf(memCacheEntry.mAlbumId));
                    contentValues.put("artist_id", Long.valueOf(memCacheEntry.mArtistId));
                    contentValues.put(PlayqueueStoreInternal.Columns.HD_AUDIO, Integer.valueOf(memCacheEntry.mHDAudio ? 1 : 0));
                    writableDatabase.insert("playqueue", null, contentValues);
                }
                for (InsertEntry insertEntry : list2) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("_id", Integer.valueOf(insertEntry.mId));
                    contentValues2.put("uri", insertEntry.mUri);
                    writableDatabase.insert("inserts", null, contentValues2);
                }
                for (CacheInsertMapEntry cacheInsertMapEntry : list3) {
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put("_id", Long.valueOf(cacheInsertMapEntry.mId));
                    contentValues3.put("insert_id", Integer.valueOf(cacheInsertMapEntry.mInsertId));
                    contentValues3.put("play_order", Integer.valueOf(cacheInsertMapEntry.mSourcePlayOrder));
                    writableDatabase.insert("playqueue_inserts_map", null, contentValues3);
                }
                writableDatabase.setTransactionSuccessful();
                try {
                    if (writableDatabase.inTransaction()) {
                        writableDatabase.endTransaction();
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                try {
                    if (writableDatabase.inTransaction()) {
                        writableDatabase.endTransaction();
                    }
                } catch (Exception unused2) {
                }
                throw th;
            }
        }

        private SQLiteDatabase tryGetReadableDatabase() {
            PlayqueueProvider playqueueProvider = this.mPlayQueueProvider;
            for (int i = 5; i > 0; i--) {
                try {
                    return playqueueProvider.mDatabaseHelper.getReadableDatabase();
                } catch (SQLiteDatabaseLockedException unused) {
                    Log.w(Constants.LOG_TAG, "Failed to open playqueue, attempts remaining: " + i);
                    try {
                        Thread.sleep(450L);
                    } catch (InterruptedException unused2) {
                        Log.w(Constants.LOG_TAG, "Failed to sleep.");
                    }
                }
            }
            Log.w(Constants.LOG_TAG, "Failed to open playqueue, giving up.");
            return null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            PlayqueueProvider playqueueProvider = this.mPlayQueueProvider;
            if (MusicUtils.mlcUserNotAllowedReadAudio(playqueueProvider.getContext()) || playqueueProvider.mTestMode) {
                return;
            }
            switch (message.what) {
                case 1:
                    saveCache(message);
                    return;
                case 2:
                    readPersistentData();
                    obtainMessage(7).sendToTarget();
                    return;
                case 3:
                case 4:
                    if (DBUtils.isMediaScannerScanning(playqueueProvider.getContext().getContentResolver(), playqueueProvider.getContext())) {
                        return;
                    }
                    playqueueProvider.updatePlayqueueMediaStore(playqueueProvider.getContext());
                    return;
                case 5:
                case 6:
                    break;
                case 7:
                    playqueueProvider.removeNonMusicPlayerItems(playqueueProvider.getContext());
                    playqueueProvider.updatePlayqueueMediaStore(playqueueProvider.getContext());
                    break;
                case 8:
                    playqueueProvider.registerObservers();
                    return;
                case 9:
                    playqueueProvider.unregisterObservers();
                    return;
                default:
                    return;
            }
            playqueueProvider.updatePlayqueueCloudMusicInfoStore(playqueueProvider.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SaveObject {
        final List<CacheInsertMapEntry> mCacheInsertMap;
        final List<InsertEntry> mInserts;
        final List<MemCacheEntry> mMemCache;

        SaveObject(List<MemCacheEntry> list, List<InsertEntry> list2, List<CacheInsertMapEntry> list3) {
            this.mMemCache = list;
            this.mInserts = list2;
            this.mCacheInsertMap = list3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum TableType {
        MEMCACHE,
        INSERTS,
        CACHE_INSERT_MAP
    }

    static void enableTestMode(boolean z) {
        sTestMode = z;
    }

    public static Uri getContentUriRegisterObserver(Context context) {
        return getPlayqueueContentUri(context).buildUpon().appendQueryParameter("register_observer", SettingsStore.Preferences.Columns.VALUE).build();
    }

    public static Uri getPlayqueueContentUri(Context context) {
        return Uri.parse("content://" + context.getString(R.string.playqueue_provider) + "/playqueue");
    }

    private int move(String str, ContentValues contentValues) {
        int i = 0;
        if (contentValues.containsKey("play_order")) {
            int intValue = contentValues.getAsInteger("play_order").intValue();
            int parseInt = Integer.parseInt(str);
            if (intValue == parseInt) {
                return 0;
            }
            ArrayList arrayList = new ArrayList(this.mMemCache);
            Iterator it = arrayList.iterator();
            if (parseInt < intValue) {
                while (it.hasNext()) {
                    MemCacheEntry memCacheEntry = (MemCacheEntry) it.next();
                    int i2 = memCacheEntry.mPlayOrder;
                    if (i2 == parseInt) {
                        memCacheEntry.mPlayOrder = intValue;
                    } else if (i2 > parseInt && i2 <= intValue) {
                        memCacheEntry.mPlayOrder = i2 - 1;
                    }
                }
                i = (intValue - parseInt) + 1;
            } else {
                while (it.hasNext()) {
                    MemCacheEntry memCacheEntry2 = (MemCacheEntry) it.next();
                    int i3 = memCacheEntry2.mPlayOrder;
                    if (i3 == parseInt) {
                        memCacheEntry2.mPlayOrder = intValue;
                    } else if (i3 >= intValue && i3 < parseInt) {
                        memCacheEntry2.mPlayOrder = i3 + 1;
                    }
                }
                i = (parseInt - intValue) + 1;
            }
            Collections.sort(arrayList, MemCacheEntry.sPlayOrderComparator);
            this.mMemCache = arrayList;
        }
        return i;
    }

    private void registerCloudContentObserver() {
        synchronized (this.mCloudContentObserverExternalLock) {
            try {
                if (!this.mRegisteredCloudContentObserver) {
                    getContext().getContentResolver().registerContentObserver(MusicInfoStore.CloudFiles.getContentUri(), true, this.mCloudContentObserver);
                    this.mRegisteredCloudContentObserver = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerMediaExternalContentObserver() {
        synchronized (this.mMediaContentObserverExternalLock) {
            try {
                if (!this.mRegisteredMediaExternalContentObserver) {
                    getContext().getContentResolver().registerContentObserver(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, false, this.mMediaContentObserverExternal);
                    this.mRegisteredMediaExternalContentObserver = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerObservers() {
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
        registerCloudContentObserver();
    }

    private void unregisterCloudContentObserver() {
        synchronized (this.mCloudContentObserverExternalLock) {
            try {
                if (this.mRegisteredCloudContentObserver) {
                    getContext().getContentResolver().unregisterContentObserver(this.mCloudContentObserver);
                    this.mRegisteredCloudContentObserver = false;
                }
            } catch (Throwable th) {
                throw th;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterObservers() {
        Context context = getContext();
        if (this.mMediaStoreReceiverRegistered) {
            context.unregisterReceiver(this.mMediaStoreScannerReceiver);
            this.mMediaStoreReceiverRegistered = false;
        }
        unregisterMediaExternalContentObserver();
        unregisterCloudContentObserver();
    }

    private void updateDatabase() {
        Message obtainMessage = this.mSyncHandler.obtainMessage(1);
        obtainMessage.obj = new SaveObject(this.mMemCache != null ? new ArrayList(this.mMemCache) : Collections.EMPTY_LIST, this.mInserts != null ? new ArrayList(this.mInserts) : Collections.EMPTY_LIST, this.mCacheInsertMap != null ? new ArrayList(this.mCacheInsertMap) : Collections.EMPTY_LIST);
        obtainMessage.sendToTarget();
    }

    private void updatePlayqueue(UpdatePlayQueueItems updatePlayQueueItems, Context context) {
        synchronized (this.mMemCacheLock) {
            try {
                List<MemCacheEntry> updatePlayqueue = updatePlayQueueItems.updatePlayqueue(context, this.mMemCache, this.mCacheInsertMap);
                if (updatePlayqueue != null) {
                    this.mMemCache = updatePlayqueue;
                    context.getContentResolver().notifyChange(getPlayqueueContentUri(context), null);
                    updateDatabase();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayqueueCloudMusicInfoStore(Context context) {
        updatePlayqueue(new UpdatePlayQueueItems.UpdateCloudStoreItemsInPlayqueue(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayqueueMediaStore(Context context) {
        updatePlayqueue(new UpdatePlayQueueItems.UpdateMediaStoreItemsInPlayqueue(), context);
    }

    private void waitForPersistentData() {
        try {
            this.mLatch.await();
        } catch (InterruptedException unused) {
        }
    }

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        InsertEntry insertEntry;
        int i = 0;
        if (Binder.getCallingUid() != Process.myUid()) {
            Log.w(Constants.LOG_TAG, "Unauthorized write attempt blocked");
            return 0;
        }
        waitForPersistentData();
        if (contentValuesArr == null || contentValuesArr.length == 0) {
            return 0;
        }
        int match = this.mUriMatcher.match(uri);
        if (match == 0) {
            synchronized (this.mMemCacheLock) {
                try {
                    int size = this.mMemCache.size();
                    if (contentValuesArr.length > 0) {
                        String queryParameter = uri.getQueryParameter("insert_id");
                        if (queryParameter != null) {
                            InsertEntry insertEntry2 = new InsertEntry(PlayqueueProviderUtils.sInsertIdCounter.getAndIncrement(), queryParameter);
                            this.mInserts.add(insertEntry2);
                            insertEntry = insertEntry2;
                        } else {
                            insertEntry = null;
                        }
                        String queryParameter2 = uri.getQueryParameter(PlayqueueStoreInternal.QUERY_PARAMETER_POSITION);
                        if (queryParameter2 != null) {
                            int parseInt = Integer.parseInt(queryParameter2);
                            if (parseInt <= this.mMemCache.size()) {
                                ArrayList arrayList = new ArrayList(this.mMemCache.size());
                                PlayqueueProviderUtils.insertAtPosition(parseInt, arrayList, this.mMemCache, contentValuesArr, this.mCacheInsertMap, insertEntry);
                                this.mMemCache = arrayList;
                            }
                        } else {
                            List<MemCacheEntry> createMemCache = PlayqueueProviderUtils.createMemCache(this.mMemCache, 0);
                            for (ContentValues contentValues : contentValuesArr) {
                                PlayqueueProviderUtils.addEntryToMemCache(createMemCache, contentValues, createMemCache.size(), this.mCacheInsertMap, insertEntry);
                            }
                            if (uri.getQueryParameter("shuffle") != null) {
                                Collections.shuffle(createMemCache);
                                for (MemCacheEntry memCacheEntry : createMemCache) {
                                    memCacheEntry.mPlayOrder = i;
                                    i++;
                                }
                            }
                            this.mMemCache = createMemCache;
                        }
                        i = this.mMemCache.size() - size;
                    }
                    if (i > 0) {
                        updateDatabase();
                    }
                } finally {
                }
            }
        } else if (match != 1) {
            Log.w(Constants.LOG_TAG, "bulkInsert, unexpected uri: " + uri);
        }
        if (i > 0) {
            getContext().getContentResolver().notifyChange(uri, null);
        }
        return i;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        boolean isRunningInServiceProcess = ProcessUtils.isRunningInServiceProcess(getContext());
        if (!str.equals(START_UPDATE_CACHE_AND_OBSERVER_REGISTRATION)) {
            if (str.equals(UPDATE_READ_AUDIO_ALLOWED) && isRunningInServiceProcess && !ServiceProcessPreferenceUtils.isAllowReadAudio(getContext())) {
                ServiceProcessPreferenceUtils.setAllowReadAudio(getContext(), true);
                Context context = getContext();
                Objects.requireNonNull(context);
                ((MusicApplication) context.getApplicationContext()).setAllowReadAudio(true);
            }
            return super.call(str, str2, bundle);
        }
        this.mSyncHandler.sendMessageDelayed(this.mSyncHandler.obtainMessage(2), 300L);
        this.mSyncHandler.sendMessageDelayed(this.mSyncHandler.obtainMessage(8), 300L);
        return super.call(str, str2, bundle);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        int i = 0;
        int i2 = 0;
        i = 0;
        if (Binder.getCallingUid() != Process.myUid()) {
            Log.w(Constants.LOG_TAG, "Unauthorized write attempt blocked");
            return 0;
        } else if (uri.getQueryParameter("register_observer") != null) {
            this.mSyncHandler.obtainMessage(9).sendToTarget();
            return 0;
        } else {
            waitForPersistentData();
            int match = this.mUriMatcher.match(uri);
            int i3 = 1;
            if (match == 0) {
                synchronized (this.mMemCacheLock) {
                    try {
                        if (this.mMemCache != null) {
                            String queryParameter = uri.getQueryParameter(PlayqueueStoreInternal.QUERY_PARAMETER_POSITION);
                            if (queryParameter != null) {
                                int parseInt = Integer.parseInt(queryParameter);
                                if (parseInt < this.mMemCache.size()) {
                                    List<MemCacheEntry> createMemCache = PlayqueueProviderUtils.createMemCache(this.mMemCache, 0);
                                    PlayqueueProviderUtils.correctPlayOrder(createMemCache);
                                    this.mMemCache = createMemCache;
                                    int binarySearch = Collections.binarySearch(this.mCacheInsertMap, new CacheInsertMapEntry(createMemCache.remove(parseInt).mId, -1, -1), CacheInsertMapEntry.sIdComparator);
                                    if (binarySearch > -1) {
                                        this.mCacheInsertMap.remove(binarySearch);
                                    }
                                }
                            } else {
                                PlayqueueProviderUtils.resetIdCounter(TableType.MEMCACHE, 0);
                                i3 = this.mMemCache.size();
                                this.mMemCache = new ArrayList();
                                this.mCacheInsertMap = new ArrayList();
                                PlayqueueProviderUtils.resetIdCounter(TableType.INSERTS, 0);
                                this.mInserts = new ArrayList();
                            }
                            i = i3;
                        }
                        if (i > 0) {
                            updateDatabase();
                        }
                    } finally {
                    }
                }
            } else if (match != 1) {
                Log.w(Constants.LOG_TAG, "delete, unexpected uri: " + uri);
            } else {
                synchronized (this.mMemCacheLock) {
                    try {
                        List<MemCacheEntry> createMemCache2 = PlayqueueProviderUtils.createMemCache(this.mMemCache, 0);
                        MemCacheEntry memCacheEntry = new MemCacheEntry();
                        memCacheEntry.mId = Long.parseLong(uri.getLastPathSegment());
                        ?? remove = createMemCache2.remove(memCacheEntry);
                        if (remove > 0) {
                            PlayqueueProviderUtils.correctPlayOrder(createMemCache2);
                            this.mMemCache = createMemCache2;
                            updateDatabase();
                        }
                    } finally {
                    }
                }
            }
            if (i2 > 0) {
                getContext().getContentResolver().notifyChange(uri, null);
            }
            return i2;
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int match = this.mUriMatcher.match(uri);
        if (match != 0) {
            if (match != 1) {
                if (match != 10) {
                    return null;
                }
                return PlayqueueStoreInternal.LastPlayed.CONTENT_TYPE;
            }
            return PlayqueueStore.Playqueue.CONTENT_ITEM_TYPE;
        }
        return PlayqueueStore.Playqueue.CONTENT_TYPE;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.net.Uri insert(android.net.Uri r12, android.content.ContentValues r13) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.playqueue.provider.PlayqueueProvider.insert(android.net.Uri, android.content.ContentValues):android.net.Uri");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        String string = getContext().getString(R.string.playqueue_provider);
        this.mUriMatcher.addURI(string, "playqueue", 0);
        this.mUriMatcher.addURI(string, PATH_PLAYQUEUE_ID, 1);
        this.mUriMatcher.addURI(string, "lastplayed", 10);
        this.mUriMatcher.addURI(string, "playqueue_entry_source/#", 20);
        this.mTestMode = sTestMode;
        if (this.mTestMode) {
            synchronized (this.mMemCacheLock) {
                this.mMemCache = new ArrayList();
                this.mInserts = new ArrayList();
                this.mCacheInsertMap = new ArrayList();
            }
            this.mLatch.countDown();
        }
        this.mDatabaseHelper = new PlayqueueDatabaseHelper(getContext());
        this.mSyncHandler.obtainMessage(2).sendToTarget();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
        if (com.sonyericsson.music.common.PermissionUtils.isPermissionGrantedForPackage(getContext().getPackageManager(), getCallingPackage(), com.sonyericsson.music.common.PermissionUtils.getStoragePermissionString(false)) != false) goto L30;
     */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.database.Cursor query(android.net.Uri r9, java.lang.String[] r10, java.lang.String r11, java.lang.String[] r12, java.lang.String r13) {
        /*
            r8 = this;
            r8.waitForPersistentData()
            android.content.UriMatcher r0 = r8.mUriMatcher
            int r0 = r0.match(r9)
            r1 = 0
            if (r0 == 0) goto L7e
            r2 = 10
            if (r0 == r2) goto L58
            r11 = 20
            if (r0 == r11) goto L16
            goto La4
        L16:
            int r11 = android.os.Binder.getCallingUid()
            int r12 = android.os.Process.myUid()
            if (r11 != r12) goto La4
            if (r10 != 0) goto L24
            java.lang.String[] r10 = com.sonyericsson.music.playqueue.provider.PlayqueueProvider.ENTRY_SOURCE_PROJECTION
        L24:
            java.lang.String r11 = r9.getLastPathSegment()
            int r11 = java.lang.Integer.parseInt(r11)
            java.util.ArrayList r12 = new java.util.ArrayList
            java.util.List<com.sonyericsson.music.playqueue.provider.MemCacheEntry> r13 = r8.mMemCache
            r12.<init>(r13)
            java.util.ArrayList r13 = new java.util.ArrayList
            java.util.List<com.sonyericsson.music.playqueue.provider.PlayqueueProvider$CacheInsertMapEntry> r0 = r8.mCacheInsertMap
            r13.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.sonyericsson.music.playqueue.provider.PlayqueueProvider$InsertEntry> r2 = r8.mInserts
            r0.<init>(r2)
            int r2 = r12.size()
            if (r11 >= r2) goto L4e
            java.lang.Object r11 = r12.get(r11)
            com.sonyericsson.music.playqueue.provider.MemCacheEntry r11 = (com.sonyericsson.music.playqueue.provider.MemCacheEntry) r11
            goto L4f
        L4e:
            r11 = r1
        L4f:
            if (r11 == 0) goto La4
            long r11 = r11.mId
            android.database.Cursor r1 = com.sonyericsson.music.playqueue.provider.PlayqueueProviderUtils.getInsertInfo(r11, r10, r0, r13)
            goto La4
        L58:
            int r9 = android.os.Binder.getCallingUid()
            int r0 = android.os.Process.myUid()
            if (r9 != r0) goto L7d
            com.sonyericsson.music.playqueue.provider.PlayqueueDatabaseHelper r9 = r8.mDatabaseHelper
            android.database.sqlite.SQLiteDatabase r1 = r9.getReadableDatabase()
            android.database.sqlite.SQLiteQueryBuilder r0 = new android.database.sqlite.SQLiteQueryBuilder
            r0.<init>()
            java.lang.String r9 = "last_played"
            r0.setTables(r9)
            r5 = 0
            r6 = 0
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r13
            android.database.Cursor r9 = r0.query(r1, r2, r3, r4, r5, r6, r7)
            return r9
        L7d:
            return r1
        L7e:
            boolean r11 = r8.mTestMode
            if (r11 != 0) goto L99
            java.lang.String r11 = r8.getCallingPackage()
            android.content.Context r12 = r8.getContext()
            android.content.pm.PackageManager r12 = r12.getPackageManager()
            r13 = 0
            java.lang.String r13 = com.sonyericsson.music.common.PermissionUtils.getStoragePermissionString(r13)
            boolean r11 = com.sonyericsson.music.common.PermissionUtils.isPermissionGrantedForPackage(r12, r11, r13)
            if (r11 == 0) goto La4
        L99:
            java.util.List<com.sonyericsson.music.playqueue.provider.MemCacheEntry> r11 = r8.mMemCache
            if (r11 == 0) goto La4
            com.sonyericsson.music.playqueue.provider.PlayqueueCursor r1 = new com.sonyericsson.music.playqueue.provider.PlayqueueCursor
            java.util.List<com.sonyericsson.music.playqueue.provider.MemCacheEntry> r11 = r8.mMemCache
            r1.<init>(r11, r10)
        La4:
            if (r1 == 0) goto Lb1
            android.content.Context r10 = r8.getContext()
            android.content.ContentResolver r10 = r10.getContentResolver()
            r1.setNotificationUri(r10, r9)
        Lb1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.playqueue.provider.PlayqueueProvider.query(android.net.Uri, java.lang.String[], java.lang.String, java.lang.String[], java.lang.String):android.database.Cursor");
    }

    void removeNonMusicPlayerItems(Context context) {
        synchronized (this.mMemCacheLock) {
            try {
                List<MemCacheEntry> list = this.mMemCache;
                if (list != null && list.size() != 0) {
                    boolean z = false;
                    List<MemCacheEntry> createMemCache = PlayqueueProviderUtils.createMemCache(this.mMemCache, 0);
                    ArrayList<MemCacheEntry> arrayList = new ArrayList();
                    for (MemCacheEntry memCacheEntry : createMemCache) {
                        if (!DBUtils.isPlayQueueModeUri(context, Uri.parse(memCacheEntry.mTrackUri))) {
                            arrayList.add(memCacheEntry);
                        }
                    }
                    for (MemCacheEntry memCacheEntry2 : arrayList) {
                        createMemCache.remove(memCacheEntry2);
                        z = true;
                    }
                    if (z) {
                        PlayqueueProviderUtils.correctPlayOrder(createMemCache);
                        this.mMemCache = createMemCache;
                        updateDatabase();
                    }
                    if (z) {
                        context.getContentResolver().notifyChange(getPlayqueueContentUri(context), null);
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        this.mDatabaseHelper.close();
        this.mSyncHandler.getLooper().quit();
        super.shutdown();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int i;
        int updateValues;
        int i2 = 0;
        if (Binder.getCallingUid() != Process.myUid()) {
            Log.w(Constants.LOG_TAG, "Unauthorized write attempt blocked");
            return 0;
        }
        waitForPersistentData();
        int match = this.mUriMatcher.match(uri);
        if (match == 0) {
            synchronized (this.mMemCacheLock) {
                try {
                    if (uri.getQueryParameter("restore") != null) {
                        List<MemCacheEntry> createMemCache = PlayqueueProviderUtils.createMemCache(this.mMemCache, 0);
                        for (MemCacheEntry memCacheEntry : createMemCache) {
                            memCacheEntry.mPlayOrder = memCacheEntry.mBackupPlayOrder;
                        }
                        Collections.sort(createMemCache, MemCacheEntry.sPlayOrderComparator);
                        this.mMemCache = createMemCache;
                        i = createMemCache.size();
                    } else {
                        i = 0;
                    }
                    String queryParameter = uri.getQueryParameter("reshuffle");
                    String queryParameter2 = uri.getQueryParameter("shuffle");
                    if (queryParameter2 != null || queryParameter != null) {
                        int positionParameterFromContentUri = queryParameter2 != null ? PlayqueueStoreInternal.getPositionParameterFromContentUri(uri) : -1;
                        List<MemCacheEntry> createMemCache2 = PlayqueueProviderUtils.createMemCache(this.mMemCache, 0);
                        MemCacheEntry remove = positionParameterFromContentUri > -1 ? createMemCache2.remove(positionParameterFromContentUri) : null;
                        Collections.shuffle(createMemCache2);
                        if (remove != null) {
                            createMemCache2.add(0, remove);
                        }
                        for (MemCacheEntry memCacheEntry2 : createMemCache2) {
                            if (queryParameter2 != null) {
                                memCacheEntry2.mBackupPlayOrder = memCacheEntry2.mPlayOrder;
                            }
                            memCacheEntry2.mPlayOrder = i2;
                            i2++;
                        }
                        this.mMemCache = createMemCache2;
                        i = createMemCache2.size();
                    }
                    String queryParameter3 = uri.getQueryParameter("move");
                    i2 = queryParameter3 != null ? move(queryParameter3, contentValues) : i;
                    if (i2 > 0) {
                        updateDatabase();
                    }
                } finally {
                }
            }
        } else if (match != 1) {
            Log.w(Constants.LOG_TAG, "update, unexpected uri: " + uri);
        } else {
            synchronized (this.mMemCacheLock) {
                try {
                    List<MemCacheEntry> createMemCache3 = PlayqueueProviderUtils.createMemCache(this.mMemCache, 0);
                    updateValues = PlayqueueProviderUtils.updateValues(PlayqueueProviderUtils.findPositionForId(Integer.parseInt(uri.getLastPathSegment()), createMemCache3), contentValues, createMemCache3, getContext());
                    this.mMemCache = createMemCache3;
                    if (updateValues > 0) {
                        updateDatabase();
                    }
                } finally {
                }
            }
            i2 = updateValues;
        }
        if (i2 > 0) {
            getContext().getContentResolver().notifyChange(uri, null);
        }
        return i2;
    }
}
