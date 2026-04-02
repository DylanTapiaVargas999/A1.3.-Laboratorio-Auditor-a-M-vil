package com.google.android.gms.internal.wearable;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class zzda implements Iterator {
    private final Iterator zza;

    public zzda(Iterator it) {
        this.zza = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        return entry.getValue() instanceof zzdc ? new zzcz(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zza.remove();
    }
}
