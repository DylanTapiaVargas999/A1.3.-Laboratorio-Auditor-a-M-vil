package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
final class zzbi implements Runnable {
    final /* synthetic */ zzbp zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbi(zzbp zzbpVar, boolean z) {
        this.zza = zzbpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcj zzcjVar;
        zzcjVar = this.zza.zza;
        zzcjVar.zzad();
    }
}
