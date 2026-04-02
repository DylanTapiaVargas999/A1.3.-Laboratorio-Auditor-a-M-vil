package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzagj extends zzacf implements zzadm {
    private static final zzagj zza;
    private int zzd;
    private zzacn zze = zzacf.zzai();
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzagj zzagjVar = new zzagj();
        zza = zzagjVar;
        zzacf.zzao(zzagj.class, zzagjVar);
    }

    private zzagj() {
    }

    public static zzagj zze() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzagi(null);
            } else {
                return new zzagj();
            }
        }
        return (byte) 1;
    }
}
