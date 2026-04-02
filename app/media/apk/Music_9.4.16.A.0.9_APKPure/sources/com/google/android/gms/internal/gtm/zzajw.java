package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzajw extends zzacf implements zzadm {
    public static final zzace zza;
    private static final zzajw zzd;
    private zzamf zzA;
    private zzamn zzB;
    private zzamp zzC;
    private zzajt zzD;
    private long zzE;
    private int zze;
    private int zzf;
    private zzajc zzi;
    private zzajo zzj;
    private zzajr zzk;
    private zzajy zzl;
    private zzakb zzm;
    private zzake zzn;
    private zzakh zzo;
    private zzakk zzp;
    private zzakm zzq;
    private zzakx zzr;
    private zzakz zzs;
    private zzalb zzt;
    private zzalp zzu;
    private zzals zzv;
    private zzalv zzw;
    private zzalx zzx;
    private zzalz zzy;
    private zzamc zzz;
    private byte zzF = 2;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzajw zzajwVar = new zzajw();
        zzd = zzajwVar;
        zzacf.zzao(zzajw.class, zzajwVar);
        zza = zzacf.zzac(zzaii.zze(), zzajwVar, zzajwVar, null, 66321687, zzaex.zzk, zzajw.class);
    }

    private zzajw() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zzd, "\u0001\u001a\u0000\u0001\u0001\"\u001a\u0000\u0000\u0001\u0001᠌\u0000\u0002ᐉ\u0003\u0003ဉ\u0006\u0004ဉ\u000b\u0005ဉ\u0012\u0006ဈ\u0001\u0007ဈ\u0002\bဉ\u0015\tဉ\u0018\nဉ\u0011\u000bဉ\f\fဂ\u0019\rဉ\u000e\u000eဉ\u0005\u000fဉ\u0017\u0010ဉ\n\u0012ဉ\u0014\u0014ဉ\r\u0016ဉ\u0004\u0017ဉ\u0013\u0018ဉ\b\u0019ဉ\t\u001aဉ\u0016\u001bဉ\u000f\u001cဉ\u0007\"ဉ\u0010", new Object[]{"zze", "zzf", zzajv.zza, "zzi", "zzl", "zzq", "zzx", "zzg", "zzh", "zzA", "zzD", "zzw", "zzr", "zzE", "zzt", "zzk", "zzC", "zzp", "zzz", "zzs", "zzj", "zzy", "zzn", "zzo", "zzB", "zzu", "zzm", "zzv"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzF = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzd;
                }
                return new zzaju(null);
            } else {
                return new zzajw();
            }
        }
        return Byte.valueOf(this.zzF);
    }
}
