package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zznr extends zztx implements zzvb {
    private static final zznr zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;

    static {
        zznr zznrVar = new zznr();
        zzb = zznrVar;
        zztx.zzJ(zznr.class, zznrVar);
    }

    private zznr() {
    }

    public static zznq zza() {
        return (zznq) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zznr zznrVar, boolean z) {
        zznrVar.zzd |= 8;
        zznrVar.zzh = z;
    }

    public static /* synthetic */ void zze(zznr zznrVar, int i) {
        zznrVar.zzd |= 4;
        zznrVar.zzg = i;
    }

    public static /* synthetic */ void zzf(zznr zznrVar, long j) {
        zznrVar.zzd |= 16;
        zznrVar.zzi = j;
    }

    public static /* synthetic */ void zzg(zznr zznrVar, int i) {
        zznrVar.zzd |= 2;
        zznrVar.zzf = i;
    }

    public static /* synthetic */ void zzh(zznr zznrVar, int i) {
        zznrVar.zze = i - 1;
        zznrVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003\u0006ဂ\u0004", new Object[]{"zzd", "zze", zzlr.zza(), "zzf", "zzg", "zzh", "zzi"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zznq(null);
            } else {
                return new zznr();
            }
        }
        return (byte) 1;
    }
}
