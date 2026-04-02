package com.google.android.gms.internal.wearable;

import com.sonyericsson.music.proxyservice.worker.Task;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzdv<T> implements zzed<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzew.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzds zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzep zzl;
    private final zzcc zzm;

    private zzdv(int[] iArr, Object[] objArr, int i, int i2, zzds zzdsVar, boolean z, int[] iArr2, int i3, int i4, zzdx zzdxVar, zzdf zzdfVar, zzep zzepVar, zzcc zzccVar, zzdn zzdnVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzccVar != null && (zzdsVar instanceof zzcl)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzepVar;
        this.zzm = zzccVar;
        this.zzg = zzdsVar;
    }

    private static void zzA(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        if (zzI(obj2, i)) {
            Unsafe unsafe = zzb;
            long zzs = zzs(i) & 1048575;
            Object object = unsafe.getObject(obj2, zzs);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzed zzv = zzv(i);
            if (!zzI(obj, i)) {
                if (zzL(object)) {
                    Object zze = zzv.zze();
                    zzv.zzg(zze, object);
                    unsafe.putObject(obj, zzs, zze);
                } else {
                    unsafe.putObject(obj, zzs, object);
                }
                zzD(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzs);
            if (!zzL(object2)) {
                Object zze2 = zzv.zze();
                zzv.zzg(zze2, object2);
                unsafe.putObject(obj, zzs, zze2);
                object2 = zze2;
            }
            zzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzM(obj2, i2, i)) {
            Unsafe unsafe = zzb;
            long zzs = zzs(i) & 1048575;
            Object object = unsafe.getObject(obj2, zzs);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzed zzv = zzv(i);
            if (!zzM(obj, i2, i)) {
                if (zzL(object)) {
                    Object zze = zzv.zze();
                    zzv.zzg(zze, object);
                    unsafe.putObject(obj, zzs, zze);
                } else {
                    unsafe.putObject(obj, zzs, object);
                }
                zzE(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzs);
            if (!zzL(object2)) {
                Object zze2 = zzv.zze();
                zzv.zzg(zze2, object2);
                unsafe.putObject(obj, zzs, zze2);
                object2 = zze2;
            }
            zzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i) {
        int zzp = zzp(i);
        long j = 1048575 & zzp;
        if (j == 1048575) {
            return;
        }
        zzew.zzq(obj, j, (1 << (zzp >>> 20)) | zzew.zzc(obj, j));
    }

    private final void zzE(Object obj, int i, int i2) {
        zzew.zzq(obj, zzp(i2) & 1048575, i);
    }

    private final void zzF(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzs(i) & 1048575, obj2);
        zzD(obj, i);
    }

    private final void zzG(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzs(i2) & 1048575, obj2);
        zzE(obj, i, i2);
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzI(obj, i) == zzI(obj2, i);
    }

    private final boolean zzI(Object obj, int i) {
        int zzp = zzp(i);
        long j = zzp & 1048575;
        if (j != 1048575) {
            return (zzew.zzc(obj, j) & (1 << (zzp >>> 20))) != 0;
        }
        int zzs = zzs(i);
        long j2 = zzs & 1048575;
        switch (zzr(zzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzew.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzew.zzb(obj, j2)) != 0;
            case 2:
                return zzew.zzd(obj, j2) != 0;
            case 3:
                return zzew.zzd(obj, j2) != 0;
            case 4:
                return zzew.zzc(obj, j2) != 0;
            case 5:
                return zzew.zzd(obj, j2) != 0;
            case 6:
                return zzew.zzc(obj, j2) != 0;
            case 7:
                return zzew.zzw(obj, j2);
            case 8:
                Object zzf = zzew.zzf(obj, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                } else if (zzf instanceof zzbp) {
                    return !zzbp.zzb.equals(zzf);
                } else {
                    throw new IllegalArgumentException();
                }
            case 9:
                return zzew.zzf(obj, j2) != null;
            case 10:
                return !zzbp.zzb.equals(zzew.zzf(obj, j2));
            case 11:
                return zzew.zzc(obj, j2) != 0;
            case 12:
                return zzew.zzc(obj, j2) != 0;
            case 13:
                return zzew.zzc(obj, j2) != 0;
            case 14:
                return zzew.zzd(obj, j2) != 0;
            case 15:
                return zzew.zzc(obj, j2) != 0;
            case 16:
                return zzew.zzd(obj, j2) != 0;
            case 17:
                return zzew.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzJ(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzI(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzK(Object obj, int i, zzed zzedVar) {
        return zzedVar.zzk(zzew.zzf(obj, i & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzco) {
            return ((zzco) obj).zzad();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzew.zzc(obj, (long) (zzp(i2) & 1048575)) == i;
    }

    private static boolean zzN(Object obj, long j) {
        return ((Boolean) zzew.zzf(obj, j)).booleanValue();
    }

    private static final void zzO(int i, Object obj, zzfc zzfcVar) throws IOException {
        if (obj instanceof String) {
            zzfcVar.zzG(i, (String) obj);
        } else {
            zzfcVar.zzd(i, (zzbp) obj);
        }
    }

    static zzeq zzd(Object obj) {
        zzco zzcoVar = (zzco) obj;
        zzeq zzeqVar = zzcoVar.zzc;
        if (zzeqVar == zzeq.zzc()) {
            zzeq zzf = zzeq.zzf();
            zzcoVar.zzc = zzf;
            return zzf;
        }
        return zzeqVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x039f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.wearable.zzdv zzl(java.lang.Class r34, com.google.android.gms.internal.wearable.zzdp r35, com.google.android.gms.internal.wearable.zzdx r36, com.google.android.gms.internal.wearable.zzdf r37, com.google.android.gms.internal.wearable.zzep r38, com.google.android.gms.internal.wearable.zzcc r39, com.google.android.gms.internal.wearable.zzdn r40) {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wearable.zzdv.zzl(java.lang.Class, com.google.android.gms.internal.wearable.zzdp, com.google.android.gms.internal.wearable.zzdx, com.google.android.gms.internal.wearable.zzdf, com.google.android.gms.internal.wearable.zzep, com.google.android.gms.internal.wearable.zzcc, com.google.android.gms.internal.wearable.zzdn):com.google.android.gms.internal.wearable.zzdv");
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zzew.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zzew.zzf(obj, j)).floatValue();
    }

    private static int zzo(Object obj, long j) {
        return ((Integer) zzew.zzf(obj, j)).intValue();
    }

    private final int zzp(int i) {
        return this.zzc[i + 2];
    }

    private final int zzq(int i, int i2) {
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

    private static int zzr(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzs(int i) {
        return this.zzc[i + 1];
    }

    private static long zzt(Object obj, long j) {
        return ((Long) zzew.zzf(obj, j)).longValue();
    }

    private final zzcr zzu(int i) {
        int i2 = i / 3;
        return (zzcr) this.zzd[i2 + i2 + 1];
    }

    private final zzed zzv(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzed zzedVar = (zzed) objArr[i3];
        if (zzedVar != null) {
            return zzedVar;
        }
        zzed zzb2 = zzea.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzw(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzx(Object obj, int i) {
        zzed zzv = zzv(i);
        int zzs = zzs(i) & 1048575;
        if (zzI(obj, i)) {
            Object object = zzb.getObject(obj, zzs);
            if (zzL(object)) {
                return object;
            }
            Object zze = zzv.zze();
            if (object != null) {
                zzv.zzg(zze, object);
            }
            return zze;
        }
        return zzv.zze();
    }

    private final Object zzy(Object obj, int i, int i2) {
        zzed zzv = zzv(i2);
        if (zzM(obj, i, i2)) {
            Object object = zzb.getObject(obj, zzs(i2) & 1048575);
            if (zzL(object)) {
                return object;
            }
            Object zze = zzv.zze();
            if (object != null) {
                zzv.zzg(zze, object);
            }
            return zze;
        }
        return zzv.zze();
    }

    private static Field zzz(Class cls, String str) {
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

    /* JADX WARN: Code restructure failed: missing block: B:249:0x0535, code lost:
        if ((r1 instanceof com.google.android.gms.internal.wearable.zzbp) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0128, code lost:
        if ((r1 instanceof com.google.android.gms.internal.wearable.zzbp) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012b, code lost:
        r0 = com.google.android.gms.internal.wearable.zzbw.zzz(r0);
        r1 = com.google.android.gms.internal.wearable.zzbw.zzy((java.lang.String) r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v144, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v215, types: [int] */
    /* JADX WARN: Type inference failed for: r0v74, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v77, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v79, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50, types: [int] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [int] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v45, types: [int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [int] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38, types: [int] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.wearable.zzed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zza(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 1726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wearable.zzdv.zza(java.lang.Object):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f1, code lost:
        if (r2 != null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f3, code lost:
        r6 = r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f7, code lost:
        r1 = r1 + r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x010f, code lost:
        if (r2 != null) goto L76;
     */
    @Override // com.google.android.gms.internal.wearable.zzed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wearable.zzdv.zzb(java.lang.Object):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x06e0, code lost:
        if (r3 == 0) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x06e2, code lost:
        r12.add(com.google.android.gms.internal.wearable.zzbp.zzb);
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x06e8, code lost:
        r12.add(com.google.android.gms.internal.wearable.zzbp.zzk(r14, r2, r3));
        r2 = r2 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x06f0, code lost:
        if (r2 >= r10) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x06f2, code lost:
        r3 = com.google.android.gms.internal.wearable.zzbf.zzh(r14, r2, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x06f8, code lost:
        if (r15 != r13.zza) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x06fa, code lost:
        r2 = com.google.android.gms.internal.wearable.zzbf.zzh(r14, r3, r13);
        r3 = r13.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0700, code lost:
        if (r3 < 0) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0704, code lost:
        if (r3 > (r14.length - r2)) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0706, code lost:
        if (r3 != 0) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x070e, code lost:
        throw new com.google.android.gms.internal.wearable.zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0716, code lost:
        throw new com.google.android.gms.internal.wearable.zzcx("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0717, code lost:
        r8 = r35;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0893, code lost:
        if (r0.zzb != 0) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0895, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0897, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0899, code lost:
        r1.zze(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x089c, code lost:
        if (r2 >= r3) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x089e, code lost:
        r5 = com.google.android.gms.internal.wearable.zzbf.zzh(r14, r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x08a4, code lost:
        if (r15 != r0.zza) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x08a6, code lost:
        r2 = com.google.android.gms.internal.wearable.zzbf.zzk(r14, r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x08ae, code lost:
        if (r0.zzb == 0) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x0e85, code lost:
        if (r13 == r15) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x0e87, code lost:
        r33.putInt(r10, r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x0e8d, code lost:
        r0 = r7.zzj;
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x0e91, code lost:
        if (r0 >= r7.zzk) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x0e93, code lost:
        r1 = r7.zzi;
        r2 = r7.zzc;
        r1 = r1[r0];
        r2 = r2[r1];
        r2 = com.google.android.gms.internal.wearable.zzew.zzf(r10, r7.zzs(r1) & r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x0ea5, code lost:
        if (r2 != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x0eac, code lost:
        if (r7.zzu(r1) != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x0eae, code lost:
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:601:0x0eb1, code lost:
        r2 = (com.google.android.gms.internal.wearable.zzdm) r2;
        r0 = (com.google.android.gms.internal.wearable.zzdl) r7.zzw(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:602:0x0eb9, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x0ebe, code lost:
        if (r9 != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x0ec0, code lost:
        if (r8 != r39) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x0ec8, code lost:
        throw new com.google.android.gms.internal.wearable.zzcx("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x0ec9, code lost:
        if (r8 > r39) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x0ecb, code lost:
        if (r11 != r9) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x0ecd, code lost:
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x0ed3, code lost:
        throw new com.google.android.gms.internal.wearable.zzcx("Failed to parse the message.");
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0e29  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x027c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:273:0x06e8 -> B:274:0x06f0). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:281:0x0706 -> B:272:0x06e2). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:308:0x079e -> B:309:0x07a2). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:314:0x07b4 -> B:306:0x0793). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:329:0x07f3 -> B:330:0x07f5). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:335:0x0807 -> B:325:0x07db). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:368:0x0897 -> B:369:0x0899). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:374:0x08ae -> B:367:0x0895). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzc(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.wearable.zzbe r41) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wearable.zzdv.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.wearable.zzbe):int");
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final Object zze() {
        return ((zzco) this.zzg).zzP();
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final void zzf(Object obj) {
        int i;
        if (zzL(obj)) {
            if (obj instanceof zzco) {
                zzco zzcoVar = (zzco) obj;
                zzcoVar.zzab(Integer.MAX_VALUE);
                zzcoVar.zza = 0;
                zzcoVar.zzZ();
            }
            int[] iArr = this.zzc;
            while (i < iArr.length) {
                int zzs = zzs(i);
                int i2 = 1048575 & zzs;
                int zzr = zzr(zzs);
                long j = i2;
                if (zzr != 9) {
                    if (zzr != 60 && zzr != 68) {
                        switch (zzr) {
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
                                ((zzcu) zzew.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object == null) {
                                    break;
                                } else {
                                    ((zzdm) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                }
                        }
                    } else {
                        if (!zzM(obj, this.zzc[i], i)) {
                        }
                        zzv(i).zzf(zzb.getObject(obj, j));
                    }
                }
                i = zzI(obj, i) ? 0 : i + 3;
                zzv(i).zzf(zzb.getObject(obj, j));
            }
            this.zzl.zza(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzs = zzs(i);
            int i2 = 1048575 & zzs;
            int[] iArr = this.zzc;
            int zzr = zzr(zzs);
            int i3 = iArr[i];
            long j = i2;
            switch (zzr) {
                case 0:
                    if (zzI(obj2, i)) {
                        zzew.zzo(obj, j, zzew.zza(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzI(obj2, i)) {
                        zzew.zzp(obj, j, zzew.zzb(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzr(obj, j, zzew.zzd(obj2, j));
                    zzD(obj, i);
                    break;
                case 3:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzr(obj, j, zzew.zzd(obj2, j));
                    zzD(obj, i);
                    break;
                case 4:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzq(obj, j, zzew.zzc(obj2, j));
                    zzD(obj, i);
                    break;
                case 5:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzr(obj, j, zzew.zzd(obj2, j));
                    zzD(obj, i);
                    break;
                case 6:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzq(obj, j, zzew.zzc(obj2, j));
                    zzD(obj, i);
                    break;
                case 7:
                    if (zzI(obj2, i)) {
                        zzew.zzm(obj, j, zzew.zzw(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzs(obj, j, zzew.zzf(obj2, j));
                    zzD(obj, i);
                    break;
                case 9:
                case 17:
                    zzB(obj, obj2, i);
                    break;
                case 10:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzs(obj, j, zzew.zzf(obj2, j));
                    zzD(obj, i);
                    break;
                case 11:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzq(obj, j, zzew.zzc(obj2, j));
                    zzD(obj, i);
                    break;
                case 12:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzq(obj, j, zzew.zzc(obj2, j));
                    zzD(obj, i);
                    break;
                case 13:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzq(obj, j, zzew.zzc(obj2, j));
                    zzD(obj, i);
                    break;
                case 14:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzr(obj, j, zzew.zzd(obj2, j));
                    zzD(obj, i);
                    break;
                case 15:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzq(obj, j, zzew.zzc(obj2, j));
                    zzD(obj, i);
                    break;
                case 16:
                    if (!zzI(obj2, i)) {
                        break;
                    }
                    zzew.zzr(obj, j, zzew.zzd(obj2, j));
                    zzD(obj, i);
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
                    zzcu zzcuVar = (zzcu) zzew.zzf(obj, j);
                    zzcu zzcuVar2 = (zzcu) zzew.zzf(obj2, j);
                    int size = zzcuVar.size();
                    int size2 = zzcuVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzcuVar.zzc()) {
                            zzcuVar = zzcuVar.zzd(size2 + size);
                        }
                        zzcuVar.addAll(zzcuVar2);
                    }
                    if (size > 0) {
                        zzcuVar2 = zzcuVar;
                    }
                    zzew.zzs(obj, j, zzcuVar2);
                    break;
                case 50:
                    int i4 = zzef.zza;
                    zzew.zzs(obj, j, zzdn.zza(zzew.zzf(obj, j), zzew.zzf(obj2, j)));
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
                    if (!zzM(obj2, i3, i)) {
                        break;
                    }
                    zzew.zzs(obj, j, zzew.zzf(obj2, j));
                    zzE(obj, i3, i);
                    break;
                case 60:
                case 68:
                    zzC(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzM(obj2, i3, i)) {
                        break;
                    }
                    zzew.zzs(obj, j, zzew.zzf(obj2, j));
                    zzE(obj, i3, i);
                    break;
            }
        }
        zzef.zzp(this.zzl, obj, obj2);
        if (this.zzh) {
            zzef.zzo(this.zzm, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzbe zzbeVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzbeVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05c0  */
    @Override // com.google.android.gms.internal.wearable.zzed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzi(java.lang.Object r20, com.google.android.gms.internal.wearable.zzfc r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wearable.zzdv.zzi(java.lang.Object, com.google.android.gms.internal.wearable.zzfc):void");
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final boolean zzj(Object obj, Object obj2) {
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzs = zzs(i);
            long j = zzs & 1048575;
            switch (zzr(zzs)) {
                case 0:
                    if (zzH(obj, obj2, i) && Double.doubleToLongBits(zzew.zza(obj, j)) == Double.doubleToLongBits(zzew.zza(obj2, j))) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzH(obj, obj2, i) && Float.floatToIntBits(zzew.zzb(obj, j)) == Float.floatToIntBits(zzew.zzb(obj2, j))) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzH(obj, obj2, i) && zzew.zzd(obj, j) == zzew.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzH(obj, obj2, i) && zzew.zzd(obj, j) == zzew.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzH(obj, obj2, i) && zzew.zzc(obj, j) == zzew.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzH(obj, obj2, i) && zzew.zzd(obj, j) == zzew.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzH(obj, obj2, i) && zzew.zzc(obj, j) == zzew.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzH(obj, obj2, i) && zzew.zzw(obj, j) == zzew.zzw(obj2, j)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzH(obj, obj2, i) && zzef.zzE(zzew.zzf(obj, j), zzew.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzH(obj, obj2, i) && zzef.zzE(zzew.zzf(obj, j), zzew.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzH(obj, obj2, i) && zzef.zzE(zzew.zzf(obj, j), zzew.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzH(obj, obj2, i) && zzew.zzc(obj, j) == zzew.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzH(obj, obj2, i) && zzew.zzc(obj, j) == zzew.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzH(obj, obj2, i) && zzew.zzc(obj, j) == zzew.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzH(obj, obj2, i) && zzew.zzd(obj, j) == zzew.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzH(obj, obj2, i) && zzew.zzc(obj, j) == zzew.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzH(obj, obj2, i) && zzew.zzd(obj, j) == zzew.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzH(obj, obj2, i) && zzef.zzE(zzew.zzf(obj, j), zzew.zzf(obj2, j))) {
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
                    if (zzef.zzE(zzew.zzf(obj, j), zzew.zzf(obj2, j))) {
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
                    long zzp = zzp(i) & 1048575;
                    if (zzew.zzc(obj, zzp) == zzew.zzc(obj2, zzp) && zzef.zzE(zzew.zzf(obj, j), zzew.zzf(obj2, j))) {
                        break;
                    }
                    return false;
            }
        }
        if (((zzco) obj).zzc.equals(((zzco) obj2).zzc)) {
            if (this.zzh) {
                return ((zzcl) obj).zzb.equals(((zzcl) obj2).zzb);
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i6 = iArr[i4];
            int i7 = iArr2[i6];
            int zzs = zzs(i6);
            int i8 = this.zzc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i3 = zzb.getInt(obj, i9);
                }
                i2 = i3;
                i = i9;
            } else {
                i = i5;
                i2 = i3;
            }
            if ((268435456 & zzs) != 0 && !zzJ(obj, i6, i, i2, i10)) {
                return false;
            }
            int zzr = zzr(zzs);
            if (zzr != 9 && zzr != 17) {
                if (zzr != 27) {
                    if (zzr == 60 || zzr == 68) {
                        if (zzM(obj, i7, i6) && !zzK(obj, zzs, zzv(i6))) {
                            return false;
                        }
                    } else if (zzr != 49) {
                        if (zzr == 50 && !((zzdm) zzew.zzf(obj, zzs & 1048575)).isEmpty()) {
                            zzdl zzdlVar = (zzdl) zzw(i6);
                            throw null;
                        }
                    }
                }
                List list = (List) zzew.zzf(obj, zzs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzed zzv = zzv(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzv.zzk(list.get(i11))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (zzJ(obj, i6, i, i2, i10) && !zzK(obj, zzs, zzv(i6))) {
                return false;
            }
            i4++;
            i5 = i;
            i3 = i2;
        }
        return !this.zzh || ((zzcl) obj).zzb.zzh();
    }
}
