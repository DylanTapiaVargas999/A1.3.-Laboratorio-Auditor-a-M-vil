package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
/* loaded from: classes.dex */
final class zzjm implements Callable {
    private final /* synthetic */ zzbj zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzir zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjm(zzir zzirVar, zzbj zzbjVar, String str) {
        this.zza = zzbjVar;
        this.zzb = str;
        this.zzc = zzirVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        zzpkVar = this.zzc.zza;
        zzpkVar.zzs();
        zzpkVar2 = this.zzc.zza;
        return zzpkVar2.zzm().zza(this.zza, this.zzb);
    }
}
