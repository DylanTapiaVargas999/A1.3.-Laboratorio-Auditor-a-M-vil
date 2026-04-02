package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzql extends zztx implements zzvb {
    private static final zzql zzb;
    private int zzd;
    private zzmv zze;

    static {
        zzql zzqlVar = new zzql();
        zzb = zzqlVar;
        zztx.zzJ(zzql.class, zzqlVar);
    }

    private zzql() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqk(null);
            } else {
                return new zzql();
            }
        }
        return (byte) 1;
    }
}
