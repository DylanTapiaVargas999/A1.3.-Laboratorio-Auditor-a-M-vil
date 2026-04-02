package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzqv extends zztx implements zzvb {
    private static final zzqv zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private zzuc zzg = zztx.zzD();
    private zzuc zzh = zztx.zzD();
    private zzuc zzi = zztx.zzD();

    static {
        zzqv zzqvVar = new zzqv();
        zzb = zzqvVar;
        zztx.zzJ(zzqv.class, zzqvVar);
    }

    private zzqv() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0003\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003\u001b\u0004\u001b\u0005\u001b", new Object[]{"zzd", "zze", zzlh.zza(), "zzf", "zzg", zzqn.class, "zzh", zznn.class, "zzi", zzqt.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqu(null);
            } else {
                return new zzqv();
            }
        }
        return (byte) 1;
    }
}
