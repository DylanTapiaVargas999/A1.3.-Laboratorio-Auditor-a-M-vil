package com.google.android.gms.internal.cast;

import java.io.IOException;
/* loaded from: classes.dex */
class zzta extends zzsz {
    protected final byte[] zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzta(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.cast.zztc
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zztc) && zzd() == ((zztc) obj).zzd()) {
            if (zzd() == 0) {
                return true;
            }
            if (obj instanceof zzta) {
                zzta zztaVar = (zzta) obj;
                int zzi = zzi();
                int zzi2 = zztaVar.zzi();
                if (zzi == 0 || zzi2 == 0 || zzi == zzi2) {
                    int zzd = zzd();
                    if (zzd > zztaVar.zzd()) {
                        throw new IllegalArgumentException("Length too large: " + zzd + zzd());
                    } else if (zzd > zztaVar.zzd()) {
                        throw new IllegalArgumentException("Ran off end of other: 0, " + zzd + ", " + zztaVar.zzd());
                    } else {
                        byte[] bArr = this.zza;
                        byte[] bArr2 = zztaVar.zza;
                        zztaVar.zzc();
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

    @Override // com.google.android.gms.internal.cast.zztc
    public byte zza(int i) {
        return this.zza[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.cast.zztc
    public byte zzb(int i) {
        return this.zza[i];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.zztc
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.cast.zztc
    protected final int zze(int i, int i2, int i3) {
        return zzud.zzb(i, this.zza, 0, i3);
    }

    @Override // com.google.android.gms.internal.cast.zztc
    public final zztc zzf(int i, int i2) {
        zztc.zzh(0, i2, zzd());
        return i2 == 0 ? zztc.zzb : new zzsx(this.zza, 0, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.cast.zztc
    public final void zzg(zzsu zzsuVar) throws IOException {
        ((zztg) zzsuVar).zzc(this.zza, 0, zzd());
    }
}
