package com.google.android.gms.measurement.internal;

import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzpo implements zzhi {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzpu zzb;
    private final /* synthetic */ zzpk zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpo(zzpk zzpkVar, String str, zzpu zzpuVar) {
        this.zza = str;
        this.zzb = zzpuVar;
        this.zzc = zzpkVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzhi
    public final void zza(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.zzc.zza(this.zza, i, th, bArr, this.zzb);
    }
}
