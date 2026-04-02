package com.google.android.gms.internal.wearable;
/* loaded from: classes.dex */
final class zzca {
    private final Object zza;
    private final int zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzca(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzca) {
            zzca zzcaVar = (zzca) obj;
            return this.zza == zzcaVar.zza && this.zzb == zzcaVar.zzb;
        }
        return false;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
