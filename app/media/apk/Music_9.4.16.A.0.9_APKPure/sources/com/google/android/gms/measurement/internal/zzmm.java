package com.google.android.gms.measurement.internal;

import android.os.Bundle;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzmm implements Runnable {
    private final /* synthetic */ zzmh zza;
    private final /* synthetic */ zzmh zzb;
    private final /* synthetic */ long zzc;
    private final /* synthetic */ boolean zzd;
    private final /* synthetic */ zzmk zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmm(zzmk zzmkVar, zzmh zzmhVar, zzmh zzmhVar2, long j, boolean z) {
        this.zza = zzmhVar;
        this.zzb = zzmhVar2;
        this.zzc = j;
        this.zzd = z;
        this.zze = zzmkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zze.zza(this.zza, this.zzb, this.zzc, this.zzd, (Bundle) null);
    }
}
