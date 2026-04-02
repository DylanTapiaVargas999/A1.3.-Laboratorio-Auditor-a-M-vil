package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
/* loaded from: classes.dex */
final class zzjj implements Runnable {
    private final /* synthetic */ zzq zza;
    private final /* synthetic */ zzir zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjj(zzir zzirVar, zzq zzqVar) {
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
        zzq zzqVar = this.zza;
        zzpkVar2.zzl().zzv();
        zzpkVar2.zzt();
        Preconditions.checkNotEmpty(zzqVar.zza);
        zzpkVar2.zzg(zzqVar);
        zzpkVar2.zzf(zzqVar);
    }
}
