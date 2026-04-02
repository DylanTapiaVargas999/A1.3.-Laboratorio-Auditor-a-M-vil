package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzml {
    private static final zzmz<?, ?> zza = new zznb();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, Object obj, zzmj<?> zzmjVar) {
        return obj instanceof zzkz ? zzjr.zzb(i, (zzkz) obj) : zzjr.zzc(i, (zzlr) obj, zzmjVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, List<zziz> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzi = size * zzjr.zzi(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzi += zzjr.zzb(list.get(i2));
        }
        return zzi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, List<zzlr> list, zzmj<?> zzmjVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzjr.zzb(i, list.get(i3), zzmjVar);
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjr.zzb(i, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(List<?> list) {
        return list.size();
    }

    public static zzmz<?, ?> zza() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <UT, UB> UB zza(Object obj, int i, int i2, UB ub, zzmz<UT, UB> zzmzVar) {
        if (ub == null) {
            ub = zzmzVar.zzc(obj);
        }
        zzmzVar.zzb(ub, i, i2);
        return ub;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <UT, UB> UB zza(Object obj, int i, List<Integer> list, zzkm zzkmVar, UB ub, zzmz<UT, UB> zzmzVar) {
        if (zzkmVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int intValue = num.intValue();
                if (zzkmVar.zza(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = (UB) zza(obj, i, intValue, ub, zzmzVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!zzkmVar.zza(intValue2)) {
                    ub = (UB) zza(obj, i, intValue2, ub, zzmzVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static void zza(int i, List<zziz> list, zznq zznqVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zza(i, list);
    }

    public static void zza(int i, List<?> list, zznq zznqVar, zzmj<?> zzmjVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zza(i, list, (zzmj) zzmjVar);
    }

    public static void zza(int i, List<Boolean> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zza(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T, FT extends zzkd<FT>> void zza(zzjx<FT> zzjxVar, T t, T t2) {
        zzkb<FT> zza2 = zzjxVar.zza(t2);
        if (zza2.zza.isEmpty()) {
            return;
        }
        zzjxVar.zzb(t).zza(zza2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> void zza(zzlk zzlkVar, T t, T t2, long j) {
        zzna.zza(t, j, zzlkVar.zza(zzna.zze(t, j), zzna.zze(t2, j)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T, UT, UB> void zza(zzmz<UT, UB> zzmzVar, T t, T t2) {
        zzmzVar.zzc(t, zzmzVar.zza(zzmzVar.zzd(t), zzmzVar.zzd(t2)));
    }

    public static void zza(Class<?> cls) {
        zzki.class.isAssignableFrom(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int zzi = zzjr.zzi(i) * size;
        if (list instanceof zzky) {
            zzky zzkyVar = (zzky) list;
            while (i2 < size) {
                Object zza2 = zzkyVar.zza(i2);
                zzi += zza2 instanceof zziz ? zzjr.zzb((zziz) zza2) : zzjr.zzb((String) zza2);
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                zzi += obj instanceof zziz ? zzjr.zzb((zziz) obj) : zzjr.zzb((String) obj);
                i2++;
            }
        }
        return zzi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(int i, List<?> list, zzmj<?> zzmjVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzi = zzjr.zzi(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            zzi += obj instanceof zzkz ? zzjr.zza((zzkz) obj) : zzjr.zza((zzlr) obj, zzmjVar);
        }
        return zzi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzjr.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzklVar = (zzkl) list;
            i = 0;
            while (i2 < size) {
                i += zzjr.zzd(zzklVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzjr.zzd(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static void zzb(int i, List<String> list, zznq zznqVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzb(i, list);
    }

    public static void zzb(int i, List<?> list, zznq zznqVar, zzmj<?> zzmjVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzb(i, list, (zzmj) zzmjVar);
    }

    public static void zzb(int i, List<Double> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzb(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjr.zzf(i, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static void zzc(int i, List<Integer> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzc(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjr.zzc(i, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static void zzd(int i, List<Integer> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzd(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzjr.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzklVar = (zzkl) list;
            i = 0;
            while (i2 < size) {
                i += zzjr.zzf(zzklVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzjr.zzf(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static void zze(int i, List<Long> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zze(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzf(list) + (list.size() * zzjr.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlc) {
            zzlc zzlcVar = (zzlc) list;
            i = 0;
            while (i2 < size) {
                i += zzjr.zzd(zzlcVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzjr.zzd(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static void zzf(int i, List<Float> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzf(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzjr.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzklVar = (zzkl) list;
            i = 0;
            while (i2 < size) {
                i += zzjr.zzh(zzklVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzjr.zzh(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static void zzg(int i, List<Integer> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzg(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzh(list) + (size * zzjr.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlc) {
            zzlc zzlcVar = (zzlc) list;
            i = 0;
            while (i2 < size) {
                i += zzjr.zzf(zzlcVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzjr.zzf(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static void zzh(int i, List<Long> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzh(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzi(list) + (size * zzjr.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzklVar = (zzkl) list;
            i = 0;
            while (i2 < size) {
                i += zzjr.zzj(zzklVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzjr.zzj(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static void zzi(int i, List<Integer> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzi(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzjr.zzi(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlc) {
            zzlc zzlcVar = (zzlc) list;
            i = 0;
            while (i2 < size) {
                i += zzjr.zzg(zzlcVar.zzb(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzjr.zzg(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static void zzj(int i, List<Long> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzj(i, list, z);
    }

    public static void zzk(int i, List<Integer> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzk(i, list, z);
    }

    public static void zzl(int i, List<Long> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzl(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzm(i, list, z);
    }

    public static void zzn(int i, List<Long> list, zznq zznqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zznqVar.zzn(i, list, z);
    }
}
