package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzjk implements Runnable {
    private final /* synthetic */ zzbj zza;
    private final /* synthetic */ zzq zzb;
    private final /* synthetic */ zzir zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjk(zzir zzirVar, zzbj zzbjVar, zzq zzqVar) {
        this.zza = zzbjVar;
        this.zzb = zzqVar;
        this.zzc = zzirVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzc(this.zzc.zzb(this.zza, this.zzb), this.zzb);
    }
}
