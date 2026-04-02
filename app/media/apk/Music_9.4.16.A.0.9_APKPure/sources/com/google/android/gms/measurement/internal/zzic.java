package com.google.android.gms.measurement.internal;

import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Preconditions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzic extends LruCache {
    private final /* synthetic */ zzhz zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzic(zzhz zzhzVar, int i) {
        super(20);
        this.zza = zzhzVar;
    }

    @Override // androidx.collection.LruCache
    protected final /* synthetic */ Object create(Object obj) {
        String str = (String) obj;
        Preconditions.checkNotEmpty(str);
        return this.zza.zze().zza(zzbl.zzdn) ? zzhz.zzb(this.zza, str) : zzhz.zza(this.zza, str);
    }
}
