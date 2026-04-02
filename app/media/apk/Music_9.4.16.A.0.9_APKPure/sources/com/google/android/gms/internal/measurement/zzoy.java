package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzoy implements Supplier {
    private static zzoy zza = new zzoy();
    private final Supplier zzb = Suppliers.ofInstance(new zzpa());

    public static boolean zza() {
        return ((zzox) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzox) this.zzb.get();
    }
}
