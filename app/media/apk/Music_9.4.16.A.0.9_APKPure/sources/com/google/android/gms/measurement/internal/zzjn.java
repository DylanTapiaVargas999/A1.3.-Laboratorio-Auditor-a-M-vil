package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzjn implements Runnable {
    private final /* synthetic */ zzbj zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzir zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjn(zzir zzirVar, zzbj zzbjVar, String str) {
        this.zza = zzbjVar;
        this.zzb = str;
        this.zzc = zzirVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        zzpkVar = this.zzc.zza;
        zzpkVar.zzs();
        zzpkVar2 = this.zzc.zza;
        zzpkVar2.zza(this.zza, this.zzb);
    }
}
