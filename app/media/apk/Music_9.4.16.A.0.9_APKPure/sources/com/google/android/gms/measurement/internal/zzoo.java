package com.google.android.gms.measurement.internal;

import android.os.Bundle;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzoo {
    protected long zza;
    final /* synthetic */ zzoi zzb;
    private long zzc;
    private final zzaz zzd;

    public zzoo(zzoi zzoiVar) {
        this.zzb = zzoiVar;
        this.zzd = new zzon(this, zzoiVar.zzu);
        long elapsedRealtime = zzoiVar.zzb().elapsedRealtime();
        this.zzc = elapsedRealtime;
        this.zza = elapsedRealtime;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zza(zzoo zzooVar) {
        zzooVar.zzb.zzv();
        zzooVar.zza(false, false, zzooVar.zzb.zzb().elapsedRealtime());
        zzooVar.zzb.zzc().zza(zzooVar.zzb.zzb().elapsedRealtime());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long zza(long j) {
        long j2 = j - this.zza;
        this.zza = j;
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza() {
        this.zzd.zza();
        this.zzc = this.zzb.zze().zza(zzbl.zzdb) ? this.zzb.zzb().elapsedRealtime() : 0L;
        this.zza = this.zzc;
    }

    public final boolean zza(boolean z, boolean z2, long j) {
        this.zzb.zzv();
        this.zzb.zzw();
        if (this.zzb.zzu.zzae()) {
            this.zzb.zzk().zzk.zza(this.zzb.zzb().currentTimeMillis());
        }
        long j2 = j - this.zzc;
        if (!z && j2 < 1000) {
            this.zzb.zzj().zzq().zza("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = zza(j);
        }
        this.zzb.zzj().zzq().zza("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        zzqd.zza(this.zzb.zzp().zza(!this.zzb.zze().zzx()), bundle, true);
        if (!z2) {
            this.zzb.zzm().zzc("auto", "_e", bundle);
        }
        this.zzc = j;
        this.zzd.zza();
        this.zzd.zza(((Long) zzbl.zzbo.zza(null)).longValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(long j) {
        this.zzd.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzc(long j) {
        this.zzb.zzv();
        this.zzd.zza();
        this.zzc = j;
        this.zza = j;
    }
}
