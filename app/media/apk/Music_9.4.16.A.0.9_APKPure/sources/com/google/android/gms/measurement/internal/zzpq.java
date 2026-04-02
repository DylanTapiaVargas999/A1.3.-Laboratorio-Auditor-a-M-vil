package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzpq implements Callable {
    private final /* synthetic */ zzq zza;
    private final /* synthetic */ zzpk zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpq(zzpk zzpkVar, zzq zzqVar) {
        this.zza = zzqVar;
        this.zzb = zzpkVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        zzhe zzq;
        String str;
        if (this.zzb.zzb((String) Preconditions.checkNotNull(this.zza.zza)).zzh() && zzju.zzb(this.zza.zzt).zzh()) {
            zzg zza = this.zzb.zza(this.zza);
            if (zza != null) {
                return zza.zzad();
            }
            zzq = this.zzb.zzj().zzr();
            str = "App info was null when attempting to get app instance id";
        } else {
            zzq = this.zzb.zzj().zzq();
            str = "Analytics storage consent denied. Returning null app instance id";
        }
        zzq.zza(str);
        return null;
    }
}
