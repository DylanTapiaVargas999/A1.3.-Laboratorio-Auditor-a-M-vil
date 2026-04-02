package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzmy implements Runnable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzq zzc;
    private final /* synthetic */ boolean zzd;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzdq zze;
    private final /* synthetic */ zzmp zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmy(zzmp zzmpVar, String str, String str2, zzq zzqVar, boolean z, com.google.android.gms.internal.measurement.zzdq zzdqVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzqVar;
        this.zzd = z;
        this.zze = zzdqVar;
        this.zzf = zzmpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgk zzgkVar;
        Bundle bundle = new Bundle();
        try {
            try {
                zzgkVar = this.zzf.zzb;
                if (zzgkVar == null) {
                    this.zzf.zzj().zzg().zza("Failed to get user properties; not connected to service", this.zza, this.zzb);
                } else {
                    Preconditions.checkNotNull(this.zzc);
                    bundle = zzqd.zza(zzgkVar.zza(this.zza, this.zzb, this.zzd, this.zzc));
                    this.zzf.zzar();
                }
            } catch (RemoteException e) {
                this.zzf.zzj().zzg().zza("Failed to get user properties; remote exception", this.zza, e);
            }
        } finally {
            this.zzf.zzs().zza(this.zze, bundle);
        }
    }
}
