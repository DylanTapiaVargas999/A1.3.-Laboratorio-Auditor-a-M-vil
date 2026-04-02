package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzpj extends zztx implements zzvb {
    private static final zzpj zzb;
    private int zzd;
    private int zze;
    private long zzf;
    private int zzg;

    static {
        zzpj zzpjVar = new zzpj();
        zzb = zzpjVar;
        zztx.zzJ(zzpj.class, zzpjVar);
    }

    private zzpj() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", zzkh.zza(), "zzf", "zzg", zziv.zza()});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzpi(null);
            } else {
                return new zzpj();
            }
        }
        return (byte) 1;
    }
}
