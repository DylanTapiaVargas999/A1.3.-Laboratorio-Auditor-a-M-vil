package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
final class zzabp {
    private final Object zza;
    private final int zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzabp(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzabp) {
            zzabp zzabpVar = (zzabp) obj;
            return this.zza == zzabpVar.zza && this.zzb == zzabpVar.zzb;
        }
        return false;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
