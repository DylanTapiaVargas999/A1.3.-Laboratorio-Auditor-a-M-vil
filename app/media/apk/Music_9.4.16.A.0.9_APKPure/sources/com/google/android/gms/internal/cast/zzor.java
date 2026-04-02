package com.google.android.gms.internal.cast;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzor extends zztx implements zzvb {
    private static final zzor zzb;
    private int zzd;
    private boolean zzf;
    private boolean zzg;
    private zzrj zzh;
    private boolean zzi;
    private long zzk;
    private long zzl;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzua zzj = zztx.zzB();

    static {
        zzor zzorVar = new zzor();
        zzb = zzorVar;
        zztx.zzJ(zzor.class, zzorVar);
    }

    private zzor() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဇ\u0004\u0005ࠬ\u0006ဇ\u0002\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzd", "zze", "zzf", "zzh", "zzi", "zzj", zzmh.zza(), "zzg", "zzk", "zzl"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzoq(null);
            } else {
                return new zzor();
            }
        }
        return (byte) 1;
    }
}
