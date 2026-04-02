package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzgg;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzpu {
    private long zza;
    private zzgg.zzj zzb;
    private String zzc;
    private Map zzd;
    private zzmf zze;
    private long zzf;
    private long zzg;
    private int zzh;

    private zzpu(long j, zzgg.zzj zzjVar, String str, Map map, zzmf zzmfVar, long j2, long j3, long j4, int i) {
        this.zza = j;
        this.zzb = zzjVar;
        this.zzc = str;
        this.zzd = map;
        this.zze = zzmfVar;
        this.zzf = j3;
        this.zzg = j4;
        this.zzh = i;
    }

    public final int zza() {
        return this.zzh;
    }

    public final long zzb() {
        return this.zzg;
    }

    public final long zzc() {
        return this.zza;
    }

    public final zzmf zzd() {
        return this.zze;
    }

    public final zzoz zze() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.zzd.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return new zzoz(this.zza, this.zzb.zzce(), this.zzc, bundle, this.zze.zza(), this.zzf);
    }

    public final zzph zzf() {
        return new zzph(this.zzc, this.zzd, this.zze);
    }

    public final zzgg.zzj zzg() {
        return this.zzb;
    }

    public final String zzh() {
        return this.zzc;
    }
}
