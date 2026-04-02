package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzoz extends zztx implements zzvb {
    private static final zzoz zzb;
    private int zzd;
    private zzuc zze = zztx.zzD();
    private boolean zzf;
    private boolean zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;

    static {
        zzoz zzozVar = new zzoz();
        zzb = zzozVar;
        zztx.zzJ(zzoz.class, zzozVar);
    }

    private zzoz() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0000\u0003ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u0006ဂ\u0004\u0007ဇ\u0005", new Object[]{"zzd", "zze", zzor.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzoy(null);
            } else {
                return new zzoz();
            }
        }
        return (byte) 1;
    }
}
