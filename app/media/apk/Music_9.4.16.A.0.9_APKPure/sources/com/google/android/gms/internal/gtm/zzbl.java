package com.google.android.gms.internal.gtm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbl implements Runnable {
    final /* synthetic */ zzek zza;
    final /* synthetic */ zzbp zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbl(zzbp zzbpVar, zzek zzekVar) {
        this.zza = zzekVar;
        this.zzb = zzbpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcj zzcjVar;
        zzcjVar = this.zzb.zza;
        zzcjVar.zzj(this.zza);
    }
}
