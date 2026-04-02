package com.google.android.gms.measurement.internal;

import android.os.Bundle;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlk implements Runnable {
    private final /* synthetic */ Bundle zza;
    private final /* synthetic */ zzkf zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlk(zzkf zzkfVar, Bundle bundle) {
        this.zza = bundle;
        this.zzb = zzkfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkf.zzb(this.zzb, this.zza);
    }
}
