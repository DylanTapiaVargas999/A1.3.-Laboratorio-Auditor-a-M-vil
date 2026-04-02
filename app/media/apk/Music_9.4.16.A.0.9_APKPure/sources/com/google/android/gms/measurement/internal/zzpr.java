package com.google.android.gms.measurement.internal;
/* loaded from: classes.dex */
abstract /* synthetic */ class zzpr {
    static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[zzjx.values().length];
        zza = iArr;
        try {
            iArr[zzjx.POLICY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zza[zzjx.GRANTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            zza[zzjx.DENIED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            zza[zzjx.UNINITIALIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
