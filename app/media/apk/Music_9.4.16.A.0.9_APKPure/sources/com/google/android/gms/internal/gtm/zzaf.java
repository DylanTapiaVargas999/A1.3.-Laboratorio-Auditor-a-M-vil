package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzaf extends zzacf implements zzadm {
    private static final zzaf zza;
    private int zzd;
    private zzap zzf;
    private zzv zzg;
    private byte zzh = 2;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzaf zzafVar = new zzaf();
        zza = zzafVar;
        zzacf.zzao(zzaf.class, zzafVar);
    }

    private zzaf() {
    }

    public final zzv zza() {
        zzv zzvVar = this.zzg;
        return zzvVar == null ? zzv.zzc() : zzvVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0002\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzh = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzae(null);
            } else {
                return new zzaf();
            }
        }
        return Byte.valueOf(this.zzh);
    }

    public final String zzd() {
        return this.zze;
    }

    public final boolean zze() {
        return (this.zzd & 4) != 0;
    }

    public final boolean zzf() {
        return (this.zzd & 1) != 0;
    }
}
