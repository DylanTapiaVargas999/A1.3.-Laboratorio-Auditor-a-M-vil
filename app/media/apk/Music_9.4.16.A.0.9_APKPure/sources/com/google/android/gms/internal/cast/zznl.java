package com.google.android.gms.internal.cast;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zznl extends zztx implements zzvb {
    private static final zznl zzb;
    private zzqh zzD;
    private int zzE;
    private int zzF;
    private zzoj zzG;
    private int zzH;
    private zznj zzI;
    private zzoj zzK;
    private int zzL;
    private int zzM;
    private int zzN;
    private int zzO;
    private int zzP;
    private int zzQ;
    private zzrf zzR;
    private zznb zzS;
    private zznt zzT;
    private zzmr zzU;
    private zzpf zzV;
    private zzqf zzW;
    private zzpj zzX;
    private zzph zzZ;
    private int zzaa;
    private zzpr zzab;
    private boolean zzad;
    private boolean zzae;
    private int zzaf;
    private zzmt zzag;
    private zzpz zzah;
    private zzoz zzai;
    private zzob zzaj;
    private zzpp zzak;
    private zzqp zzal;
    private zzod zzam;
    private int zzan;
    private int zzao;
    private int zzap;
    private zzrl zzar;
    private zzqr zzas;
    private zzqn zzat;
    private zznf zzau;
    private zzqx zzav;
    private zzqb zzaw;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private zzov zzi;
    private zzpx zzj;
    private zzot zzk;
    private zzop zzl;
    private zznh zzm;
    private zzpv zzn;
    private zzmx zzo;
    private zzrd zzp;
    private zzon zzr;
    private zzik zzs;
    private int zzv;
    private zzpn zzw;
    private byte zzax = 2;
    private String zzq = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzt = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzu = GoogleAnalyticsConstants.EMPTY_LABEL;
    private String zzx = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzua zzy = zztx.zzB();
    private zzuc zzz = zztx.zzD();
    private zzuc zzA = zztx.zzD();
    private zzuc zzB = zztx.zzD();
    private zzuc zzC = zztx.zzD();
    private zzuc zzJ = zztx.zzD();
    private zzuc zzY = zztx.zzD();
    private zzuc zzac = zztx.zzD();
    private zzuc zzaq = zztx.zzD();

    static {
        zznl zznlVar = new zznl();
        zzb = zznlVar;
        zztx.zzJ(zznl.class, zznlVar);
    }

    private zznl() {
    }

    public static zznk zzc() {
        return (zznk) zzb.zzy();
    }

    public static zznk zzd(zznl zznlVar) {
        zztu zzy = zzb.zzy();
        zzy.zzq(zznlVar);
        return (zznk) zzy;
    }

    public static /* synthetic */ void zzf(zznl zznlVar, zzmz zzmzVar) {
        zzmzVar.getClass();
        zzuc zzucVar = zznlVar.zzY;
        if (!zzucVar.zzc()) {
            zznlVar.zzY = zztx.zzE(zzucVar);
        }
        zznlVar.zzY.add(zzmzVar);
    }

    public static /* synthetic */ void zzg(zznl zznlVar, zzmt zzmtVar) {
        zzmtVar.getClass();
        zznlVar.zzag = zzmtVar;
        zznlVar.zze |= 8192;
    }

    public static /* synthetic */ void zzh(zznl zznlVar, zznb zznbVar) {
        zznbVar.getClass();
        zznlVar.zzS = zznbVar;
        zznlVar.zze |= 2;
    }

    public static /* synthetic */ void zzi(zznl zznlVar, String str) {
        str.getClass();
        zznlVar.zzd |= 32768;
        zznlVar.zzu = str;
    }

    public static /* synthetic */ void zzj(zznl zznlVar, String str) {
        str.getClass();
        zznlVar.zzd |= 2048;
        zznlVar.zzq = str;
    }

    public static /* synthetic */ void zzk(zznl zznlVar, int i) {
        zznlVar.zzd |= LinearLayoutManager.INVALID_OFFSET;
        zznlVar.zzQ = i;
    }

    public static /* synthetic */ void zzl(zznl zznlVar, int i) {
        zznlVar.zzd |= 65536;
        zznlVar.zzv = i;
    }

    public static /* synthetic */ void zzm(zznl zznlVar, zzqn zzqnVar) {
        zzqnVar.getClass();
        zznlVar.zzat = zzqnVar;
        zznlVar.zze |= 33554432;
    }

    public static /* synthetic */ void zzn(zznl zznlVar, String str) {
        zznlVar.zzd |= 262144;
        zznlVar.zzx = str;
    }

    public static /* synthetic */ void zzo(zznl zznlVar, String str) {
        str.getClass();
        zznlVar.zzd |= 16384;
        zznlVar.zzt = str;
    }

    public static /* synthetic */ void zzp(zznl zznlVar, zznt zzntVar) {
        zzntVar.getClass();
        zznlVar.zzT = zzntVar;
        zznlVar.zze |= 4;
    }

    public static /* synthetic */ void zzq(zznl zznlVar, long j) {
        zznlVar.zzd |= 2;
        zznlVar.zzg = j;
    }

    public final zznb zza() {
        zznb zznbVar = this.zzS;
        return zznbVar == null ? zznb.zze() : zznbVar;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001F\u0000\u0002\u0001FF\u0000\t\u0001\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဈ\u000e\nဉ\b\u000bဉ\t\fဉ\n\rဈ\u000b\u000eဉ\f\u000fဉ\r\u0010ဉ\u0011\u0011ဈ\u0012\u0012\u0016\u0013\u001b\u0014\u001b\u0015\u001b\u0016\u001b\u0017᠌\u0014\u0018ဉ\u0018\u0019\u001b\u001aဉ\u0019\u001b᠌\u001b\u001cင\u001c\u001dင\u001d\u001eင\u001e\u001fဆ\u001f ဉ !ဉ!\"ဉ##᠌\u0015$ဉ\u0016%ᐉ$&ဉ%'ဉ&(\u001b)᠌(*ဉ)+\u001b,᠌\u001a-ဇ*.ဇ+/᠌,0ဉ-1င\u00172ဉ.3ဉ/4ဉ15ဉ26ဉ37᠌48᠌59᠌6:\u001b;ဈ\u000f<ဉ7=ဉ0>ဉ\u0013?ဉ\"@င\u0010Aဉ8Bဉ'Cဉ9Dဉ:Eဉ;Fဉ<", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", zzlv.zza(), "zzi", "zzj", "zzk", "zzl", "zzm", "zzt", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzw", "zzx", "zzy", "zzz", zzox.class, "zzA", zzpb.class, "zzB", zzof.class, "zzC", zzqj.class, "zzE", zzlf.zza(), "zzI", "zzJ", zzoj.class, "zzK", "zzM", zzkb.zza(), "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzU", "zzF", zzlb.zza(), "zzG", "zzV", "zzW", "zzX", "zzY", zzmz.class, "zzaa", zzld.zza(), "zzab", "zzac", zznd.class, "zzL", zzjz.zza(), "zzad", "zzae", "zzaf", zzjv.zza(), "zzag", "zzH", "zzah", "zzai", "zzak", "zzal", "zzam", "zzan", zzjb.zza(), "zzao", zzkn.zza(), "zzap", zziz.zza(), "zzaq", zzqz.class, "zzu", "zzar", "zzaj", "zzD", "zzT", "zzv", "zzas", "zzZ", "zzat", "zzau", "zzav", "zzaw"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzax = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzb;
                }
                return new zznk(null);
            } else {
                return new zznl();
            }
        }
        return Byte.valueOf(this.zzax);
    }
}
