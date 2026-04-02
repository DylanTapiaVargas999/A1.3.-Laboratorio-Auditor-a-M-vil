package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzqb extends zztx implements zzvb {
    private static final zzqb zzb;
    private int zzd;
    private zzwv zze;
    private zzuc zzf = zztx.zzD();

    static {
        zzqb zzqbVar = new zzqb();
        zzb = zzqbVar;
        zztx.zzJ(zzqb.class, zzqbVar);
    }

    private zzqb() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001a", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqa(null);
            } else {
                return new zzqb();
            }
        }
        return (byte) 1;
    }
}
