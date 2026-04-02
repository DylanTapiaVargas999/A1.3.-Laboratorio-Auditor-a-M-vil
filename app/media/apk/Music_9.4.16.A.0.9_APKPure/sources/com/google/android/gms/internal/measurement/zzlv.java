package com.google.android.gms.internal.measurement;

import com.sonyericsson.music.proxyservice.worker.Task;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlv<T> implements zzmj<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzna.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlr zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzlz zzn;
    private final zzlb zzo;
    private final zzmz<?, ?> zzp;
    private final zzjx<?> zzq;
    private final zzlk zzr;

    private zzlv(int[] iArr, Object[] objArr, int i, int i2, zzlr zzlrVar, boolean z, int[] iArr2, int i3, int i4, zzlz zzlzVar, zzlb zzlbVar, zzmz<?, ?> zzmzVar, zzjx<?> zzjxVar, zzlk zzlkVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzlrVar instanceof zzki;
        this.zzh = zzjxVar != null && zzjxVar.zza(zzlrVar);
        this.zzj = false;
        this.zzk = iArr2;
        this.zzl = i3;
        this.zzm = i4;
        this.zzn = zzlzVar;
        this.zzo = zzlbVar;
        this.zzp = zzmzVar;
        this.zzq = zzjxVar;
        this.zzg = zzlrVar;
        this.zzr = zzlkVar;
    }

    private static <T> double zza(T t, long j) {
        return ((Double) zzna.zze(t, j)).doubleValue();
    }

    private final int zza(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zza(i, 0);
    }

    private final int zza(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zza(byte[] bArr, int i, int i2, zznh zznhVar, Class<?> cls, zziy zziyVar) throws IOException {
        int zzd;
        Object valueOf;
        Object valueOf2;
        Object valueOf3;
        int i3;
        long j;
        switch (zzlu.zza[zznhVar.ordinal()]) {
            case 1:
                zzd = zziv.zzd(bArr, i, zziyVar);
                valueOf = Boolean.valueOf(zziyVar.zzb != 0);
                zziyVar.zzc = valueOf;
                return zzd;
            case 2:
                return zziv.zza(bArr, i, zziyVar);
            case 3:
                valueOf2 = Double.valueOf(zziv.zza(bArr, i));
                zziyVar.zzc = valueOf2;
                return i + 8;
            case 4:
            case 5:
                valueOf3 = Integer.valueOf(zziv.zzc(bArr, i));
                zziyVar.zzc = valueOf3;
                return i + 4;
            case 6:
            case 7:
                valueOf2 = Long.valueOf(zziv.zzd(bArr, i));
                zziyVar.zzc = valueOf2;
                return i + 8;
            case 8:
                valueOf3 = Float.valueOf(zziv.zzb(bArr, i));
                zziyVar.zzc = valueOf3;
                return i + 4;
            case 9:
            case 10:
            case 11:
                zzd = zziv.zzc(bArr, i, zziyVar);
                i3 = zziyVar.zza;
                valueOf = Integer.valueOf(i3);
                zziyVar.zzc = valueOf;
                return zzd;
            case 12:
            case 13:
                zzd = zziv.zzd(bArr, i, zziyVar);
                j = zziyVar.zzb;
                valueOf = Long.valueOf(j);
                zziyVar.zzc = valueOf;
                return zzd;
            case 14:
                return zziv.zza(zzmf.zza().zza((Class) cls), bArr, i, i2, zziyVar);
            case 15:
                zzd = zziv.zzc(bArr, i, zziyVar);
                i3 = zzjl.zza(zziyVar.zza);
                valueOf = Integer.valueOf(i3);
                zziyVar.zzc = valueOf;
                return zzd;
            case 16:
                zzd = zziv.zzd(bArr, i, zziyVar);
                j = zzjl.zza(zziyVar.zzb);
                valueOf = Long.valueOf(j);
                zziyVar.zzc = valueOf;
                return zzd;
            case 17:
                return zziv.zzb(bArr, i, zziyVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0399  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> com.google.android.gms.internal.measurement.zzlv<T> zza(java.lang.Class<T> r32, com.google.android.gms.internal.measurement.zzlp r33, com.google.android.gms.internal.measurement.zzlz r34, com.google.android.gms.internal.measurement.zzlb r35, com.google.android.gms.internal.measurement.zzmz<?, ?> r36, com.google.android.gms.internal.measurement.zzjx<?> r37, com.google.android.gms.internal.measurement.zzlk r38) {
        /*
            Method dump skipped, instructions count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlv.zza(java.lang.Class, com.google.android.gms.internal.measurement.zzlp, com.google.android.gms.internal.measurement.zzlz, com.google.android.gms.internal.measurement.zzlb, com.google.android.gms.internal.measurement.zzmz, com.google.android.gms.internal.measurement.zzjx, com.google.android.gms.internal.measurement.zzlk):com.google.android.gms.internal.measurement.zzlv");
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzkm zzkmVar, UB ub, zzmz<UT, UB> zzmzVar, Object obj) {
        zzli<?, ?> zza2 = this.zzr.zza(zzf(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzkmVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzmzVar.zzc(obj);
                }
                zzji zzc = zziz.zzc(zzlj.zza(zza2, next.getKey(), next.getValue()));
                try {
                    zzlj.zza(zzc.zzb(), zza2, next.getKey(), next.getValue());
                    zzmzVar.zza((zzmz<UT, UB>) ub, i2, zzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i) {
        zzmj zze = zze(i);
        long zzc = zzc(i) & 1048575;
        if (zzc((zzlv<T>) t, i)) {
            Object object = zzb.getObject(t, zzc);
            if (zzg(object)) {
                return object;
            }
            Object zza2 = zze.zza();
            if (object != null) {
                zze.zza(zza2, object);
            }
            return zza2;
        }
        return zze.zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i, int i2) {
        zzmj zze = zze(i2);
        if (zzc((zzlv<T>) t, i, i2)) {
            Object object = zzb.getObject(t, zzc(i2) & 1048575);
            if (zzg(object)) {
                return object;
            }
            Object zza2 = zze.zza();
            if (object != null) {
                zze.zza(zza2, object);
            }
            return zza2;
        }
        return zze.zza();
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzmz<UT, UB> zzmzVar, Object obj2) {
        zzkm zzd;
        int i2 = this.zzc[i];
        Object zze = zzna.zze(obj, zzc(i) & 1048575);
        return (zze == null || (zzd = zzd(i)) == null) ? ub : (UB) zza(i, i2, this.zzr.zze(zze), zzd, (zzkm) ub, (zzmz<UT, zzkm>) zzmzVar, obj2);
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zza(int i, Object obj, zznq zznqVar) throws IOException {
        if (obj instanceof String) {
            zznqVar.zza(i, (String) obj);
        } else {
            zznqVar.zza(i, (zziz) obj);
        }
    }

    private static <UT, UB> void zza(zzmz<UT, UB> zzmzVar, T t, zznq zznqVar) throws IOException {
        zzmzVar.zzb((zzmz<UT, UB>) zzmzVar.zzd(t), zznqVar);
    }

    private final <K, V> void zza(zznq zznqVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zznqVar.zza(i, this.zzr.zza(zzf(i2)), this.zzr.zzd(obj));
        }
    }

    private final void zza(T t, int i, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb((zzlv<T>) t, i, i2);
    }

    private final void zza(Object obj, int i, zzmg zzmgVar) throws IOException {
        long j;
        Object zzp;
        if (zzg(i)) {
            j = i & 1048575;
            zzp = zzmgVar.zzr();
        } else {
            int i2 = i & 1048575;
            if (this.zzi) {
                j = i2;
                zzp = zzmgVar.zzq();
            } else {
                j = i2;
                zzp = zzmgVar.zzp();
            }
        }
        zzna.zza(obj, j, zzp);
    }

    private final void zza(T t, int i, Object obj) {
        zzb.putObject(t, zzc(i) & 1048575, obj);
        zzb((zzlv<T>) t, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i) {
        if (zzc((zzlv<T>) t2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzmj zze = zze(i);
            if (!zzc((zzlv<T>) t, i)) {
                if (zzg(object)) {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(t, zzc, zza2);
                } else {
                    unsafe.putObject(t, zzc, object);
                }
                zzb((zzlv<T>) t, i);
                return;
            }
            Object object2 = unsafe.getObject(t, zzc);
            if (!zzg(object2)) {
                Object zza3 = zze.zza();
                zze.zza(zza3, object2);
                unsafe.putObject(t, zzc, zza3);
                object2 = zza3;
            }
            zze.zza(object2, object);
        }
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzc((zzlv<T>) t, i) : (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzmj zzmjVar) {
        return zzmjVar.zze(zzna.zze(obj, i & 1048575));
    }

    private static <T> float zzb(T t, long j) {
        return ((Float) zzna.zze(t, j)).floatValue();
    }

    private final int zzb(int i) {
        return this.zzc[i + 2];
    }

    private final void zzb(T t, int i) {
        int zzb2 = zzb(i);
        long j = 1048575 & zzb2;
        if (j == 1048575) {
            return;
        }
        zzna.zza((Object) t, j, (1 << (zzb2 >>> 20)) | zzna.zzc(t, j));
    }

    private final void zzb(T t, int i, int i2) {
        zzna.zza((Object) t, zzb(i2) & 1048575, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t, T t2, int i) {
        int i2 = this.zzc[i];
        if (zzc((zzlv<T>) t2, i2, i)) {
            long zzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, zzc);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
            }
            zzmj zze = zze(i);
            if (!zzc((zzlv<T>) t, i2, i)) {
                if (zzg(object)) {
                    Object zza2 = zze.zza();
                    zze.zza(zza2, object);
                    unsafe.putObject(t, zzc, zza2);
                } else {
                    unsafe.putObject(t, zzc, object);
                }
                zzb((zzlv<T>) t, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(t, zzc);
            if (!zzg(object2)) {
                Object zza3 = zze.zza();
                zze.zza(zza3, object2);
                unsafe.putObject(t, zzc, zza3);
                object2 = zza3;
            }
            zze.zza(object2, object);
        }
    }

    private final int zzc(int i) {
        return this.zzc[i + 1];
    }

    private static <T> int zzc(T t, long j) {
        return ((Integer) zzna.zze(t, j)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzmy zzc(Object obj) {
        zzki zzkiVar = (zzki) obj;
        zzmy zzmyVar = zzkiVar.zzb;
        if (zzmyVar == zzmy.zzc()) {
            zzmy zzd = zzmy.zzd();
            zzkiVar.zzb = zzd;
            return zzd;
        }
        return zzmyVar;
    }

    private final boolean zzc(T t, int i) {
        int zzb2 = zzb(i);
        long j = zzb2 & 1048575;
        if (j != 1048575) {
            return (zzna.zzc(t, j) & (1 << (zzb2 >>> 20))) != 0;
        }
        int zzc = zzc(i);
        long j2 = zzc & 1048575;
        switch ((zzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzna.zza(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzna.zzb(t, j2)) != 0;
            case 2:
                return zzna.zzd(t, j2) != 0;
            case 3:
                return zzna.zzd(t, j2) != 0;
            case 4:
                return zzna.zzc(t, j2) != 0;
            case 5:
                return zzna.zzd(t, j2) != 0;
            case 6:
                return zzna.zzc(t, j2) != 0;
            case 7:
                return zzna.zzh(t, j2);
            case 8:
                Object zze = zzna.zze(t, j2);
                if (zze instanceof String) {
                    return !((String) zze).isEmpty();
                } else if (zze instanceof zziz) {
                    return !zziz.zza.equals(zze);
                } else {
                    throw new IllegalArgumentException();
                }
            case 9:
                return zzna.zze(t, j2) != null;
            case 10:
                return !zziz.zza.equals(zzna.zze(t, j2));
            case 11:
                return zzna.zzc(t, j2) != 0;
            case 12:
                return zzna.zzc(t, j2) != 0;
            case 13:
                return zzna.zzc(t, j2) != 0;
            case 14:
                return zzna.zzd(t, j2) != 0;
            case 15:
                return zzna.zzc(t, j2) != 0;
            case 16:
                return zzna.zzd(t, j2) != 0;
            case 17:
                return zzna.zze(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzc(T t, int i, int i2) {
        return zzna.zzc(t, (long) (zzb(i2) & 1048575)) == i;
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzc((zzlv<T>) t, i) == zzc((zzlv<T>) t2, i);
    }

    private static <T> long zzd(T t, long j) {
        return ((Long) zzna.zze(t, j)).longValue();
    }

    private final zzkm zzd(int i) {
        return (zzkm) this.zzd[((i / 3) << 1) + 1];
    }

    private final zzmj zze(int i) {
        int i2 = (i / 3) << 1;
        zzmj zzmjVar = (zzmj) this.zzd[i2];
        if (zzmjVar != null) {
            return zzmjVar;
        }
        zzmj<T> zza2 = zzmf.zza().zza((Class) ((Class) this.zzd[i2 + 1]));
        this.zzd[i2] = zza2;
        return zza2;
    }

    private static <T> boolean zze(T t, long j) {
        return ((Boolean) zzna.zze(t, j)).booleanValue();
    }

    private final Object zzf(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        String valueOf = String.valueOf(obj);
        throw new IllegalArgumentException("Mutating immutable message: " + valueOf);
    }

    private static boolean zzg(int i) {
        return (i & 536870912) != 0;
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzki) {
            return ((zzki) obj).zzcs();
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01da, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e7, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01f4, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0201, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x020e, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x021b, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0229, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0237, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0245, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0253, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0356, code lost:
        if (zza((com.google.android.gms.internal.measurement.zzlv<T>) r18, r11, r14, r16, r5) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0366, code lost:
        if (zza((com.google.android.gms.internal.measurement.zzlv<T>) r18, r11, r14, r16, r5) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03d3, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.zziz) != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03e3, code lost:
        if (zza((com.google.android.gms.internal.measurement.zzlv<T>) r18, r11, r14, r16, r5) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
        if (zzc((com.google.android.gms.internal.measurement.zzlv<T>) r18, r13, r11) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
        r0 = com.google.android.gms.internal.measurement.zzjr.zze(r13, 0L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
        if (zzc((com.google.android.gms.internal.measurement.zzlv<T>) r18, r13, r11) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a3, code lost:
        r1 = com.google.android.gms.internal.measurement.zzjr.zzh(r13, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f8, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.zziz) != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fb, code lost:
        r0 = com.google.android.gms.internal.measurement.zzjr.zzb(r13, (java.lang.String) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0107, code lost:
        if (zzc((com.google.android.gms.internal.measurement.zzlv<T>) r18, r13, r11) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0109, code lost:
        r0 = com.google.android.gms.internal.measurement.zzjr.zzb(r13, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x019b, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x019d, code lost:
        r1 = (com.google.android.gms.internal.measurement.zzjr.zzi(r13) + com.google.android.gms.internal.measurement.zzjr.zzj(r0)) + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b3, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01c0, code lost:
        if (r0 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01cd, code lost:
        if (r0 > 0) goto L86;
     */
    @Override // com.google.android.gms.internal.measurement.zzmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zza(T r18) {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlv.zza(java.lang.Object):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x06f8, code lost:
        if (r15.zzb != 0) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x06fa, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x06fc, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x06fe, code lost:
        r5.zza(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0701, code lost:
        if (r1 >= r13) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0703, code lost:
        r2 = com.google.android.gms.internal.measurement.zziv.zzc(r14, r1, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0709, code lost:
        if (r12 != r15.zza) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x070b, code lost:
        r1 = com.google.android.gms.internal.measurement.zziv.zzd(r14, r2, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0713, code lost:
        if (r15.zzb == 0) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0a50, code lost:
        throw com.google.android.gms.internal.measurement.zzkq.zzi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x0d22, code lost:
        if (r13 == r8) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x0d24, code lost:
        r28.putInt(r15, r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x0d2a, code lost:
        r6 = r11.zzl;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x0d31, code lost:
        if (r6 >= r11.zzm) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x0d33, code lost:
        r3 = (com.google.android.gms.internal.measurement.zzmy) zza((java.lang.Object) r33, r11.zzk[r6], (int) r3, (com.google.android.gms.internal.measurement.zzmz<UT, int>) r11.zzp, (java.lang.Object) r33);
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x0d49, code lost:
        if (r3 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x0d4b, code lost:
        r11.zzp.zzb((java.lang.Object) r15, (T) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x0d52, code lost:
        if (r9 != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x0d54, code lost:
        if (r7 != r36) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x0d5b, code lost:
        throw com.google.android.gms.internal.measurement.zzkq.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0d5c, code lost:
        if (r7 > r36) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:549:0x0d5e, code lost:
        if (r10 != r9) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x0d60, code lost:
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x0d65, code lost:
        throw com.google.android.gms.internal.measurement.zzkq.zzg();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x067c  */
    /* JADX WARN: Type inference failed for: r1v63, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:188:0x058b -> B:189:0x0593). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:197:0x05ab -> B:186:0x0585). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:220:0x0629 -> B:221:0x062d). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x063f -> B:218:0x061e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:242:0x0676 -> B:243:0x067a). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:248:0x068c -> B:238:0x0663). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:279:0x06fc -> B:280:0x06fe). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:285:0x0713 -> B:278:0x06fa). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zza(T r33, byte[] r34, int r35, int r36, int r37, com.google.android.gms.internal.measurement.zziy r38) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlv.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zziy):int");
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final T zza() {
        return (T) this.zzn.zza(this.zzg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05b4 A[Catch: all -> 0x00cb, TryCatch #5 {all -> 0x00cb, blocks: (B:49:0x00c5, B:54:0x00d3, B:180:0x05af, B:182:0x05b4, B:183:0x05b9, B:65:0x00ff, B:66:0x010c, B:68:0x0114, B:69:0x0121, B:70:0x0125, B:71:0x0133, B:72:0x0141, B:73:0x014f, B:75:0x0159, B:78:0x0160, B:79:0x0165, B:80:0x016f, B:81:0x017d, B:82:0x0187, B:83:0x0196, B:84:0x019a, B:85:0x01a9, B:86:0x01b8, B:87:0x01c7, B:88:0x01d6, B:89:0x01e5, B:90:0x01f4, B:91:0x0203, B:92:0x0212, B:94:0x0222, B:98:0x0243, B:95:0x022c, B:97:0x0234, B:99:0x0254, B:100:0x0266, B:101:0x0274, B:102:0x0282, B:103:0x0290), top: B:202:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05e9 A[LOOP:2: B:195:0x05e5->B:197:0x05e9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05bf A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.measurement.zzmg] */
    @Override // com.google.android.gms.internal.measurement.zzmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r18, com.google.android.gms.internal.measurement.zzmg r19, com.google.android.gms.internal.measurement.zzjv r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlv.zza(java.lang.Object, com.google.android.gms.internal.measurement.zzmg, com.google.android.gms.internal.measurement.zzjv):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0b3b  */
    @Override // com.google.android.gms.internal.measurement.zzmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r24, com.google.android.gms.internal.measurement.zznq r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlv.zza(java.lang.Object, com.google.android.gms.internal.measurement.zznq):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzc = zzc(i);
            long j = 1048575 & zzc;
            int i2 = this.zzc[i];
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((zzlv<T>) t2, i)) {
                        zzna.zza(t, j, zzna.zza(t2, j));
                        zzb((zzlv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzc((zzlv<T>) t2, i)) {
                        zzna.zza((Object) t, j, zzna.zzb(t2, j));
                        zzb((zzlv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzd(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 3:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzd(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 4:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzc(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 5:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzd(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 6:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzc(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 7:
                    if (zzc((zzlv<T>) t2, i)) {
                        zzna.zzc(t, j, zzna.zzh(t2, j));
                        zzb((zzlv<T>) t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza(t, j, zzna.zze(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 9:
                case 17:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza(t, j, zzna.zze(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 11:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzc(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 12:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzc(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 13:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzc(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 14:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzd(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 15:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzc(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 16:
                    if (!zzc((zzlv<T>) t2, i)) {
                        break;
                    }
                    zzna.zza((Object) t, j, zzna.zzd(t2, j));
                    zzb((zzlv<T>) t, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case Task.PLAYQUEUE_UPDATED /* 23 */:
                case Task.RELEASE_PLAYER /* 24 */:
                case Task.AUDIO_FOCUS_CHANGED /* 25 */:
                case Task.SHUFFLE_NEXT /* 26 */:
                case Task.ENQUEUE_TRACK /* 27 */:
                case Task.UPDATE_TRACK /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzo.zza(t, t2, j);
                    break;
                case 50:
                    zzml.zza(this.zzr, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (!zzc((zzlv<T>) t2, i2, i)) {
                        break;
                    }
                    zzna.zza(t, j, zzna.zze(t2, j));
                    zzb((zzlv<T>) t, i2, i);
                    break;
                case 60:
                case 68:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzc((zzlv<T>) t2, i2, i)) {
                        break;
                    }
                    zzna.zza(t, j, zzna.zze(t2, j));
                    zzb((zzlv<T>) t, i2, i);
                    break;
            }
        }
        zzml.zza(this.zzp, t, t2);
        if (this.zzh) {
            zzml.zza(this.zzq, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final void zza(T t, byte[] bArr, int i, int i2, zziy zziyVar) throws IOException {
        zza((zzlv<T>) t, bArr, i, i2, 0, zziyVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f2, code lost:
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f4, code lost:
        r7 = r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f8, code lost:
        r2 = (r2 * 53) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0110, code lost:
        if (r3 != null) goto L77;
     */
    @Override // com.google.android.gms.internal.measurement.zzmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(T r9) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlv.zzb(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final boolean zzb(T t, T t2) {
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int zzc = zzc(i);
            long j = zzc & 1048575;
            switch ((zzc & 267386880) >>> 20) {
                case 0:
                    if (zzc(t, t2, i) && Double.doubleToLongBits(zzna.zza(t, j)) == Double.doubleToLongBits(zzna.zza(t2, j))) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzc(t, t2, i) && Float.floatToIntBits(zzna.zzb(t, j)) == Float.floatToIntBits(zzna.zzb(t2, j))) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzc(t, t2, i) && zzna.zzd(t, j) == zzna.zzd(t2, j)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzc(t, t2, i) && zzna.zzd(t, j) == zzna.zzd(t2, j)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzc(t, t2, i) && zzna.zzc(t, j) == zzna.zzc(t2, j)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzc(t, t2, i) && zzna.zzd(t, j) == zzna.zzd(t2, j)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzc(t, t2, i) && zzna.zzc(t, j) == zzna.zzc(t2, j)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzc(t, t2, i) && zzna.zzh(t, j) == zzna.zzh(t2, j)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzc(t, t2, i) && zzml.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzc(t, t2, i) && zzml.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzc(t, t2, i) && zzml.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzc(t, t2, i) && zzna.zzc(t, j) == zzna.zzc(t2, j)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzc(t, t2, i) && zzna.zzc(t, j) == zzna.zzc(t2, j)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzc(t, t2, i) && zzna.zzc(t, j) == zzna.zzc(t2, j)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzc(t, t2, i) && zzna.zzd(t, j) == zzna.zzd(t2, j)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzc(t, t2, i) && zzna.zzc(t, j) == zzna.zzc(t2, j)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzc(t, t2, i) && zzna.zzd(t, j) == zzna.zzd(t2, j)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzc(t, t2, i) && zzml.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                        break;
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case Task.PLAYQUEUE_UPDATED /* 23 */:
                case Task.RELEASE_PLAYER /* 24 */:
                case Task.AUDIO_FOCUS_CHANGED /* 25 */:
                case Task.SHUFFLE_NEXT /* 26 */:
                case Task.ENQUEUE_TRACK /* 27 */:
                case Task.UPDATE_TRACK /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                    if (zzml.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                        break;
                    } else {
                        return false;
                    }
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzb2 = zzb(i) & 1048575;
                    if (zzna.zzc(t, zzb2) == zzna.zzc(t2, zzb2) && zzml.zza(zzna.zze(t, j), zzna.zze(t2, j))) {
                        break;
                    }
                    return false;
            }
        }
        if (this.zzp.zzd(t).equals(this.zzp.zzd(t2))) {
            if (this.zzh) {
                return this.zzq.zza(t).equals(this.zzq.zza(t2));
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzmj
    public final void zzd(T t) {
        int i;
        if (zzg(t)) {
            if (t instanceof zzki) {
                zzki zzkiVar = (zzki) t;
                zzkiVar.zzc(Integer.MAX_VALUE);
                zzkiVar.zza = 0;
                zzkiVar.zzcq();
            }
            int length = this.zzc.length;
            while (i < length) {
                int zzc = zzc(i);
                long j = 1048575 & zzc;
                int i2 = (zzc & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 != 60 && i2 != 68) {
                        switch (i2) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case Task.PLAYQUEUE_UPDATED /* 23 */:
                            case Task.RELEASE_PLAYER /* 24 */:
                            case Task.AUDIO_FOCUS_CHANGED /* 25 */:
                            case Task.SHUFFLE_NEXT /* 26 */:
                            case Task.ENQUEUE_TRACK /* 27 */:
                            case Task.UPDATE_TRACK /* 28 */:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.zzo.zzb(t, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t, j);
                                if (object == null) {
                                    break;
                                } else {
                                    unsafe.putObject(t, j, this.zzr.zzc(object));
                                    break;
                                }
                        }
                    } else {
                        if (!zzc((zzlv<T>) t, this.zzc[i], i)) {
                        }
                        zze(i).zzd(zzb.getObject(t, j));
                    }
                }
                i = zzc((zzlv<T>) t, i) ? 0 : i + 3;
                zze(i).zzd(zzb.getObject(t, j));
            }
            this.zzp.zzf(t);
            if (this.zzh) {
                this.zzq.zzc(t);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzmj] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzmj] */
    @Override // com.google.android.gms.internal.measurement.zzmj
    public final boolean zze(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzl) {
            int i6 = this.zzk[i5];
            int i7 = this.zzc[i6];
            int zzc = zzc(i6);
            int i8 = this.zzc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = zzb.getInt(t, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i3;
                i2 = i4;
            }
            if ((268435456 & zzc) != 0 && !zza((zzlv<T>) t, i6, i, i2, i10)) {
                return false;
            }
            int i11 = (267386880 & zzc) >>> 20;
            if (i11 != 9 && i11 != 17) {
                if (i11 != 27) {
                    if (i11 == 60 || i11 == 68) {
                        if (zzc((zzlv<T>) t, i7, i6) && !zza((Object) t, zzc, zze(i6))) {
                            return false;
                        }
                    } else if (i11 != 49) {
                        if (i11 != 50) {
                            continue;
                        } else {
                            Map<?, ?> zzd = this.zzr.zzd(zzna.zze(t, zzc & 1048575));
                            if (zzd.isEmpty()) {
                                continue;
                            } else if (this.zzr.zza(zzf(i6)).zzc.zzb() == zzno.MESSAGE) {
                                zzmj<T> zzmjVar = 0;
                                for (Object obj : zzd.values()) {
                                    if (zzmjVar == null) {
                                        zzmjVar = zzmf.zza().zza((Class) obj.getClass());
                                    }
                                    boolean zze = zzmjVar.zze(obj);
                                    zzmjVar = zzmjVar;
                                    if (!zze) {
                                        return false;
                                    }
                                }
                                continue;
                            } else {
                                continue;
                            }
                        }
                    }
                }
                List list = (List) zzna.zze(t, zzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    ?? zze2 = zze(i6);
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (!zze2.zze(list.get(i12))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (zza((zzlv<T>) t, i6, i, i2, i10) && !zza((Object) t, zzc, zze(i6))) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return !this.zzh || this.zzq.zza(t).zzg();
    }
}
