package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzl extends zzacf implements zzadm {
    private static final zzl zza;
    private byte zzf = 2;
    private zzacn zzd = zzacf.zzai();
    private zzacn zze = zzacf.zzai();

    static {
        zzl zzlVar = new zzl();
        zza = zzlVar;
        zzacf.zzao(zzl.class, zzlVar);
    }

    private zzl() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0002\u0001Л\u0002Л", new Object[]{"zzd", zzj.class, "zze", zzf.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzf = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzk(null);
            } else {
                return new zzl();
            }
        }
        return Byte.valueOf(this.zzf);
    }
}
