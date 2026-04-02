package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;
/* loaded from: classes.dex */
public final class zzgn extends com.google.android.gms.internal.measurement.zzbu implements zzgl {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.measurement.internal.zzgl
    public final void zza(List list) {
        Parcel b_ = b_();
        b_.writeTypedList(list);
        zzc(2, b_);
    }
}
