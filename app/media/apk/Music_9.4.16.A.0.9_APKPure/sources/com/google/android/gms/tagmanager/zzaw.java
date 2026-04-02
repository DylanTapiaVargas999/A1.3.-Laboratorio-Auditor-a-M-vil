package com.google.android.gms.tagmanager;
/* loaded from: classes.dex */
final class zzaw implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ zzaz zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaw(zzaz zzazVar, String str) {
        this.zza = str;
        this.zzb = zzazVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaz.zzg(this.zzb, this.zza);
    }
}
