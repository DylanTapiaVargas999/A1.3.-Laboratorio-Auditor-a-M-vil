package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzot extends zztx implements zzvb {
    private static final zzot zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private zzua zzg = zztx.zzB();
    private zzua zzh = zztx.zzB();
    private zzuc zzi = zztx.zzD();
    private zzuc zzj = zztx.zzD();
    private int zzk;

    static {
        zzot zzotVar = new zzot();
        zzb = zzotVar;
        zztx.zzJ(zzot.class, zzotVar);
    }

    private zzot() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001င\u0000\u0002᠌\u0001\u0003\u0016\u0004\u0016\u0005\u001a\u0006\u001a\u0007᠌\u0002", new Object[]{"zzd", "zze", "zzf", zzjx.zza(), "zzg", "zzh", "zzi", "zzj", "zzk", zzjp.zza()});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzos(null);
            } else {
                return new zzot();
            }
        }
        return (byte) 1;
    }
}
