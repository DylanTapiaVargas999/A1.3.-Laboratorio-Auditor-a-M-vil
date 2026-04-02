package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzakk extends zzacf implements zzadm {
    private static final zzakk zza;
    private int zzd;
    private int zzp;
    private boolean zzr;
    private int zzs;
    private int zzt;
    private boolean zzu;
    private int zzv;
    private int zzx;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzi = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzj = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzk = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzl = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzm = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzn = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzo = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzq = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzw = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzakk zzakkVar = new zzakk();
        zza = zzakkVar;
        zzacf.zzao(zzakk.class, zzakkVar);
    }

    private zzakk() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0014\u0000\u0001\u0001\u0015\u0014\u0000\u0000\u0000\u0001ဈ\u0001\u0002ဈ\u0002\u0003ဈ\u0006\u0004ဈ\u0007\u0005ဈ\b\u0006ဈ\t\u0007ဈ\n\b᠌\u000b\tဈ\u0000\u000bဈ\f\fဇ\r\r᠌\u000e\u000e᠌\u000f\u000fဇ\u0010\u0010ဈ\u0003\u0011ဈ\u0005\u0012ဈ\u0004\u0013᠌\u0011\u0014ဈ\u0012\u0015᠌\u0013", new Object[]{"zzd", "zzf", "zzg", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", zzaki.zza, "zze", "zzq", "zzr", "zzs", zzsy.zza(), "zzt", zzaiq.zza(), "zzu", "zzh", "zzj", "zzi", "zzv", zzta.zza(), "zzw", "zzx", zzaiq.zza()});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzakj(null);
            } else {
                return new zzakk();
            }
        }
        return (byte) 1;
    }
}
