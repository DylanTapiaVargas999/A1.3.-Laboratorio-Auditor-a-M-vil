package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzabh extends zzacc implements zzadm {
    private static final zzabh zzd;
    private int zze;
    private boolean zzf;
    private zzaae zzh;
    private boolean zzi;
    private byte zzk = 2;
    private double zzg = -1.0d;
    private zzacn zzj = zzadu.zze();

    static {
        zzabh zzabhVar = new zzabh();
        zzd = zzabhVar;
        zzacf.zzao(zzabh.class, zzabhVar);
    }

    private zzabh() {
    }

    public static zzabh zze() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return new zzadv(zzd, "\u0001\u0005\u0000\u0001\u0010ϧ\u0005\u0000\u0001\u0002\u0010က\u0001\u0014ဇ\u0000!ဇ\u0003\"ᐉ\u0002ϧЛ", new Object[]{"zze", "zzg", "zzf", "zzi", "zzh", "zzj", zzabl.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzk = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzd;
                }
                return new zzabg(null);
            } else {
                return new zzabh();
            }
        }
        return Byte.valueOf(this.zzk);
    }
}
