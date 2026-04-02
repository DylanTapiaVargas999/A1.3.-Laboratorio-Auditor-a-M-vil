package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzre {
    private final Map zza;
    private final zzap zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzre(Map map, zzap zzapVar, zzrl zzrlVar) {
        this.zza = map;
        this.zzb = zzapVar;
    }

    public static zzrf zzb() {
        return new zzrf(null);
    }

    public final String toString() {
        String valueOf = String.valueOf(Collections.unmodifiableMap(this.zza));
        String valueOf2 = String.valueOf(this.zzb);
        return "Properties: " + valueOf + " pushAfterEvaluate: " + valueOf2;
    }

    public final zzap zza() {
        return this.zzb;
    }

    public final Map zzc() {
        return Collections.unmodifiableMap(this.zza);
    }

    public final void zzd(String str, zzap zzapVar) {
        this.zza.put(str, zzapVar);
    }
}
