package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzrj extends zztx implements zzvb {
    private static final zzrj zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzh;
    private long zzj;
    private zzua zzg = zztx.zzB();
    private zzuc zzi = zztx.zzD();

    static {
        zzrj zzrjVar = new zzrj();
        zzb = zzrjVar;
        zztx.zzJ(zzrj.class, zzrjVar);
    }

    private zzrj() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ࠞ\u0005᠌\u0002\u0006\u001b\u0007ဂ\u0003", new Object[]{"zzd", "zze", zzmj.zza(), "zzf", zzjp.zza(), "zzg", zzmh.zza(), "zzh", zzjd.zza(), "zzi", zzrh.class, "zzj"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzri(null);
            } else {
                return new zzrj();
            }
        }
        return (byte) 1;
    }
}
