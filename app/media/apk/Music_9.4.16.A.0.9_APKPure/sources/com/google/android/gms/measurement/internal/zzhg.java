package com.google.android.gms.measurement.internal;

import android.os.Bundle;
/* loaded from: classes.dex */
public final class zzhg {
    public String zza;
    public String zzb;
    public Bundle zzc;
    private long zzd;

    public zzhg(String str, String str2, Bundle bundle, long j) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = bundle == null ? new Bundle() : bundle;
        this.zzd = j;
    }

    public static zzhg zza(zzbj zzbjVar) {
        return new zzhg(zzbjVar.zza, zzbjVar.zzc, zzbjVar.zzb.zzb(), zzbjVar.zzd);
    }

    public final String toString() {
        String str = this.zzb;
        String str2 = this.zza;
        String valueOf = String.valueOf(this.zzc);
        return "origin=" + str + ",name=" + str2 + ",params=" + valueOf;
    }

    public final zzbj zza() {
        return new zzbj(this.zza, new zzbi(new Bundle(this.zzc)), this.zzb, this.zzd);
    }
}
