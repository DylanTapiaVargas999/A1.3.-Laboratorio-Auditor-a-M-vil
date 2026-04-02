package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
final class zzadz {
    public static final /* synthetic */ int zza = 0;
    private static final zzaem zzb;

    static {
        int i = zzadt.zza;
        zzb = new zzaeo();
    }

    public static void zzA(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzu(i, list, z);
    }

    public static void zzB(int i, List list, zzaez zzaezVar, zzadx zzadxVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzzj) zzaezVar).zzv(i, list.get(i2), zzadxVar);
        }
    }

    public static void zzC(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzy(i, list, z);
    }

    public static void zzD(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzA(i, list, z);
    }

    public static void zzE(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzC(i, list, z);
    }

    public static void zzF(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzE(i, list, z);
    }

    public static void zzG(int i, List list, zzaez zzaezVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzH(i, list);
    }

    public static void zzH(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzJ(i, list, z);
    }

    public static void zzI(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzL(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzJ(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            i = 0;
            while (i2 < size) {
                i += zzzi.zzD(zzacgVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzzi.zzD(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzzi.zzC(i << 3) + 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzzi.zzC(i << 3) + 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            i = 0;
            while (i2 < size) {
                i += zzzi.zzD(zzacgVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzzi.zzD(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzada) {
            zzada zzadaVar = (zzada) list;
            i = 0;
            while (i2 < size) {
                i += zzzi.zzD(zzadaVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzzi.zzD(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i, Object obj, zzadx zzadxVar) {
        int i2 = i << 3;
        if (obj instanceof zzacw) {
            int zzC = zzzi.zzC(i2);
            int zza2 = ((zzacw) obj).zza();
            return zzC + zzzi.zzC(zza2) + zza2;
        }
        return zzzi.zzC(i2) + zzzi.zzA((zzadl) obj, zzadxVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            i = 0;
            while (i2 < size) {
                int zze = zzacgVar.zze(i2);
                i += zzzi.zzC((zze >> 31) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = ((Integer) list.get(i2)).intValue();
                i += zzzi.zzC((intValue >> 31) ^ (intValue + intValue));
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzada) {
            zzada zzadaVar = (zzada) list;
            i = 0;
            while (i2 < size) {
                long zze = zzadaVar.zze(i2);
                i += zzzi.zzD((zze >> 63) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                long longValue = ((Long) list.get(i2)).longValue();
                i += zzzi.zzD((longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            i = 0;
            while (i2 < size) {
                i += zzzi.zzC(zzacgVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzzi.zzC(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzada) {
            zzada zzadaVar = (zzada) list;
            i = 0;
            while (i2 < size) {
                i += zzzi.zzD(zzadaVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzzi.zzD(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static zzaem zzm() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzn(Object obj, int i, List list, zzacj zzacjVar, Object obj2, zzaem zzaemVar) {
        if (zzacjVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = (Integer) list.get(i3);
                int intValue = num.intValue();
                if (zzacjVar.zza(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    obj2 = zzo(obj, i, intValue, obj2, zzaemVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = ((Integer) it.next()).intValue();
                if (!zzacjVar.zza(intValue2)) {
                    obj2 = zzo(obj, i, intValue2, obj2, zzaemVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzo(Object obj, int i, int i2, Object obj2, zzaem zzaemVar) {
        if (obj2 == null) {
            obj2 = zzaemVar.zza(obj);
        }
        zzaemVar.zzh(obj2, i, i2);
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzp(zzabr zzabrVar, Object obj, Object obj2) {
        zzabv zzabvVar = ((zzacc) obj2).zza;
        if (zzabvVar.zza.isEmpty()) {
            return;
        }
        ((zzacc) obj).zzU().zzj(zzabvVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzq(zzaem zzaemVar, Object obj, Object obj2) {
        zzacf zzacfVar = (zzacf) obj;
        zzaen zzaenVar = zzacfVar.zzc;
        zzaen zzaenVar2 = ((zzacf) obj2).zzc;
        if (!zzaen.zzc().equals(zzaenVar2)) {
            if (zzaen.zzc().equals(zzaenVar)) {
                zzaenVar = zzaen.zze(zzaenVar, zzaenVar2);
            } else {
                zzaenVar.zzd(zzaenVar2);
            }
        }
        zzacfVar.zzc = zzaenVar;
    }

    public static void zzr(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzc(i, list, z);
    }

    public static void zzs(int i, List list, zzaez zzaezVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zze(i, list);
    }

    public static void zzt(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzg(i, list, z);
    }

    public static void zzu(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzj(i, list, z);
    }

    public static void zzv(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzl(i, list, z);
    }

    public static void zzw(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzn(i, list, z);
    }

    public static void zzx(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzp(i, list, z);
    }

    public static void zzy(int i, List list, zzaez zzaezVar, zzadx zzadxVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((zzzj) zzaezVar).zzq(i, list.get(i2), zzadxVar);
        }
    }

    public static void zzz(int i, List list, zzaez zzaezVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaezVar.zzs(i, list, z);
    }
}
