package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzxd extends zzacc implements zzadm {
    private static final zzxd zzd;
    private int zze;
    private int zzf;
    private int zzj;
    private zzahd zzk;
    private int zzl;
    private boolean zzn;
    private zzwo zzp;
    private byte zzq = 2;
    private int zzg = -1;
    private zzack zzh = zzacf.zzah();
    private String zzi = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzm = GoogleAnalyticsConstants.EMPTY_LABEL;
    private int zzo = -1;

    static {
        zzxd zzxdVar = new zzxd();
        zzd = zzxdVar;
        zzacf.zzao(zzxd.class, zzxdVar);
    }

    private zzxd() {
    }

    public static zzxd zzc() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zzd, "\u0001\u000b\u0000\u0001\u0001è\u000b\u0000\u0001\u0002\u0001င\u0000\u0003င\u0001\u0004\u0016\u0005ဈ\u0002\u0006᠌\u0005\u0007င\u0003\u000bᐉ\u0004\u0011ဈ\u0006\u0082ဇ\u0007\u0095င\bèᐉ\t", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzl", zzxc.zza, "zzj", "zzk", "zzm", "zzn", "zzo", "zzp"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzq = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzd;
                }
                return new zzxb(null);
            } else {
                return new zzxd();
            }
        }
        return Byte.valueOf(this.zzq);
    }
}
