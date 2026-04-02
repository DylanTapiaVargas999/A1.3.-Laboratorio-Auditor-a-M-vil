package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzon implements Supplier {
    private static zzon zza = new zzon();
    private final Supplier zzb = Suppliers.ofInstance(new zzop());

    public static boolean zza() {
        return ((zzoq) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzoq) this.zzb.get();
    }
}
