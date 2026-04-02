package com.google.android.gms.tagmanager;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzev implements Runnable {
    final /* synthetic */ zzfa zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzev(zzfa zzfaVar) {
        this.zza = zzfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzby zzbyVar;
        zzbyVar = this.zza.zzd;
        zzbyVar.zza();
    }
}
