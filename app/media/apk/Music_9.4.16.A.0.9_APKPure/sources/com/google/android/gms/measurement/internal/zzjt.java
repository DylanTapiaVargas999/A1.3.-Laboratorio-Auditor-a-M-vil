package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzjt extends zzjq {
    private boolean zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzjt(zzim zzimVar) {
        super(zzimVar);
        this.zzu.zzac();
    }

    protected void zzac() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzae() {
        if (!zzah()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzaf() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (zzh()) {
            return;
        }
        this.zzu.zzab();
        this.zza = true;
    }

    public final void zzag() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzac();
        this.zzu.zzab();
        this.zza = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzah() {
        return this.zza;
    }

    protected abstract boolean zzh();
}
