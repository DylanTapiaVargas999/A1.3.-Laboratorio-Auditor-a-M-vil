package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzoa implements Supplier {
    private static zzoa zza = new zzoa();
    private final Supplier zzb = Suppliers.ofInstance(new zzoc());

    public static long zza() {
        return ((zznz) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zznz) this.zzb.get();
    }
}
