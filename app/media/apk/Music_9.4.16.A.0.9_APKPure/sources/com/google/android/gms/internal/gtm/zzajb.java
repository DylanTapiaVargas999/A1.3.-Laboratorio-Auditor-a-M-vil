package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzajb extends zzacf implements zzadm {
    private static final zzajb zza;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzajb zzajbVar = new zzajb();
        zza = zzajbVar;
        zzacf.zzao(zzajb.class, zzajbVar);
    }

    private zzajb() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzaja(null);
            } else {
                return new zzajb();
            }
        }
        return (byte) 1;
    }
}
