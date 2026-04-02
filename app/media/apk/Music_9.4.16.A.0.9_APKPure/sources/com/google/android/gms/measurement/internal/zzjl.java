package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
/* loaded from: classes.dex */
final class zzjl implements Callable {
    private final /* synthetic */ zzq zza;
    private final /* synthetic */ zzir zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjl(zzir zzirVar, zzq zzqVar) {
        this.zza = zzqVar;
        this.zzb = zzirVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        zzpkVar = this.zzb.zza;
        zzpkVar.zzs();
        zzpkVar2 = this.zzb.zza;
        return new zzan(zzpkVar2.zza(this.zza.zza));
    }
}
