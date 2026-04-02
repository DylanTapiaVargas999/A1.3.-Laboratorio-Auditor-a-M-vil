package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzafg extends zzacf implements zzadm {
    private static final zzafg zza;
    private zzacn zzd = zzacf.zzai();
    private zzack zze = zzacf.zzah();
    private zzack zzf = zzacf.zzah();
    private zzack zzg = zzacf.zzah();
    private zzacn zzh = zzacf.zzai();

    static {
        zzafg zzafgVar = new zzafg();
        zza = zzafgVar;
        zzacf.zzao(zzafg.class, zzafgVar);
    }

    private zzafg() {
    }

    public static zzafg zze() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0005\u0000\u0001\u001a\u0002ࠞ\u0003\u0016\u0004\u001a\u0005ࠬ", new Object[]{"zzd", "zze", zzafj.zza, "zzg", "zzh", "zzf", zzafk.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzaff(null);
            } else {
                return new zzafg();
            }
        }
        return (byte) 1;
    }
}
