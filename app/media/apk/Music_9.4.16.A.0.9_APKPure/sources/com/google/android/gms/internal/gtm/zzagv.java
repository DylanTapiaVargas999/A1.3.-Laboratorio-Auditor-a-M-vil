package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzagv extends zzacf implements zzadm {
    private static final zzagv zza;
    private int zzd;
    private int zze;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzack zzi = zzacf.zzah();
    private String zzj = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzagv zzagvVar = new zzagv();
        zza = zzagvVar;
        zzacf.zzao(zzagv.class, zzagvVar);
    }

    private zzagv() {
    }

    public static zzagv zze() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ࠞ\u0006ဈ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzagu.zza, "zzj"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzagt(null);
            } else {
                return new zzagv();
            }
        }
        return (byte) 1;
    }
}
