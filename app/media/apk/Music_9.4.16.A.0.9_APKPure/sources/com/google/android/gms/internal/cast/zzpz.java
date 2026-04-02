package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzpz extends zztx implements zzvb {
    private static final zzpz zzb;
    private int zzd;
    private zzuc zze = zztx.zzD();
    private zzuc zzf = zztx.zzD();
    private zzql zzg;

    static {
        zzpz zzpzVar = new zzpz();
        zzb = zzpzVar;
        zztx.zzJ(zzpz.class, zzpzVar);
    }

    private zzpz() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", zzrb.class, "zzf", zzoh.class, "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzpy(null);
            } else {
                return new zzpz();
            }
        }
        return (byte) 1;
    }
}
