package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
public final class zzpn extends zztx implements zzvb {
    private static final zzpn zzb;
    private int zzd;
    private long zze;
    private zzub zzf = zztx.zzC();
    private zzub zzg = zztx.zzC();

    static {
        zzpn zzpnVar = new zzpn();
        zzb = zzpnVar;
        zztx.zzJ(zzpn.class, zzpnVar);
    }

    private zzpn() {
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzpm(null);
            } else {
                return new zzpn();
            }
        }
        return (byte) 1;
    }
}
