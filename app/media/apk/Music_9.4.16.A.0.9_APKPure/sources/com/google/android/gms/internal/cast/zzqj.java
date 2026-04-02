package com.google.android.gms.internal.cast;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzqj extends zztx implements zzvb {
    private static final zzqj zzb;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzuc zzf = zztx.zzD();
    private zzuc zzg = zztx.zzD();
    private boolean zzh;

    static {
        zzqj zzqjVar = new zzqj();
        zzb = zzqjVar;
        zztx.zzJ(zzqj.class, zzqjVar);
    }

    private zzqj() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", zzox.class, "zzg", zzoj.class, "zzh"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqi(null);
            } else {
                return new zzqj();
            }
        }
        return (byte) 1;
    }
}
