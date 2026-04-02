package com.google.android.gms.measurement.internal;

import android.os.Bundle;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzmj implements Runnable {
    private final /* synthetic */ Bundle zza;
    private final /* synthetic */ zzmh zzb;
    private final /* synthetic */ zzmh zzc;
    private final /* synthetic */ long zzd;
    private final /* synthetic */ zzmk zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmj(zzmk zzmkVar, Bundle bundle, zzmh zzmhVar, zzmh zzmhVar2, long j) {
        this.zza = bundle;
        this.zzb = zzmhVar;
        this.zzc = zzmhVar2;
        this.zzd = j;
        this.zze = zzmkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmk.zza(this.zze, this.zza, this.zzb, this.zzc, this.zzd);
    }
}
