package com.google.android.gms.internal.gtm;

import java.util.concurrent.Callable;
/* loaded from: classes.dex */
final class zzck implements Callable {
    final /* synthetic */ zzcm zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzck(zzcm zzcmVar) {
        this.zza = zzcmVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() throws Exception {
        return this.zza.zzc();
    }
}
