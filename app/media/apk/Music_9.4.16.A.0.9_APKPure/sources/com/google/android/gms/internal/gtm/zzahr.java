package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzahr extends zzacf implements zzadm {
    private static final zzahr zza;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzahr zzahrVar = new zzahr();
        zza = zzahrVar;
        zzacf.zzao(zzahr.class, zzahrVar);
    }

    private zzahr() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzahq(null);
            } else {
                return new zzahr();
            }
        }
        return (byte) 1;
    }
}
