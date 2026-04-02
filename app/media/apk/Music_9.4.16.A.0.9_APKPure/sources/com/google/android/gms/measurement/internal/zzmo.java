package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzmo implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zzmk zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmo(zzmk zzmkVar, long j) {
        this.zza = j;
        this.zzb = zzmkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzc().zza(this.zza);
        this.zzb.zza = null;
    }
}
