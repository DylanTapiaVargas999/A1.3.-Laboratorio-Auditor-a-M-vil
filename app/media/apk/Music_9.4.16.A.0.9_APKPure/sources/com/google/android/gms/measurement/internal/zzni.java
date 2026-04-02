package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzni extends zzaz {
    private final /* synthetic */ zzmp zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzni(zzmp zzmpVar, zzjs zzjsVar) {
        super(zzjsVar);
        this.zza = zzmpVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaz
    public final void zzb() {
        this.zza.zzj().zzr().zza("Tasks have been queued for a long time");
    }
}
