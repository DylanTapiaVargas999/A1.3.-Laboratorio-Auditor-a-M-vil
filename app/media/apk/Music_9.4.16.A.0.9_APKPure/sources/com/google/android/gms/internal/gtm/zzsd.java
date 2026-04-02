package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzsd extends zzacf implements zzadm {
    private static final zzsd zza;
    private zzacn zzd = zzacf.zzai();

    static {
        zzsd zzsdVar = new zzsd();
        zza = zzsdVar;
        zzacf.zzao(zzsd.class, zzsdVar);
    }

    private zzsd() {
    }

    public static zzsd zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"zzd"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzsb(null);
            } else {
                return new zzsd();
            }
        }
        return (byte) 1;
    }
}
