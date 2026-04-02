package com.google.android.gms.internal.wearable;
/* loaded from: classes.dex */
final class zzbk extends zzbn {
    private final int zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbk(byte[] bArr, int i, int i2) {
        super(bArr);
        zzbp.zzi(0, i2, bArr.length);
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.wearable.zzbn, com.google.android.gms.internal.wearable.zzbp
    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
        }
        return ((zzbn) this).zza[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.wearable.zzbn, com.google.android.gms.internal.wearable.zzbp
    public final byte zzb(int i) {
        return ((zzbn) this).zza[i];
    }

    @Override // com.google.android.gms.internal.wearable.zzbn
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.wearable.zzbn, com.google.android.gms.internal.wearable.zzbp
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wearable.zzbn, com.google.android.gms.internal.wearable.zzbp
    protected final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(((zzbn) this).zza, 0, bArr, 0, i3);
    }
}
