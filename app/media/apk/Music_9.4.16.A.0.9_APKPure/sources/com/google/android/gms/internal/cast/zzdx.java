package com.google.android.gms.internal.cast;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
/* loaded from: classes.dex */
final class zzdx extends zzec {
    final /* synthetic */ String zza;
    final /* synthetic */ zzee zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdx(zzee zzeeVar, GoogleApiClient googleApiClient, String str) {
        super(zzeeVar, googleApiClient);
        this.zza = str;
        this.zzb = zzeeVar;
    }

    @Override // com.google.android.gms.internal.cast.zzec, com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl
    public final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient anyClient) throws RemoteException {
        doExecute((zzeh) anyClient);
    }

    @Override // com.google.android.gms.internal.cast.zzec
    public final void zza(zzeh zzehVar) throws RemoteException {
        zzem zzemVar;
        zzea zzeaVar = new zzea(this, zzehVar);
        zzemVar = this.zzb.zzd;
        zzehVar.zzr(zzeaVar, zzemVar, this.zza);
    }
}
