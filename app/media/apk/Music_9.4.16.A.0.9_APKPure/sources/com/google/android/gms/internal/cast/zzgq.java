package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
final class zzgq extends zzgo {
    private final Object zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgq(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgq) {
            return this.zza.equals(((zzgq) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        String obj = this.zza.toString();
        return "Optional.of(" + obj + ")";
    }

    @Override // com.google.android.gms.internal.cast.zzgo
    public final Object zza(Object obj) {
        zzgp.zzc(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.zza;
    }
}
