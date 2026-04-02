package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzaat extends zzacc implements zzadm {
    private static final zzaat zzd;
    private boolean zzA;
    private boolean zzB;
    private boolean zzK;
    private boolean zzM;
    private zzaae zzN;
    private int zze;
    private int zzf;
    private boolean zzn;
    private boolean zzp;
    private boolean zzq;
    private boolean zzy;
    private boolean zzz;
    private byte zzP = 2;
    private int zzg = 2;
    private boolean zzh = true;
    private String zzi = GoogleAnalyticsConstants.EMPTY_LABEL;
    private int zzj = 2;
    private boolean zzk = true;
    private boolean zzl = true;
    private String zzm = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzo = GoogleAnalyticsConstants.EMPTY_LABEL;
    private boolean zzr = true;
    private String zzs = GoogleAnalyticsConstants.EMPTY_LABEL;
    private int zzt = 1;
    private String zzu = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzv = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzw = GoogleAnalyticsConstants.EMPTY_LABEL;
    private int zzx = 2;
    private boolean zzC = true;
    private String zzD = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzE = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzF = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzG = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzH = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzI = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzJ = GoogleAnalyticsConstants.EMPTY_LABEL;
    private boolean zzL = true;
    private zzacn zzO = zzadu.zze();

    static {
        zzaat zzaatVar = new zzaat();
        zzd = zzaatVar;
        zzacf.zzao(zzaat.class, zzaatVar);
    }

    private zzaat() {
    }

    public static zzaat zze() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return new zzadv(zzd, "\u0001#\u0000\u0002\u0001ϧ#\u0000\u0001\u0002\u0001ဈ\u0002\u0002င\u0000\u0005င\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဈ\b\t᠌\r\nဇ\t\u000bဈ\u000e\fဈ\u0010\u000eင\u0011\u0010ဇ\u0012\u0011ဇ\u0013\u0012ဇ\u0014\u0013ဈ\u0006\u0017ဇ\u0015\u0018ဇ\u0001\u001aဇ\u0007\u001bဇ\n\u001cဇ\u000b\u001dဈ\f\u001fဇ\u0016$ဈ\u0017%ဈ\u0018'ဈ\u0019(ဈ\u001a)ဈ\u001b,ဈ\u001c-ဈ\u001d.ဈ\u000f/ဇ\u001e0ဇ\u001f1ဇ 2ᐉ!ϧЛ", new Object[]{"zze", "zzf", "zzi", "zzg", "zzj", "zzk", "zzl", "zzo", "zzt", zzaas.zza, "zzp", "zzu", "zzw", "zzx", "zzy", "zzz", "zzA", "zzm", "zzB", "zzh", "zzn", "zzq", "zzr", "zzs", "zzC", "zzD", "zzE", "zzF", "zzG", "zzH", "zzI", "zzJ", "zzv", "zzK", "zzL", "zzM", "zzN", "zzO", zzabl.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzP = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzd;
                }
                return new zzaar(null);
            } else {
                return new zzaat();
            }
        }
        return Byte.valueOf(this.zzP);
    }
}
