package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzom implements Runnable {
    private long zza;
    private long zzb;
    private final /* synthetic */ zzoj zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzom(zzoj zzojVar, long j, long j2) {
        this.zzc = zzojVar;
        this.zza = j;
        this.zzb = j2;
    }

    public static /* synthetic */ void zza(zzom zzomVar) {
        zzoj zzojVar = zzomVar.zzc;
        long j = zzomVar.zza;
        long j2 = zzomVar.zzb;
        zzojVar.zza.zzv();
        zzojVar.zza.zzj().zzc().zza("Application going to the background");
        zzojVar.zza.zzk().zzn.zza(true);
        zzojVar.zza.zza(true);
        if (!zzojVar.zza.zze().zzx()) {
            zzojVar.zza.zza(false, false, j2);
            zzojVar.zza.zzb.zzb(j2);
        }
        zzojVar.zza.zzj().zzp().zza("Application backgrounded at: timestamp_millis", Long.valueOf(j));
        zzojVar.zza.zzm().zzao();
        if (zzojVar.zza.zze().zza(zzbl.zzcr)) {
            long zzc = zzojVar.zza.zzs().zzd(zzojVar.zza.zza().getPackageName(), zzojVar.zza.zze().zzr()) ? 1000L : zzojVar.zza.zze().zzc(zzojVar.zza.zza().getPackageName(), zzbl.zzad);
            zzojVar.zza.zzj().zzq().zza("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(zzc));
            zzojVar.zza.zzo().zza(zzc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzol
            @Override // java.lang.Runnable
            public final void run() {
                zzom.zza(zzom.this);
            }
        });
    }
}
