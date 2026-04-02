package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlm implements Runnable {
    private final /* synthetic */ AtomicReference zza;
    private final /* synthetic */ String zzb = null;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ boolean zze;
    private final /* synthetic */ zzkf zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlm(zzkf zzkfVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.zza = atomicReference;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = z;
        this.zzf = zzkfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzf.zzu.zzt().zza(this.zza, null, this.zzc, this.zzd, this.zze);
    }
}
