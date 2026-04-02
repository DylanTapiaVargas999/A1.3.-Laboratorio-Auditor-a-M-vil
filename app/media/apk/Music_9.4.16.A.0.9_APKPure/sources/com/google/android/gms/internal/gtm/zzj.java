package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzj extends zzacf implements zzadm {
    private static final zzj zza;
    private int zzd;
    private zzap zzk;
    private byte zzl = 2;
    private zzacn zze = zzacf.zzai();
    private zzacn zzf = zzacf.zzai();
    private zzacn zzg = zzacf.zzai();
    private zzacn zzh = zzacf.zzai();
    private zzacn zzi = zzacf.zzai();
    private zzacn zzj = zzacf.zzai();

    static {
        zzj zzjVar = new zzj();
        zza = zzjVar;
        zzacf.zzao(zzj.class, zzjVar);
    }

    private zzj() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0006\u0007\u0001Л\u0002Л\u0003Л\u0004Л\u0005Л\u0006Л\u0007ᐉ\u0000", new Object[]{"zzd", "zze", zzf.class, "zzf", zzf.class, "zzg", zzf.class, "zzh", zzf.class, "zzi", zzf.class, "zzj", zzf.class, "zzk"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzl = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzi(null);
            } else {
                return new zzj();
            }
        }
        return Byte.valueOf(this.zzl);
    }
}
