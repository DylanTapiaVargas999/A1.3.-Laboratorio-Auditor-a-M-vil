package com.google.android.gms.internal.cast;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
/* loaded from: classes.dex */
final class zzdy extends zzec {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdy(zzee zzeeVar, GoogleApiClient googleApiClient) {
        super(zzeeVar, googleApiClient);
    }

    @Override // com.google.android.gms.internal.cast.zzec, com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl
    public final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        doExecute((zzeh) anyClient);
    }

    @Override // com.google.android.gms.internal.cast.zzec
    public final void zza(zzeh zzehVar) throws RemoteException {
        zzehVar.zzs(new zzeb(this));
    }
}
