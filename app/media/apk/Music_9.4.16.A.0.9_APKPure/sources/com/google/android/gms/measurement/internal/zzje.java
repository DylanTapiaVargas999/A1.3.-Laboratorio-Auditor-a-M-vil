package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
/* loaded from: classes.dex */
final class zzje implements Callable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ zzir zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzje(zzir zzirVar, String str, String str2, String str3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = zzirVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        zzpkVar = this.zzd.zza;
        zzpkVar.zzs();
        zzpkVar2 = this.zzd.zza;
        return zzpkVar2.zzf().zzb(this.zza, this.zzb, this.zzc);
    }
}
