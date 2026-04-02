package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzrb extends zztx implements zzvb {
    private static final zzrb zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private zzmv zzg;

    static {
        zzrb zzrbVar = new zzrb();
        zzb = zzrbVar;
        zztx.zzJ(zzrb.class, zzrbVar);
    }

    private zzrb() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဋ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", zzll.zza(), "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzra(null);
            } else {
                return new zzrb();
            }
        }
        return (byte) 1;
    }
}
