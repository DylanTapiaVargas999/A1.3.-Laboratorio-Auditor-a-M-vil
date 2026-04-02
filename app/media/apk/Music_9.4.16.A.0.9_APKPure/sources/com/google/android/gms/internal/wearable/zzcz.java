package com.google.android.gms.internal.wearable;

import java.util.Map;
/* loaded from: classes.dex */
final class zzcz implements Map.Entry {
    private final Map.Entry zza;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((zzdc) this.zza.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzds) {
            return ((zzdc) this.zza.getValue()).zzc((zzds) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zzdc zza() {
        return (zzdc) this.zza.getValue();
    }
}
