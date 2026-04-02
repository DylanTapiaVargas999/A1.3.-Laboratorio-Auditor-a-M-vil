package com.google.android.gms.internal.cast;

import com.sonyericsson.music.common.IntentConstants;
/* loaded from: classes.dex */
public final class zznb extends zztx implements zzvb {
    private static final zznb zzb;
    private int zzd;
    private zzoj zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private zzqd zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        zznb zznbVar = new zznb();
        zzb = zznbVar;
        zztx.zzJ(zznb.class, zznbVar);
    }

    private zznb() {
    }

    public static zzna zza() {
        return (zzna) zzb.zzy();
    }

    public static zzna zzc(zznb zznbVar) {
        zztu zzy = zzb.zzy();
        zzy.zzq(zznbVar);
        return (zzna) zzy;
    }

    public static zznb zze() {
        return zzb;
    }

    public static /* synthetic */ void zzf(zznb zznbVar, zzoj zzojVar) {
        zzojVar.getClass();
        zznbVar.zze = zzojVar;
        zznbVar.zzd |= 1;
    }

    public static /* synthetic */ void zzg(zznb zznbVar, int i) {
        zznbVar.zzd |= IntentConstants.KEYCODE_VENDOR_1;
        zznbVar.zzo = i;
    }

    public static /* synthetic */ void zzh(zznb zznbVar, int i) {
        zznbVar.zzd |= 128;
        zznbVar.zzl = i;
    }

    public static /* synthetic */ void zzi(zznb zznbVar, boolean z) {
        zznbVar.zzd |= 2048;
        zznbVar.zzp = z;
    }

    public static /* synthetic */ void zzj(zznb zznbVar, boolean z) {
        zznbVar.zzd |= 16384;
        zznbVar.zzs = z;
    }

    public static /* synthetic */ void zzk(zznb zznbVar, boolean z) {
        zznbVar.zzd |= 2;
        zznbVar.zzf = z;
    }

    public static /* synthetic */ void zzl(zznb zznbVar, int i) {
        zznbVar.zzd |= 64;
        zznbVar.zzk = i;
    }

    public static /* synthetic */ void zzm(zznb zznbVar, long j) {
        zznbVar.zzd |= 4;
        zznbVar.zzg = j;
    }

    public static /* synthetic */ void zzn(zznb zznbVar, int i) {
        zznbVar.zzd |= 8192;
        zznbVar.zzr = i;
    }

    public static /* synthetic */ void zzo(zznb zznbVar, int i) {
        zznbVar.zzd |= 4096;
        zznbVar.zzq = i;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzir.zza(), "zzj", zzip.zza(), "zzk", "zzl", "zzm", "zzn", zzjr.zza(), "zzo", "zzp", "zzq", "zzr", "zzs"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzna(null);
            } else {
                return new zznb();
            }
        }
        return (byte) 1;
    }
}
