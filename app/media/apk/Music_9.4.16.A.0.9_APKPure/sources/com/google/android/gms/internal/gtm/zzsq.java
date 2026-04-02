package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzsq extends zzacf implements zzadm {
    private static final zzsq zza;
    private zzacn zzd = zzacf.zzai();

    static {
        zzsq zzsqVar = new zzsq();
        zza = zzsqVar;
        zzacf.zzao(zzsq.class, zzsqVar);
    }

    private zzsq() {
    }

    public static zzsq zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzsp.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzsn(null);
            } else {
                return new zzsq();
            }
        }
        return (byte) 1;
    }
}
