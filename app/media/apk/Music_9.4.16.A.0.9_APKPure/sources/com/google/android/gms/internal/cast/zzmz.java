package com.google.android.gms.internal.cast;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzmz extends zztx implements zzvb {
    private static final zzmz zzb;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzmz zzmzVar = new zzmz();
        zzb = zzmzVar;
        zztx.zzJ(zzmz.class, zzmzVar);
    }

    private zzmz() {
    }

    public static zzmy zza() {
        return (zzmy) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zzmz zzmzVar, String str) {
        str.getClass();
        zzmzVar.zzd |= 1;
        zzmzVar.zze = str;
    }

    public static /* synthetic */ void zze(zzmz zzmzVar, String str) {
        str.getClass();
        zzmzVar.zzd |= 2;
        zzmzVar.zzf = str;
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
                return new zzmy(null);
            } else {
                return new zzmz();
            }
        }
        return (byte) 1;
    }
}
