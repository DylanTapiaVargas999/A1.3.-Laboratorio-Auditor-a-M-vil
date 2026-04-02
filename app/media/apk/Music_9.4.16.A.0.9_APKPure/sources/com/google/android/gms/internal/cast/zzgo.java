package com.google.android.gms.internal.cast;

import java.io.Serializable;
/* loaded from: classes.dex */
public abstract class zzgo implements Serializable {
    public static zzgo zzb() {
        return zzgk.zza;
    }

    public static zzgo zzc(Object obj) {
        return obj == null ? zzgk.zza : new zzgq(obj);
    }

    public abstract Object zza(Object obj);
}
