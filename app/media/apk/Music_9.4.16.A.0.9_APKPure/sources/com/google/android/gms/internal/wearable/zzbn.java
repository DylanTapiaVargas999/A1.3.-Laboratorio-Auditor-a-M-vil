package com.google.android.gms.internal.wearable;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzbn extends zzbm {
    protected final byte[] zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbn(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.wearable.zzbp
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzbp) && zzd() == ((zzbp) obj).zzd()) {
            if (zzd() == 0) {
                return true;
            }
            if (obj instanceof zzbn) {
                zzbn zzbnVar = (zzbn) obj;
                int zzj = zzj();
                int zzj2 = zzbnVar.zzj();
                if (zzj == 0 || zzj2 == 0 || zzj == zzj2) {
                    int zzd = zzd();
                    if (zzd > zzbnVar.zzd()) {
                        throw new IllegalArgumentException("Length too large: " + zzd + zzd());
                    } else if (zzd > zzbnVar.zzd()) {
                        throw new IllegalArgumentException("Ran off end of other: 0, " + zzd + ", " + zzbnVar.zzd());
                    } else {
                        byte[] bArr = this.zza;
                        byte[] bArr2 = zzbnVar.zza;
                        zzbnVar.zzc();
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

    @Override // com.google.android.gms.internal.wearable.zzbp
    public byte zza(int i) {
        return this.zza[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.wearable.zzbp
    public byte zzb(int i) {
        return this.zza[i];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.wearable.zzbp
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.wearable.zzbp
    protected void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.wearable.zzbp
    protected final int zzf(int i, int i2, int i3) {
        return zzcv.zzb(i, this.zza, 0, i3);
    }

    @Override // com.google.android.gms.internal.wearable.zzbp
    public final zzbp zzg(int i, int i2) {
        int zzi = zzbp.zzi(0, i2, zzd());
        return zzi == 0 ? zzbp.zzb : new zzbk(this.zza, 0, zzi);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.wearable.zzbp
    public final void zzh(zzbh zzbhVar) throws IOException {
        ((zzbt) zzbhVar).zzc(this.zza, 0, zzd());
    }
}
