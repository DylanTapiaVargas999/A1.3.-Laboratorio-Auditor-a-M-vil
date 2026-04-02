package com.google.android.gms.cast.internal;
/* loaded from: classes.dex */
final class zzu implements Runnable {
    final /* synthetic */ zzx zza;
    final /* synthetic */ zza zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzu(zzw zzwVar, zzx zzxVar, zza zzaVar) {
        this.zza = zzxVar;
        this.zzb = zzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzx.zzH(this.zza, this.zzb);
    }
}
