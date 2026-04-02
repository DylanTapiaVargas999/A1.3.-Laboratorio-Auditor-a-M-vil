package com.google.android.gms.measurement.internal;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzkw implements Executor {
    private final /* synthetic */ zzkf zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkw(zzkf zzkfVar) {
        this.zza = zzkfVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zza.zzl().zzb(runnable);
    }
}
