package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zznj implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzq zzb;
    private final /* synthetic */ boolean zzc;
    private final /* synthetic */ zzbi zzd;
    private final /* synthetic */ Bundle zze;
    private final /* synthetic */ zzmp zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zznj(zzmp zzmpVar, boolean z, zzq zzqVar, boolean z2, zzbi zzbiVar, Bundle bundle) {
        this.zza = z;
        this.zzb = zzqVar;
        this.zzc = z2;
        this.zzd = zzbiVar;
        this.zze = bundle;
        this.zzf = zzmpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgk zzgkVar;
        zzgkVar = this.zzf.zzb;
        if (zzgkVar == null) {
            this.zzf.zzj().zzg().zza("Failed to send default event parameters to service");
        } else if (this.zzf.zze().zza(zzbl.zzdm) && this.zza) {
            Preconditions.checkNotNull(this.zzb);
            this.zzf.zza(zzgkVar, this.zzc ? null : this.zzd, this.zzb);
        } else {
            try {
                Preconditions.checkNotNull(this.zzb);
                zzgkVar.zza(this.zze, this.zzb);
                this.zzf.zzar();
            } catch (RemoteException e) {
                this.zzf.zzj().zzg().zza("Failed to send default event parameters to service", e);
            }
        }
    }
}
