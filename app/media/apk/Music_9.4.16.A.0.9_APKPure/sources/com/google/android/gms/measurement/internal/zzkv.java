package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.common.util.concurrent.FutureCallback;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzkv implements FutureCallback {
    private final /* synthetic */ zzow zza;
    private final /* synthetic */ zzkf zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkv(zzkf zzkfVar, zzow zzowVar) {
        this.zza = zzowVar;
        this.zzb = zzkfVar;
    }

    private final void zza() {
        SparseArray zzm = this.zzb.zzk().zzm();
        zzow zzowVar = this.zza;
        zzm.put(zzowVar.zzc, Long.valueOf(zzowVar.zzb));
        zzho zzk = this.zzb.zzk();
        int[] iArr = new int[zzm.size()];
        long[] jArr = new long[zzm.size()];
        for (int i = 0; i < zzm.size(); i++) {
            iArr[i] = zzm.keyAt(i);
            jArr[i] = ((Long) zzm.valueAt(i)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        zzk.zzi.zza(bundle);
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable th) {
        int i;
        int i2;
        int i3;
        int i4;
        this.zzb.zzv();
        this.zzb.zzh = false;
        int zza = (this.zzb.zze().zza(zzbl.zzcy) ? zzkf.zza(this.zzb, th) : 2) - 1;
        if (zza == 0) {
            this.zzb.zzj().zzr().zza("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", zzhc.zza(this.zzb.zzg().zzaf()), zzhc.zza(th.toString()));
            this.zzb.zzi = 1;
            this.zzb.zzan().add(this.zza);
        } else if (zza != 1) {
            if (zza != 2) {
                return;
            }
            this.zzb.zzj().zzg().zza("registerTriggerAsync failed. Dropping URI. App ID, Throwable", zzhc.zza(this.zzb.zzg().zzaf()), th);
            zza();
            this.zzb.zzi = 1;
            this.zzb.zzav();
        } else {
            this.zzb.zzan().add(this.zza);
            i = this.zzb.zzi;
            if (i > ((Integer) zzbl.zzbu.zza(null)).intValue()) {
                this.zzb.zzi = 1;
                this.zzb.zzj().zzr().zza("registerTriggerAsync failed. May try later. App ID, throwable", zzhc.zza(this.zzb.zzg().zzaf()), zzhc.zza(th.toString()));
                return;
            }
            zzhe zzr = this.zzb.zzj().zzr();
            Object zza2 = zzhc.zza(this.zzb.zzg().zzaf());
            i2 = this.zzb.zzi;
            zzr.zza("registerTriggerAsync failed. App ID, delay in seconds, throwable", zza2, zzhc.zza(String.valueOf(i2)), zzhc.zza(th.toString()));
            zzkf zzkfVar = this.zzb;
            i3 = zzkfVar.zzi;
            zzkf.zzb(zzkfVar, i3);
            zzkf zzkfVar2 = this.zzb;
            i4 = zzkfVar2.zzi;
            zzkfVar2.zzi = i4 << 1;
        }
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onSuccess(Object obj) {
        this.zzb.zzv();
        zza();
        this.zzb.zzh = false;
        this.zzb.zzi = 1;
        this.zzb.zzj().zzc().zza("Successfully registered trigger URI", this.zza.zza);
        this.zzb.zzav();
    }
}
