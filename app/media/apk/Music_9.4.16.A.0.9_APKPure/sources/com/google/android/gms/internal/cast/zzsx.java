package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
final class zzsx extends zzta {
    private final int zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzsx(byte[] bArr, int i, int i2) {
        super(bArr);
        zztc.zzh(0, i2, bArr.length);
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.cast.zzta, com.google.android.gms.internal.cast.zztc
    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
        }
        return ((zzta) this).zza[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.cast.zzta, com.google.android.gms.internal.cast.zztc
    public final byte zzb(int i) {
        return ((zzta) this).zza[i];
    }

    @Override // com.google.android.gms.internal.cast.zzta
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.zzta, com.google.android.gms.internal.cast.zztc
    public final int zzd() {
        return this.zzc;
    }
}
