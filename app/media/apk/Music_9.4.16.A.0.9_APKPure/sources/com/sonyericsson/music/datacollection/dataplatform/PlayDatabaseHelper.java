package com.sonyericsson.music.datacollection.dataplatform;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.BaseColumns;
import com.sonyericsson.music.common.Debug;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class PlayDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "play_data.db";
    private static final int DATABASE_VERSION = 5;
    static final long LONG_PAUSE_TIME = 300000;
    private static final long SHORT_PLAY_TIME = 1000;
    static final String TABLE_PLAYS = "plays";
    private static final String TABLE_UNSENT = "unsent";
    private static final String[] TRACK_PLAY_COLUMNS = {"artist", "play_duration", "start_date", "played_from_type"};
    static final int TRACK_PLAY_DONE = 2;
    static final int TRACK_PLAY_ONGOING = 1;
    private final Context mContext;

    /* loaded from: classes.dex */
    public interface Clock {
        long getTime();
    }

    /* loaded from: classes.dex */
    public static abstract class PlayColumns implements BaseColumns {
        static final String ACCUMULATED_PAUSE_TIME = "accumulated_pause_time";
        static final String ARTIST = "artist";
        private static final String DURATION = "duration";
        static final String PAUSE_TIME = "pause_time";
        static final String PLAYED_FROM_TYPE = "played_from_type";
        static final String PLAY_DURATION = "play_duration";
        static final String START_DATE = "start_date";
        static final String START_TIME = "start_time";
        static final String STATUS = "status";
        static final String TRACK_URI = "track_uri";

        private PlayColumns() {
        }
    }

    public PlayDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 5);
        this.mContext = context;
    }

    private void deletePlay(String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            if (writableDatabase.delete(TABLE_PLAYS, "track_uri = ?", new String[]{str}) > 0) {
                writableDatabase.setTransactionSuccessful();
            }
        } finally {
            writableDatabase.endTransaction();
        }
    }

    private TrackPlay getTrackPlayFromCursor(Cursor cursor) {
        return new TrackPlay(cursor.getString(cursor.getColumnIndex("artist")), cursor.getString(cursor.getColumnIndex("played_from_type")), cursor.getLong(cursor.getColumnIndex("start_date")), (int) (cursor.getLong(cursor.getColumnIndex("play_duration")) / SHORT_PLAY_TIME));
    }

    private long getValidTime(long j) {
        return j > 0 ? j : System.currentTimeMillis();
    }

    private void updatePlay(String str, ContentValues contentValues) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            if (writableDatabase.update(TABLE_PLAYS, contentValues, "track_uri = ? AND status = ?", new String[]{str, String.valueOf(1)}) > 0) {
                writableDatabase.setTransactionSuccessful();
            }
        } finally {
            writableDatabase.endTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void clearAll() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            writableDatabase.delete(TABLE_PLAYS, null, null);
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void closeDatabaseInternal() {
        close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void finalizeOngoingPlays() {
        ArrayList<String> arrayList = new ArrayList();
        Cursor query = getReadableDatabase().query(TABLE_PLAYS, new String[]{"track_uri"}, "status = ?", new String[]{String.valueOf(1)}, null, null, null);
        if (query != null) {
            try {
                if (query.getCount() > 0) {
                    while (query.moveToNext()) {
                        arrayList.add(query.getString(query.getColumnIndex("track_uri")));
                    }
                }
            } finally {
                query.close();
            }
        }
        if (query != null) {
        }
        long currentTimeMillis = System.currentTimeMillis();
        for (String str : arrayList) {
            trackPlayStop(str, currentTimeMillis);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<TrackPlay> getTrackPlays() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            String[] strArr = {String.valueOf(2)};
            Cursor query = writableDatabase.query(TABLE_PLAYS, TRACK_PLAY_COLUMNS, "status = ?", strArr, null, null, null, null);
            if (query != null && query.getCount() > 0) {
                while (query.moveToNext()) {
                    arrayList.add(getTrackPlayFromCursor(query));
                }
            }
            if (query != null) {
                query.close();
            }
            writableDatabase.delete(TABLE_PLAYS, "status = ?", strArr);
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            return arrayList;
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        onUpgrade(sQLiteDatabase, 0, 5);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        boolean z = Debug.DOLOGGING;
        onUpgrade(sQLiteDatabase, 0, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        boolean z = Debug.DOLOGGING;
        if (i2 == 5) {
            if (i < 5) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS plays");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS unsent");
                sQLiteDatabase.execSQL("CREATE TABLE plays (_id INTEGER PRIMARY KEY AUTOINCREMENT,track_uri TEXT, start_date INTEGER,start_time INTEGER,pause_time INTEGER DEFAULT 0,accumulated_pause_time INTEGER DEFAULT 0,play_duration INTEGER DEFAULT 0,status INTEGER,artist TEXT,duration INTEGER,played_from_type TEXT);");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot upgrade database to version " + i2 + ", DATABASE_VERSION is 5");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void trackPlayPause(String str, long j) {
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().query(TABLE_PLAYS, new String[]{"start_time", "pause_time", "accumulated_pause_time"}, "track_uri = ? AND status = ?", new String[]{str, String.valueOf(1)}, null, null, null);
            if (cursor == null || !cursor.moveToFirst()) {
                if (cursor != null) {
                    return;
                }
                return;
            }
            long j2 = cursor.getLong(cursor.getColumnIndex("start_time"));
            long j3 = cursor.getLong(cursor.getColumnIndex("pause_time"));
            long j4 = cursor.getLong(cursor.getColumnIndex("accumulated_pause_time"));
            cursor.close();
            if (j3 == 0) {
                long validTime = getValidTime(j);
                long j5 = (validTime - j2) - j4;
                ContentValues contentValues = new ContentValues();
                contentValues.put("pause_time", Long.valueOf(validTime));
                contentValues.put("play_duration", Long.valueOf(j5));
                updatePlay(str, contentValues);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void trackPlayStart(String str, long j, String str2, String str3, long j2) {
        int count;
        long j3;
        long j4;
        Cursor cursor = null;
        try {
            Cursor query = getReadableDatabase().query(TABLE_PLAYS, new String[]{"pause_time", "accumulated_pause_time", "start_time"}, "track_uri = ? AND status = ?", new String[]{str, String.valueOf(1)}, null, null, null);
            if (query != null) {
                try {
                    count = query.getCount();
                } catch (Throwable th) {
                    th = th;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } else {
                count = 0;
            }
            if (query == null || !query.moveToFirst()) {
                j3 = 0;
                j4 = 0;
            } else {
                j3 = query.getLong(query.getColumnIndex("pause_time"));
                j4 = query.getLong(query.getColumnIndex("accumulated_pause_time"));
            }
            if (query != null) {
                query.close();
            }
            if (count <= 0 || j3 != 0) {
                if (j3 != 0) {
                    long validTime = j4 + (getValidTime(j) - j3);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("accumulated_pause_time", Long.valueOf(validTime));
                    contentValues.put("pause_time", (Integer) 0);
                    updatePlay(str, contentValues);
                    if (validTime > LONG_PAUSE_TIME) {
                        trackPlayStop(str, j);
                        trackPlayStart(str, j, str2, str3, j2);
                        return;
                    }
                    return;
                }
                long validTime2 = getValidTime(j);
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("track_uri", str);
                contentValues2.put("start_date", Long.valueOf(validTime2));
                contentValues2.put("start_time", Long.valueOf(validTime2));
                contentValues2.put("played_from_type", str2);
                contentValues2.put("play_duration", (Integer) 0);
                contentValues2.put("status", (Integer) 1);
                contentValues2.put("artist", str3);
                contentValues2.put("duration", Long.valueOf(j2));
                SQLiteDatabase writableDatabase = getWritableDatabase();
                try {
                    writableDatabase.beginTransaction();
                    writableDatabase.insert(TABLE_PLAYS, null, contentValues2);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void trackPlayStop(String str, long j) {
        long validTime = getValidTime(j);
        Cursor cursor = null;
        try {
            Cursor query = getReadableDatabase().query(TABLE_PLAYS, new String[]{"start_time", "pause_time", "accumulated_pause_time", "duration"}, "track_uri = ? AND status = ?", new String[]{str, String.valueOf(1)}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        long j2 = query.getLong(query.getColumnIndex("start_time"));
                        long j3 = query.getLong(query.getColumnIndex("pause_time"));
                        long j4 = query.getLong(query.getColumnIndex("accumulated_pause_time"));
                        long j5 = query.getLong(query.getColumnIndex("duration"));
                        query.close();
                        if (j3 > 0) {
                            j4 += validTime - j3;
                        }
                        long j6 = (validTime - j2) - j4;
                        if (j5 <= 0 || j6 <= j5) {
                            j5 = j6;
                        }
                        if (j5 < SHORT_PLAY_TIME) {
                            deletePlay(str);
                            return;
                        }
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("status", (Integer) 2);
                        contentValues.put("play_duration", Long.valueOf(j5));
                        updatePlay(str, contentValues);
                        Context context = this.mContext;
                        if (context != null) {
                            DataPlatformUtils.sendDataPlatformPlayData(context);
                            return;
                        }
                        return;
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
