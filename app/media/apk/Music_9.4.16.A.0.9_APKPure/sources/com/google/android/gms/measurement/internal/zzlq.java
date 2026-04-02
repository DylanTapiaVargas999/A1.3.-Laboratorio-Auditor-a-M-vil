package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlq implements Runnable {
    private final /* synthetic */ AtomicReference zza;
    private final /* synthetic */ zzkf zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlq(zzkf zzkfVar, AtomicReference atomicReference) {
        this.zza = atomicReference;
        this.zzb = zzkfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza) {
            try {
                this.zza.set(Integer.valueOf(this.zzb.zze().zzb(this.zzb.zzg().zzaf(), zzbl.zzbb)));
                this.zza.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
