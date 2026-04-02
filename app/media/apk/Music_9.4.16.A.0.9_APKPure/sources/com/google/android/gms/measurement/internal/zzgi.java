package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
public final class zzgi {
    private static final Object zza = new Object();
    private final String zzb;
    private final zzgg zzc;
    private final Object zzd;
    private final Object zze;
    private volatile Object zzf;
    private volatile Object zzg;

    private zzgi(String str, Object obj, Object obj2, zzgg zzggVar) {
        this.zze = new Object();
        this.zzf = null;
        this.zzg = null;
        this.zzb = str;
        this.zzd = obj;
        this.zzc = zzggVar;
    }

    public final Object zza(Object obj) {
        synchronized (this.zze) {
        }
        if (obj != null) {
            return obj;
        }
        if (zzgf.zza == null) {
            return this.zzd;
        }
        synchronized (zza) {
            try {
                if (zzad.zza()) {
                    return this.zzg == null ? this.zzd : this.zzg;
                }
                try {
                    for (zzgi zzgiVar : zzbl.zzdj()) {
                        if (zzad.zza()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object obj2 = null;
                        try {
                            zzgg zzggVar = zzgiVar.zzc;
                            if (zzggVar != null) {
                                obj2 = zzggVar.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (zza) {
                            zzgiVar.zzg = obj2;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                zzgg zzggVar2 = this.zzc;
                if (zzggVar2 == null) {
                    return this.zzd;
                }
                try {
                    return zzggVar2.zza();
                } catch (IllegalStateException unused3) {
                    return this.zzd;
                } catch (SecurityException unused4) {
                    return this.zzd;
                }
            } finally {
            }
        }
    }

    public final String zza() {
        return this.zzb;
    }
}
