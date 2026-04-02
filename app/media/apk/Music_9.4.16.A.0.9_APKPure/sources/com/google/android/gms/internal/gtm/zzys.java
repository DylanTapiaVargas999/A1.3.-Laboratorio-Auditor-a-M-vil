package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
final class zzys extends zzyv {
    private final int zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzys(byte[] bArr, int i, int i2) {
        super(bArr);
        zzyx.zzh(0, i2, bArr.length);
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzyv, com.google.android.gms.internal.gtm.zzyx
    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
        }
        return ((zzyv) this).zza[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.gtm.zzyv, com.google.android.gms.internal.gtm.zzyx
    public final byte zzb(int i) {
        return ((zzyv) this).zza[i];
    }

    @Override // com.google.android.gms.internal.gtm.zzyv
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.gtm.zzyv, com.google.android.gms.internal.gtm.zzyx
    public final int zzd() {
        return this.zzc;
    }
}
