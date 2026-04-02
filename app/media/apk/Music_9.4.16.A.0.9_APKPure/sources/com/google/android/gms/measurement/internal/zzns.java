package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzns implements Runnable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzq zzc;
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzdq zzd;
    private final /* synthetic */ zzmp zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzns(zzmp zzmpVar, String str, String str2, zzq zzqVar, com.google.android.gms.internal.measurement.zzdq zzdqVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzqVar;
        this.zzd = zzdqVar;
        this.zze = zzmpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgk zzgkVar;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                zzgkVar = this.zze.zzb;
                if (zzgkVar == null) {
                    this.zze.zzj().zzg().zza("Failed to get conditional properties; not connected to service", this.zza, this.zzb);
                } else {
                    Preconditions.checkNotNull(this.zzc);
                    arrayList = zzqd.zzb(zzgkVar.zza(this.zza, this.zzb, this.zzc));
                    this.zze.zzar();
                }
            } catch (RemoteException e) {
                this.zze.zzj().zzg().zza("Failed to get conditional properties; remote exception", this.zza, this.zzb, e);
            }
        } finally {
            this.zze.zzs().zza(this.zzd, arrayList);
        }
    }
}
