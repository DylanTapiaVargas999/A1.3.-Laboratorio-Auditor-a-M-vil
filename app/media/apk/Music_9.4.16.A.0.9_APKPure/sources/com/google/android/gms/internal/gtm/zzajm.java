package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzajm extends zzacf implements zzadm {
    private static final zzajm zza;
    private int zzd;
    private boolean zze;

    static {
        zzajm zzajmVar = new zzajm();
        zza = zzajmVar;
        zzacf.zzao(zzajm.class, zzajmVar);
    }

    private zzajm() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzd", "zze"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzajl(null);
            } else {
                return new zzajm();
            }
        }
        return (byte) 1;
    }
}
