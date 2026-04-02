package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class zzgm extends com.google.android.gms.internal.measurement.zzbu implements zzgk {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final zzan zza(zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        Parcel zza = zza(21, b_);
        zzan zzanVar = (zzan) com.google.android.gms.internal.measurement.zzbw.zza(zza, zzan.CREATOR);
        zza.recycle();
        return zzanVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(zzq zzqVar, Bundle bundle) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, bundle);
        Parcel zza = zza(24, b_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(zzow.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(String str, String str2, zzq zzqVar) {
        Parcel b_ = b_();
        b_.writeString(str);
        b_.writeString(str2);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        Parcel zza = zza(16, b_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(zzai.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(String str, String str2, String str3) {
        Parcel b_ = b_();
        b_.writeString(str);
        b_.writeString(str2);
        b_.writeString(str3);
        Parcel zza = zza(17, b_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(zzai.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(String str, String str2, String str3, boolean z) {
        Parcel b_ = b_();
        b_.writeString(str);
        b_.writeString(str2);
        b_.writeString(str3);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, z);
        Parcel zza = zza(15, b_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(zzpy.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(String str, String str2, boolean z, zzq zzqVar) {
        Parcel b_ = b_();
        b_.writeString(str);
        b_.writeString(str2);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, z);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        Parcel zza = zza(14, b_);
        ArrayList createTypedArrayList = zza.createTypedArrayList(zzpy.CREATOR);
        zza.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(long j, String str, String str2, String str3) {
        Parcel b_ = b_();
        b_.writeLong(j);
        b_.writeString(str);
        b_.writeString(str2);
        b_.writeString(str3);
        zzb(10, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(Bundle bundle, zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, bundle);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(19, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzai zzaiVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzaiVar);
        zzb(13, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzai zzaiVar, zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzaiVar);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(12, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzbj zzbjVar, zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzbjVar);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(1, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzbj zzbjVar, String str, String str2) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzbjVar);
        b_.writeString(str);
        b_.writeString(str2);
        zzb(5, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzpy zzpyVar, zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzpyVar);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(2, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzq zzqVar, Bundle bundle, zzgl zzglVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, bundle);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzglVar);
        zzb(31, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzq zzqVar, zzag zzagVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzagVar);
        zzb(30, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzq zzqVar, zzpb zzpbVar, zzgq zzgqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzpbVar);
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzgqVar);
        zzb(29, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final byte[] zza(zzbj zzbjVar, String str) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzbjVar);
        b_.writeString(str);
        Parcel zza = zza(9, b_);
        byte[] createByteArray = zza.createByteArray();
        zza.recycle();
        return createByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final String zzb(zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        Parcel zza = zza(11, b_);
        String readString = zza.readString();
        zza.recycle();
        return readString;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzc(zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(27, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzd(zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(4, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zze(zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(18, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzf(zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(20, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzg(zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(26, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzh(zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(6, b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzi(zzq zzqVar) {
        Parcel b_ = b_();
        com.google.android.gms.internal.measurement.zzbw.zza(b_, zzqVar);
        zzb(25, b_);
    }
}
