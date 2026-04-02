package com.google.android.gms.internal.gtm;

import java.util.concurrent.Callable;
/* loaded from: classes.dex */
final class zzbo implements Callable {
    final /* synthetic */ zzbp zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbo(zzbp zzbpVar) {
        this.zza = zzbpVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzcj zzcjVar;
        zzcjVar = this.zza.zza;
        zzcjVar.zzab();
        return null;
    }
}
