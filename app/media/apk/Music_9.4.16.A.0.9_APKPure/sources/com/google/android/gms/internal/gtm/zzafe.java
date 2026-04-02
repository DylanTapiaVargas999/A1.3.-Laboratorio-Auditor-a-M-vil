package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzafe extends zzacf implements zzadm {
    private static final zzafe zza;
    private zzacn zzd = zzacf.zzai();
    private zzack zze = zzacf.zzah();
    private zzack zzf = zzacf.zzah();

    static {
        zzafe zzafeVar = new zzafe();
        zza = zzafeVar;
        zzacf.zzao(zzafe.class, zzafeVar);
    }

    private zzafe() {
    }

    public static zzafe zze() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0003\u0000\u0000\u0001\u0005\u0003\u0000\u0003\u0000\u0001\u001a\u0002ࠞ\u0005ࠬ", new Object[]{"zzd", "zze", zzafj.zza, "zzf", zzafk.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzafd(null);
            } else {
                return new zzafe();
            }
        }
        return (byte) 1;
    }
}
