package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzafy extends zzacf implements zzadm {
    private static final zzafy zza;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        zzafy zzafyVar = new zzafy();
        zza = zzafyVar;
        zzacf.zzao(zzafy.class, zzafyVar);
    }

    private zzafy() {
    }

    public static zzafy zze() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0003\u0003ဇ\u0004\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzd", "zze", "zzh", "zzi", "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzafx(null);
            } else {
                return new zzafy();
            }
        }
        return (byte) 1;
    }
}
