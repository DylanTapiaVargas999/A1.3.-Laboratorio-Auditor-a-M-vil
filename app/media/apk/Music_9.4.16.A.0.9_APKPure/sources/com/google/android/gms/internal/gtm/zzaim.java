package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzaim extends zzacf implements zzadm {
    private static final zzaim zza;
    private zzack zzd = zzacf.zzah();

    static {
        zzaim zzaimVar = new zzaim();
        zza = zzaimVar;
        zzacf.zzao(zzaim.class, zzaimVar);
    }

    private zzaim() {
    }

    public static zzaim zze() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠞ", new Object[]{"zzd", zzaij.zza});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzaik(null);
            } else {
                return new zzaim();
            }
        }
        return (byte) 1;
    }
}
