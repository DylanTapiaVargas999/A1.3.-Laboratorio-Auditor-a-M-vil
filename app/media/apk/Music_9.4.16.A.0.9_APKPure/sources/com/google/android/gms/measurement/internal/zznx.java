package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.ConnectionResult;
/* loaded from: classes.dex */
final class zznx implements Runnable {
    private final /* synthetic */ ConnectionResult zza;
    private final /* synthetic */ zznu zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zznx(zznu zznuVar, ConnectionResult connectionResult) {
        this.zza = connectionResult;
        this.zzb = zznuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzb = null;
        if (this.zzb.zza.zze().zza(zzbl.zzdo) && this.zza.getErrorCode() == 7777) {
            return;
        }
        this.zzb.zza.zzaq();
    }
}
