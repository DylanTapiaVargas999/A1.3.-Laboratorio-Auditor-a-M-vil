package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzot implements Supplier {
    private static zzot zza = new zzot();
    private final Supplier zzb = Suppliers.ofInstance(new zzov());

    public static boolean zza() {
        return ((zzow) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzow) this.zzb.get();
    }
}
