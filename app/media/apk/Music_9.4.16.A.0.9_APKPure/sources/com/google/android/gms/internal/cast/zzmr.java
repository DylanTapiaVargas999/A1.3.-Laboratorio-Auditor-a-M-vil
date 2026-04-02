package com.google.android.gms.internal.cast;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzmr extends zztx implements zzvb {
    private static final zzmr zzb;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzua zzg = zztx.zzB();

    static {
        zzmr zzmrVar = new zzmr();
        zzb = zzmrVar;
        zztx.zzJ(zzmr.class, zzmrVar);
    }

    private zzmr() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zzd", "zze", "zzf", "zzg", zzml.zzb()});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzmq(null);
            } else {
                return new zzmr();
            }
        }
        return (byte) 1;
    }
}
