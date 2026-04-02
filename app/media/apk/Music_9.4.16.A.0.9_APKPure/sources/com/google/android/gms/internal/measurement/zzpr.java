package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzpr implements Supplier {
    private static zzpr zza = new zzpr();
    private final Supplier zzb = Suppliers.ofInstance(new zzpt());

    public static boolean zza() {
        return ((zzpu) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpu) zza.get()).zzb();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpu) this.zzb.get();
    }
}
