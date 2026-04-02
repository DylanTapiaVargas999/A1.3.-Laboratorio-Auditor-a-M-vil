package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzakm extends zzacf implements zzadm {
    private static final zzakm zza;
    private int zzd;
    private long zzn;
    private int zzo;
    private zzwv zzq;
    private zzaek zzr;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzi = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzj = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzk = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzl = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzm = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzp = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzakm zzakmVar = new zzakm();
        zza = zzakmVar;
        zzacf.zzao(zzakm.class, zzakmVar);
    }

    private zzakm() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0006\u0007ဈ\u0007\bဈ\b\tဂ\t\nင\n\u000bဈ\u000b\fဈ\u0005\rဉ\f\u000eဉ\r", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzj", "zzq", "zzr"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzakl(null);
            } else {
                return new zzakm();
            }
        }
        return (byte) 1;
    }
}
