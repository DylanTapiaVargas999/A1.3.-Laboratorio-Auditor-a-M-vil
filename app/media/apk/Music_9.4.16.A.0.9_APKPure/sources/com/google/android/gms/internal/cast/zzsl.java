package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzsl extends zzsd {
    final /* synthetic */ zzsm zza;
    private final Callable zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzsl(zzsm zzsmVar, Callable callable) {
        this.zza = zzsmVar;
        callable.getClass();
        this.zzb = callable;
    }

    @Override // com.google.android.gms.internal.cast.zzsd
    final Object zza() throws Exception {
        return this.zzb.call();
    }

    @Override // com.google.android.gms.internal.cast.zzsd
    final String zzb() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.cast.zzsd
    final void zzc(Throwable th) {
        this.zza.zzl(th);
    }

    @Override // com.google.android.gms.internal.cast.zzsd
    final void zzd(Object obj) {
        this.zza.zzk(obj);
    }

    @Override // com.google.android.gms.internal.cast.zzsd
    final boolean zzf() {
        return this.zza.isDone();
    }
}
