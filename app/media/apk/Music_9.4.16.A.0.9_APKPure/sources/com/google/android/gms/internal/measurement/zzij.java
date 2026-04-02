package com.google.android.gms.internal.measurement;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMultimap;
/* loaded from: classes.dex */
public final class zzij {
    private final boolean zza;

    public zzij(zzii zziiVar) {
        Preconditions.checkNotNull(zziiVar, "BuildInfo must be non-null");
        this.zza = !zziiVar.zza();
    }

    public final boolean zza(String str) {
        Preconditions.checkNotNull(str, "flagName must not be null");
        if (this.zza) {
            return ((ImmutableMultimap) zzil.zza.get()).containsValue(str);
        }
        return true;
    }
}
