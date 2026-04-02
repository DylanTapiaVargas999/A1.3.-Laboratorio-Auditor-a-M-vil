package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zznn extends zztx implements zzvb {
    private static final zznn zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zznn zznnVar = new zznn();
        zzb = zznnVar;
        zztx.zzJ(zznn.class, zznnVar);
    }

    private zznn() {
    }

    public static zznm zza() {
        return (zznm) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zznn zznnVar, int i) {
        zznnVar.zzd |= 16;
        zznnVar.zzi = i;
    }

    public static /* synthetic */ void zze(zznn zznnVar, int i) {
        zznnVar.zzd |= 2;
        zznnVar.zzf = i;
    }

    public static /* synthetic */ void zzf(zznn zznnVar, int i) {
        zznnVar.zzd |= 8;
        zznnVar.zzh = i;
    }

    public static /* synthetic */ void zzg(zznn zznnVar, int i) {
        zznnVar.zzd |= 4;
        zznnVar.zzg = i;
    }

    public static /* synthetic */ void zzh(zznn zznnVar, int i) {
        zznnVar.zze = i - 1;
        zznnVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", zzln.zza(), "zzf", "zzg", "zzh", "zzi"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zznm(null);
            } else {
                return new zznn();
            }
        }
        return (byte) 1;
    }
}
