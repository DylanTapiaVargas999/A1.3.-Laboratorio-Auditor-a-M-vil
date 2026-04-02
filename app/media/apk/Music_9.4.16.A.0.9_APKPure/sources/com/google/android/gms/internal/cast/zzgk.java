package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
final class zzgk extends zzgo {
    static final zzgk zza = new zzgk();

    private zzgk() {
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.android.gms.internal.cast.zzgo
    public final Object zza(Object obj) {
        zzgp.zzc(obj, "use Optional.orNull() instead of Optional.or(null)");
        return obj;
    }
}
