package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzqp extends zztx implements zzvb {
    private static final zzqp zzb;
    private int zzd;
    private long zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;

    static {
        zzqp zzqpVar = new zzqp();
        zzb = zzqpVar;
        zztx.zzJ(zzqp.class, zzqpVar);
    }

    private zzqp() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqo(null);
            } else {
                return new zzqp();
            }
        }
        return (byte) 1;
    }
}
