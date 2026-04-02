package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzsu extends zzacf implements zzadm {
    private static final zzsu zza;
    private zzacn zzd = zzacf.zzai();

    static {
        zzsu zzsuVar = new zzsu();
        zza = zzsuVar;
        zzacf.zzao(zzsu.class, zzsuVar);
    }

    private zzsu() {
    }

    public static zzsu zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzss.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzst(null);
            } else {
                return new zzsu();
            }
        }
        return (byte) 1;
    }
}
