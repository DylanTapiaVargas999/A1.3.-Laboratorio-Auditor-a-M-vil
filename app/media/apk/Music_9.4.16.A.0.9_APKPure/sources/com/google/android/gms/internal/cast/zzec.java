package com.google.android.gms.internal.cast;

import android.os.RemoteException;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzec extends BaseImplementation$ApiMethodImpl {
    final /* synthetic */ zzee zzc;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzec(com.google.android.gms.internal.cast.zzee r1, com.google.android.gms.common.api.GoogleApiClient r2) {
        /*
            r0 = this;
            r0.zzc = r1
            com.google.android.gms.common.api.Api r1 = com.google.android.gms.internal.cast.zzee.zzd(r1)
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.zzec.<init>(com.google.android.gms.internal.cast.zzee, com.google.android.gms.common.api.GoogleApiClient):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new zzed(status);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl, com.google.android.gms.common.api.internal.BaseImplementation$ResultHolder
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        super.setResult((zzec) ((Result) obj));
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl
    /* renamed from: zza */
    public void doExecute(zzeh zzehVar) throws RemoteException {
        throw null;
    }
}
