package com.google.android.gms.internal.gtm;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzrf {
    private final Map zza = new HashMap();
    private zzap zzb;

    private zzrf() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzrf(zzrl zzrlVar) {
    }

    public final zzre zza() {
        return new zzre(this.zza, this.zzb, null);
    }

    public final zzrf zzb(String str, zzap zzapVar) {
        this.zza.put(str, zzapVar);
        return this;
    }

    public final zzrf zzc(zzap zzapVar) {
        this.zzb = zzapVar;
        return this;
    }
}
