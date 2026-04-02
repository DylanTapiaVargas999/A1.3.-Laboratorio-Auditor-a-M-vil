package com.google.android.gms.internal.gtm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbk implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbp zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbk(zzbp zzbpVar, int i) {
        this.zza = i;
        this.zzb = zzbpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcj zzcjVar;
        zzcjVar = this.zzb.zza;
        zzcjVar.zzY(this.zza * 1000);
    }
}
