package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlf extends zzaz {
    private final /* synthetic */ zzkf zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlf(zzkf zzkfVar, zzjs zzjsVar) {
        super(zzjsVar);
        this.zza = zzkfVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaz
    public final void zzb() {
        zzaz zzazVar;
        if (this.zza.zzu.zzaj()) {
            zzazVar = this.zza.zzr;
            zzazVar.zza(2000L);
        }
    }
}
