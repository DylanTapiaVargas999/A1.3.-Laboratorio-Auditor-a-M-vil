package com.google.android.gms.internal.cast;

import java.util.Iterator;
/* loaded from: classes.dex */
final class zzhr extends zzhl {
    private final transient zzhk zza;
    private final transient zzhh zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhr(zzhk zzhkVar, zzhh zzhhVar) {
        this.zza = zzhkVar;
        this.zzb = zzhhVar;
    }

    @Override // com.google.android.gms.internal.cast.zzhd, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.cast.zzhl, com.google.android.gms.internal.cast.zzhd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.cast.zzhd
    public final int zza(Object[] objArr, int i) {
        return this.zzb.zza(objArr, 0);
    }

    @Override // com.google.android.gms.internal.cast.zzhl, com.google.android.gms.internal.cast.zzhd
    public final zzhh zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.cast.zzhl, com.google.android.gms.internal.cast.zzhd
    public final zzhx zze() {
        return this.zzb.listIterator(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.cast.zzhd
    public final boolean zzf() {
        throw null;
    }
}
