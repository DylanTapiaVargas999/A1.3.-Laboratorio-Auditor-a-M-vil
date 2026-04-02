package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzafw extends zzacf implements zzadm {
    private static final zzafw zza;
    private int zzd;
    private zzack zze = zzacf.zzah();
    private zzafq zzf;
    private zzafq zzg;

    static {
        zzafw zzafwVar = new zzafw();
        zza = zzafwVar;
        zzacf.zzao(zzafw.class, zzafwVar);
    }

    private zzafw() {
    }

    public static zzafw zze() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ࠞ\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", zzage.zza, "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzafv(null);
            } else {
                return new zzafw();
            }
        }
        return (byte) 1;
    }
}
