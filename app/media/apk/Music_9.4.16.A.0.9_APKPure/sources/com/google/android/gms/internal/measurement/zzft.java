package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzed;
/* loaded from: classes.dex */
final class zzft extends zzed.zza {
    private final /* synthetic */ Activity zzc;
    private final /* synthetic */ zzed.zzd zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(zzed.zzd zzdVar, Activity activity) {
        super(zzed.this);
        this.zzc = activity;
        this.zzd = zzdVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzed.zza
    final void zza() throws RemoteException {
        zzdl zzdlVar;
        zzdlVar = zzed.this.zzj;
        ((zzdl) Preconditions.checkNotNull(zzdlVar)).onActivityDestroyedByScionActivityInfo(zzeb.zza(this.zzc), this.zzb);
    }
}
