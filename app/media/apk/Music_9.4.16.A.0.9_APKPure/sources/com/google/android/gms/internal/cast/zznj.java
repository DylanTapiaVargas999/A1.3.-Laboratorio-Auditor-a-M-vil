package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zznj extends zztx implements zzvb {
    private static final zznj zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private int zzi;

    static {
        zznj zznjVar = new zznj();
        zzb = zznjVar;
        zztx.zzJ(zznj.class, zznjVar);
    }

    private zznj() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", zzkv.zza(), "zzf", zzkr.zza(), "zzg", zzkt.zza(), "zzh", "zzi"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzni(null);
            } else {
                return new zznj();
            }
        }
        return (byte) 1;
    }
}
