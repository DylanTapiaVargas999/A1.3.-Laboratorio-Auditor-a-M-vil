package com.google.android.gms.internal.cast;

import com.google.android.gms.cast.internal.Logger;
/* loaded from: classes.dex */
final class zzdw extends zzel {
    final /* synthetic */ zzee zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdw(zzee zzeeVar) {
        this.zza = zzeeVar;
    }

    @Override // com.google.android.gms.internal.cast.zzem
    public final void zzb(int i) {
        Logger logger;
        logger = zzee.zza;
        logger.d("onRemoteDisplayEnded", new Object[0]);
        zzee.zzf(this.zza);
    }
}
