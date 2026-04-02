package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zznp implements Supplier {
    private static zznp zza = new zznp();
    private final Supplier zzb = Suppliers.ofInstance(new zznr());

    public static boolean zza() {
        return ((zzns) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzns) this.zzb.get();
    }
}
