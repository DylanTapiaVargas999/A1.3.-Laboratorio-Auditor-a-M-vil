package com.google.android.gms.internal.cast;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class zzhe extends zzhb {
    public zzhe() {
        super(4);
    }

    public final zzhe zzb(Object obj) {
        obj.getClass();
        int length = this.zza.length;
        int zza = zzhc.zza(length, this.zzb + 1);
        if (zza > length || this.zzc) {
            this.zza = Arrays.copyOf(this.zza, zza);
            this.zzc = false;
        }
        Object[] objArr = this.zza;
        int i = this.zzb;
        this.zzb = i + 1;
        objArr[i] = obj;
        return this;
    }

    public final zzhh zzc() {
        this.zzc = true;
        return zzhh.zzi(this.zza, this.zzb);
    }
}
