package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzafu extends zzacf implements zzadm {
    private static final zzafu zza;
    private int zzd;
    private zzafq zze;

    static {
        zzafu zzafuVar = new zzafu();
        zza = zzafuVar;
        zzacf.zzao(zzafu.class, zzafuVar);
    }

    private zzafu() {
    }

    public static zzafu zze() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzaft(null);
            } else {
                return new zzafu();
            }
        }
        return (byte) 1;
    }
}
