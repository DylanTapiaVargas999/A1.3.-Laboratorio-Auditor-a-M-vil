package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzng implements Runnable {
    private final /* synthetic */ zzq zza;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzdq zzb;
    private final /* synthetic */ zzmp zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzng(zzmp zzmpVar, zzq zzqVar, com.google.android.gms.internal.measurement.zzdq zzdqVar) {
        this.zza = zzqVar;
        this.zzb = zzdqVar;
        this.zzc = zzmpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgk zzgkVar;
        String str = null;
        try {
            try {
                if (this.zzc.zzk().zzp().zzh()) {
                    zzgkVar = this.zzc.zzb;
                    if (zzgkVar == null) {
                        this.zzc.zzj().zzg().zza("Failed to get app instance id");
                    } else {
                        Preconditions.checkNotNull(this.zza);
                        str = zzgkVar.zzb(this.zza);
                        if (str != null) {
                            this.zzc.zzm().zzb(str);
                            this.zzc.zzk().zze.zza(str);
                        }
                        this.zzc.zzar();
                    }
                } else {
                    this.zzc.zzj().zzw().zza("Analytics storage consent denied; will not get app instance id");
                    this.zzc.zzm().zzb((String) null);
                    this.zzc.zzk().zze.zza(null);
                }
            } catch (RemoteException e) {
                this.zzc.zzj().zzg().zza("Failed to get app instance id", e);
            }
        } finally {
            this.zzc.zzs().zza(this.zzb, (String) null);
        }
    }
}
