package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzwy extends zzacf implements zzadm {
    public static final zzace zza;
    private static final zzwy zzd;

    static {
        zzwy zzwyVar = new zzwy();
        zzd = zzwyVar;
        zzacf.zzao(zzwy.class, zzwyVar);
        zza = zzacf.zzab(zzxd.zzc(), null, null, 330, zzaex.zze, false, Integer.class);
    }

    private zzwy() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzd;
                        }
                        throw null;
                    }
                    return new zzwx(null);
                }
                return new zzwy();
            }
            return zzacf.zzal(zzd, "\u0001\u0000", null);
        }
        return (byte) 1;
    }
}
