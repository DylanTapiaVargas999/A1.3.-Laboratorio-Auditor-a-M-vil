package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzcc extends zzfp {
    final /* synthetic */ zzcd zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcc(zzcd zzcdVar, Context context, String str) {
        super(context, "google_analytics_v4.db", null, 1);
        this.zza = zzcdVar;
    }

    private final boolean zza(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursor = null;
        boolean z = false;
        try {
            try {
                cursor = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                z = cursor.moveToFirst();
            } catch (SQLiteException e) {
                this.zza.zzS("Error querying for table", str, e);
            }
            return z;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private static final Set zzb(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
        try {
            for (String str2 : rawQuery.getColumnNames()) {
                hashSet.add(str2);
            }
            return hashSet;
        } finally {
            rawQuery.close();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        zzfb zzfbVar;
        zzfb zzfbVar2;
        String zzad;
        zzfb zzfbVar3;
        zzfbVar = this.zza.zze;
        if (zzfbVar.zzc(3600000L)) {
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException unused) {
                zzfbVar2 = this.zza.zze;
                zzfbVar2.zzb();
                this.zza.zzI("Opening the database failed, dropping the table and recreating it");
                zzcd zzcdVar = this.zza;
                zzad = zzcdVar.zzad();
                zzcdVar.zzo().getDatabasePath(zzad).delete();
                try {
                    SQLiteDatabase writableDatabase = super.getWritableDatabase();
                    zzfbVar3 = this.zza.zze;
                    zzfbVar3.zza();
                    return writableDatabase;
                } catch (SQLiteException e) {
                    this.zza.zzJ("Failed to open freshly created database", e);
                    throw e;
                }
            }
        }
        throw new SQLiteException("Database open failed");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        String path = sQLiteDatabase.getPath();
        try {
            if (Integer.parseInt(Build.VERSION.SDK) < 9) {
                return;
            }
            zzfm.zza();
            int i = zzfr.zza;
            File file = new File(path);
            file.setReadable(false, false);
            file.setWritable(false, false);
            file.setReadable(true, true);
            file.setWritable(true, true);
        } catch (NumberFormatException unused) {
            zzen.zzb("Invalid version number", Build.VERSION.SDK);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onOpen(android.database.sqlite.SQLiteDatabase r10) {
        /*
            r9 = this;
            java.lang.String r0 = "hits2"
            boolean r1 = r9.zza(r10, r0)
            r2 = 0
            if (r1 != 0) goto L11
            java.lang.String r0 = com.google.android.gms.internal.gtm.zzcd.zzi()
        Ld:
            r10.execSQL(r0)
            goto L53
        L11:
            java.util.Set r0 = zzb(r10, r0)
            java.lang.String r1 = "hit_time"
            java.lang.String r3 = "hit_url"
            java.lang.String r4 = "hit_id"
            java.lang.String r5 = "hit_string"
            java.lang.String[] r1 = new java.lang.String[]{r4, r5, r1, r3}
            r3 = r2
        L22:
            r4 = 4
            if (r3 >= r4) goto L40
            r4 = r1[r3]
            boolean r5 = r0.remove(r4)
            if (r5 == 0) goto L30
            int r3 = r3 + 1
            goto L22
        L30:
            java.lang.String r10 = java.lang.String.valueOf(r4)
            android.database.sqlite.SQLiteException r0 = new android.database.sqlite.SQLiteException
            java.lang.String r1 = "Database hits2 is missing required column: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        L40:
            java.lang.String r1 = "hit_app_id"
            boolean r1 = r0.remove(r1)
            r1 = r1 ^ 1
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La2
            if (r1 == 0) goto L53
            java.lang.String r0 = "ALTER TABLE hits2 ADD COLUMN hit_app_id INTEGER"
            goto Ld
        L53:
            java.lang.String r0 = "properties"
            boolean r1 = r9.zza(r10, r0)
            if (r1 == 0) goto L9c
            java.util.Set r10 = zzb(r10, r0)
            java.lang.String r7 = "adid"
            java.lang.String r8 = "hits_count"
            java.lang.String r3 = "app_uid"
            java.lang.String r4 = "cid"
            java.lang.String r5 = "tid"
            java.lang.String r6 = "params"
            java.lang.String[] r0 = new java.lang.String[]{r3, r4, r5, r6, r7, r8}
        L6f:
            r1 = 6
            if (r2 >= r1) goto L8d
            r1 = r0[r2]
            boolean r3 = r10.remove(r1)
            if (r3 == 0) goto L7d
            int r2 = r2 + 1
            goto L6f
        L7d:
            java.lang.String r10 = java.lang.String.valueOf(r1)
            android.database.sqlite.SQLiteException r0 = new android.database.sqlite.SQLiteException
            java.lang.String r1 = "Database properties is missing required column: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        L8d:
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L94
            return
        L94:
            android.database.sqlite.SQLiteException r10 = new android.database.sqlite.SQLiteException
            java.lang.String r0 = "Database properties table has extra columns"
            r10.<init>(r0)
            throw r10
        L9c:
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS properties ( app_uid INTEGER NOT NULL, cid TEXT NOT NULL, tid TEXT NOT NULL, params TEXT NOT NULL, adid INTEGER NOT NULL, hits_count INTEGER NOT NULL, PRIMARY KEY (app_uid, cid, tid)) ;"
            r10.execSQL(r0)
            return
        La2:
            android.database.sqlite.SQLiteException r10 = new android.database.sqlite.SQLiteException
            java.lang.String r0 = "Database hits2 has extra columns"
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcc.onOpen(android.database.sqlite.SQLiteDatabase):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
