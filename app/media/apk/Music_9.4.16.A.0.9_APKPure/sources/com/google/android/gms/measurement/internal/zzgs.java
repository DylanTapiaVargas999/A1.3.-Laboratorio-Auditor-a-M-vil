package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class zzgs extends com.google.android.gms.internal.measurement.zzbu implements zzgq {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.measurement.internal.zzgq
    public final void zza(zzpd zzpdVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzpdVar);
        zzc(2, b_);
    }
}
