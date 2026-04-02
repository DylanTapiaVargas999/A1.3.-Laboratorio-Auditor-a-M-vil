package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzoh implements Supplier {
    private static zzoh zza = new zzoh();
    private final Supplier zzb = Suppliers.ofInstance(new zzoj());

    public static boolean zza() {
        return ((zzok) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzok) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzok) zza.get()).zzc();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzok) this.zzb.get();
    }
}
