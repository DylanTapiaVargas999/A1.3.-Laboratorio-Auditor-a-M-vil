package com.google.android.gms.measurement.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzml implements Runnable {
    private final /* synthetic */ zzmk zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzml(zzmk zzmkVar) {
        this.zza = zzmkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzmh zzmhVar;
        zzmk zzmkVar = this.zza;
        zzmhVar = zzmkVar.zzh;
        zzmkVar.zza = zzmhVar;
    }
}
