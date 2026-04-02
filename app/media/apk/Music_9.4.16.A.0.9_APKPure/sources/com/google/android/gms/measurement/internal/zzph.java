package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzgg;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzph {
    private final String zza;
    private final Map zzb;
    private final zzmf zzc;
    private final zzgg.zzo zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzph(String str, zzmf zzmfVar) {
        this(str, Collections.emptyMap(), zzmfVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzph(String str, Map map, zzmf zzmfVar) {
        this(str, map, zzmfVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzph(String str, Map map, zzmf zzmfVar, zzgg.zzo zzoVar) {
        this.zza = str;
        this.zzb = map;
        this.zzc = zzmfVar;
        this.zzd = zzoVar;
    }

    public final zzmf zza() {
        return this.zzc;
    }

    public final zzgg.zzo zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zza;
    }

    public final Map zzd() {
        Map map = this.zzb;
        return map == null ? Collections.emptyMap() : map;
    }
}
