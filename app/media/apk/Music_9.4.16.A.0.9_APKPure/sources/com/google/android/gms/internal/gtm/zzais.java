package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzais extends zzacf implements zzadm {
    private static final zzais zza;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;

    static {
        zzais zzaisVar = new zzais();
        zza = zzaisVar;
        zzacf.zzao(zzais.class, zzaisVar);
    }

    private zzais() {
    }

    public static zzais zze() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzair(null);
            } else {
                return new zzais();
            }
        }
        return (byte) 1;
    }
}
