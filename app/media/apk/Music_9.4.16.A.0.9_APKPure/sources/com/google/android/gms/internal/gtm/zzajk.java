package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzajk extends zzacf implements zzadm {
    private static final zzajk zza;
    private zzacn zzd = zzacf.zzai();

    static {
        zzajk zzajkVar = new zzajk();
        zza = zzajkVar;
        zzacf.zzao(zzajk.class, zzajkVar);
    }

    private zzajk() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzajj(null);
            } else {
                return new zzajk();
            }
        }
        return (byte) 1;
    }
}
