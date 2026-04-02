package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
final class zznv implements Runnable {
    private final /* synthetic */ zzgk zza;
    private final /* synthetic */ zznu zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zznv(zznu zznuVar, zzgk zzgkVar) {
        this.zza = zzgkVar;
        this.zzb = zznuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzb) {
            try {
                this.zzb.zzb = false;
                if (!this.zzb.zza.zzal()) {
                    this.zzb.zza.zzj().zzc().zza("Connected to remote service");
                    this.zzb.zza.zza(this.zza);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
