package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzahi extends zzacf implements zzadm {
    private static final zzahi zza;
    private int zzd;
    private byte zzg = 2;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzahi zzahiVar = new zzahi();
        zza = zzahiVar;
        zzacf.zzao(zzahi.class, zzahiVar);
    }

    private zzahi() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔈ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzg = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzahh(null);
            } else {
                return new zzahi();
            }
        }
        return Byte.valueOf(this.zzg);
    }
}
