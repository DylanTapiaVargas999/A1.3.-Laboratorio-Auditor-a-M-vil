package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zznd implements Runnable {
    private final /* synthetic */ AtomicReference zza;
    private final /* synthetic */ zzq zzb;
    private final /* synthetic */ zzmp zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zznd(zzmp zzmpVar, AtomicReference atomicReference, zzq zzqVar) {
        this.zza = atomicReference;
        this.zzb = zzqVar;
        this.zzc = zzmpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzgk zzgkVar;
        synchronized (this.zza) {
            try {
            } catch (RemoteException e) {
                this.zzc.zzj().zzg().zza("Failed to get app instance id", e);
                atomicReference = this.zza;
            }
            if (!this.zzc.zzk().zzp().zzh()) {
                this.zzc.zzj().zzw().zza("Analytics storage consent denied; will not get app instance id");
                this.zzc.zzm().zzb((String) null);
                this.zzc.zzk().zze.zza(null);
                this.zza.set(null);
                this.zza.notify();
                return;
            }
            zzgkVar = this.zzc.zzb;
            if (zzgkVar == null) {
                this.zzc.zzj().zzg().zza("Failed to get app instance id");
                this.zza.notify();
                return;
            }
            Preconditions.checkNotNull(this.zzb);
            this.zza.set(zzgkVar.zzb(this.zzb));
            String str = (String) this.zza.get();
            if (str != null) {
                this.zzc.zzm().zzb(str);
                this.zzc.zzk().zze.zza(str);
            }
            this.zzc.zzar();
            atomicReference = this.zza;
            atomicReference.notify();
        }
    }
}
