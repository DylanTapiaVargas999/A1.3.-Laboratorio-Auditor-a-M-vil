package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
/* loaded from: classes.dex */
public final class zzpe implements Supplier {
    private static zzpe zza = new zzpe();
    private final Supplier zzb = Suppliers.ofInstance(new zzpg());

    public static double zza() {
        return ((zzpd) zza.get()).zza();
    }

    public static long zzb() {
        return ((zzpd) zza.get()).zzb();
    }

    public static long zzc() {
        return ((zzpd) zza.get()).zzc();
    }

    public static long zzd() {
        return ((zzpd) zza.get()).zzd();
    }

    public static String zze() {
        return ((zzpd) zza.get()).zze();
    }

    public static boolean zzf() {
        return ((zzpd) zza.get()).zzf();
    }

    @Override // com.google.common.base.Supplier
    public final /* synthetic */ Object get() {
        return (zzpd) this.zzb.get();
    }
}
