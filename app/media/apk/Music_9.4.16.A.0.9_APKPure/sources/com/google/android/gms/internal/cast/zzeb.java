package com.google.android.gms.internal.cast;

import android.os.RemoteException;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class zzeb extends zzdz {
    final /* synthetic */ zzec zza;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzeb(zzec zzecVar) {
        this.zza = zzecVar;
    }

    @Override // com.google.android.gms.internal.cast.zzdz, com.google.android.gms.internal.cast.zzej
    public final void zzd(int i) throws RemoteException {
        Logger logger;
        logger = zzee.zza;
        logger.d("onError: %d", Integer.valueOf(i));
        zzee.zzf(this.zza.zzc);
        this.zza.setResult((zzec) new zzed(Status.RESULT_INTERNAL_ERROR));
    }

    @Override // com.google.android.gms.internal.cast.zzdz, com.google.android.gms.internal.cast.zzej
    public final void zzf() throws RemoteException {
        Logger logger;
        logger = zzee.zza;
        logger.d("onDisconnected", new Object[0]);
        zzee.zzf(this.zza.zzc);
        this.zza.setResult((zzec) new zzed(Status.RESULT_SUCCESS));
    }
}
