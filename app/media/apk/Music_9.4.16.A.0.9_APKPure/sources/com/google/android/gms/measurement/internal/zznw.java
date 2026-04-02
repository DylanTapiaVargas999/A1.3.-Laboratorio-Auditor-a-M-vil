package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
/* loaded from: classes.dex */
final class zznw implements Runnable {
    private final /* synthetic */ ComponentName zza;
    private final /* synthetic */ zznu zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zznw(zznu zznuVar, ComponentName componentName) {
        this.zza = componentName;
        this.zzb = zznuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmp.zza(this.zzb.zza, this.zza);
    }
}
