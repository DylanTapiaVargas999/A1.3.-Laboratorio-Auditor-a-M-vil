package com.google.android.gms.internal.wearable;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzaf extends zzco implements zzdt {
    private static final zzaf zzb;
    private int zzd;
    private zzae zzf;
    private byte zzg = 2;
    private String zze = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzaf zzafVar = new zzaf();
        zzb = zzafVar;
        zzco.zzaa(zzaf.class, zzafVar);
    }

    private zzaf() {
    }

    public static zzy zza() {
        return (zzy) zzb.zzN();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zzaf zzafVar, String str) {
        str.getClass();
        zzafVar.zzd |= 1;
        zzafVar.zze = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzf(zzaf zzafVar, zzae zzaeVar) {
        zzaeVar.getClass();
        zzafVar.zzf = zzaeVar;
        zzafVar.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.wearable.zzco
    protected final Object zzG(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzco.zzX(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔉ\u0001", new Object[]{"zzd", "zze", "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzg = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzb;
                }
                return new zzy(null);
            } else {
                return new zzaf();
            }
        }
        return Byte.valueOf(this.zzg);
    }

    public final zzae zzb() {
        zzae zzaeVar = this.zzf;
        return zzaeVar == null ? zzae.zzd() : zzaeVar;
    }

    public final String zzd() {
        return this.zze;
    }
}
