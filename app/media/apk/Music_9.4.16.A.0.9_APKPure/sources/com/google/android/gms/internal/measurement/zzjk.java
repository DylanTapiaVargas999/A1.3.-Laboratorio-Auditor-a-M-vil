package com.google.android.gms.internal.measurement;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzjk extends zzjh {
    protected final byte[] zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjk(byte[] bArr) {
        super();
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zziz) && zzb() == ((zziz) obj).zzb()) {
            if (zzb() == 0) {
                return true;
            }
            if (obj instanceof zzjk) {
                zzjk zzjkVar = (zzjk) obj;
                int zza = zza();
                int zza2 = zzjkVar.zza();
                if (zza == 0 || zza2 == 0 || zza == zza2) {
                    return zza(zzjkVar, 0, zzb());
                }
                return false;
            }
            return obj.equals(this);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    public byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    public final zziz zza(int i, int i2) {
        int zza = zziz.zza(0, i2, zzb());
        return zza == 0 ? zziz.zza : new zzjd(this.zzb, zzc(), zza);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zziz
    public final void zza(zzja zzjaVar) throws IOException {
        zzjaVar.zza(this.zzb, zzc(), zzb());
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    final boolean zza(zziz zzizVar, int i, int i2) {
        if (i2 > zzizVar.zzb()) {
            int zzb = zzb();
            throw new IllegalArgumentException("Length too large: " + i2 + zzb);
        } else if (i2 > zzizVar.zzb()) {
            int zzb2 = zzizVar.zzb();
            throw new IllegalArgumentException("Ran off end of other: 0, " + i2 + ", " + zzb2);
        } else if (zzizVar instanceof zzjk) {
            zzjk zzjkVar = (zzjk) zzizVar;
            byte[] bArr = this.zzb;
            byte[] bArr2 = zzjkVar.zzb;
            int zzc = zzc() + i2;
            int zzc2 = zzc();
            int zzc3 = zzjkVar.zzc();
            while (zzc2 < zzc) {
                if (bArr[zzc2] != bArr2[zzc3]) {
                    return false;
                }
                zzc2++;
                zzc3++;
            }
            return true;
        } else {
            return zzizVar.zza(0, i2).equals(zza(0, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zziz
    public byte zzb(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.zziz
    protected final int zzb(int i, int i2, int i3) {
        return zzkk.zza(i, this.zzb, zzc(), i3);
    }

    protected int zzc() {
        return 0;
    }
}
