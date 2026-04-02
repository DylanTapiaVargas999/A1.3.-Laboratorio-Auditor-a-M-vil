package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzwo extends zzacf implements zzadm {
    private static final zzwo zza;
    private int zzd;
    private zzwr zze;
    private byte zzf = 2;

    static {
        zzwo zzwoVar = new zzwo();
        zza = zzwoVar;
        zzacf.zzao(zzwo.class, zzwoVar);
    }

    private zzwo() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"zzd", "zze"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzf = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzwn(null);
            } else {
                return new zzwo();
            }
        }
        return Byte.valueOf(this.zzf);
    }
}
