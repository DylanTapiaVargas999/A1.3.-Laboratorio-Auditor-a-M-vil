package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzqd implements Supplier {
    private static zzqd zza = new zzqd();
    private final Supplier zzb = Suppliers.ofInstance(new zzqf());

    public static boolean zza() {
        return ((zzqg) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzqg) zza.get()).zzb();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzqg) this.zzb.get();
    }
}
