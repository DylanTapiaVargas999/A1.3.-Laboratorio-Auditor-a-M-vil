package com.google.android.gms.tagmanager;
/* loaded from: classes.dex */
final class zzdv {
    private static zzdv zza;
    private volatile int zze = 1;
    private volatile String zzc = null;
    private volatile String zzb = null;
    private volatile String zzd = null;

    zzdv() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzdv zza() {
        zzdv zzdvVar;
        synchronized (zzdv.class) {
            try {
                if (zza == null) {
                    zza = new zzdv();
                }
                zzdvVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzdvVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzb() {
        return this.zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzc() {
        return this.zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zze() {
        return this.zze;
    }
}
