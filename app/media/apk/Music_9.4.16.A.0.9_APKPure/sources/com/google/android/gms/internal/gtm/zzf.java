package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzf extends zzacf implements zzadm {
    private static final zzf zza;
    private int zzd;
    private zzap zzf;
    private byte zzh = 2;
    private zzacn zze = zzacf.zzai();
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzf zzfVar = new zzf();
        zza = zzfVar;
        zzacf.zzao(zzf.class, zzfVar);
    }

    private zzf() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001Л\u0002ᐉ\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", zzh.class, "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzh = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zze(null);
            } else {
                return new zzf();
            }
        }
        return Byte.valueOf(this.zzh);
    }
}
