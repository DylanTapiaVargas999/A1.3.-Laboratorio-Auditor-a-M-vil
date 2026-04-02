package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzajc extends zzacc implements zzadm {
    private static final zzajc zzd;
    private zzrz zzA;
    private boolean zzB;
    private boolean zzC;
    private int zzD;
    private zzaje zzE;
    private zzwl zzF;
    private int zzK;
    private zzaix zzL;
    private long zzM;
    private int zze;
    private long zzf;
    private long zzh;
    private int zzi;
    private int zzy;
    private zzrv zzz;
    private byte zzN = 2;
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzacn zzj = zzacf.zzai();
    private String zzk = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzl = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzm = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzn = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzo = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzp = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzq = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzr = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzs = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzt = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzu = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzv = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzw = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzx = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzG = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzH = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzI = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzacn zzJ = zzacf.zzai();

    static {
        zzajc zzajcVar = new zzajc();
        zzd = zzajcVar;
        zzacf.zzao(zzajc.class, zzajcVar);
    }

    private zzajc() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zzd, "\u0001\"\u0000\u0001\u0001%\"\u0000\u0002\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0003\u0004ဈ\u0004\u0005ဈ\u0005\u0006ဈ\b\u0007ဈ\t\bဈ\u0006\tဈ\u0007\nဈ\n\u000bဈ\u000b\fဈ\f\rဈ\r\u000eဈ\u000e\u000fဈ\u000f\u0010ဈ\u0010\u0011ဈ\u0011\u0012ဂ\u0002\u0013င\u0012\u0014ဇ\u0015\u0016ဇ\u0016\u0017᠌\u0017\u0018ဉ\u0018\u0019ဉ\u0019\u001aဈ\u001a\u001bဈ\u001b\u001cဈ\u001c\u001f\u001a ဉ\u0013!င\u001d\"\u001b#ဉ\u001e$ဃ\u001f%ဉ\u0014", new Object[]{"zze", "zzf", "zzg", "zzi", "zzk", "zzl", "zzo", "zzp", "zzm", "zzn", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzh", "zzy", "zzB", "zzC", "zzD", zzamr.zza, "zzE", "zzF", "zzG", "zzH", "zzI", "zzJ", "zzz", "zzK", "zzj", zzajb.class, "zzL", "zzM", "zzA"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzN = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzd;
                }
                return new zzaiz(null);
            } else {
                return new zzajc();
            }
        }
        return Byte.valueOf(this.zzN);
    }
}
