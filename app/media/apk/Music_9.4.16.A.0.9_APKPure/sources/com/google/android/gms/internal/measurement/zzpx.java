package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzpx implements Supplier {
    private static zzpx zza = new zzpx();
    private final Supplier zzb = Suppliers.ofInstance(new zzpz());

    public static boolean zza() {
        return ((zzqa) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzqa) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzqa) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzqa) zza.get()).zzd();
    }

    public static boolean zze() {
        return ((zzqa) zza.get()).zze();
    }

    public static boolean zzf() {
        return ((zzqa) zza.get()).zzf();
    }

    public static boolean zzg() {
        return ((zzqa) zza.get()).zzg();
    }

    public static boolean zzh() {
        return ((zzqa) zza.get()).zzh();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzqa) this.zzb.get();
    }
}
