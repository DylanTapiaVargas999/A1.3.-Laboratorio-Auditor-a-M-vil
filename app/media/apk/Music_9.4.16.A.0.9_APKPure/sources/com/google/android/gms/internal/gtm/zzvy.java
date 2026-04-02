package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
final class zzvy implements Iterator {
    final /* synthetic */ zzvz zza;
    private int zzb = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzvy(zzvz zzvzVar) {
        this.zza = zzvzVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zzb;
        zzvz zzvzVar = this.zza;
        return i < zzvzVar.zza() - zzvzVar.zzb();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object[] objArr;
        int i = this.zzb;
        zzvz zzvzVar = this.zza;
        if (i < zzvzVar.zza() - zzvzVar.zzb()) {
            zzvz zzvzVar2 = this.zza;
            objArr = zzvzVar2.zzb.zzb;
            Object obj = objArr[zzvzVar2.zzb() + i];
            this.zzb = i + 1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
