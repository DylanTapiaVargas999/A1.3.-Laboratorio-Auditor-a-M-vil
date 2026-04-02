package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzaak extends zzacf implements zzadm {
    private static final zzaak zza;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private int zzh;

    static {
        zzaak zzaakVar = new zzaak();
        zza = zzaakVar;
        zzacf.zzao(zzaak.class, zzaakVar);
    }

    private zzaak() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                zzacj zzacjVar = zzzk.zza;
                return new zzadv(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004᠌\u0003", new Object[]{"zzd", "zze", zzacjVar, "zzf", zzacjVar, "zzg", "zzh", zzacjVar});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzaaj(null);
            } else {
                return new zzaak();
            }
        }
        return (byte) 1;
    }
}
