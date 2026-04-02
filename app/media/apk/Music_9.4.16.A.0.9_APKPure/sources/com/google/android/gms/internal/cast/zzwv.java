package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzwv extends zztx implements zzvb {
    private static final zzwv zzb;
    private zzuc zzd = zztx.zzD();
    private zzuc zze = zztx.zzD();
    private zzuc zzf = zztx.zzD();
    private zzuc zzg = zztx.zzD();

    static {
        zzwv zzwvVar = new zzwv();
        zzb = zzwvVar;
        zztx.zzJ(zzwv.class, zzwvVar);
    }

    private zzwv() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b", new Object[]{"zzd", zzws.class, "zze", zzwn.class, "zzf", zzws.class, "zzg", zzwn.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzwt(null);
            } else {
                return new zzwv();
            }
        }
        return (byte) 1;
    }
}
