package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzrn extends zztx implements zzvb {
    private static final zzrn zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        zzrn zzrnVar = new zzrn();
        zzb = zzrnVar;
        zztx.zzJ(zzrn.class, zzrnVar);
    }

    private zzrn() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", zzmn.zza(), "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzrm(null);
            } else {
                return new zzrn();
            }
        }
        return (byte) 1;
    }
}
