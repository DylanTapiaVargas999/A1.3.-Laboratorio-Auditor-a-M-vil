package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzqd extends zztx implements zzvb {
    private static final zzqd zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzqd zzqdVar = new zzqd();
        zzb = zzqdVar;
        zztx.zzJ(zzqd.class, zzqdVar);
    }

    private zzqd() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", zzkv.zza(), "zzf", zzkv.zza()});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqc(null);
            } else {
                return new zzqd();
            }
        }
        return (byte) 1;
    }
}
