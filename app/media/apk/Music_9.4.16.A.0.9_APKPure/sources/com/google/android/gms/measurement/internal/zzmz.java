package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzmz implements Runnable {
    private final /* synthetic */ AtomicReference zza;
    private final /* synthetic */ zzq zzb;
    private final /* synthetic */ Bundle zzc;
    private final /* synthetic */ zzmp zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmz(zzmp zzmpVar, AtomicReference atomicReference, zzq zzqVar, Bundle bundle) {
        this.zza = atomicReference;
        this.zzb = zzqVar;
        this.zzc = bundle;
        this.zzd = zzmpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzgk zzgkVar;
        synchronized (this.zza) {
            try {
                zzgkVar = this.zzd.zzb;
            } catch (RemoteException e) {
                this.zzd.zzj().zzg().zza("Failed to get trigger URIs; remote exception", e);
                atomicReference = this.zza;
            }
            if (zzgkVar == null) {
                this.zzd.zzj().zzg().zza("Failed to get trigger URIs; not connected to service");
                this.zza.notify();
                return;
            }
            Preconditions.checkNotNull(this.zzb);
            this.zza.set(zzgkVar.zza(this.zzb, this.zzc));
            this.zzd.zzar();
            atomicReference = this.zza;
            atomicReference.notify();
        }
    }
}
