package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zznx extends zztx implements zzvb {
    private static final zznx zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zznx zznxVar = new zznx();
        zzb = zznxVar;
        zztx.zzJ(zznx.class, zznxVar);
    }

    private zznx() {
    }

    public static zznw zza() {
        return (zznw) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zznx zznxVar, int i) {
        zznxVar.zzd |= 2;
        zznxVar.zzf = i;
    }

    public static /* synthetic */ void zze(zznx zznxVar, int i) {
        zznxVar.zze = i - 1;
        zznxVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", zzlz.zza(), "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zznw(null);
            } else {
                return new zznx();
            }
        }
        return (byte) 1;
    }
}
