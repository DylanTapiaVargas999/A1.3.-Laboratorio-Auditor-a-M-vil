package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzh extends zzacf implements zzadm {
    private static final zzh zza;
    private int zzd;
    private zzap zzf;
    private byte zzg = 2;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzh zzhVar = new zzh();
        zza = zzhVar;
        zzacf.zzao(zzh.class, zzhVar);
    }

    private zzh() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzg = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzg(null);
            } else {
                return new zzh();
            }
        }
        return Byte.valueOf(this.zzg);
    }
}
