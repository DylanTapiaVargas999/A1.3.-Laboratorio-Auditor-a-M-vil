package com.google.android.gms.internal.measurement;
/* loaded from: classes.dex */
public class zzkz {
    private volatile zzlr zza;
    private volatile zziz zzb;
    private volatile boolean zzc;

    private final zzlr zzb(zzlr zzlrVar) {
        if (this.zza == null) {
            synchronized (this) {
                if (this.zza == null) {
                    try {
                        this.zza = zzlrVar;
                        this.zzb = zziz.zza;
                    } catch (zzkq unused) {
                        this.zzc = true;
                        this.zza = zzlrVar;
                        this.zzb = zziz.zza;
                    }
                }
            }
        }
        return this.zza;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzkz) {
            zzkz zzkzVar = (zzkz) obj;
            zzlr zzlrVar = this.zza;
            zzlr zzlrVar2 = zzkzVar.zza;
            return (zzlrVar == null && zzlrVar2 == null) ? zzb().equals(zzkzVar.zzb()) : (zzlrVar == null || zzlrVar2 == null) ? zzlrVar != null ? zzlrVar.equals(zzkzVar.zzb(zzlrVar.zzco())) : zzb(zzlrVar2.zzco()).equals(zzlrVar2) : zzlrVar.equals(zzlrVar2);
        }
        return false;
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzb != null) {
            return this.zzb.zzb();
        }
        if (this.zza != null) {
            return this.zza.zzcf();
        }
        return 0;
    }

    public final zzlr zza(zzlr zzlrVar) {
        zzlr zzlrVar2 = this.zza;
        this.zzb = null;
        this.zza = zzlrVar;
        return zzlrVar2;
    }

    public final zziz zzb() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    return this.zzb;
                }
                this.zzb = this.zza == null ? zziz.zza : this.zza.zzcd();
                return this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
