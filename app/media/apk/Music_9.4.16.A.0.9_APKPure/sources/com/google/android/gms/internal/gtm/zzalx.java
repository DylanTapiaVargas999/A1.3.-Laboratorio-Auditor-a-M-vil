package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzalx extends zzacf implements zzadm {
    private static final zzalx zza;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzi = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzj = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzk = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzalx zzalxVar = new zzalx();
        zza = zzalxVar;
        zzacf.zzao(zzalx.class, zzalxVar);
    }

    private zzalx() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0007\u0000\u0001\u0001\b\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0001\bဈ\u0006", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzj", "zzf", "zzk"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzalw(null);
            } else {
                return new zzalx();
            }
        }
        return (byte) 1;
    }
}
