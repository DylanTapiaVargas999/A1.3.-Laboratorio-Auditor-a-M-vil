package com.google.android.gms.tagmanager;

import android.util.Log;
import com.google.android.gms.internal.gtm.zzrc;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
/* loaded from: classes.dex */
final class zzeg implements Runnable {
    final /* synthetic */ zzrc zza;
    final /* synthetic */ zzeh zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeg(zzeh zzehVar, zzrc zzrcVar) {
        this.zza = zzrcVar;
        this.zzb = zzehVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FileOutputStream fileOutputStream;
        zzrc zzrcVar = this.zza;
        File zze = this.zzb.zze();
        try {
            try {
                fileOutputStream = new FileOutputStream(zze);
                try {
                    zzrcVar.zzT(fileOutputStream);
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                        Log.w("GoogleTagManager", "error closing stream for writing resource to disk");
                    }
                } catch (IOException unused2) {
                    Log.w("GoogleTagManager", "Error writing resource to disk. Removing resource from disk.");
                    zze.delete();
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                        Log.w("GoogleTagManager", "error closing stream for writing resource to disk");
                    }
                }
            } catch (FileNotFoundException unused4) {
                Log.e("GoogleTagManager", "Error opening resource file for writing");
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (IOException unused5) {
                Log.w("GoogleTagManager", "error closing stream for writing resource to disk");
            }
            throw th;
        }
    }
}
