package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzob implements Supplier {
    private static zzob zza = new zzob();
    private final Supplier zzb = Suppliers.ofInstance(new zzod());

    public static boolean zza() {
        return ((zzoe) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzoe) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzoe) zza.get()).zzc();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzoe) this.zzb.get();
    }
}
