package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzoh implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zzoi zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzoh(zzoi zzoiVar, long j) {
        this.zza = j;
        this.zzb = zzoiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzoi.zzb(this.zzb, this.zza);
    }
}
