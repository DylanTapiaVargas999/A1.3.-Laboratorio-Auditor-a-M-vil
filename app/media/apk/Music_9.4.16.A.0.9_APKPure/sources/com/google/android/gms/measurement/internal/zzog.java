package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzog implements Runnable {
    private final /* synthetic */ zzpk zza;
    private final /* synthetic */ Runnable zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzog(zzoc zzocVar, zzpk zzpkVar, Runnable runnable) {
        this.zza = zzpkVar;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzs();
        this.zza.zza(this.zzb);
        this.zza.zzx();
    }
}
