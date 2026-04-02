package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzov extends zztx implements zzvb {
    private static final zzov zzb;
    private int zzd;
    private int zze;

    static {
        zzov zzovVar = new zzov();
        zzb = zzovVar;
        zztx.zzJ(zzov.class, zzovVar);
    }

    private zzov() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzjx.zza()});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzou(null);
            } else {
                return new zzov();
            }
        }
        return (byte) 1;
    }
}
