package com.google.android.gms.internal.wearable;
/* loaded from: classes.dex */
public class zzdd {
    protected volatile zzds zza;
    private volatile zzbp zzb;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzdd) {
            zzdd zzddVar = (zzdd) obj;
            zzds zzdsVar = this.zza;
            zzds zzdsVar2 = zzddVar.zza;
            if (zzdsVar == null && zzdsVar2 == null) {
                return zzb().equals(zzddVar.zzb());
            }
            if (zzdsVar == null || zzdsVar2 == null) {
                if (zzdsVar != null) {
                    zzddVar.zzd(zzdsVar.zzaf());
                    return zzdsVar.equals(zzddVar.zza);
                }
                zzd(zzdsVar2.zzaf());
                return this.zza.equals(zzdsVar2);
            }
            return zzdsVar.equals(zzdsVar2);
        }
        return false;
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzb != null) {
            return ((zzbn) this.zzb).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzM();
        }
        return 0;
    }

    public final zzbp zzb() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    return this.zzb;
                }
                this.zzb = this.zza == null ? zzbp.zzb : this.zza.zzI();
                return this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzds zzc(zzds zzdsVar) {
        zzds zzdsVar2 = this.zza;
        this.zzb = null;
        this.zza = zzdsVar;
        return zzdsVar2;
    }

    protected final void zzd(zzds zzdsVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza != null) {
                return;
            }
            try {
                this.zza = zzdsVar;
                this.zzb = zzbp.zzb;
            } catch (zzcx unused) {
                this.zza = zzdsVar;
                this.zzb = zzbp.zzb;
            }
        }
    }
}
