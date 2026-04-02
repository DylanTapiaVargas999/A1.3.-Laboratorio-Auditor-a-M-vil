package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzjb implements Runnable {
    private final /* synthetic */ zzq zza;
    private final /* synthetic */ zzir zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjb(zzir zzirVar, zzq zzqVar) {
        this.zza = zzqVar;
        this.zzb = zzirVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        zzpkVar = this.zzb.zza;
        zzpkVar.zzs();
        zzpkVar2 = this.zzb.zza;
        zzpkVar2.zzc(this.zza);
    }
}
