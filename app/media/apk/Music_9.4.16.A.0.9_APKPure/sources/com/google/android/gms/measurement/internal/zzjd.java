package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzjd implements Runnable {
    private final /* synthetic */ zzai zza;
    private final /* synthetic */ zzq zzb;
    private final /* synthetic */ zzir zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjd(zzir zzirVar, zzai zzaiVar, zzq zzqVar) {
        this.zza = zzaiVar;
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
        if (this.zza.zzc.zza() == null) {
            zzpkVar3 = this.zzc.zza;
            zzpkVar3.zza(this.zza, this.zzb);
            return;
        }
        zzpkVar2 = this.zzc.zza;
        zzpkVar2.zzb(this.zza, this.zzb);
    }
}
