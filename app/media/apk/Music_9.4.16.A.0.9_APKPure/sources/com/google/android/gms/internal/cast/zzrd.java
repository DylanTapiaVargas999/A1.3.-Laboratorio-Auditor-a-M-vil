package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzrd extends zztx implements zzvb {
    private static final zzrd zzb;
    private int zzd;
    private int zze;
    private zzuc zzf = zztx.zzD();
    private zzuc zzg = zztx.zzD();
    private int zzh;

    static {
        zzrd zzrdVar = new zzrd();
        zzb = zzrdVar;
        zztx.zzJ(zzrd.class, zzrdVar);
    }

    private zzrd() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", zzmb.zza(), "zzf", zzpt.class, "zzg", zzpt.class, "zzh"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzrc(null);
            } else {
                return new zzrd();
            }
        }
        return (byte) 1;
    }
}
