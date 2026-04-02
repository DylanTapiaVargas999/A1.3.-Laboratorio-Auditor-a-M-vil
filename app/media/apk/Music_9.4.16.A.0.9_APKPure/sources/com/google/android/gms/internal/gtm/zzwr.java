package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzwr extends zzacf implements zzadm {
    private static final zzwr zza;
    private Object zze;
    private Object zzg;
    private int zzd = 0;
    private int zzf = 0;
    private byte zzh = 2;

    static {
        zzwr zzwrVar = new zzwr();
        zza = zzwrVar;
        zzacf.zzao(zzwr.class, zzwrVar);
    }

    private zzwr() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0005\u0002\u0000\u0001\u0005\u0005\u0000\u0000\u0003\u0001м\u0000\u0002м\u0001\u0003м\u0000\u0004;\u0000\u0005;\u0001", new Object[]{"zze", "zzd", "zzg", "zzf", zzxo.class, zzxj.class, zzxm.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzh = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzwq(null);
            } else {
                return new zzwr();
            }
        }
        return Byte.valueOf(this.zzh);
    }
}
