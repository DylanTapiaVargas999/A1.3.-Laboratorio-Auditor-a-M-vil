package com.google.android.gms.cast.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzam implements zzat {
    final /* synthetic */ zzat zza;
    final /* synthetic */ zzar zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzam(zzar zzarVar, zzat zzatVar) {
        this.zza = zzatVar;
        this.zzb = zzarVar;
    }

    @Override // com.google.android.gms.cast.internal.zzat
    public final void zza(String str, long j, int i, Object obj, long j2, long j3) {
        this.zzb.zzx = null;
        zzat zzatVar = this.zza;
        if (zzatVar != null) {
            zzatVar.zza(str, j, i, obj, j2, j3);
        }
    }

    @Override // com.google.android.gms.cast.internal.zzat
    public final void zzb(String str, long j, long j2, long j3) {
        zzat zzatVar = this.zza;
        if (zzatVar != null) {
            zzatVar.zzb(str, j, j2, j3);
        }
    }
}
