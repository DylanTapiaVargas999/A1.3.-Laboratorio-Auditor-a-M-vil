package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzom implements Supplier {
    private static zzom zza = new zzom();
    private final Supplier zzb = Suppliers.ofInstance(new zzoo());

    public static boolean zza() {
        return ((zzol) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzol) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzol) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzol) zza.get()).zzd();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzol) this.zzb.get();
    }
}
