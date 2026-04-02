package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzpm implements Runnable {
    private final /* synthetic */ zzpv zza;
    private final /* synthetic */ zzpk zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpm(zzpk zzpkVar, zzpv zzpvVar) {
        this.zza = zzpvVar;
        this.zzb = zzpkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpk.zza(this.zzb, this.zza);
        this.zzb.zzw();
    }
}
