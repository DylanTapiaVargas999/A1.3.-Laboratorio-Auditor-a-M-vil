package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbh implements Iterator {
    private Iterator zza;
    private final /* synthetic */ zzbi zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbh(zzbi zzbiVar) {
        Bundle bundle;
        this.zzb = zzbiVar;
        bundle = zzbiVar.zza;
        this.zza = bundle.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return (String) this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
