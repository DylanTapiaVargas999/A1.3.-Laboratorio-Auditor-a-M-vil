package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;
/* loaded from: classes.dex */
final class zzhh implements Runnable {
    private final zzhi zza;
    private final int zzb;
    private final Throwable zzc;
    private final byte[] zzd;
    private final String zze;
    private final Map zzf;

    private zzhh(String str, zzhi zzhiVar, int i, Throwable th, byte[] bArr, Map map) {
        Preconditions.checkNotNull(zzhiVar);
        this.zza = zzhiVar;
        this.zzb = i;
        this.zzc = th;
        this.zzd = bArr;
        this.zze = str;
        this.zzf = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza(this.zze, this.zzb, this.zzc, this.zzd, this.zzf);
    }
}
