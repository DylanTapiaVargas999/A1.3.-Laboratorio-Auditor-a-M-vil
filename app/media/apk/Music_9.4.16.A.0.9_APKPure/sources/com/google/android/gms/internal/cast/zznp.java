package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zznp extends zztx implements zzvb {
    private static final zznp zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zznp zznpVar = new zznp();
        zzb = zznpVar;
        zztx.zzJ(zznp.class, zznpVar);
    }

    private zznp() {
    }

    public static zzno zza() {
        return (zzno) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zznp zznpVar, int i) {
        zznpVar.zzd |= 2;
        zznpVar.zzf = i;
    }

    public static /* synthetic */ void zze(zznp zznpVar, int i) {
        zznpVar.zze = i - 1;
        zznpVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", zzlp.zza(), "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzno(null);
            } else {
                return new zznp();
            }
        }
        return (byte) 1;
    }
}
