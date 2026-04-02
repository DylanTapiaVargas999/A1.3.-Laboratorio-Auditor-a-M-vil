package com.google.android.gms.internal.cast;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzqz extends zztx implements zzvb {
    private static final zzqz zzb;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzqz zzqzVar = new zzqz();
        zzb = zzqzVar;
        zztx.zzJ(zzqz.class, zzqzVar);
    }

    private zzqz() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqy(null);
            } else {
                return new zzqz();
            }
        }
        return (byte) 1;
    }
}
