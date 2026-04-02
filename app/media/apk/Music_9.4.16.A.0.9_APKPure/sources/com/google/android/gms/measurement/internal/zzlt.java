package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlt implements Runnable {
    private final /* synthetic */ zzju zza;
    private final /* synthetic */ long zzb;
    private final /* synthetic */ boolean zzc;
    private final /* synthetic */ zzkf zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlt(zzkf zzkfVar, zzju zzjuVar, long j, boolean z) {
        this.zza = zzjuVar;
        this.zzb = j;
        this.zzc = z;
        this.zzd = zzkfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzd.zza(this.zza);
        zzkf.zza(this.zzd, this.zza, this.zzb, false, this.zzc);
    }
}
