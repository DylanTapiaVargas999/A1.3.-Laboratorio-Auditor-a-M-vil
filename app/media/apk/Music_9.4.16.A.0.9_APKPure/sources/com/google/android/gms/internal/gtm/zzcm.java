package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Future;
/* loaded from: classes.dex */
public final class zzcm extends zzbr {
    private volatile String zza;
    private Future zzb;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzcm(zzbu zzbuVar) {
        super(zzbuVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zzf() {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        try {
            Context zza = zzq().zza();
            Preconditions.checkNotEmpty(lowerCase);
            Preconditions.checkNotMainThread("ClientId should be saved from worker thread");
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    zzO("Storing clientId", lowerCase);
                    fileOutputStream = zza.openFileOutput("gaClientId", 0);
                    fileOutputStream.write(lowerCase.getBytes());
                    try {
                        fileOutputStream.close();
                    } catch (IOException e) {
                        zzJ("Failed to close clientId writing stream", e);
                    }
                    return lowerCase;
                } catch (FileNotFoundException e2) {
                    zzJ("Error creating clientId file", e2);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            e = e3;
                            zzJ("Failed to close clientId writing stream", e);
                            return "0";
                        }
                    }
                    return "0";
                }
            } catch (IOException e4) {
                zzJ("Error writing to clientId file", e4);
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e5) {
                        e = e5;
                        zzJ("Failed to close clientId writing stream", e);
                        return "0";
                    }
                }
                return "0";
            }
        } catch (Exception e6) {
            zzJ("Error saving clientId file", e6);
            return "0";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:4:0x0004, B:6:0x0008, B:9:0x001a, B:11:0x001e, B:20:0x003d, B:22:0x0041, B:23:0x0045, B:24:0x004f, B:25:0x0051, B:17:0x002b, B:18:0x0032, B:19:0x0035), top: B:29:0x0004, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String zzb() {
        /*
            r2 = this;
            r2.zzV()
            monitor-enter(r2)
            java.lang.String r0 = r2.zza     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L1a
            com.google.android.gms.analytics.zzr r0 = r2.zzq()     // Catch: java.lang.Throwable -> L18
            com.google.android.gms.internal.gtm.zzck r1 = new com.google.android.gms.internal.gtm.zzck     // Catch: java.lang.Throwable -> L18
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L18
            java.util.concurrent.Future r0 = r0.zzg(r1)     // Catch: java.lang.Throwable -> L18
            r2.zzb = r0     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r0 = move-exception
            goto L53
        L1a:
            java.util.concurrent.Future r0 = r2.zzb     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L18 java.util.concurrent.ExecutionException -> L27 java.lang.InterruptedException -> L29
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L18 java.util.concurrent.ExecutionException -> L27 java.lang.InterruptedException -> L29
            r2.zza = r0     // Catch: java.lang.Throwable -> L18 java.util.concurrent.ExecutionException -> L27 java.lang.InterruptedException -> L29
            goto L3d
        L27:
            r0 = move-exception
            goto L2b
        L29:
            r0 = move-exception
            goto L35
        L2b:
            java.lang.String r1 = "Failed to load or generate client id"
            r2.zzJ(r1, r0)     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = "0"
        L32:
            r2.zza = r0     // Catch: java.lang.Throwable -> L18
            goto L3d
        L35:
            java.lang.String r1 = "ClientId loading or generation was interrupted"
            r2.zzR(r1, r0)     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = "0"
            goto L32
        L3d:
            java.lang.String r0 = r2.zza     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L45
            java.lang.String r0 = "0"
            r2.zza = r0     // Catch: java.lang.Throwable -> L18
        L45:
            java.lang.String r0 = "Loaded clientId"
            java.lang.String r1 = r2.zza     // Catch: java.lang.Throwable -> L18
            r2.zzO(r0, r1)     // Catch: java.lang.Throwable -> L18
            r0 = 0
            r2.zzb = r0     // Catch: java.lang.Throwable -> L18
        L4f:
            java.lang.String r0 = r2.zza     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            return r0
        L53:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcm.zzb():java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077 A[Catch: IOException -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0034, blocks: (B:8:0x0030, B:19:0x004c, B:34:0x0077, B:44:0x0089), top: B:51:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0089 A[Catch: IOException -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0034, blocks: (B:8:0x0030, B:19:0x004c, B:34:0x0077, B:44:0x0089), top: B:51:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.IOException, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.gms.internal.gtm.zzcm, com.google.android.gms.internal.gtm.zzbq] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0075 -> B:57:0x008c). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0077 -> B:50:0x008c). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0089 -> B:50:0x008c). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String zzc() {
        /*
            r9 = this;
            java.lang.String r0 = "gaClientId"
            java.lang.String r1 = "Failed to close client id reading stream"
            com.google.android.gms.analytics.zzr r2 = r9.zzq()
            android.content.Context r2 = r2.zza()
            java.lang.String r3 = "ClientId should be loaded from worker thread"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r3)
            r3 = 0
            java.io.FileInputStream r4 = r2.openFileInput(r0)     // Catch: java.lang.Throwable -> L69 java.io.IOException -> L6b java.io.FileNotFoundException -> L86
            r5 = 36
            byte[] r6 = new byte[r5]     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            r7 = 0
            int r5 = r4.read(r6, r7, r5)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            int r8 = r4.available()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            if (r8 <= 0) goto L3d
            java.lang.String r5 = "clientId file seems corrupted, deleting it."
            r9.zzQ(r5)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            r4.close()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            r2.deleteFile(r0)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            r4.close()     // Catch: java.io.IOException -> L34
            goto L8c
        L34:
            r0 = move-exception
            r9.zzJ(r1, r0)
            goto L8c
        L39:
            r0 = move-exception
            goto L67
        L3b:
            r5 = move-exception
            goto L6d
        L3d:
            r8 = 14
            if (r5 >= r8) goto L50
            java.lang.String r5 = "clientId file is empty, deleting it."
            r9.zzQ(r5)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            r4.close()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            r2.deleteFile(r0)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            r4.close()     // Catch: java.io.IOException -> L34
            goto L8c
        L50:
            r4.close()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            java.lang.String r8 = new java.lang.String     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            r8.<init>(r6, r7, r5)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            java.lang.String r5 = "Read client id from disk"
            r9.zzO(r5, r8)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b java.io.FileNotFoundException -> L87
            r4.close()     // Catch: java.io.IOException -> L61
            goto L65
        L61:
            r0 = move-exception
            r9.zzJ(r1, r0)
        L65:
            r3 = r8
            goto L8c
        L67:
            r3 = r4
            goto L7b
        L69:
            r0 = move-exception
            goto L7b
        L6b:
            r5 = move-exception
            r4 = r3
        L6d:
            java.lang.String r6 = "Error reading client id file, deleting it"
            r9.zzJ(r6, r5)     // Catch: java.lang.Throwable -> L39
            r2.deleteFile(r0)     // Catch: java.lang.Throwable -> L39
            if (r4 == 0) goto L8c
            r4.close()     // Catch: java.io.IOException -> L34
            goto L8c
        L7b:
            if (r3 == 0) goto L85
            r3.close()     // Catch: java.io.IOException -> L81
            goto L85
        L81:
            r2 = move-exception
            r9.zzJ(r1, r2)
        L85:
            throw r0
        L86:
            r4 = r3
        L87:
            if (r4 == 0) goto L8c
            r4.close()     // Catch: java.io.IOException -> L34
        L8c:
            if (r3 != 0) goto L93
            java.lang.String r0 = r9.zzf()
            return r0
        L93:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcm.zzc():java.lang.String");
    }

    @Override // com.google.android.gms.internal.gtm.zzbr
    protected final void zzd() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zze() {
        synchronized (this) {
            this.zza = null;
            this.zzb = zzq().zzg(new zzcl(this));
        }
        return zzb();
    }
}
