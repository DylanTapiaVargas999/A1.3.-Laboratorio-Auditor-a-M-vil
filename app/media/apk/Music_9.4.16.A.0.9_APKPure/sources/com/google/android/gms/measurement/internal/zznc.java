package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zznc extends zzgp {
    private final /* synthetic */ AtomicReference zza;
    private final /* synthetic */ zzmp zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zznc(zzmp zzmpVar, AtomicReference atomicReference) {
        this.zza = atomicReference;
        this.zzb = zzmpVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgq
    public final void zza(zzpd zzpdVar) {
        synchronized (this.zza) {
            this.zzb.zzj().zzq().zza("[sgtm] Got upload batches from service. count", Integer.valueOf(zzpdVar.zza.size()));
            this.zza.set(zzpdVar);
            this.zza.notifyAll();
        }
    }
}
