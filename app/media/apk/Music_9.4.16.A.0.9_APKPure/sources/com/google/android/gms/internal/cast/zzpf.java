package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzpf extends zztx implements zzvb {
    private static final zzpf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        zzpf zzpfVar = new zzpf();
        zzb = zzpfVar;
        zztx.zzJ(zzpf.class, zzpfVar);
    }

    private zzpf() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", zzkf.zza(), "zzf", "zzg", zzmp.zza()});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzh = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzb;
                }
                return new zzpe(null);
            } else {
                return new zzpf();
            }
        }
        return Byte.valueOf(this.zzh);
    }
}
