package com.google.android.gms.internal.cast;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
final class zzsv extends zzsw {
    final /* synthetic */ zztc zza;
    private int zzb = 0;
    private final int zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzsv(zztc zztcVar) {
        this.zza = zztcVar;
        this.zzc = zztcVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.cast.zzsy
    public final byte zza() {
        int i = this.zzb;
        if (i < this.zzc) {
            this.zzb = i + 1;
            return this.zza.zzb(i);
        }
        throw new NoSuchElementException();
    }
}
