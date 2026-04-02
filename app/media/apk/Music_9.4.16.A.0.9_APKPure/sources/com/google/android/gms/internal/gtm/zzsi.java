package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzsi extends zzacf implements zzadm {
    private static final zzsi zza;
    private String zzd = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzsi zzsiVar = new zzsi();
        zza = zzsiVar;
        zzacf.zzao(zzsi.class, zzsiVar);
    }

    private zzsi() {
    }

    public static zzsi zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"zzd", "zze"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzsg(null);
            } else {
                return new zzsi();
            }
        }
        return (byte) 1;
    }
}
