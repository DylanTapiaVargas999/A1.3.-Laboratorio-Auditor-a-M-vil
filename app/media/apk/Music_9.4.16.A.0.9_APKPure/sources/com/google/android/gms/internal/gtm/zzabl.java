package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzabl extends zzacf implements zzadm {
    private static final zzabl zza;
    private int zzd;
    private long zzg;
    private long zzh;
    private double zzi;
    private byte zzl = 2;
    private zzacn zze = zzadu.zze();
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzyx zzj = zzyx.zzb;
    private String zzk = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzabl zzablVar = new zzabl();
        zza = zzablVar;
        zzacf.zzao(zzabl.class, zzablVar);
    }

    private zzabl() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return new zzadv(zza, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0001\u0001\u0002Л\u0003ဈ\u0000\u0004ဃ\u0001\u0005ဂ\u0002\u0006က\u0003\u0007ည\u0004\bဈ\u0005", new Object[]{"zzd", "zze", zzabk.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzl = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzabi(null);
            } else {
                return new zzabl();
            }
        }
        return Byte.valueOf(this.zzl);
    }
}
