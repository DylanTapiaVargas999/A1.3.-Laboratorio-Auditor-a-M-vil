package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzox extends zztx implements zzvb {
    private static final zzox zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzox zzoxVar = new zzox();
        zzb = zzoxVar;
        zztx.zzJ(zzox.class, zzoxVar);
    }

    private zzox() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", zzjx.zza(), "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzow(null);
            } else {
                return new zzox();
            }
        }
        return (byte) 1;
    }
}
