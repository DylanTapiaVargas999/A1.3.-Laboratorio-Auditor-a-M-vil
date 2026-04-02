package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzajr extends zzacf implements zzadm {
    private static final zzajr zza;
    private int zzd;
    private int zze;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzajr zzajrVar = new zzajr();
        zza = zzajrVar;
        zzacf.zzao(zzajr.class, zzajrVar);
    }

    private zzajr() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", zzajq.zza, "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzajp(null);
            } else {
                return new zzajr();
            }
        }
        return (byte) 1;
    }
}
