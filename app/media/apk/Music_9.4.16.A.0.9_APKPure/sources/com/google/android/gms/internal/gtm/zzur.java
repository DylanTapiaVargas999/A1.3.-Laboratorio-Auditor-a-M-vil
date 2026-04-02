package com.google.android.gms.internal.gtm;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzur {
    private static final zzuu zza = new zzup();
    private static final zzut zzb = new zzuq();
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();

    public /* synthetic */ zzur(zzuu zzuuVar, zzuv zzuvVar) {
    }

    public final zzuw zza() {
        return new zzus(this, null);
    }

    public final void zzd(zzui zzuiVar) {
        Object obj;
        Map map;
        zzwe.zza(zzuiVar, "key");
        if (zzuiVar.zzb()) {
            obj = zzb;
            zzwe.zza(zzuiVar, "key");
            if (!zzuiVar.zzb()) {
                throw new IllegalArgumentException("key must be repeating");
            }
            this.zzc.remove(zzuiVar);
            map = this.zzd;
        } else {
            obj = zza;
            zzwe.zza(zzuiVar, "key");
            this.zzd.remove(zzuiVar);
            map = this.zzc;
        }
        map.put(zzuiVar, obj);
    }
}
