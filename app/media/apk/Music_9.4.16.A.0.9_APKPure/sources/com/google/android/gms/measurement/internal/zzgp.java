package com.google.android.gms.measurement.internal;

import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class zzgp extends com.google.android.gms.internal.measurement.zzbx implements zzgq {
    public zzgp() {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.zzbx
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
            zza((zzpd) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzpd.CREATOR));
            return true;
        }
        return false;
    }
}
