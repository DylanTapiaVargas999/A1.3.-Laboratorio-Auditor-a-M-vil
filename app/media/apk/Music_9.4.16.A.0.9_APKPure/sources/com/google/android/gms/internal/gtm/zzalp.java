package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzalp extends zzacf implements zzadm {
    private static final zzalp zza;
    private int zzd;
    private zzalo zze;
    private zzali zzf;

    static {
        zzalp zzalpVar = new zzalp();
        zza = zzalpVar;
        zzacf.zzao(zzalp.class, zzalpVar);
    }

    private zzalp() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzalf(null);
            } else {
                return new zzalp();
            }
        }
        return (byte) 1;
    }
}
