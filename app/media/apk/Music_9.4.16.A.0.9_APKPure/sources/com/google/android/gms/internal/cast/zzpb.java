package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzpb extends zztx implements zzvb {
    private static final zzpb zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private zzox zzg;

    static {
        zzpb zzpbVar = new zzpb();
        zzb = zzpbVar;
        zztx.zzJ(zzpb.class, zzpbVar);
    }

    private zzpb() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzpa(null);
            } else {
                return new zzpb();
            }
        }
        return (byte) 1;
    }
}
