package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzwy extends zztx implements zzvb {
    private static final zzwy zzb;
    private zzuc zzd = zztx.zzD();

    static {
        zzwy zzwyVar = new zzwy();
        zzb = zzwyVar;
        zztx.zzJ(zzwy.class, zzwyVar);
    }

    private zzwy() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzxb.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzww(null);
            } else {
                return new zzwy();
            }
        }
        return (byte) 1;
    }
}
