package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzaii extends zzacc implements zzadm {
    private static final zzaii zzd;
    private byte zze = 2;

    static {
        zzaii zzaiiVar = new zzaii();
        zzd = zzaiiVar;
        zzacf.zzao(zzaii.class, zzaiiVar);
    }

    private zzaii() {
    }

    public static zzaii zze() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            this.zze = obj == null ? (byte) 0 : (byte) 1;
                            return null;
                        }
                        return zzd;
                    }
                    return new zzaig(null);
                }
                return new zzaii();
            }
            return zzacf.zzal(zzd, "\u0003\u0000", null);
        }
        return Byte.valueOf(this.zze);
    }
}
