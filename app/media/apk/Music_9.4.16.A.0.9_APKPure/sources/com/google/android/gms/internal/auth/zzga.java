package com.google.android.gms.internal.auth;

import com.sonyericsson.music.proxyservice.worker.Task;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzga<T> implements zzgi<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhj.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfx zzg;
    private final int[] zzh;
    private final int zzi;
    private final int zzj;
    private final zzfl zzk;
    private final zzgz zzl;
    private final zzem zzm;
    private final zzgc zzn;
    private final zzfs zzo;

    private zzga(int[] iArr, Object[] objArr, int i, int i2, zzfx zzfxVar, int i3, boolean z, int[] iArr2, int i4, int i5, zzgc zzgcVar, zzfl zzflVar, zzgz zzgzVar, zzem zzemVar, zzfs zzfsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzh = iArr2;
        this.zzi = i4;
        this.zzj = i5;
        this.zzn = zzgcVar;
        this.zzk = zzflVar;
        this.zzl = zzgzVar;
        this.zzm = zzemVar;
        this.zzg = zzfxVar;
        this.zzo = zzfsVar;
    }

    private final void zzA(Object obj, int i, int i2) {
        zzhj.zzn(obj, zzl(i2) & 1048575, i);
    }

    private final void zzB(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzo(i) & 1048575, obj2);
        zzz(obj, i);
    }

    private final void zzC(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzo(i2) & 1048575, obj2);
        zzA(obj, i, i2);
    }

    private final boolean zzD(Object obj, Object obj2, int i) {
        return zzE(obj, i) == zzE(obj2, i);
    }

    private final boolean zzE(Object obj, int i) {
        int zzl = zzl(i);
        long j = zzl & 1048575;
        if (j != 1048575) {
            return (zzhj.zzc(obj, j) & (1 << (zzl >>> 20))) != 0;
        }
        int zzo = zzo(i);
        long j2 = zzo & 1048575;
        switch (zzn(zzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzhj.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhj.zzb(obj, j2)) != 0;
            case 2:
                return zzhj.zzd(obj, j2) != 0;
            case 3:
                return zzhj.zzd(obj, j2) != 0;
            case 4:
                return zzhj.zzc(obj, j2) != 0;
            case 5:
                return zzhj.zzd(obj, j2) != 0;
            case 6:
                return zzhj.zzc(obj, j2) != 0;
            case 7:
                return zzhj.zzt(obj, j2);
            case 8:
                Object zzf = zzhj.zzf(obj, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                } else if (zzf instanceof zzef) {
                    return !zzef.zzb.equals(zzf);
                } else {
                    throw new IllegalArgumentException();
                }
            case 9:
                return zzhj.zzf(obj, j2) != null;
            case 10:
                return !zzef.zzb.equals(zzhj.zzf(obj, j2));
            case 11:
                return zzhj.zzc(obj, j2) != 0;
            case 12:
                return zzhj.zzc(obj, j2) != 0;
            case 13:
                return zzhj.zzc(obj, j2) != 0;
            case 14:
                return zzhj.zzd(obj, j2) != 0;
            case 15:
                return zzhj.zzc(obj, j2) != 0;
            case 16:
                return zzhj.zzd(obj, j2) != 0;
            case 17:
                return zzhj.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzF(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzE(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzG(Object obj, int i, zzgi zzgiVar) {
        return zzgiVar.zzi(zzhj.zzf(obj, i & 1048575));
    }

    private static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzev) {
            return ((zzev) obj).zzm();
        }
        return true;
    }

    private final boolean zzI(Object obj, int i, int i2) {
        return zzhj.zzc(obj, (long) (zzl(i2) & 1048575)) == i;
    }

    static zzha zzc(Object obj) {
        zzev zzevVar = (zzev) obj;
        zzha zzhaVar = zzevVar.zzc;
        if (zzhaVar == zzha.zza()) {
            zzha zzd = zzha.zzd();
            zzevVar.zzc = zzd;
            return zzd;
        }
        return zzhaVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.auth.zzga zzj(java.lang.Class r31, com.google.android.gms.internal.auth.zzfu r32, com.google.android.gms.internal.auth.zzgc r33, com.google.android.gms.internal.auth.zzfl r34, com.google.android.gms.internal.auth.zzgz r35, com.google.android.gms.internal.auth.zzem r36, com.google.android.gms.internal.auth.zzfs r37) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzga.zzj(java.lang.Class, com.google.android.gms.internal.auth.zzfu, com.google.android.gms.internal.auth.zzgc, com.google.android.gms.internal.auth.zzfl, com.google.android.gms.internal.auth.zzgz, com.google.android.gms.internal.auth.zzem, com.google.android.gms.internal.auth.zzfs):com.google.android.gms.internal.auth.zzga");
    }

    private static int zzk(Object obj, long j) {
        return ((Integer) zzhj.zzf(obj, j)).intValue();
    }

    private final int zzl(int i) {
        return this.zzc[i + 2];
    }

    private final int zzm(int i, int i2) {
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

    private static int zzn(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzo(int i) {
        return this.zzc[i + 1];
    }

    private static long zzp(Object obj, long j) {
        return ((Long) zzhj.zzf(obj, j)).longValue();
    }

    private final zzey zzq(int i) {
        int i2 = i / 3;
        return (zzey) this.zzd[i2 + i2 + 1];
    }

    private final zzgi zzr(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgi zzgiVar = (zzgi) this.zzd[i3];
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi zzb2 = zzgf.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzs(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzt(Object obj, int i) {
        zzgi zzr = zzr(i);
        int zzo = zzo(i) & 1048575;
        if (zzE(obj, i)) {
            Object object = zzb.getObject(obj, zzo);
            if (zzH(object)) {
                return object;
            }
            Object zzd = zzr.zzd();
            if (object != null) {
                zzr.zzf(zzd, object);
            }
            return zzd;
        }
        return zzr.zzd();
    }

    private final Object zzu(Object obj, int i, int i2) {
        zzgi zzr = zzr(i2);
        if (zzI(obj, i, i2)) {
            Object object = zzb.getObject(obj, zzo(i2) & 1048575);
            if (zzH(object)) {
                return object;
            }
            Object zzd = zzr.zzd();
            if (object != null) {
                zzr.zzf(zzd, object);
            }
            return zzd;
        }
        return zzr.zzd();
    }

    private static Field zzv(Class cls, String str) {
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

    private static void zzw(Object obj) {
        if (!zzH(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzx(Object obj, Object obj2, int i) {
        if (zzE(obj2, i)) {
            Unsafe unsafe = zzb;
            long zzo = zzo(i) & 1048575;
            Object object = unsafe.getObject(obj2, zzo);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzgi zzr = zzr(i);
            if (!zzE(obj, i)) {
                if (zzH(object)) {
                    Object zzd = zzr.zzd();
                    zzr.zzf(zzd, object);
                    unsafe.putObject(obj, zzo, zzd);
                } else {
                    unsafe.putObject(obj, zzo, object);
                }
                zzz(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzo);
            if (!zzH(object2)) {
                Object zzd2 = zzr.zzd();
                zzr.zzf(zzd2, object2);
                unsafe.putObject(obj, zzo, zzd2);
                object2 = zzd2;
            }
            zzr.zzf(object2, object);
        }
    }

    private final void zzy(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzI(obj2, i2, i)) {
            Unsafe unsafe = zzb;
            long zzo = zzo(i) & 1048575;
            Object object = unsafe.getObject(obj2, zzo);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzgi zzr = zzr(i);
            if (!zzI(obj, i2, i)) {
                if (zzH(object)) {
                    Object zzd = zzr.zzd();
                    zzr.zzf(zzd, object);
                    unsafe.putObject(obj, zzo, zzd);
                } else {
                    unsafe.putObject(obj, zzo, object);
                }
                zzA(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzo);
            if (!zzH(object2)) {
                Object zzd2 = zzr.zzd();
                zzr.zzf(zzd2, object2);
                unsafe.putObject(obj, zzo, zzd2);
                object2 = zzd2;
            }
            zzr.zzf(object2, object);
        }
    }

    private final void zzz(Object obj, int i) {
        int zzl = zzl(i);
        long j = 1048575 & zzl;
        if (j == 1048575) {
            return;
        }
        zzhj.zzn(obj, j, (1 << (zzl >>> 20)) | zzhj.zzc(obj, j));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0108, code lost:
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x010a, code lost:
        r7 = r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x010e, code lost:
        r2 = (r2 * 53) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0126, code lost:
        if (r3 != null) goto L77;
     */
    @Override // com.google.android.gms.internal.auth.zzgi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zza(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzga.zza(java.lang.Object):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x06fd, code lost:
        if (r2 == 0) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x06ff, code lost:
        r13.add(com.google.android.gms.internal.auth.zzef.zzb);
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0705, code lost:
        r13.add(com.google.android.gms.internal.auth.zzef.zzk(r38, r1, r2));
        r1 = r1 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x070d, code lost:
        if (r1 >= r40) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x070f, code lost:
        r2 = com.google.android.gms.internal.auth.zzdu.zzh(r38, r1, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0715, code lost:
        if (r12 != r15.zza) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0717, code lost:
        r1 = com.google.android.gms.internal.auth.zzdu.zzh(r38, r2, r15);
        r2 = r15.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x071d, code lost:
        if (r2 < 0) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0721, code lost:
        if (r2 > (r38.length - r1)) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0723, code lost:
        if (r2 != 0) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x072a, code lost:
        throw com.google.android.gms.internal.auth.zzfb.zzf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x072f, code lost:
        throw com.google.android.gms.internal.auth.zzfb.zzc();
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0730, code lost:
        r9 = r40;
        r7 = r38;
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0880, code lost:
        if (r15.zzb != 0) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0882, code lost:
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0884, code lost:
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0886, code lost:
        r13.zze(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0889, code lost:
        if (r2 >= r5) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x088b, code lost:
        r8 = com.google.android.gms.internal.auth.zzdu.zzh(r7, r2, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0891, code lost:
        if (r1 != r15.zza) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0893, code lost:
        r2 = com.google.android.gms.internal.auth.zzdu.zzk(r7, r8, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x089b, code lost:
        if (r15.zzb == 0) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x0d59, code lost:
        if (r13 == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x0d5b, code lost:
        r19.putInt(r7, r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x0d61, code lost:
        r1 = r0.zzi;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x0d65, code lost:
        if (r1 >= r0.zzj) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x0d67, code lost:
        r2 = r0.zzh[r1];
        r3 = r0.zzc[r2];
        r3 = com.google.android.gms.internal.auth.zzhj.zzf(r7, r0.zzo(r2) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x0d7c, code lost:
        if (r3 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x0d83, code lost:
        if (r0.zzq(r2) != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x0d85, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0d88, code lost:
        r3 = (com.google.android.gms.internal.auth.zzfr) r3;
        r1 = (com.google.android.gms.internal.auth.zzfq) r0.zzs(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x0d90, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x0d93, code lost:
        if (r9 != 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x0d95, code lost:
        if (r8 != r40) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x0d9c, code lost:
        throw com.google.android.gms.internal.auth.zzfb.zzd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x0d9d, code lost:
        if (r8 > r40) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x0d9f, code lost:
        if (r11 != r9) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x0da1, code lost:
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0da6, code lost:
        throw com.google.android.gms.internal.auth.zzfb.zzd();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x027b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:272:0x0705 -> B:273:0x070d). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:280:0x0723 -> B:271:0x06ff). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:307:0x07ab -> B:308:0x07af). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:313:0x07c1 -> B:305:0x07a0). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:328:0x07fd -> B:329:0x0801). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:334:0x0813 -> B:324:0x07ea). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:365:0x0884 -> B:366:0x0886). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:371:0x089b -> B:364:0x0882). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(java.lang.Object r37, byte[] r38, int r39, int r40, int r41, com.google.android.gms.internal.auth.zzdt r42) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzga.zzb(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.auth.zzdt):int");
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final Object zzd() {
        return ((zzev) this.zzg).zzc();
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zze(Object obj) {
        int i;
        if (zzH(obj)) {
            if (obj instanceof zzev) {
                zzev zzevVar = (zzev) obj;
                zzevVar.zzl(Integer.MAX_VALUE);
                zzevVar.zza = 0;
                zzevVar.zzj();
            }
            int length = this.zzc.length;
            while (i < length) {
                int zzo = zzo(i);
                int i2 = 1048575 & zzo;
                int zzn = zzn(zzo);
                long j = i2;
                if (zzn != 9) {
                    if (zzn != 60 && zzn != 68) {
                        switch (zzn) {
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
                                this.zzk.zza(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object == null) {
                                    break;
                                } else {
                                    ((zzfr) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                }
                        }
                    } else {
                        if (!zzI(obj, this.zzc[i], i)) {
                        }
                        zzr(i).zze(zzb.getObject(obj, j));
                    }
                }
                i = zzE(obj, i) ? 0 : i + 3;
                zzr(i).zze(zzb.getObject(obj, j));
            }
            this.zzl.zze(obj);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzf(Object obj, Object obj2) {
        zzw(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzo = zzo(i);
            int i2 = this.zzc[i];
            long j = 1048575 & zzo;
            switch (zzn(zzo)) {
                case 0:
                    if (zzE(obj2, i)) {
                        zzhj.zzl(obj, j, zzhj.zza(obj2, j));
                        zzz(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzE(obj2, i)) {
                        zzhj.zzm(obj, j, zzhj.zzb(obj2, j));
                        zzz(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                    zzz(obj, i);
                    break;
                case 3:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                    zzz(obj, i);
                    break;
                case 4:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                    zzz(obj, i);
                    break;
                case 5:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                    zzz(obj, i);
                    break;
                case 6:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                    zzz(obj, i);
                    break;
                case 7:
                    if (zzE(obj2, i)) {
                        zzhj.zzk(obj, j, zzhj.zzt(obj2, j));
                        zzz(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                    zzz(obj, i);
                    break;
                case 9:
                case 17:
                    zzx(obj, obj2, i);
                    break;
                case 10:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                    zzz(obj, i);
                    break;
                case 11:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                    zzz(obj, i);
                    break;
                case 12:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                    zzz(obj, i);
                    break;
                case 13:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                    zzz(obj, i);
                    break;
                case 14:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                    zzz(obj, i);
                    break;
                case 15:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzn(obj, j, zzhj.zzc(obj2, j));
                    zzz(obj, i);
                    break;
                case 16:
                    if (!zzE(obj2, i)) {
                        break;
                    }
                    zzhj.zzo(obj, j, zzhj.zzd(obj2, j));
                    zzz(obj, i);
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
                    this.zzk.zzb(obj, obj2, j);
                    break;
                case 50:
                    int i3 = zzgk.zza;
                    zzhj.zzp(obj, j, zzfs.zza(zzhj.zzf(obj, j), zzhj.zzf(obj2, j)));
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
                    if (!zzI(obj2, i2, i)) {
                        break;
                    }
                    zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                    zzA(obj, i2, i);
                    break;
                case 60:
                case 68:
                    zzy(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzI(obj2, i2, i)) {
                        break;
                    }
                    zzhj.zzp(obj, j, zzhj.zzf(obj2, j));
                    zzA(obj, i2, i);
                    break;
            }
        }
        zzgk.zzd(this.zzl, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final void zzg(Object obj, byte[] bArr, int i, int i2, zzdt zzdtVar) throws IOException {
        zzb(obj, bArr, i, i2, 0, zzdtVar);
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzh(Object obj, Object obj2) {
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int zzo = zzo(i);
            long j = zzo & 1048575;
            switch (zzn(zzo)) {
                case 0:
                    if (zzD(obj, obj2, i) && Double.doubleToLongBits(zzhj.zza(obj, j)) == Double.doubleToLongBits(zzhj.zza(obj2, j))) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzD(obj, obj2, i) && Float.floatToIntBits(zzhj.zzb(obj, j)) == Float.floatToIntBits(zzhj.zzb(obj2, j))) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzD(obj, obj2, i) && zzhj.zzd(obj, j) == zzhj.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzD(obj, obj2, i) && zzhj.zzd(obj, j) == zzhj.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzD(obj, obj2, i) && zzhj.zzc(obj, j) == zzhj.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzD(obj, obj2, i) && zzhj.zzd(obj, j) == zzhj.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzD(obj, obj2, i) && zzhj.zzc(obj, j) == zzhj.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzD(obj, obj2, i) && zzhj.zzt(obj, j) == zzhj.zzt(obj2, j)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzD(obj, obj2, i) && zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzD(obj, obj2, i) && zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzD(obj, obj2, i) && zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzD(obj, obj2, i) && zzhj.zzc(obj, j) == zzhj.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzD(obj, obj2, i) && zzhj.zzc(obj, j) == zzhj.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzD(obj, obj2, i) && zzhj.zzc(obj, j) == zzhj.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzD(obj, obj2, i) && zzhj.zzd(obj, j) == zzhj.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzD(obj, obj2, i) && zzhj.zzc(obj, j) == zzhj.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzD(obj, obj2, i) && zzhj.zzd(obj, j) == zzhj.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzD(obj, obj2, i) && zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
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
                    if (zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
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
                    long zzl = zzl(i) & 1048575;
                    if (zzhj.zzc(obj, zzl) == zzhj.zzc(obj2, zzl) && zzgk.zzf(zzhj.zzf(obj, j), zzhj.zzf(obj2, j))) {
                        break;
                    }
                    return false;
            }
        }
        return this.zzl.zzb(obj).equals(this.zzl.zzb(obj2));
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final boolean zzi(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.zzi) {
            int i6 = this.zzh[i4];
            int i7 = this.zzc[i6];
            int zzo = zzo(i6);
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
            if ((268435456 & zzo) != 0 && !zzF(obj, i6, i, i2, i10)) {
                return false;
            }
            int zzn = zzn(zzo);
            if (zzn != 9 && zzn != 17) {
                if (zzn != 27) {
                    if (zzn == 60 || zzn == 68) {
                        if (zzI(obj, i7, i6) && !zzG(obj, zzo, zzr(i6))) {
                            return false;
                        }
                    } else if (zzn != 49) {
                        if (zzn == 50 && !((zzfr) zzhj.zzf(obj, zzo & 1048575)).isEmpty()) {
                            zzfq zzfqVar = (zzfq) zzs(i6);
                            throw null;
                        }
                    }
                }
                List list = (List) zzhj.zzf(obj, zzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgi zzr = zzr(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzr.zzi(list.get(i11))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (zzF(obj, i6, i, i2, i10) && !zzG(obj, zzo, zzr(i6))) {
                return false;
            }
            i4++;
            i5 = i;
            i3 = i2;
        }
        return true;
    }
}
