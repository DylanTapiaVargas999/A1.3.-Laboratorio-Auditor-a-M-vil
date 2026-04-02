package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzio implements Runnable {
    private final /* synthetic */ zzkd zza;
    private final /* synthetic */ zzim zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzio(zzim zzimVar, zzkd zzkdVar) {
        this.zza = zzkdVar;
        this.zzb = zzimVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzim.zza(this.zzb, this.zza);
        this.zzb.zza(this.zza.zzg);
    }
}
