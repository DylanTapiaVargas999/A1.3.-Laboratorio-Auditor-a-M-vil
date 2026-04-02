package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzxw extends zzacf implements zzadm {
    private static final zzxw zza;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzye zzh;

    static {
        zzxw zzxwVar = new zzxw();
        zza = zzxwVar;
        zzacf.zzao(zzxw.class, zzxwVar);
    }

    private zzxw() {
    }

    public static zzxw zzc() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzxu(null);
            } else {
                return new zzxw();
            }
        }
        return (byte) 1;
    }
}
