package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zznt extends zztx implements zzvb {
    private static final zznt zzb;
    private int zzd;
    private zzoj zze;
    private long zzf;
    private int zzg;
    private zzuc zzh = zztx.zzD();
    private zzuc zzi = zztx.zzD();
    private zzuc zzj = zztx.zzD();
    private zzuc zzk = zztx.zzD();
    private zzuc zzl = zztx.zzD();
    private int zzm;

    static {
        zznt zzntVar = new zznt();
        zzb = zzntVar;
        zztx.zzJ(zznt.class, zzntVar);
    }

    private zznt() {
    }

    public static zzns zza() {
        return (zzns) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zznt zzntVar, Iterable iterable) {
        zzuc zzucVar = zzntVar.zzh;
        if (!zzucVar.zzc()) {
            zzntVar.zzh = zztx.zzE(zzucVar);
        }
        zzsp.zzt(iterable, zzntVar.zzh);
    }

    public static /* synthetic */ void zze(zznt zzntVar, Iterable iterable) {
        zzuc zzucVar = zzntVar.zzi;
        if (!zzucVar.zzc()) {
            zzntVar.zzi = zztx.zzE(zzucVar);
        }
        zzsp.zzt(iterable, zzntVar.zzi);
    }

    public static /* synthetic */ void zzf(zznt zzntVar, Iterable iterable) {
        zzuc zzucVar = zzntVar.zzl;
        if (!zzucVar.zzc()) {
            zzntVar.zzl = zztx.zzE(zzucVar);
        }
        zzsp.zzt(iterable, zzntVar.zzl);
    }

    public static /* synthetic */ void zzg(zznt zzntVar, Iterable iterable) {
        zzuc zzucVar = zzntVar.zzj;
        if (!zzucVar.zzc()) {
            zzntVar.zzj = zztx.zzE(zzucVar);
        }
        zzsp.zzt(iterable, zzntVar.zzj);
    }

    public static /* synthetic */ void zzh(zznt zzntVar, Iterable iterable) {
        zzuc zzucVar = zzntVar.zzk;
        if (!zzucVar.zzc()) {
            zzntVar.zzk = zztx.zzE(zzucVar);
        }
        zzsp.zzt(iterable, zzntVar.zzk);
    }

    public static /* synthetic */ void zzi(zznt zzntVar, zzoj zzojVar) {
        zzojVar.getClass();
        zzntVar.zze = zzojVar;
        zzntVar.zzd |= 1;
    }

    public static /* synthetic */ void zzj(zznt zzntVar, int i) {
        zzntVar.zzd |= 8;
        zzntVar.zzm = i;
    }

    public static /* synthetic */ void zzk(zznt zzntVar, long j) {
        zzntVar.zzd |= 2;
        zzntVar.zzf = j;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0005\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b\b\u001b\tင\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", zzlx.zza(), "zzh", zznr.class, "zzi", zznn.class, "zzj", zznx.class, "zzk", zznv.class, "zzl", zznp.class, "zzm"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzns(null);
            } else {
                return new zznt();
            }
        }
        return (byte) 1;
    }
}
