package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzrz extends zzacf implements zzadm {
    private static final zzrz zza;
    private int zzd;
    private int zze;

    static {
        zzrz zzrzVar = new zzrz();
        zza = zzrzVar;
        zzacf.zzao(zzrz.class, zzrzVar);
    }

    private zzrz() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzry.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzrx(null);
            } else {
                return new zzrz();
            }
        }
        return (byte) 1;
    }
}
