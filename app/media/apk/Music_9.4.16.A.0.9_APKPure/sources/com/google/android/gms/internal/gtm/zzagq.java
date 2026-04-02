package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzagq extends zzacf implements zzadm {
    private static final zzagq zza;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        zzagq zzagqVar = new zzagq();
        zza = zzagqVar;
        zzacf.zzao(zzagq.class, zzagqVar);
    }

    private zzagq() {
    }

    public static zzagq zze() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzagp(null);
            } else {
                return new zzagq();
            }
        }
        return (byte) 1;
    }
}
