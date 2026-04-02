package com.google.android.gms.cast.internal;

import com.google.android.gms.cast.Cast;
/* loaded from: classes.dex */
final class zzs implements Runnable {
    final /* synthetic */ zzx zza;
    final /* synthetic */ int zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzs(zzw zzwVar, zzx zzxVar, int i) {
        this.zza = zzxVar;
        this.zzb = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Cast.Listener listener;
        listener = this.zza.zzj;
        listener.onApplicationDisconnected(this.zzb);
    }
}
