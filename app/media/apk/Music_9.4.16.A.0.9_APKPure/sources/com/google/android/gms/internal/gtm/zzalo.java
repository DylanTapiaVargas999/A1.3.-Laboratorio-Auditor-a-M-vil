package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzalo extends zzacf implements zzadm {
    private static final zzalo zza;
    private int zzd;
    private int zze;
    private long zzh;
    private int zzi;
    private int zzj;
    private zzalk zzr;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzk = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzl = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzm = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzn = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzo = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzacn zzp = zzacf.zzai();
    private zzacn zzq = zzacf.zzai();

    static {
        zzalo zzaloVar = new zzalo();
        zza = zzaloVar;
        zzacf.zzao(zzalo.class, zzaloVar);
    }

    private zzalo() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u000e\u0000\u0001\u0001\u000f\u000e\u0000\u0002\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005င\u0004\u0006င\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t\u000bဈ\n\f\u001b\r\u001b\u000fဉ\u000b", new Object[]{"zzd", "zze", zzalg.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", zzalm.class, "zzq", zzalm.class, "zzr"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzaln(null);
            } else {
                return new zzalo();
            }
        }
        return (byte) 1;
    }
}
