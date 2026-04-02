package com.sonyericsson.music.common;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
/* loaded from: classes.dex */
public class SettingsDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "settings.db";
    private static final int DATABASE_VERSION = 5;
    static final String TABLE_PREFERENCES = "settings";

    public SettingsDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 5);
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
        if (i2 != 5) {
            throw new IllegalArgumentException("Cannot upgrade database to version " + i2 + ", DATABASE_VERSION is 5");
        }
        if (i < 1) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS settings");
            sQLiteDatabase.execSQL("CREATE TABLE settings (_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT UNIQUE, value TEXT);");
        }
        if (i < 2) {
            SettingsProviderWrapper.onUpgrade(sQLiteDatabase, TABLE_PREFERENCES, 2);
        }
        if (i < 3) {
            SettingsProviderWrapper.onUpgrade(sQLiteDatabase, TABLE_PREFERENCES, 3);
        }
        if (i < 4) {
            SettingsProviderWrapper.onUpgrade(sQLiteDatabase, TABLE_PREFERENCES, 4);
        }
        if (i < 5) {
            SettingsProviderWrapper.onUpgrade(sQLiteDatabase, TABLE_PREFERENCES, 5);
        }
    }
}
