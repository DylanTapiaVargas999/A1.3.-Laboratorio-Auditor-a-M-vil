package com.google.android.gms.internal.gtm;

import java.util.List;
/* loaded from: classes.dex */
public final class zzv extends zzacf implements zzadm {
    private static final zzv zza;
    private byte zzg = 2;
    private zzacn zzd = zzacf.zzai();
    private zzacn zze = zzacf.zzai();
    private zzacn zzf = zzacf.zzai();

    static {
        zzv zzvVar = new zzv();
        zza = zzvVar;
        zzacf.zzao(zzv.class, zzvVar);
    }

    private zzv() {
    }

    public static zzv zzc() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0003\u0002\u0001Л\u0002Л\u0003\u001b", new Object[]{"zzd", zzap.class, "zze", zzap.class, "zzf", zzt.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzg = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzu(null);
            } else {
                return new zzv();
            }
        }
        return Byte.valueOf(this.zzg);
    }

    public final List zzd() {
        return this.zzf;
    }

    public final List zze() {
        return this.zze;
    }

    public final List zzf() {
        return this.zzd;
    }
}
