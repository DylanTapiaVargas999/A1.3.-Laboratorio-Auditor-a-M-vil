package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class zzaec implements Iterator {
    final /* synthetic */ zzaef zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzaec(zzaef zzaefVar, zzaee zzaeeVar) {
        this.zza = zzaefVar;
    }

    private final Iterator zza() {
        Map map;
        if (this.zzd == null) {
            map = this.zza.zzc;
            this.zzd = map.entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        Map map;
        int i2 = this.zzb + 1;
        zzaef zzaefVar = this.zza;
        i = zzaefVar.zzb;
        if (i2 >= i) {
            map = zzaefVar.zzc;
            return !map.isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i;
        Object[] objArr;
        this.zzc = true;
        int i2 = this.zzb + 1;
        this.zzb = i2;
        zzaef zzaefVar = this.zza;
        i = zzaefVar.zzb;
        if (i2 < i) {
            objArr = zzaefVar.zza;
            return (zzaeb) objArr[i2];
        }
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i;
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        this.zza.zzo();
        int i2 = this.zzb;
        zzaef zzaefVar = this.zza;
        i = zzaefVar.zzb;
        if (i2 >= i) {
            zza().remove();
            return;
        }
        this.zzb = i2 - 1;
        zzaefVar.zzm(i2);
    }
}
