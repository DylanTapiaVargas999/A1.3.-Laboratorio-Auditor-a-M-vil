package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzpl implements Supplier {
    private static zzpl zza = new zzpl();
    private final Supplier zzb = Suppliers.ofInstance(new zzpn());

    public static boolean zza() {
        return ((zzpo) zza.get()).zza();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpo) this.zzb.get();
    }
}
