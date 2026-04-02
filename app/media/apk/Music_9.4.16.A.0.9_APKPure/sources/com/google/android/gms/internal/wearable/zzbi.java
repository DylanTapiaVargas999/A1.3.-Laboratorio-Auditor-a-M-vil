package com.google.android.gms.internal.wearable;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
final class zzbi extends zzbj {
    final /* synthetic */ zzbp zza;
    private int zzb = 0;
    private final int zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbi(zzbp zzbpVar) {
        this.zza = zzbpVar;
        this.zzc = zzbpVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.wearable.zzbl
    public final byte zza() {
        int i = this.zzb;
        if (i < this.zzc) {
            this.zzb = i + 1;
            return this.zza.zzb(i);
        }
        throw new NoSuchElementException();
    }
}
