package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zznf extends zztx implements zzvb {
    private static final zznf zzb;
    private zzuc zzd = zztx.zzD();

    static {
        zznf zznfVar = new zznf();
        zzb = zznfVar;
        zztx.zzJ(zznf.class, zznfVar);
    }

    private zznf() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzne(null);
            } else {
                return new zznf();
            }
        }
        return (byte) 1;
    }
}
