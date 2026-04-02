package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzx extends zzacf implements zzadm {
    private static final zzx zza;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        zzx zzxVar = new zzx();
        zza = zzxVar;
        zzacf.zzao(zzx.class, zzxVar);
    }

    private zzx() {
    }

    public final int zza() {
        return this.zze;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzg = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzw(null);
            } else {
                return new zzx();
            }
        }
        return Byte.valueOf(this.zzg);
    }

    public final int zzc() {
        return this.zzf;
    }
}
