package com.google.android.gms.cast;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
final class zzdj implements ResultCallback {
    final /* synthetic */ zzdk zza;
    private final long zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdj(zzdk zzdkVar, long j) {
        this.zza = zzdkVar;
        this.zzb = j;
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    public final /* bridge */ /* synthetic */ void onResult(Result result) {
        com.google.android.gms.cast.internal.zzar zzarVar;
        Status status = (Status) result;
        if (status.isSuccess()) {
            return;
        }
        zzdk zzdkVar = this.zza;
        long j = this.zzb;
        zzarVar = zzdkVar.zza.zzb;
        zzarVar.zzP(j, status.getStatusCode());
    }
}
