package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zznb implements Runnable {
    private final /* synthetic */ zzq zza;
    private final /* synthetic */ boolean zzb;
    private final /* synthetic */ zzpy zzc;
    private final /* synthetic */ zzmp zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zznb(zzmp zzmpVar, zzq zzqVar, boolean z, zzpy zzpyVar) {
        this.zza = zzqVar;
        this.zzb = z;
        this.zzc = zzpyVar;
        this.zzd = zzmpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgk zzgkVar;
        zzgkVar = this.zzd.zzb;
        if (zzgkVar == null) {
            this.zzd.zzj().zzg().zza("Discarding data. Failed to set user property");
            return;
        }
        Preconditions.checkNotNull(this.zza);
        this.zzd.zza(zzgkVar, this.zzb ? null : this.zzc, this.zza);
        this.zzd.zzar();
    }
}
