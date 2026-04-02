package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzale extends zzacf implements zzadm {
    private static final zzale zza;
    private int zzd;
    private int zze;

    static {
        zzale zzaleVar = new zzale();
        zza = zzaleVar;
        zzacf.zzao(zzale.class, zzaleVar);
    }

    private zzale() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzald.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzalc(null);
            } else {
                return new zzale();
            }
        }
        return (byte) 1;
    }
}
