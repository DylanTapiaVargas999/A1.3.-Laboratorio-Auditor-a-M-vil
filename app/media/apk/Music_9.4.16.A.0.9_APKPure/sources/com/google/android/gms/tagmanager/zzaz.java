package com.google.android.gms.tagmanager;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.gtm.zzfx;
import com.sonyericsson.music.common.SettingsStore;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzaz implements zzas {
    private static final String zza = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' STRING NOT NULL, '%s' BLOB NOT NULL, '%s' INTEGER NOT NULL);", "datalayer", "ID", "key", SettingsStore.Preferences.Columns.VALUE, "expires");
    private final Executor zzb;
    private final Context zzc;
    private final zzax zzd;
    private final Clock zze;

    public zzaz(Context context) {
        Clock defaultClock = DefaultClock.getInstance();
        ExecutorService zza2 = zzfx.zza().zza(2);
        this.zzc = context;
        this.zze = defaultClock;
        this.zzb = zza2;
        this.zzd = new zzax(this, context, "google_tagmanager.db");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ List zzf(zzaz zzazVar) {
        ObjectInputStream objectInputStream;
        try {
            zzazVar.zzk(zzazVar.zze.currentTimeMillis());
            SQLiteDatabase zzi = zzazVar.zzi("Error opening database for loadSerialized.");
            ArrayList<zzay> arrayList = new ArrayList();
            if (zzi != null) {
                Cursor query = zzi.query("datalayer", new String[]{"key", SettingsStore.Preferences.Columns.VALUE}, null, null, null, null, "ID", null);
                while (query.moveToNext()) {
                    arrayList.add(new zzay(query.getString(0), query.getBlob(1)));
                }
                query.close();
            }
            ArrayList arrayList2 = new ArrayList();
            for (zzay zzayVar : arrayList) {
                String str = zzayVar.zza;
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(zzayVar.zzb);
                ObjectInputStream objectInputStream2 = null;
                r2 = null;
                r2 = null;
                r2 = null;
                Object obj = null;
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        obj = objectInputStream.readObject();
                    } catch (IOException unused) {
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        byteArrayInputStream.close();
                        arrayList2.add(new zzap(str, obj));
                    } catch (ClassNotFoundException unused2) {
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        byteArrayInputStream.close();
                        arrayList2.add(new zzap(str, obj));
                    } catch (Throwable th) {
                        th = th;
                        objectInputStream2 = objectInputStream;
                        if (objectInputStream2 != null) {
                            try {
                                objectInputStream2.close();
                            } catch (IOException unused3) {
                                throw th;
                            }
                        }
                        byteArrayInputStream.close();
                        throw th;
                    }
                } catch (IOException unused4) {
                    objectInputStream = null;
                } catch (ClassNotFoundException unused5) {
                    objectInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    objectInputStream.close();
                    byteArrayInputStream.close();
                } catch (IOException unused6) {
                }
                arrayList2.add(new zzap(str, obj));
            }
            return arrayList2;
        } finally {
            zzazVar.zzj();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzg(zzaz zzazVar, String str) {
        SQLiteDatabase zzi = zzazVar.zzi("Error opening database for clearKeysWithPrefix.");
        try {
            if (zzi == null) {
                return;
            }
            int delete = zzi.delete("datalayer", "key = ? OR key LIKE ?", new String[]{str, str + ".%"});
            zzdc.zzb.zzd("Cleared " + delete + " items");
        } catch (SQLiteException e) {
            String obj = e.toString();
            Log.w("GoogleTagManager", "Error deleting entries with key prefix: " + str + " (" + obj + ").");
        } finally {
            zzazVar.zzj();
        }
    }

    private final SQLiteDatabase zzi(String str) {
        try {
            return this.zzd.getWritableDatabase();
        } catch (SQLiteException unused) {
            Log.w("GoogleTagManager", str);
            return null;
        }
    }

    private final void zzj() {
        try {
            this.zzd.close();
        } catch (SQLiteException unused) {
        }
    }

    private final void zzk(long j) {
        SQLiteDatabase zzi = zzi("Error opening database for deleteOlderThan.");
        if (zzi == null) {
            return;
        }
        try {
            int delete = zzi.delete("datalayer", "expires <= ?", new String[]{Long.toString(j)});
            zzdc.zzb.zzd("Deleted " + delete + " expired items");
        } catch (SQLiteException unused) {
            Log.w("GoogleTagManager", "Error deleting old entries.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c9, code lost:
        if (r8 != null) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #10 {, blocks: (B:80:0x0179, B:4:0x0003, B:27:0x004c, B:29:0x0051, B:58:0x00cc, B:60:0x00f5, B:63:0x00f9, B:65:0x0101, B:66:0x011c, B:68:0x0122, B:45:0x00a0, B:70:0x0138, B:71:0x013b, B:72:0x013c, B:75:0x0147, B:76:0x014b, B:78:0x0151, B:16:0x0031, B:86:0x0182, B:87:0x0185, B:26:0x0048), top: B:104:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0147 A[Catch: all -> 0x0035, TryCatch #10 {, blocks: (B:80:0x0179, B:4:0x0003, B:27:0x004c, B:29:0x0051, B:58:0x00cc, B:60:0x00f5, B:63:0x00f9, B:65:0x0101, B:66:0x011c, B:68:0x0122, B:45:0x00a0, B:70:0x0138, B:71:0x013b, B:72:0x013c, B:75:0x0147, B:76:0x014b, B:78:0x0151, B:16:0x0031, B:86:0x0182, B:87:0x0185, B:26:0x0048), top: B:104:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0182 A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #10 {, blocks: (B:80:0x0179, B:4:0x0003, B:27:0x004c, B:29:0x0051, B:58:0x00cc, B:60:0x00f5, B:63:0x00f9, B:65:0x0101, B:66:0x011c, B:68:0x0122, B:45:0x00a0, B:70:0x0138, B:71:0x013b, B:72:0x013c, B:75:0x0147, B:76:0x014b, B:78:0x0151, B:16:0x0031, B:86:0x0182, B:87:0x0185, B:26:0x0048), top: B:104:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void zzl(java.util.List r18, long r19) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzaz.zzl(java.util.List, long):void");
    }

    @Override // com.google.android.gms.tagmanager.zzas
    public final void zza(String str) {
        this.zzb.execute(new zzaw(this, str));
    }

    @Override // com.google.android.gms.tagmanager.zzas
    public final void zzb(zzar zzarVar) {
        this.zzb.execute(new zzav(this, zzarVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        if (r6 == null) goto L11;
     */
    @Override // com.google.android.gms.tagmanager.zzas
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzc(java.util.List r8, long r9) {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        L9:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r8.next()
            com.google.android.gms.tagmanager.zzap r1 = (com.google.android.gms.tagmanager.zzap) r1
            com.google.android.gms.tagmanager.zzay r2 = new com.google.android.gms.tagmanager.zzay
            java.lang.String r3 = r1.zza
            java.lang.Object r1 = r1.zzb
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            r5 = 0
            java.io.ObjectOutputStream r6 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L41
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L41
            r6.writeObject(r1)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L42
            byte[] r5 = r4.toByteArray()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L42
        L2d:
            r6.close()     // Catch: java.io.IOException -> L45
        L30:
            r4.close()     // Catch: java.io.IOException -> L45
            goto L45
        L34:
            r8 = move-exception
            r5 = r6
            goto L38
        L37:
            r8 = move-exception
        L38:
            if (r5 == 0) goto L3d
            r5.close()     // Catch: java.io.IOException -> L40
        L3d:
            r4.close()     // Catch: java.io.IOException -> L40
        L40:
            throw r8
        L41:
            r6 = r5
        L42:
            if (r6 == 0) goto L30
            goto L2d
        L45:
            r2.<init>(r3, r5)
            r0.add(r2)
            goto L9
        L4c:
            java.util.concurrent.Executor r8 = r7.zzb
            com.google.android.gms.tagmanager.zzau r1 = new com.google.android.gms.tagmanager.zzau
            r1.<init>(r7, r0, r9)
            r8.execute(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzaz.zzc(java.util.List, long):void");
    }
}
