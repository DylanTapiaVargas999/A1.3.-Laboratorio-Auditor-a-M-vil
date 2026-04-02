package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzqx extends zztx implements zzvb {
    private static final zzqx zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private zzuc zzg = zztx.zzD();
    private zzuc zzh = zztx.zzD();

    static {
        zzqx zzqxVar = new zzqx();
        zzb = zzqxVar;
        zztx.zzJ(zzqx.class, zzqxVar);
    }

    private zzqx() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003\u001b\u0004\u001b", new Object[]{"zzd", "zze", zzlj.zza(), "zzf", "zzg", zzqt.class, "zzh", zzqv.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqw(null);
            } else {
                return new zzqx();
            }
        }
        return (byte) 1;
    }
}
