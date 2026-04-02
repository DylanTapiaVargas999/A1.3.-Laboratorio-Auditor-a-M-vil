package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzws extends zztx implements zzvb {
    private static final zzws zzb;
    private int zzd;
    private double zze;
    private int zzf;
    private int zzg;

    static {
        zzws zzwsVar = new zzws();
        zzb = zzwsVar;
        zztx.zzJ(zzws.class, zzwsVar);
    }

    private zzws() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001က\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", zzwq.zza, "zzg", zzwp.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzwo(null);
            } else {
                return new zzws();
            }
        }
        return (byte) 1;
    }
}
