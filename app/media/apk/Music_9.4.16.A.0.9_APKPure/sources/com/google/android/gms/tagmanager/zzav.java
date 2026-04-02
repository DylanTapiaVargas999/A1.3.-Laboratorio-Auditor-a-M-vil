package com.google.android.gms.tagmanager;
/* loaded from: classes.dex */
final class zzav implements Runnable {
    final /* synthetic */ zzar zza;
    final /* synthetic */ zzaz zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzav(zzaz zzazVar, zzar zzarVar) {
        this.zza = zzarVar;
        this.zzb = zzazVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza(zzaz.zzf(this.zzb));
    }
}
