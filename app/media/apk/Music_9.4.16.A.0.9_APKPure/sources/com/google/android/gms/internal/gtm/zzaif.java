package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzaif extends zzacf implements zzadm {
    public static final zzace zza;
    private static final zzaif zzd;
    private int zze;
    private zzaic zzf;

    static {
        zzaif zzaifVar = new zzaif();
        zzd = zzaifVar;
        zzacf.zzao(zzaif.class, zzaifVar);
        zza = zzacf.zzac(zzaii.zze(), zzaifVar, zzaifVar, null, 525002763, zzaex.zzk, zzaif.class);
    }

    private zzaif() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zzd, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zzd;
                    }
                    throw null;
                }
                return new zzaid(null);
            } else {
                return new zzaif();
            }
        }
        return (byte) 1;
    }
}
