package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzaai extends zzacf implements zzadm {
    private static final zzaai zza;
    private int zzd;
    private int zze;
    private int zzg;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzaai zzaaiVar = new zzaai();
        zza = zzaaiVar;
        zzacf.zzao(zzaai.class, zzaaiVar);
    }

    private zzaai() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                zzacj zzacjVar = zzzk.zza;
                return new zzadv(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0003\u0002ဈ\u0001\u0003᠌\u0000\u0004᠌\u0002", new Object[]{"zzd", "zzh", "zzf", "zze", zzacjVar, "zzg", zzacjVar});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzaah(null);
            } else {
                return new zzaai();
            }
        }
        return (byte) 1;
    }
}
