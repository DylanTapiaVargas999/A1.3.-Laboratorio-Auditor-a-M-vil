package com.google.android.gms.internal.measurement;

import java.util.List;
/* loaded from: classes.dex */
final class zzla implements zzlb {
    private static <E> zzkr<E> zzc(Object obj, long j) {
        return (zzkr) zzna.zze(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzlb
    public final <L> List<L> zza(Object obj, long j) {
        zzkr zzc = zzc(obj, j);
        if (zzc.zzc()) {
            return zzc;
        }
        int size = zzc.size();
        zzkr zza = zzc.zza(size == 0 ? 10 : size << 1);
        zzna.zza(obj, j, zza);
        return zza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    @Override // com.google.android.gms.internal.measurement.zzlb
    public final <E> void zza(Object obj, Object obj2, long j) {
        zzkr<E> zzc = zzc(obj, j);
        zzkr<E> zzc2 = zzc(obj2, j);
        int size = zzc.size();
        int size2 = zzc2.size();
        zzkr<E> zzkrVar = zzc;
        zzkrVar = zzc;
        if (size > 0 && size2 > 0) {
            boolean zzc3 = zzc.zzc();
            zzkr<E> zzkrVar2 = zzc;
            if (!zzc3) {
                zzkrVar2 = zzc.zza(size2 + size);
            }
            zzkrVar2.addAll(zzc2);
            zzkrVar = zzkrVar2;
        }
        if (size > 0) {
            zzc2 = zzkrVar;
        }
        zzna.zza(obj, j, zzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlb
    public final void zzb(Object obj, long j) {
        zzc(obj, j).zzb();
    }
}
