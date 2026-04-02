package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzaek extends zzacf implements zzadm {
    private static final zzaek zza;
    private long zzd;
    private int zze;

    static {
        zzaek zzaekVar = new zzaek();
        zza = zzaekVar;
        zzacf.zzao(zzaek.class, zzaekVar);
    }

    private zzaek() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return new zzadv(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzaei(null);
            } else {
                return new zzaek();
            }
        }
        return (byte) 1;
    }
}
