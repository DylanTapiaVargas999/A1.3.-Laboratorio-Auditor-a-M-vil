package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzxm extends zzacf implements zzadm {
    private static final zzxm zza;
    private int zzd;
    private zzxo zze;
    private long zzf;
    private byte zzg = 2;

    static {
        zzxm zzxmVar = new zzxm();
        zza = zzxmVar;
        zzacf.zzao(zzxm.class, zzxmVar);
    }

    private zzxm() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzg = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzxl(null);
            } else {
                return new zzxm();
            }
        }
        return Byte.valueOf(this.zzg);
    }
}
