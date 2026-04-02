package com.google.android.gms.internal.wearable;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzcb {
    static final zzcb zza = new zzcb(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private final Map zzd;

    zzcb() {
        this.zzd = new HashMap();
    }

    zzcb(boolean z) {
        this.zzd = Collections.emptyMap();
    }

    public static zzcb zza() {
        int i = zzea.zza;
        return zza;
    }

    public final zzcn zzb(zzds zzdsVar, int i) {
        return (zzcn) this.zzd.get(new zzca(zzdsVar, i));
    }
}
