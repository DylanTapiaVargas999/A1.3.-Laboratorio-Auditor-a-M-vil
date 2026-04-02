package com.google.android.gms.internal.gtm;

import android.os.Looper;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzcu implements Runnable {
    final /* synthetic */ zzcv zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcu(zzcv zzcvVar) {
        this.zza = zzcvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbu zzbuVar;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            zzbuVar = this.zza.zzb;
            zzbuVar.zzd().zzi(this);
            return;
        }
        zzcv zzcvVar = this.zza;
        boolean zzh = zzcvVar.zzh();
        zzcvVar.zzd = 0L;
        if (zzh) {
            this.zza.zza();
        }
    }
}
