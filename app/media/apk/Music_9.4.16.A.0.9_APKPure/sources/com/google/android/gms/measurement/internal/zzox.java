package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzox extends zzaz {
    private final /* synthetic */ zzoy zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzox(zzoy zzoyVar, zzjs zzjsVar) {
        super(zzjsVar);
        this.zza = zzoyVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaz
    public final void zzb() {
        this.zza.zzr();
        this.zza.zzj().zzq().zza("Starting upload from DelayedRunnable");
        this.zza.zzg.zzx();
    }
}
