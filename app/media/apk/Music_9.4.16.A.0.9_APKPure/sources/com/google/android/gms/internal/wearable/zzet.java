package com.google.android.gms.internal.wearable;

import sun.misc.Unsafe;
/* loaded from: classes.dex */
final class zzet extends zzev {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzet(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.wearable.zzev
    public final double zza(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.wearable.zzev
    public final float zzb(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.wearable.zzev
    public final void zzc(Object obj, long j, boolean z) {
        if (zzew.zzb) {
            zzew.zzD(obj, j, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzew.zzE(obj, j, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzev
    public final void zzd(Object obj, long j, byte b) {
        if (zzew.zzb) {
            zzew.zzD(obj, j, b);
        } else {
            zzew.zzE(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzev
    public final void zze(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.wearable.zzev
    public final void zzf(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.wearable.zzev
    public final boolean zzg(Object obj, long j) {
        return zzew.zzb ? zzew.zzt(obj, j) : zzew.zzu(obj, j);
    }
}
