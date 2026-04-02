package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzwn extends zztx implements zzvb {
    private static final zzwn zzb;
    private int zzd;
    private zzwy zze;
    private int zzf;
    private int zzg;

    static {
        zzwn zzwnVar = new zzwn();
        zzb = zzwnVar;
        zztx.zzJ(zzwn.class, zzwnVar);
    }

    private zzwn() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", zzwl.zza, "zzg", zzwk.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzwj(null);
            } else {
                return new zzwn();
            }
        }
        return (byte) 1;
    }
}
