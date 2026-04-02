package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzalk extends zzacf implements zzadm {
    private static final zzalk zza;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        zzalk zzalkVar = new zzalk();
        zza = zzalkVar;
        zzacf.zzao(zzalk.class, zzalkVar);
    }

    private zzalk() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzalj(null);
            } else {
                return new zzalk();
            }
        }
        return (byte) 1;
    }
}
