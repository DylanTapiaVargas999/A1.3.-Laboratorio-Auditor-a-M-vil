package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;
/* loaded from: classes.dex */
final class zzwa extends zzwc {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzwa(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.cast.zzwc
    public final double zza(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.cast.zzwc
    public final float zzb(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.cast.zzwc
    public final void zzc(Object obj, long j, boolean z) {
        if (zzwd.zzb) {
            zzwd.zzD(obj, j, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzwd.zzE(obj, j, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwc
    public final void zzd(Object obj, long j, byte b) {
        if (zzwd.zzb) {
            zzwd.zzD(obj, j, b);
        } else {
            zzwd.zzE(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwc
    public final void zze(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.cast.zzwc
    public final void zzf(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.cast.zzwc
    public final boolean zzg(Object obj, long j) {
        return zzwd.zzb ? zzwd.zzt(obj, j) : zzwd.zzu(obj, j);
    }
}
