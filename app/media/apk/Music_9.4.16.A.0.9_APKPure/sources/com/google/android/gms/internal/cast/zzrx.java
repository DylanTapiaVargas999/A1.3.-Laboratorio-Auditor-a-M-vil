package com.google.android.gms.internal.cast;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;
/* loaded from: classes.dex */
public class zzrx extends zzry {
    private final ListenableFuture zza;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzrx(ListenableFuture listenableFuture) {
        this.zza = listenableFuture;
    }

    @Override // com.google.android.gms.internal.cast.zzrw, com.google.android.gms.internal.cast.zzgz
    protected final /* synthetic */ Object zza() {
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.cast.zzry, com.google.android.gms.internal.cast.zzrw
    public final /* synthetic */ Future zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.cast.zzry
    protected final ListenableFuture zzc() {
        return this.zza;
    }
}
