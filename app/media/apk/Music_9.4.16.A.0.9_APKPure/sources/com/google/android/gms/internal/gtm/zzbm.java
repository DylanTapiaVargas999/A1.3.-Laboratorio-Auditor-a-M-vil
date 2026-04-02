package com.google.android.gms.internal.gtm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbm implements Runnable {
    final /* synthetic */ zzbp zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbm(zzbp zzbpVar) {
        this.zza = zzbpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcj zzcjVar;
        zzcjVar = this.zza.zza;
        zzcjVar.zzh();
    }
}
