package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzqi implements Supplier {
    private static zzqi zza = new zzqi();
    private final Supplier zzb = Suppliers.ofInstance(new zzqj());

    public static boolean zza() {
        return ((zzqh) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzqh) this.zzb.get();
    }
}
