package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class zzvp implements Iterator {
    final /* synthetic */ zzvs zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzvp(zzvs zzvsVar, zzvr zzvrVar) {
        this.zza = zzvsVar;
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
        zzvs zzvsVar = this.zza;
        i = zzvsVar.zzb;
        if (i2 >= i) {
            map = zzvsVar.zzc;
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
        zzvs zzvsVar = this.zza;
        i = zzvsVar.zzb;
        if (i2 < i) {
            objArr = zzvsVar.zza;
            return (zzvo) objArr[i2];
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
        zzvs zzvsVar = this.zza;
        i = zzvsVar.zzb;
        if (i2 >= i) {
            zza().remove();
            return;
        }
        this.zzb = i2 - 1;
        zzvsVar.zzm(i2);
    }
}
