package com.google.android.gms.internal.cast;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzoj extends zztx implements zzvb {
    private static final zzoj zzb;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzoj zzojVar = new zzoj();
        zzb = zzojVar;
        zztx.zzJ(zzoj.class, zzojVar);
    }

    private zzoj() {
    }

    public static zzoi zza() {
        return (zzoi) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zzoj zzojVar, String str) {
        str.getClass();
        zzojVar.zzd |= 1;
        zzojVar.zze = str;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzoi(null);
            } else {
                return new zzoj();
            }
        }
        return (byte) 1;
    }
}
