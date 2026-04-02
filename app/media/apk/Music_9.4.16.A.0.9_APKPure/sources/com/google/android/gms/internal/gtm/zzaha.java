package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzaha extends zzacf implements zzadm {
    private static final zzaha zza;
    private int zzd;
    private zzack zze = zzacf.zzah();
    private int zzf;

    static {
        zzaha zzahaVar = new zzaha();
        zza = zzahaVar;
        zzacf.zzao(zzaha.class, zzahaVar);
    }

    private zzaha() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0016\u0002င\u0000", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzagy(null);
            } else {
                return new zzaha();
            }
        }
        return (byte) 1;
    }
}
