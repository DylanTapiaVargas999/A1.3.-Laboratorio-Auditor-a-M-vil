package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
final class zzbj implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ Runnable zzb;
    final /* synthetic */ zzbp zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbj(zzbp zzbpVar, String str, Runnable runnable) {
        this.zza = str;
        this.zzb = runnable;
        this.zzc = zzbpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcj zzcjVar;
        zzcjVar = this.zzc.zza;
        zzcjVar.zzn(this.zza);
        this.zzb.run();
    }
}
