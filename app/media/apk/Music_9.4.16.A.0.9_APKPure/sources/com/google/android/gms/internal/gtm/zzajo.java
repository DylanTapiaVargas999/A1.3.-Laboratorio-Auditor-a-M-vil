package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzajo extends zzacf implements zzadm {
    private static final zzajo zza;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private int zzh;
    private zzajm zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private zzajk zzm;

    static {
        zzajo zzajoVar = new zzajo();
        zza = zzajoVar;
        zzacf.zzao(zzajo.class, zzajoVar);
    }

    private zzajo() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0003\u0003ဉ\u0004\u0004ဈ\u0001\u0005ဈ\u0002\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007\tဉ\b", new Object[]{"zzd", "zze", "zzh", zzajf.zza, "zzi", "zzf", "zzg", "zzj", zzajg.zza, "zzk", zzajn.zza, "zzl", zzaji.zza, "zzm"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzajh(null);
            } else {
                return new zzajo();
            }
        }
        return (byte) 1;
    }
}
