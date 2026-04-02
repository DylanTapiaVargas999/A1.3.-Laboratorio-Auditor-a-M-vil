package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.base.Function;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzic {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;
    final Function zzh;
    private final boolean zzi;

    public zzic(Uri uri) {
        this(null, uri, GoogleAnalyticsConstants.EMPTY_LABEL, GoogleAnalyticsConstants.EMPTY_LABEL, false, false, false, false, null);
    }

    private zzic(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, Function function) {
        this.zza = str;
        this.zzb = uri;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = z;
        this.zzf = z2;
        this.zzi = z3;
        this.zzg = z4;
        this.zzh = function;
    }

    public final zzhu<Double> zza(String str, double d) {
        return zzhu.zza(this, str, Double.valueOf(-3.0d), true);
    }

    public final zzhu<Long> zza(String str, long j) {
        return zzhu.zza(this, str, Long.valueOf(j), true);
    }

    public final zzhu<String> zza(String str, String str2) {
        return zzhu.zza(this, str, str2, true);
    }

    public final zzhu<Boolean> zza(String str, boolean z) {
        return zzhu.zza(this, str, Boolean.valueOf(z), true);
    }

    public final zzic zza() {
        return new zzic(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, true, this.zzg, this.zzh);
    }

    public final zzic zzb() {
        if (this.zzc.isEmpty()) {
            Function function = this.zzh;
            if (function == null) {
                return new zzic(this.zza, this.zzb, this.zzc, this.zzd, true, this.zzf, this.zzi, this.zzg, function);
            }
            throw new IllegalStateException("Cannot skip gservices both always and conditionally");
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }
}
