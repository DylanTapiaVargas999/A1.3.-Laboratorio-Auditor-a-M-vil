package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzss extends zzacf implements zzadm {
    private static final zzss zza;
    private int zzd;
    private int zze = 1;
    private int zzf;

    static {
        zzss zzssVar = new zzss();
        zza = zzssVar;
        zzacf.zzao(zzss.class, zzssVar);
    }

    private zzss() {
    }

    public static zzss zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzsr(null);
            } else {
                return new zzss();
            }
        }
        return (byte) 1;
    }
}
