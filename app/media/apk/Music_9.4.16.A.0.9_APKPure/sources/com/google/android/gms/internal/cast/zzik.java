package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzik extends zztx implements zzvb {
    private static final zzik zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private zzig zzi;
    private int zzj;

    static {
        zzik zzikVar = new zzik();
        zzb = zzikVar;
        zztx.zzJ(zzik.class, zzikVar);
    }

    private zzik() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004\u0006᠌\u0005", new Object[]{"zzd", "zze", "zzf", zzij.zza, "zzg", "zzh", "zzi", "zzj", zzii.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzih(null);
            } else {
                return new zzik();
            }
        }
        return (byte) 1;
    }
}
