package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.concurrent.Callable;
/* loaded from: classes.dex */
final class zzjr implements Callable {
    private final /* synthetic */ zzq zza;
    private final /* synthetic */ Bundle zzb;
    private final /* synthetic */ zzir zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjr(zzir zzirVar, zzq zzqVar, Bundle bundle) {
        this.zza = zzqVar;
        this.zzb = bundle;
        this.zzc = zzirVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        zzpkVar = this.zzc.zza;
        zzpkVar.zzs();
        zzpkVar2 = this.zzc.zza;
        return zzpkVar2.zza(this.zza, this.zzb);
    }
}
