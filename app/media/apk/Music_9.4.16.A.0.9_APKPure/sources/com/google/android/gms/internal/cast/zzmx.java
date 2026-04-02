package com.google.android.gms.internal.cast;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzmx extends zztx implements zzvb {
    private static final zzmx zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private zzuc zzi = zztx.zzD();
    private zzuc zzj = zztx.zzD();
    private String zzk = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzmx zzmxVar = new zzmx();
        zzb = zzmxVar;
        zztx.zzJ(zzmx.class, zzmxVar);
    }

    private zzmx() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", zzin.zza(), "zzf", "zzg", zzjp.zza(), "zzh", "zzi", zzpt.class, "zzj", zzpt.class, "zzk"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzmw(null);
            } else {
                return new zzmx();
            }
        }
        return (byte) 1;
    }
}
