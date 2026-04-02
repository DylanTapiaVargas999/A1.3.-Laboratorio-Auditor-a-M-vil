package com.google.android.gms.internal.cast;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzpt extends zztx implements zzvb {
    private static final zzpt zzb;
    private int zzd;
    private int zze;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzpt zzptVar = new zzpt();
        zzb = zzptVar;
        zztx.zzJ(zzpt.class, zzptVar);
    }

    private zzpt() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzps(null);
            } else {
                return new zzpt();
            }
        }
        return (byte) 1;
    }
}
