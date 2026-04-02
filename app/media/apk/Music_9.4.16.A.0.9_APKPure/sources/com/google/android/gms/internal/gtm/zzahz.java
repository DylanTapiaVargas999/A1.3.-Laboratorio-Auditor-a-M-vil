package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzahz extends zzacf implements zzadm {
    private static final zzahz zza;
    private int zzd;
    private int zze;
    private boolean zzf;

    static {
        zzahz zzahzVar = new zzahz();
        zza = zzahzVar;
        zzacf.zzao(zzahz.class, zzahzVar);
    }

    private zzahz() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0001\u0002\u0000\u0001\r\u0018\u0002\u0000\u0000\u0000\rင\u0000\u0018ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        return zza;
                    }
                    throw null;
                }
                return new zzahx(null);
            } else {
                return new zzahz();
            }
        }
        return (byte) 1;
    }
}
