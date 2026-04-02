package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zznh extends zztx implements zzvb {
    private static final zznh zzb;
    private int zzd;
    private int zze;

    static {
        zznh zznhVar = new zznh();
        zzb = zznhVar;
        zztx.zzJ(zznh.class, zznhVar);
    }

    private zznh() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzix.zza()});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzng(null);
            } else {
                return new zznh();
            }
        }
        return (byte) 1;
    }
}
