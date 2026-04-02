package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zznv extends zztx implements zzvb {
    private static final zznv zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zznv zznvVar = new zznv();
        zzb = zznvVar;
        zztx.zzJ(zznv.class, zznvVar);
    }

    private zznv() {
    }

    public static zznu zza() {
        return (zznu) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zznv zznvVar, int i) {
        zznvVar.zzd |= 2;
        zznvVar.zzf = i;
    }

    public static /* synthetic */ void zze(zznv zznvVar, int i) {
        zznvVar.zzd |= 4;
        zznvVar.zzg = i;
    }

    public static /* synthetic */ void zzf(zznv zznvVar, int i) {
        zznvVar.zzd |= 8;
        zznvVar.zzh = i;
    }

    public static /* synthetic */ void zzg(zznv zznvVar, int i) {
        zznvVar.zze = i - 1;
        zznvVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", zzlt.zza(), "zzf", "zzg", "zzh"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zznu(null);
            } else {
                return new zznv();
            }
        }
        return (byte) 1;
    }
}
