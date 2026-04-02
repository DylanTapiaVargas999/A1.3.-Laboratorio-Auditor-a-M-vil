package com.sonyericsson.music.landingpage.provider;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
/* loaded from: classes.dex */
final class RecentlyPlayedDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "recently_played.db";
    private static final int DATABASE_VERSION = 2;
    static final String TABLE_RECENTLY_PLAYED = "recently_played";

    /* loaded from: classes.dex */
    static class RecentlyPlayedDatabaseColumns {
        static final String RECENTLY_PLAYED_CONTAINER_URI = "container_uri";
        static final String RECENTLY_PLAYED_TIMESTAMP = "timestamp";
        static final String RECENTLY_PLAYED_TYPE = "type";

        private RecentlyPlayedDatabaseColumns() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecentlyPlayedDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        onUpgrade(sQLiteDatabase, 0, 2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onUpgrade(sQLiteDatabase, 0, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i2 == 2) {
            if (i < 2) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS recently_played");
                sQLiteDatabase.execSQL("CREATE TABLE recently_played (type INTEGER NOT NULL, container_uri TEXT NOT NULL UNIQUE, timestamp INTEGER NOT NULL);");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot upgrade database to version " + i2 + ", DATABASE_VERSION is 2");
    }
}
