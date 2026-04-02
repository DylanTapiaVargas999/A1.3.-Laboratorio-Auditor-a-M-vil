package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class zzft extends com.google.android.gms.internal.wearable.zza implements IInterface {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzft(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wearable.internal.IWearableService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzfp zzfpVar, zzf zzfVar) {
        Parcel zza = zza();
        int i = com.google.android.gms.internal.wearable.zzc.zza;
        zza.writeStrongBinder(zzfpVar);
        com.google.android.gms.internal.wearable.zzc.zzc(zza, zzfVar);
        zzR(16, zza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzh(zzfp zzfpVar, Uri uri, int i) {
        Parcel zza = zza();
        int i2 = com.google.android.gms.internal.wearable.zzc.zza;
        zza.writeStrongBinder(zzfpVar);
        com.google.android.gms.internal.wearable.zzc.zzc(zza, uri);
        zza.writeInt(i);
        zzR(41, zza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzp(zzfp zzfpVar) {
        Parcel zza = zza();
        int i = com.google.android.gms.internal.wearable.zzc.zza;
        zza.writeStrongBinder(zzfpVar);
        zzR(8, zza);
    }
}
