package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzaix extends zzacf implements zzadm {
    private static final zzaix zza;
    private int zzd;
    private long zze;
    private int zzf;

    static {
        zzaix zzaixVar = new zzaix();
        zza = zzaixVar;
        zzacf.zzao(zzaix.class, zzaixVar);
    }

    private zzaix() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", "zzf", zzaiw.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzaiv(null);
            } else {
                return new zzaix();
            }
        }
        return (byte) 1;
    }
}
