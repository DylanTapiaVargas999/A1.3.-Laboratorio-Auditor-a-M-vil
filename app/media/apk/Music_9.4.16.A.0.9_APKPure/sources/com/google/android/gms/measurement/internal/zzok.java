package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzok implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zzoi zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzok(zzoi zzoiVar, long j) {
        this.zza = j;
        this.zzb = zzoiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzoi.zza(this.zzb, this.zza);
    }
}
