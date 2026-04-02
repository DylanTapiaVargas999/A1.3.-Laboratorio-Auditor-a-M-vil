package com.google.android.gms.internal.measurement;

import java.util.Iterator;
/* loaded from: classes.dex */
final class zzmp extends zzmq {
    private final /* synthetic */ zzmk zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzmp(zzmk zzmkVar) {
        super(zzmkVar);
        this.zza = zzmkVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzmq, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzmm(this.zza);
    }
}
