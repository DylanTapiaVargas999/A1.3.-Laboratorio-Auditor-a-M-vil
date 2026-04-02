package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzpa extends zzjq implements zzjs {
    protected final zzpk zzg;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpa(zzpk zzpkVar) {
        super(zzpkVar.zzk());
        Preconditions.checkNotNull(zzpkVar);
        this.zzg = zzpkVar;
    }

    public zzpz h_() {
        return this.zzg.zzp();
    }

    public zzv zzg() {
        return this.zzg.zzc();
    }

    public zzap zzh() {
        return this.zzg.zzf();
    }

    public zzhz zzm() {
        return this.zzg.zzi();
    }

    public zzoa zzo() {
        return this.zzg.zzn();
    }

    public zzpi zzp() {
        return this.zzg.zzo();
    }
}
