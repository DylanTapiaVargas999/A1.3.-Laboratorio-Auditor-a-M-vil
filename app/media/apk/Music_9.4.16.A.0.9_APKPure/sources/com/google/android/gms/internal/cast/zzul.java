package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public class zzul {
    protected volatile zzva zza;
    private volatile zztc zzb;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzul) {
            zzul zzulVar = (zzul) obj;
            zzva zzvaVar = this.zza;
            zzva zzvaVar2 = zzulVar.zza;
            if (zzvaVar == null && zzvaVar2 == null) {
                return zzb().equals(zzulVar.zzb());
            }
            if (zzvaVar == null || zzvaVar2 == null) {
                if (zzvaVar != null) {
                    zzulVar.zzd(zzvaVar.zzu());
                    return zzvaVar.equals(zzulVar.zza);
                }
                zzd(zzvaVar2.zzu());
                return this.zza.equals(zzvaVar2);
            }
            return zzvaVar.equals(zzvaVar2);
        }
        return false;
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzb != null) {
            return ((zzta) this.zzb).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzw();
        }
        return 0;
    }

    public final zztc zzb() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    return this.zzb;
                }
                this.zzb = this.zza == null ? zztc.zzb : this.zza.zzs();
                return this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzva zzc(zzva zzvaVar) {
        zzva zzvaVar2 = this.zza;
        this.zzb = null;
        this.zza = zzvaVar;
        return zzvaVar2;
    }

    protected final void zzd(zzva zzvaVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza != null) {
                return;
            }
            try {
                this.zza = zzvaVar;
                this.zzb = zztc.zzb;
            } catch (zzuf unused) {
                this.zza = zzvaVar;
                this.zzb = zztc.zzb;
            }
        }
    }
}
