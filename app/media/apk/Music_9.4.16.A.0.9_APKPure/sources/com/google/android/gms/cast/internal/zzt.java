package com.google.android.gms.cast.internal;
/* loaded from: classes.dex */
final class zzt implements Runnable {
    final /* synthetic */ zzx zza;
    final /* synthetic */ zzac zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzt(zzw zzwVar, zzx zzxVar, zzac zzacVar) {
        this.zza = zzxVar;
        this.zzb = zzacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzx.zzI(this.zza, this.zzb);
    }
}
