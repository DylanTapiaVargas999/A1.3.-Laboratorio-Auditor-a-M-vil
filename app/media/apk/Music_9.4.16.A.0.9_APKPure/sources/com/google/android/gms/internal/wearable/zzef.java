package com.google.android.gms.internal.wearable;

import java.io.IOException;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzef {
    public static final /* synthetic */ int zza = 0;
    private static final zzep zzb;

    static {
        int i = zzea.zza;
        zzb = new zzer();
    }

    public static void zzA(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzC(i, list, z);
    }

    public static void zzB(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzE(i, list, z);
    }

    public static void zzC(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzJ(i, list, z);
    }

    public static void zzD(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzL(i, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzE(Object obj, Object obj2) {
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
        if (list instanceof zzcp) {
            zzcp zzcpVar = (zzcp) list;
            i = 0;
            while (i2 < size) {
                i += zzbw.zzA(zzcpVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzbw.zzA(((Integer) list.get(i2)).intValue());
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
        return size * (zzbw.zzz(i << 3) + 4);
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
        return size * (zzbw.zzz(i << 3) + 8);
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
        if (list instanceof zzcp) {
            zzcp zzcpVar = (zzcp) list;
            i = 0;
            while (i2 < size) {
                i += zzbw.zzA(zzcpVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzbw.zzA(((Integer) list.get(i2)).intValue());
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
        if (list instanceof zzdh) {
            zzdh zzdhVar = (zzdh) list;
            i = 0;
            while (i2 < size) {
                i += zzbw.zzA(zzdhVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzbw.zzA(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i, Object obj, zzed zzedVar) {
        int i2 = i << 3;
        if (obj instanceof zzdd) {
            int zzz = zzbw.zzz(i2);
            int zza2 = ((zzdd) obj).zza();
            return zzz + zzbw.zzz(zza2) + zza2;
        }
        return zzbw.zzz(i2) + zzbw.zzx((zzds) obj, zzedVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzcp) {
            zzcp zzcpVar = (zzcp) list;
            i = 0;
            while (i2 < size) {
                int zze = zzcpVar.zze(i2);
                i += zzbw.zzz((zze >> 31) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = ((Integer) list.get(i2)).intValue();
                i += zzbw.zzz((intValue >> 31) ^ (intValue + intValue));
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
        if (list instanceof zzdh) {
            zzdh zzdhVar = (zzdh) list;
            i = 0;
            while (i2 < size) {
                long zze = zzdhVar.zze(i2);
                i += zzbw.zzA((zze >> 63) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                long longValue = ((Long) list.get(i2)).longValue();
                i += zzbw.zzA((longValue >> 63) ^ (longValue + longValue));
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
        if (list instanceof zzcp) {
            zzcp zzcpVar = (zzcp) list;
            i = 0;
            while (i2 < size) {
                i += zzbw.zzz(zzcpVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzbw.zzz(((Integer) list.get(i2)).intValue());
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
        if (list instanceof zzdh) {
            zzdh zzdhVar = (zzdh) list;
            i = 0;
            while (i2 < size) {
                i += zzbw.zzA(zzdhVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzbw.zzA(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    public static zzep zzm() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r5 = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object zzn(java.lang.Object r2, int r3, int r4, java.lang.Object r5, com.google.android.gms.internal.wearable.zzep r6) {
        /*
            if (r5 != 0) goto L12
            com.google.android.gms.internal.wearable.zzco r2 = (com.google.android.gms.internal.wearable.zzco) r2
            com.google.android.gms.internal.wearable.zzeq r5 = r2.zzc
            com.google.android.gms.internal.wearable.zzeq r6 = com.google.android.gms.internal.wearable.zzeq.zzc()
            if (r5 != r6) goto L12
            com.google.android.gms.internal.wearable.zzeq r5 = com.google.android.gms.internal.wearable.zzeq.zzf()
            r2.zzc = r5
        L12:
            long r0 = (long) r4
            int r2 = r3 << 3
            r3 = r5
            com.google.android.gms.internal.wearable.zzeq r3 = (com.google.android.gms.internal.wearable.zzeq) r3
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            r3.zzj(r2, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wearable.zzef.zzn(java.lang.Object, int, int, java.lang.Object, com.google.android.gms.internal.wearable.zzep):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzo(zzcc zzccVar, Object obj, Object obj2) {
        if (((zzcl) obj2).zzb.zza.isEmpty()) {
            return;
        }
        zzcl zzclVar = (zzcl) obj;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzp(zzep zzepVar, Object obj, Object obj2) {
        zzco zzcoVar = (zzco) obj;
        zzeq zzeqVar = zzcoVar.zzc;
        zzeq zzeqVar2 = ((zzco) obj2).zzc;
        if (!zzeq.zzc().equals(zzeqVar2)) {
            if (zzeq.zzc().equals(zzeqVar)) {
                zzeqVar = zzeq.zze(zzeqVar, zzeqVar2);
            } else {
                zzeqVar.zzd(zzeqVar2);
            }
        }
        zzcoVar.zzc = zzeqVar;
    }

    public static void zzq(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzc(i, list, z);
    }

    public static void zzr(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzg(i, list, z);
    }

    public static void zzs(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzj(i, list, z);
    }

    public static void zzt(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzl(i, list, z);
    }

    public static void zzu(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzn(i, list, z);
    }

    public static void zzv(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzp(i, list, z);
    }

    public static void zzw(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzs(i, list, z);
    }

    public static void zzx(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzu(i, list, z);
    }

    public static void zzy(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzy(i, list, z);
    }

    public static void zzz(int i, List list, zzfc zzfcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfcVar.zzA(i, list, z);
    }
}
