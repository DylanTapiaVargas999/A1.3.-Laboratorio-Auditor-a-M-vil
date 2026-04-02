package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzamc extends zzacf implements zzadm {
    private static final zzamc zza;
    private int zzd;
    private int zze;

    static {
        zzamc zzamcVar = new zzamc();
        zza = zzamcVar;
        zzacf.zzao(zzamc.class, zzamcVar);
    }

    private zzamc() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzamb.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzama(null);
            } else {
                return new zzamc();
            }
        }
        return (byte) 1;
    }
}
