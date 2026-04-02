package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzxt extends zzacf implements zzadm {
    private static final zzxt zza;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzxt zzxtVar = new zzxt();
        zza = zzxtVar;
        zzacf.zzao(zzxt.class, zzxtVar);
    }

    private zzxt() {
    }

    public static zzxt zzc() {
        return zza;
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
                return new zzxr(null);
            } else {
                return new zzxt();
            }
        }
        return (byte) 1;
    }
}
