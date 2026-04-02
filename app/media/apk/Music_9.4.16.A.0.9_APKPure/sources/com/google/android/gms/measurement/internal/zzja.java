package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zzja implements Runnable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ long zzd;
    private final /* synthetic */ zzir zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzja(zzir zzirVar, String str, String str2, String str3, long j) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = j;
        this.zze = zzirVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpk zzpkVar;
        zzpk zzpkVar2;
        String str = this.zza;
        if (str == null) {
            zzpkVar2 = this.zze.zza;
            zzpkVar2.zza(this.zzb, (zzmh) null);
            return;
        }
        zzmh zzmhVar = new zzmh(this.zzc, str, this.zzd);
        zzpkVar = this.zze.zza;
        zzpkVar.zza(this.zzb, zzmhVar);
    }
}
