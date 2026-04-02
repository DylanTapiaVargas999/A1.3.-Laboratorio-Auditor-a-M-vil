package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.List;
/* loaded from: classes.dex */
final class zzvm {
    public static final /* synthetic */ int zza = 0;
    private static final zzvw zzb;

    static {
        int i = zzvh.zza;
        zzb = new zzvy();
    }

    public static void zzA(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzD(i, list, z);
    }

    public static void zzB(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzH(i, list, z);
    }

    public static void zzC(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzJ(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzD(Object obj, Object obj2) {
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
        if (list instanceof zzty) {
            zzty zztyVar = (zzty) list;
            i = 0;
            while (i2 < size) {
                i += zztj.zzA(zztyVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zztj.zzA(((Integer) list.get(i2)).intValue());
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
        return size * (zztj.zzz(i << 3) + 4);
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
        return size * (zztj.zzz(i << 3) + 8);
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
        if (list instanceof zzty) {
            zzty zztyVar = (zzty) list;
            i = 0;
            while (i2 < size) {
                i += zztj.zzA(zztyVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zztj.zzA(((Integer) list.get(i2)).intValue());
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
        if (list instanceof zzup) {
            zzup zzupVar = (zzup) list;
            i = 0;
            while (i2 < size) {
                i += zztj.zzA(zzupVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zztj.zzA(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i, Object obj, zzvk zzvkVar) {
        int i2 = i << 3;
        if (obj instanceof zzul) {
            int zzz = zztj.zzz(i2);
            int zza2 = ((zzul) obj).zza();
            return zzz + zztj.zzz(zza2) + zza2;
        }
        return zztj.zzz(i2) + zztj.zzx((zzva) obj, zzvkVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzty) {
            zzty zztyVar = (zzty) list;
            i = 0;
            while (i2 < size) {
                int zze = zztyVar.zze(i2);
                i += zztj.zzz((zze >> 31) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = ((Integer) list.get(i2)).intValue();
                i += zztj.zzz((intValue >> 31) ^ (intValue + intValue));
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
        if (list instanceof zzup) {
            zzup zzupVar = (zzup) list;
            i = 0;
            while (i2 < size) {
                long zze = zzupVar.zze(i2);
                i += zztj.zzA((zze >> 63) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                long longValue = ((Long) list.get(i2)).longValue();
                i += zztj.zzA((longValue >> 63) ^ (longValue + longValue));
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
        if (list instanceof zzty) {
            zzty zztyVar = (zzty) list;
            i = 0;
            while (i2 < size) {
                i += zztj.zzz(zztyVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zztj.zzz(((Integer) list.get(i2)).intValue());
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
        if (list instanceof zzup) {
            zzup zzupVar = (zzup) list;
            i = 0;
            while (i2 < size) {
                i += zztj.zzA(zzupVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zztj.zzA(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static zzvw zzm() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzn(zztm zztmVar, Object obj, Object obj2) {
        if (((zztv) obj2).zzb.zza.isEmpty()) {
            return;
        }
        zztv zztvVar = (zztv) obj;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzo(zzvw zzvwVar, Object obj, Object obj2) {
        zztx zztxVar = (zztx) obj;
        zzvx zzvxVar = zztxVar.zzc;
        zzvx zzvxVar2 = ((zztx) obj2).zzc;
        if (!zzvx.zzc().equals(zzvxVar2)) {
            if (zzvx.zzc().equals(zzvxVar)) {
                zzvxVar = zzvx.zze(zzvxVar, zzvxVar2);
            } else {
                zzvxVar.zzd(zzvxVar2);
            }
        }
        zztxVar.zzc = zzvxVar;
    }

    public static void zzp(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzc(i, list, z);
    }

    public static void zzq(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzg(i, list, z);
    }

    public static void zzr(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzi(i, list, z);
    }

    public static void zzs(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzk(i, list, z);
    }

    public static void zzt(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzm(i, list, z);
    }

    public static void zzu(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzo(i, list, z);
    }

    public static void zzv(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzr(i, list, z);
    }

    public static void zzw(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzt(i, list, z);
    }

    public static void zzx(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzx(i, list, z);
    }

    public static void zzy(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzz(i, list, z);
    }

    public static void zzz(int i, List list, zzwi zzwiVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwiVar.zzB(i, list, z);
    }
}
