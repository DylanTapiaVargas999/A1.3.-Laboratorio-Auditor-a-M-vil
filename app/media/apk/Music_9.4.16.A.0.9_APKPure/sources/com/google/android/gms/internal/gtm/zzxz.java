package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzxz extends zzacf implements zzadm {
    private static final zzxz zza;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private boolean zzf = true;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzxz zzxzVar = new zzxz();
        zza = zzxzVar;
        zzacf.zzao(zzxz.class, zzxzVar);
    }

    private zzxz() {
    }

    public static zzxz zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzxx(null);
            } else {
                return new zzxz();
            }
        }
        return (byte) 1;
    }
}
