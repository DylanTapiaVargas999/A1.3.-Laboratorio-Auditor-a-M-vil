package com.google.android.gms.internal.wearable;
/* loaded from: classes.dex */
public final class zzae extends zzco implements zzdt {
    private static final zzae zzb;
    private int zzd;
    private zzad zzf;
    private byte zzg = 2;
    private int zze = 1;

    static {
        zzae zzaeVar = new zzae();
        zzb = zzaeVar;
        zzco.zzaa(zzae.class, zzaeVar);
    }

    private zzae() {
    }

    public static zzz zza() {
        return (zzz) zzb.zzN();
    }

    public static zzae zzd() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zze(zzae zzaeVar, zzad zzadVar) {
        zzadVar.getClass();
        zzaeVar.zzf = zzadVar;
        zzaeVar.zzd |= 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzg(zzae zzaeVar, int i) {
        zzaeVar.zze = i;
        zzaeVar.zzd |= 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.wearable.zzco
    public final Object zzG(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzco.zzX(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᴌ\u0000\u0002ᐉ\u0001", new Object[]{"zzd", "zze", zzaa.zza, "zzf"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzg = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzb;
                }
                return new zzz(null);
            } else {
                return new zzae();
            }
        }
        return Byte.valueOf(this.zzg);
    }

    public final zzad zzb() {
        zzad zzadVar = this.zzf;
        return zzadVar == null ? zzad.zzj() : zzadVar;
    }

    public final int zzf() {
        int zza = zzab.zza(this.zze);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }
}
