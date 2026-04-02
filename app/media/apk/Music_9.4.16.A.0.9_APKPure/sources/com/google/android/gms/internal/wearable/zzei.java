package com.google.android.gms.internal.wearable;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class zzei implements Iterator {
    final /* synthetic */ zzel zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzei(zzel zzelVar, zzek zzekVar) {
        this.zza = zzelVar;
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
        zzel zzelVar = this.zza;
        i = zzelVar.zzb;
        if (i2 >= i) {
            map = zzelVar.zzc;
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
        zzel zzelVar = this.zza;
        i = zzelVar.zzb;
        if (i2 < i) {
            objArr = zzelVar.zza;
            return (zzeh) objArr[i2];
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
        zzel zzelVar = this.zza;
        i = zzelVar.zzb;
        if (i2 >= i) {
            zza().remove();
            return;
        }
        this.zzb = i2 - 1;
        zzelVar.zzm(i2);
    }
}
