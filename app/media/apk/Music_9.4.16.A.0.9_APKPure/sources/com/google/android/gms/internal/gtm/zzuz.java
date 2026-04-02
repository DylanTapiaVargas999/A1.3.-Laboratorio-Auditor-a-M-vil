package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.Set;
/* loaded from: classes.dex */
public final class zzuz {
    private static final zzuu zza = new zzux();
    private static final zzut zzb = new zzuy();

    public static zzur zza(Set set) {
        zzur zzurVar = new zzur(zza, null);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzurVar.zzd((zzui) it.next());
        }
        return zzurVar;
    }
}
