package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzjc implements Runnable {
    private final /* synthetic */ zzai zza;
    private final /* synthetic */ zzir zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjc(zzir zzirVar, zzai zzaiVar) {
        this.zza = zzaiVar;
        this.zzb = zzirVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        zzpk zzpkVar3;
        zzpkVar = this.zzb.zza;
        zzpkVar.zzs();
        if (this.zza.zzc.zza() == null) {
            zzpkVar3 = this.zzb.zza;
            zzpkVar3.zza(this.zza);
            return;
        }
        zzpkVar2 = this.zzb.zza;
        zzpkVar2.zzb(this.zza);
    }
}
