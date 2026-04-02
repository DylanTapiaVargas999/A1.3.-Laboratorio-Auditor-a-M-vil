package com.google.android.gms.internal.gtm;

import java.util.Map;
/* loaded from: classes.dex */
final class zzacs implements Map.Entry {
    private final Map.Entry zza;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((zzacv) this.zza.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzadl) {
            return ((zzacv) this.zza.getValue()).zzc((zzadl) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zzacv zza() {
        return (zzacv) this.zza.getValue();
    }
}
