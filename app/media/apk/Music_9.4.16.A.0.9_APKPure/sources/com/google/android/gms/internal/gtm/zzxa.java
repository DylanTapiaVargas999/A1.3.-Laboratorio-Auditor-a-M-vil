package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzxa extends zzacf implements zzadm {
    public static final zzace zza;
    private static final zzxa zzd;

    static {
        zzxa zzxaVar = new zzxa();
        zzd = zzxaVar;
        zzacf.zzao(zzxa.class, zzxaVar);
        zza = zzacf.zzab(zzxd.zzc(), null, null, 260, zzaex.zzi, false, String.class);
    }

    private zzxa() {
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
                    return new zzwz(null);
                }
                return new zzxa();
            }
            return zzacf.zzal(zzd, "\u0001\u0000", null);
        }
        return (byte) 1;
    }
}
