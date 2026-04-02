package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzrv extends zzacf implements zzadm {
    private static final zzrv zza;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzrv zzrvVar = new zzrv();
        zza = zzrvVar;
        zzacf.zzao(zzrv.class, zzrvVar);
    }

    private zzrv() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", zzrt.zza, "zzf", zzrs.zza, "zzg", zzru.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzrr(null);
            } else {
                return new zzrv();
            }
        }
        return (byte) 1;
    }
}
