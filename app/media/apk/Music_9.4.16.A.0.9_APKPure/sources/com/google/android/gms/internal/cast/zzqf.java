package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzqf extends zztx implements zzvb {
    private static final zzqf zzb;
    private int zzd;
    private zzoj zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private long zzj;
    private zzuc zzk = zztx.zzD();

    static {
        zzqf zzqfVar = new zzqf();
        zzb = zzqfVar;
        zztx.zzJ(zzqf.class, zzqfVar);
    }

    private zzqf() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007\u001b", new Object[]{"zzd", "zze", "zzf", zzkz.zza(), "zzg", zzkx.zza(), "zzh", zzjp.zza(), "zzi", zziv.zza(), "zzj", "zzk", zzoj.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqe(null);
            } else {
                return new zzqf();
            }
        }
        return (byte) 1;
    }
}
