package com.google.android.gms.measurement.internal;

import android.os.Bundle;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlh implements Runnable {
    private final /* synthetic */ Bundle zza;
    private final /* synthetic */ zzkf zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlh(zzkf zzkfVar, Bundle bundle) {
        this.zza = bundle;
        this.zzb = zzkfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkf.zzc(this.zzb, this.zza);
    }
}
