package com.google.android.gms.measurement.internal;

import android.net.Uri;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzly implements Runnable {
    private final /* synthetic */ boolean zza;
    private final /* synthetic */ Uri zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ zzlv zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzly(zzlv zzlvVar, boolean z, Uri uri, String str, String str2) {
        this.zza = z;
        this.zzb = uri;
        this.zzc = str;
        this.zzd = str2;
        this.zze = zzlvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzlv.zza(this.zze, this.zza, this.zzb, this.zzc, this.zzd);
    }
}
