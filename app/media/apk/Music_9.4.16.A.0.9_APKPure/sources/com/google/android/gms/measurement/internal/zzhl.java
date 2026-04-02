package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzhl implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ zzhm zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhl(zzhm zzhmVar, boolean z) {
        this.zza = z;
        this.zzb = zzhmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpk zzpkVar;
        zzpkVar = this.zzb.zza;
        zzpkVar.zza(this.zza);
    }
}
