package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzafq extends zzacf implements zzadm {
    private static final zzafq zza;
    private int zzd;
    private zzack zze = zzacf.zzah();
    private zzagc zzf;

    static {
        zzafq zzafqVar = new zzafq();
        zza = zzafqVar;
        zzacf.zzao(zzafq.class, zzafqVar);
    }

    private zzafq() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ࠬ\u0002ဉ\u0000", new Object[]{"zzd", "zze", zzage.zza, "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzafp(null);
            } else {
                return new zzafq();
            }
        }
        return (byte) 1;
    }
}
