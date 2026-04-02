package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
/* loaded from: classes.dex */
final class zzny implements Runnable {
    private final /* synthetic */ zznu zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzny(zznu zznuVar) {
        this.zza = zznuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmp.zza(this.zza.zza, new ComponentName(this.zza.zza.zza(), "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
