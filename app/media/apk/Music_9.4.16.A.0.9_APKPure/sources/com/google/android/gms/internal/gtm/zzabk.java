package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzabk extends zzacf implements zzadm {
    private static final zzabk zza;
    private int zzd;
    private boolean zzf;
    private byte zzg = 2;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzabk zzabkVar = new zzabk();
        zza = zzabkVar;
        zzacf.zzao(zzabk.class, zzabkVar);
    }

    private zzabk() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return new zzadv(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔇ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzg = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzabj(null);
            } else {
                return new zzabk();
            }
        }
        return Byte.valueOf(this.zzg);
    }
}
