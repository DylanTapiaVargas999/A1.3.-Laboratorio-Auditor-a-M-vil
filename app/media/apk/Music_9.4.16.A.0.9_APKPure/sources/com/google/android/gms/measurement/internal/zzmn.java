package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzmn implements Runnable {
    private final /* synthetic */ zzmh zza;
    private final /* synthetic */ long zzb;
    private final /* synthetic */ zzmk zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmn(zzmk zzmkVar, zzmh zzmhVar, long j) {
        this.zza = zzmhVar;
        this.zzb = j;
        this.zzc = zzmkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza(this.zza, false, this.zzb);
        zzmk zzmkVar = this.zzc;
        zzmkVar.zza = null;
        zzmkVar.zzq().zza((zzmh) null);
    }
}
