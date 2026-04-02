package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzqc implements Supplier {
    private static zzqc zza = new zzqc();
    private final Supplier zzb = Suppliers.ofInstance(new zzqe());

    public static boolean zza() {
        return ((zzqb) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzqb) this.zzb.get();
    }
}
