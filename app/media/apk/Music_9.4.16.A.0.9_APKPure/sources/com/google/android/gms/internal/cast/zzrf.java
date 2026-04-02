package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzrf extends zztx implements zzvb {
    private static final zzrf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzi;
    private boolean zzk;
    private boolean zzl;
    private zzuc zzg = zztx.zzD();
    private zzuc zzh = zztx.zzD();
    private zzua zzj = zztx.zzB();

    static {
        zzrf zzrfVar = new zzrf();
        zzb = zzrfVar;
        zztx.zzJ(zzrf.class, zzrfVar);
    }

    private zzrf() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002\u0006ࠬ\u0007ဇ\u0003\bဇ\u0004", new Object[]{"zzd", "zze", zzmd.zza(), "zzf", zzmf.zza(), "zzg", zzoj.class, "zzh", zzoj.class, "zzi", zzjp.zza(), "zzj", zzmd.zza(), "zzk", "zzl"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzre(null);
            } else {
                return new zzrf();
            }
        }
        return (byte) 1;
    }
}
