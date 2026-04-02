package com.google.android.gms.internal.gtm;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzyv extends zzyu {
    protected final byte[] zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzyv(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.gtm.zzyx
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzyx) && zzd() == ((zzyx) obj).zzd()) {
            if (zzd() == 0) {
                return true;
            }
            if (obj instanceof zzyv) {
                zzyv zzyvVar = (zzyv) obj;
                int zzi = zzi();
                int zzi2 = zzyvVar.zzi();
                if (zzi == 0 || zzi2 == 0 || zzi == zzi2) {
                    int zzd = zzd();
                    if (zzd > zzyvVar.zzd()) {
                        throw new IllegalArgumentException("Length too large: " + zzd + zzd());
                    } else if (zzd > zzyvVar.zzd()) {
                        throw new IllegalArgumentException("Ran off end of other: 0, " + zzd + ", " + zzyvVar.zzd());
                    } else {
                        byte[] bArr = this.zza;
                        byte[] bArr2 = zzyvVar.zza;
                        zzyvVar.zzc();
                        int i = 0;
                        int i2 = 0;
                        while (i < zzd) {
                            if (bArr[i] != bArr2[i2]) {
                                return false;
                            }
                            i++;
                            i2++;
                        }
                        return true;
                    }
                }
                return false;
            }
            return obj.equals(this);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.gtm.zzyx
    public byte zza(int i) {
        return this.zza[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.gtm.zzyx
    public byte zzb(int i) {
        return this.zza[i];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.gtm.zzyx
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.gtm.zzyx
    protected final int zze(int i, int i2, int i3) {
        return zzaco.zzb(i, this.zza, 0, i3);
    }

    @Override // com.google.android.gms.internal.gtm.zzyx
    public final zzyx zzf(int i, int i2) {
        int zzh = zzyx.zzh(0, i2, zzd());
        return zzh == 0 ? zzyx.zzb : new zzys(this.zza, 0, zzh);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.gtm.zzyx
    public final void zzg(zzyp zzypVar) throws IOException {
        zzypVar.zza(this.zza, 0, zzd());
    }
}
