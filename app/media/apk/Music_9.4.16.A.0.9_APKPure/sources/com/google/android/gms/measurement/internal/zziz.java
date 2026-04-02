package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
/* loaded from: classes.dex */
final class zziz implements Callable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzir zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zziz(zzir zzirVar, String str) {
        this.zza = str;
        this.zzb = zzirVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        zzpkVar = this.zzb.zza;
        zzpkVar.zzs();
        zzpkVar2 = this.zzb.zza;
        return zzpkVar2.zzf().zzk(this.zza);
    }
}
