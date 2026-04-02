package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class zzgo extends com.google.android.gms.internal.measurement.zzbx implements zzgl {
    public zzgo() {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.internal.measurement.zzbx
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 2) {
            ArrayList createTypedArrayList = parcel.createTypedArrayList(zzow.CREATOR);
            com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
            zza(createTypedArrayList);
            return true;
        }
        return false;
    }
}
