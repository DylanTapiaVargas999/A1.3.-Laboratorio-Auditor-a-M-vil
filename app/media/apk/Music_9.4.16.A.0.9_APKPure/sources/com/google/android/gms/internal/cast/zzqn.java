package com.google.android.gms.internal.cast;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzqn extends zztx implements zzvb {
    private static final zzqn zzb;
    private int zzd;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzi = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzj = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzqn zzqnVar = new zzqn();
        zzb = zzqnVar;
        zztx.zzJ(zzqn.class, zzqnVar);
    }

    private zzqn() {
    }

    public static zzqm zza() {
        return (zzqm) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zzqn zzqnVar, String str) {
        str.getClass();
        zzqnVar.zzd |= 8;
        zzqnVar.zzh = str;
    }

    public static /* synthetic */ void zze(zzqn zzqnVar, String str) {
        str.getClass();
        zzqnVar.zzd |= 16;
        zzqnVar.zzi = str;
    }

    public static /* synthetic */ void zzf(zzqn zzqnVar, String str) {
        str.getClass();
        zzqnVar.zzd |= 1;
        zzqnVar.zze = str;
    }

    public static /* synthetic */ void zzg(zzqn zzqnVar, String str) {
        str.getClass();
        zzqnVar.zzd |= 2;
        zzqnVar.zzf = str;
    }

    public static /* synthetic */ void zzh(zzqn zzqnVar, String str) {
        str.getClass();
        zzqnVar.zzd |= 4;
        zzqnVar.zzg = str;
    }

    public static /* synthetic */ void zzi(zzqn zzqnVar, String str) {
        str.getClass();
        zzqnVar.zzd |= 32;
        zzqnVar.zzj = str;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzqm(null);
            } else {
                return new zzqn();
            }
        }
        return (byte) 1;
    }
}
