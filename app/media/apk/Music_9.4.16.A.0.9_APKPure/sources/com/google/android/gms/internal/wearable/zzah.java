package com.google.android.gms.internal.wearable;

import java.util.List;
/* loaded from: classes.dex */
public final class zzah extends zzco implements zzdt {
    private static final zzah zzb;
    private byte zze = 2;
    private zzcu zzd = zzco.zzU();

    static {
        zzah zzahVar = new zzah();
        zzb = zzahVar;
        zzco.zzaa(zzah.class, zzahVar);
    }

    private zzah() {
    }

    public static zzx zza() {
        return (zzx) zzb.zzN();
    }

    public static zzah zzc(byte[] bArr) throws zzcx {
        return (zzah) zzco.zzQ(zzb, bArr);
    }

    public static zzah zzd(byte[] bArr, zzcb zzcbVar) throws zzcx {
        return (zzah) zzco.zzR(zzb, bArr, zzcbVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzf(zzah zzahVar, Iterable iterable) {
        zzcu zzcuVar = zzahVar.zzd;
        if (!zzcuVar.zzc()) {
            zzahVar.zzd = zzco.zzV(zzcuVar);
        }
        zzba.zzJ(iterable, zzahVar.zzd);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.wearable.zzco
    public final Object zzG(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzco.zzX(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zzd", zzaf.class});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zze = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzb;
                }
                return new zzx(null);
            } else {
                return new zzah();
            }
        }
        return Byte.valueOf(this.zze);
    }

    public final List zze() {
        return this.zzd;
    }
}
