package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzjp implements Runnable {
    private final /* synthetic */ zzpy zza;
    private final /* synthetic */ zzq zzb;
    private final /* synthetic */ zzir zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjp(zzir zzirVar, zzpy zzpyVar, zzq zzqVar) {
        this.zza = zzpyVar;
        this.zzb = zzqVar;
        this.zzc = zzirVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        zzpk zzpkVar3;
        zzpkVar = this.zzc.zza;
        zzpkVar.zzs();
        if (this.zza.zza() == null) {
            zzpkVar3 = this.zzc.zza;
            zzpkVar3.zza(this.zza.zza, this.zzb);
            return;
        }
        zzpkVar2 = this.zzc.zza;
        zzpkVar2.zza(this.zza, this.zzb);
    }
}
