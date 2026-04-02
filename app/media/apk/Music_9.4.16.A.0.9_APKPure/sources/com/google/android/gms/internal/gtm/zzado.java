package com.google.android.gms.internal.gtm;

import com.sonyericsson.music.proxyservice.worker.Task;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzado<T> implements zzadx<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzaet.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzadl zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzaem zzm;
    private final zzabr zzn;

    private zzado(int[] iArr, Object[] objArr, int i, int i2, zzadl zzadlVar, boolean z, int[] iArr2, int i3, int i4, zzadr zzadrVar, zzacy zzacyVar, zzaem zzaemVar, zzabr zzabrVar, zzadg zzadgVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzadlVar instanceof zzacf;
        boolean z2 = false;
        if (zzabrVar != null && (zzadlVar instanceof zzacc)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzm = zzaemVar;
        this.zzn = zzabrVar;
        this.zzg = zzadlVar;
    }

    private final Object zzA(Object obj, int i) {
        zzadx zzx = zzx(i);
        int zzu = zzu(i) & 1048575;
        if (zzN(obj, i)) {
            Object object = zzb.getObject(obj, zzu);
            if (zzQ(object)) {
                return object;
            }
            Object zze = zzx.zze();
            if (object != null) {
                zzx.zzg(zze, object);
            }
            return zze;
        }
        return zzx.zze();
    }

    private final Object zzB(Object obj, int i, int i2) {
        zzadx zzx = zzx(i2);
        if (zzR(obj, i, i2)) {
            Object object = zzb.getObject(obj, zzu(i2) & 1048575);
            if (zzQ(object)) {
                return object;
            }
            Object zze = zzx.zze();
            if (object != null) {
                zzx.zzg(zze, object);
            }
            return zze;
        }
        return zzx.zze();
    }

    private static Field zzC(Class cls, String str) {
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

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i) {
        if (zzN(obj2, i)) {
            Unsafe unsafe = zzb;
            long zzu = zzu(i) & 1048575;
            Object object = unsafe.getObject(obj2, zzu);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzadx zzx = zzx(i);
            if (!zzN(obj, i)) {
                if (zzQ(object)) {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, zzu, zze);
                } else {
                    unsafe.putObject(obj, zzu, object);
                }
                zzH(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzu);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, zzu, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzR(obj2, i2, i)) {
            Unsafe unsafe = zzb;
            long zzu = zzu(i) & 1048575;
            Object object = unsafe.getObject(obj2, zzu);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzadx zzx = zzx(i);
            if (!zzR(obj, i2, i)) {
                if (zzQ(object)) {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, zzu, zze);
                } else {
                    unsafe.putObject(obj, zzu, object);
                }
                zzI(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzu);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, zzu, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i, zzadw zzadwVar) throws IOException {
        zzaet.zzs(obj, i & 1048575, zzM(i) ? zzadwVar.zzu() : this.zzi ? zzadwVar.zzt() : zzadwVar.zzp());
    }

    private final void zzH(Object obj, int i) {
        int zzr = zzr(i);
        long j = 1048575 & zzr;
        if (j == 1048575) {
            return;
        }
        zzaet.zzq(obj, j, (1 << (zzr >>> 20)) | zzaet.zzc(obj, j));
    }

    private final void zzI(Object obj, int i, int i2) {
        zzaet.zzq(obj, zzr(i2) & 1048575, i);
    }

    private final void zzJ(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzu(i) & 1048575, obj2);
        zzH(obj, i);
    }

    private final void zzK(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzu(i2) & 1048575, obj2);
        zzI(obj, i, i2);
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        return zzN(obj, i) == zzN(obj2, i);
    }

    private static boolean zzM(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i) {
        int zzr = zzr(i);
        long j = zzr & 1048575;
        if (j != 1048575) {
            return (zzaet.zzc(obj, j) & (1 << (zzr >>> 20))) != 0;
        }
        int zzu = zzu(i);
        long j2 = zzu & 1048575;
        switch (zzt(zzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzaet.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzaet.zzb(obj, j2)) != 0;
            case 2:
                return zzaet.zzd(obj, j2) != 0;
            case 3:
                return zzaet.zzd(obj, j2) != 0;
            case 4:
                return zzaet.zzc(obj, j2) != 0;
            case 5:
                return zzaet.zzd(obj, j2) != 0;
            case 6:
                return zzaet.zzc(obj, j2) != 0;
            case 7:
                return zzaet.zzw(obj, j2);
            case 8:
                Object zzf = zzaet.zzf(obj, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                } else if (zzf instanceof zzyx) {
                    return !zzyx.zzb.equals(zzf);
                } else {
                    throw new IllegalArgumentException();
                }
            case 9:
                return zzaet.zzf(obj, j2) != null;
            case 10:
                return !zzyx.zzb.equals(zzaet.zzf(obj, j2));
            case 11:
                return zzaet.zzc(obj, j2) != 0;
            case 12:
                return zzaet.zzc(obj, j2) != 0;
            case 13:
                return zzaet.zzc(obj, j2) != 0;
            case 14:
                return zzaet.zzd(obj, j2) != 0;
            case 15:
                return zzaet.zzc(obj, j2) != 0;
            case 16:
                return zzaet.zzd(obj, j2) != 0;
            case 17:
                return zzaet.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzN(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzP(Object obj, int i, zzadx zzadxVar) {
        return zzadxVar.zzl(zzaet.zzf(obj, i & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzacf) {
            return ((zzacf) obj).zzar();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i, int i2) {
        return zzaet.zzc(obj, (long) (zzr(i2) & 1048575)) == i;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzaet.zzf(obj, j)).booleanValue();
    }

    private static final void zzT(int i, Object obj, zzaez zzaezVar) throws IOException {
        if (obj instanceof String) {
            zzaezVar.zzG(i, (String) obj);
        } else {
            zzaezVar.zzd(i, (zzyx) obj);
        }
    }

    static zzaen zzd(Object obj) {
        zzacf zzacfVar = (zzacf) obj;
        zzaen zzaenVar = zzacfVar.zzc;
        if (zzaenVar == zzaen.zzc()) {
            zzaen zzf = zzaen.zzf();
            zzacfVar.zzc = zzf;
            return zzf;
        }
        return zzaenVar;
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
    public static com.google.android.gms.internal.gtm.zzado zzm(java.lang.Class r34, com.google.android.gms.internal.gtm.zzadi r35, com.google.android.gms.internal.gtm.zzadr r36, com.google.android.gms.internal.gtm.zzacy r37, com.google.android.gms.internal.gtm.zzaem r38, com.google.android.gms.internal.gtm.zzabr r39, com.google.android.gms.internal.gtm.zzadg r40) {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzado.zzm(java.lang.Class, com.google.android.gms.internal.gtm.zzadi, com.google.android.gms.internal.gtm.zzadr, com.google.android.gms.internal.gtm.zzacy, com.google.android.gms.internal.gtm.zzaem, com.google.android.gms.internal.gtm.zzabr, com.google.android.gms.internal.gtm.zzadg):com.google.android.gms.internal.gtm.zzado");
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzaet.zzf(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzaet.zzf(obj, j)).floatValue();
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zzaet.zzf(obj, j)).intValue();
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzs(i, 0);
    }

    private final int zzr(int i) {
        return this.zzc[i + 2];
    }

    private final int zzs(int i, int i2) {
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

    private static int zzt(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzu(int i) {
        return this.zzc[i + 1];
    }

    private static long zzv(Object obj, long j) {
        return ((Long) zzaet.zzf(obj, j)).longValue();
    }

    private final zzacj zzw(int i) {
        int i2 = i / 3;
        return (zzacj) this.zzd[i2 + i2 + 1];
    }

    private final zzadx zzx(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzadx zzadxVar = (zzadx) objArr[i3];
        if (zzadxVar != null) {
            return zzadxVar;
        }
        zzadx zzb2 = zzadt.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzy(Object obj, int i, Object obj2, zzaem zzaemVar, Object obj3) {
        int i2 = this.zzc[i];
        Object zzf = zzaet.zzf(obj, zzu(i) & 1048575);
        if (zzf == null || zzw(i) == null) {
            return obj2;
        }
        zzadf zzadfVar = (zzadf) zzf;
        zzade zzadeVar = (zzade) zzz(i);
        throw null;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    /* JADX WARN: Code restructure failed: missing block: B:249:0x0535, code lost:
        if ((r1 instanceof com.google.android.gms.internal.gtm.zzyx) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0128, code lost:
        if ((r1 instanceof com.google.android.gms.internal.gtm.zzyx) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012b, code lost:
        r0 = com.google.android.gms.internal.gtm.zzzi.zzC(r0);
        r1 = com.google.android.gms.internal.gtm.zzzi.zzB((java.lang.String) r1);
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
    @Override // com.google.android.gms.internal.gtm.zzadx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zza(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 1726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzado.zza(java.lang.Object):int");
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
    @Override // com.google.android.gms.internal.gtm.zzadx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzado.zzb(java.lang.Object):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x057d, code lost:
        if (r3 == 0) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x057f, code lost:
        r14.add(com.google.android.gms.internal.gtm.zzyx.zzb);
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0585, code lost:
        r14.add(com.google.android.gms.internal.gtm.zzyx.zzj(r35, r0, r3));
        r0 = r0 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x058d, code lost:
        if (r0 >= r7) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x058f, code lost:
        r3 = com.google.android.gms.internal.gtm.zzym.zzi(r35, r0, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0595, code lost:
        if (r12 != r13.zza) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0597, code lost:
        r0 = com.google.android.gms.internal.gtm.zzym.zzi(r35, r3, r13);
        r3 = r13.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x059d, code lost:
        if (r3 < 0) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x05a1, code lost:
        if (r3 > (r35.length - r0)) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05a3, code lost:
        if (r3 != 0) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x05ab, code lost:
        throw new com.google.android.gms.internal.gtm.zzacq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x05b1, code lost:
        throw new com.google.android.gms.internal.gtm.zzacq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0712, code lost:
        if (r13.zzb != 0) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0714, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0716, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0718, code lost:
        r14.zze(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x071b, code lost:
        if (r0 >= r7) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x071d, code lost:
        r1 = com.google.android.gms.internal.gtm.zzym.zzi(r35, r0, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0723, code lost:
        if (r10 != r13.zza) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0725, code lost:
        r0 = com.google.android.gms.internal.gtm.zzym.zzl(r35, r1, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x072d, code lost:
        if (r13.zzb == 0) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x0ec7, code lost:
        if (r14 == r10) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x0ec9, code lost:
        r31.putInt(r7, r14, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x0ecf, code lost:
        r6 = r12.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x0ed4, code lost:
        if (r6 >= r12.zzl) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x0ed6, code lost:
        zzy(r34, r12.zzj[r6], null, r12.zzm, r34);
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x0eeb, code lost:
        if (r9 != 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0eed, code lost:
        if (r8 != r13) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x0ef5, code lost:
        throw new com.google.android.gms.internal.gtm.zzacq("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x0ef6, code lost:
        if (r8 > r13) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x0ef8, code lost:
        if (r11 != r9) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0efa, code lost:
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x0f00, code lost:
        throw new com.google.android.gms.internal.gtm.zzacq("Failed to parse the message.");
     */
    /* JADX WARN: Removed duplicated region for block: B:230:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0e7a  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0e7e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:197:0x0585 -> B:198:0x058d). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:205:0x05a3 -> B:196:0x057f). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:228:0x0626 -> B:229:0x062a). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:234:0x063c -> B:226:0x061b). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:254:0x068c -> B:245:0x0663). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:287:0x0716 -> B:288:0x0718). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:293:0x072d -> B:286:0x0714). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzc(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.gms.internal.gtm.zzyl r39) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 4026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzado.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.gtm.zzyl):int");
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final Object zze() {
        return ((zzacf) this.zzg).zzae();
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final void zzf(Object obj) {
        int i;
        if (zzQ(obj)) {
            if (obj instanceof zzacf) {
                zzacf zzacfVar = (zzacf) obj;
                zzacfVar.zzap(Integer.MAX_VALUE);
                zzacfVar.zzb = 0;
                zzacfVar.zzan();
            }
            int[] iArr = this.zzc;
            while (i < iArr.length) {
                int zzu = zzu(i);
                int i2 = 1048575 & zzu;
                int zzt = zzt(zzu);
                long j = i2;
                if (zzt != 9) {
                    if (zzt != 60 && zzt != 68) {
                        switch (zzt) {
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
                                ((zzacn) zzaet.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object == null) {
                                    break;
                                } else {
                                    ((zzadf) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                }
                        }
                    } else {
                        if (!zzR(obj, this.zzc[i], i)) {
                        }
                        zzx(i).zzf(zzb.getObject(obj, j));
                    }
                }
                i = zzN(obj, i) ? 0 : i + 3;
                zzx(i).zzf(zzb.getObject(obj, j));
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzu = zzu(i);
            int i2 = 1048575 & zzu;
            int[] iArr = this.zzc;
            int zzt = zzt(zzu);
            int i3 = iArr[i];
            long j = i2;
            switch (zzt) {
                case 0:
                    if (zzN(obj2, i)) {
                        zzaet.zzo(obj, j, zzaet.zza(obj2, j));
                        zzH(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzN(obj2, i)) {
                        zzaet.zzp(obj, j, zzaet.zzb(obj2, j));
                        zzH(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzr(obj, j, zzaet.zzd(obj2, j));
                    zzH(obj, i);
                    break;
                case 3:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzr(obj, j, zzaet.zzd(obj2, j));
                    zzH(obj, i);
                    break;
                case 4:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzq(obj, j, zzaet.zzc(obj2, j));
                    zzH(obj, i);
                    break;
                case 5:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzr(obj, j, zzaet.zzd(obj2, j));
                    zzH(obj, i);
                    break;
                case 6:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzq(obj, j, zzaet.zzc(obj2, j));
                    zzH(obj, i);
                    break;
                case 7:
                    if (zzN(obj2, i)) {
                        zzaet.zzm(obj, j, zzaet.zzw(obj2, j));
                        zzH(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzs(obj, j, zzaet.zzf(obj2, j));
                    zzH(obj, i);
                    break;
                case 9:
                case 17:
                    zzE(obj, obj2, i);
                    break;
                case 10:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzs(obj, j, zzaet.zzf(obj2, j));
                    zzH(obj, i);
                    break;
                case 11:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzq(obj, j, zzaet.zzc(obj2, j));
                    zzH(obj, i);
                    break;
                case 12:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzq(obj, j, zzaet.zzc(obj2, j));
                    zzH(obj, i);
                    break;
                case 13:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzq(obj, j, zzaet.zzc(obj2, j));
                    zzH(obj, i);
                    break;
                case 14:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzr(obj, j, zzaet.zzd(obj2, j));
                    zzH(obj, i);
                    break;
                case 15:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzq(obj, j, zzaet.zzc(obj2, j));
                    zzH(obj, i);
                    break;
                case 16:
                    if (!zzN(obj2, i)) {
                        break;
                    }
                    zzaet.zzr(obj, j, zzaet.zzd(obj2, j));
                    zzH(obj, i);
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
                    zzacn zzacnVar = (zzacn) zzaet.zzf(obj, j);
                    zzacn zzacnVar2 = (zzacn) zzaet.zzf(obj2, j);
                    int size = zzacnVar.size();
                    int size2 = zzacnVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzacnVar.zzc()) {
                            zzacnVar = zzacnVar.zzd(size2 + size);
                        }
                        zzacnVar.addAll(zzacnVar2);
                    }
                    if (size > 0) {
                        zzacnVar2 = zzacnVar;
                    }
                    zzaet.zzs(obj, j, zzacnVar2);
                    break;
                case 50:
                    int i4 = zzadz.zza;
                    zzaet.zzs(obj, j, zzadg.zzb(zzaet.zzf(obj, j), zzaet.zzf(obj2, j)));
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
                    if (!zzR(obj2, i3, i)) {
                        break;
                    }
                    zzaet.zzs(obj, j, zzaet.zzf(obj2, j));
                    zzI(obj, i3, i);
                    break;
                case 60:
                case 68:
                    zzF(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzR(obj2, i3, i)) {
                        break;
                    }
                    zzaet.zzs(obj, j, zzaet.zzf(obj2, j));
                    zzI(obj, i3, i);
                    break;
            }
        }
        zzadz.zzq(this.zzm, obj, obj2);
        if (this.zzh) {
            zzadz.zzp(this.zzn, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final void zzh(Object obj, zzadw zzadwVar, zzabq zzabqVar) throws IOException {
        zzadl valueOf;
        Object zzf;
        long zzl;
        int zzg;
        zzadl zzadlVar;
        int zze;
        List zza2;
        List zza3;
        List zza4;
        List zza5;
        List zza6;
        List zza7;
        List zza8;
        List zza9;
        List zza10;
        List zza11;
        zzacj zzw;
        List zza12;
        List zza13;
        List zza14;
        List zza15;
        zzadl zzadlVar2;
        zzabqVar.getClass();
        zzD(obj);
        zzaem zzaemVar = this.zzm;
        Object obj2 = null;
        zzabv zzabvVar = null;
        while (true) {
            try {
                int zzc = zzadwVar.zzc();
                int zzq = zzq(zzc);
                if (zzq >= 0) {
                    int zzu = zzu(zzq);
                    try {
                        switch (zzt(zzu)) {
                            case 0:
                                zzaet.zzo(obj, zzu & 1048575, zzadwVar.zza());
                                zzH(obj, zzq);
                                break;
                            case 1:
                                zzaet.zzp(obj, zzu & 1048575, zzadwVar.zzb());
                                zzH(obj, zzq);
                                break;
                            case 2:
                                zzaet.zzr(obj, zzu & 1048575, zzadwVar.zzl());
                                zzH(obj, zzq);
                                break;
                            case 3:
                                zzaet.zzr(obj, zzu & 1048575, zzadwVar.zzo());
                                zzH(obj, zzq);
                                break;
                            case 4:
                                zzaet.zzq(obj, zzu & 1048575, zzadwVar.zzg());
                                zzH(obj, zzq);
                                break;
                            case 5:
                                zzaet.zzr(obj, zzu & 1048575, zzadwVar.zzk());
                                zzH(obj, zzq);
                                break;
                            case 6:
                                zzaet.zzq(obj, zzu & 1048575, zzadwVar.zzf());
                                zzH(obj, zzq);
                                break;
                            case 7:
                                zzaet.zzm(obj, zzu & 1048575, zzadwVar.zzP());
                                zzH(obj, zzq);
                                break;
                            case 8:
                                zzG(obj, zzu, zzadwVar);
                                zzH(obj, zzq);
                                break;
                            case 9:
                                zzadlVar = (zzadl) zzA(obj, zzq);
                                zzadwVar.zzw(zzadlVar, zzx(zzq), zzabqVar);
                                zzJ(obj, zzq, zzadlVar);
                                break;
                            case 10:
                                zzaet.zzs(obj, zzu & 1048575, zzadwVar.zzp());
                                zzH(obj, zzq);
                                break;
                            case 11:
                                zzaet.zzq(obj, zzu & 1048575, zzadwVar.zzj());
                                zzH(obj, zzq);
                                break;
                            case 12:
                                zze = zzadwVar.zze();
                                zzacj zzw2 = zzw(zzq);
                                if (zzw2 != null && !zzw2.zza(zze)) {
                                    obj2 = zzadz.zzo(obj, zzc, zze, obj2, zzaemVar);
                                    break;
                                } else {
                                    zzaet.zzq(obj, zzu & 1048575, zze);
                                    zzH(obj, zzq);
                                    break;
                                }
                            case 13:
                                zzaet.zzq(obj, zzu & 1048575, zzadwVar.zzh());
                                zzH(obj, zzq);
                                break;
                            case 14:
                                zzaet.zzr(obj, zzu & 1048575, zzadwVar.zzm());
                                zzH(obj, zzq);
                                break;
                            case 15:
                                zzaet.zzq(obj, zzu & 1048575, zzadwVar.zzi());
                                zzH(obj, zzq);
                                break;
                            case 16:
                                zzaet.zzr(obj, zzu & 1048575, zzadwVar.zzn());
                                zzH(obj, zzq);
                                break;
                            case 17:
                                zzadlVar = (zzadl) zzA(obj, zzq);
                                zzadwVar.zzv(zzadlVar, zzx(zzq), zzabqVar);
                                zzJ(obj, zzq, zzadlVar);
                                break;
                            case 18:
                                zza2 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzz(zza2);
                                break;
                            case 19:
                                zza3 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzD(zza3);
                                break;
                            case 20:
                                zza4 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzG(zza4);
                                break;
                            case 21:
                                zza5 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzO(zza5);
                                break;
                            case 22:
                                zza6 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzF(zza6);
                                break;
                            case Task.PLAYQUEUE_UPDATED /* 23 */:
                                zza7 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzC(zza7);
                                break;
                            case Task.RELEASE_PLAYER /* 24 */:
                                zza8 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzB(zza8);
                                break;
                            case Task.AUDIO_FOCUS_CHANGED /* 25 */:
                                zza9 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzx(zza9);
                                break;
                            case Task.SHUFFLE_NEXT /* 26 */:
                                if (zzM(zzu)) {
                                    ((zzzc) zzadwVar).zzM(zzacy.zza(obj, zzu & 1048575), true);
                                    break;
                                } else {
                                    ((zzzc) zzadwVar).zzM(zzacy.zza(obj, zzu & 1048575), false);
                                    break;
                                }
                            case Task.ENQUEUE_TRACK /* 27 */:
                                zzadwVar.zzH(zzacy.zza(obj, zzu & 1048575), zzx(zzq), zzabqVar);
                                break;
                            case Task.UPDATE_TRACK /* 28 */:
                                zzadwVar.zzy(zzacy.zza(obj, zzu & 1048575));
                                break;
                            case 29:
                                zza10 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzN(zza10);
                                break;
                            case 30:
                                zza11 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzA(zza11);
                                zzw = zzw(zzq);
                                obj2 = zzadz.zzn(obj, zzc, zza11, zzw, obj2, zzaemVar);
                                break;
                            case 31:
                                zza12 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzI(zza12);
                                break;
                            case 32:
                                zza13 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzJ(zza13);
                                break;
                            case 33:
                                zza14 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzK(zza14);
                                break;
                            case 34:
                                zza15 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzL(zza15);
                                break;
                            case 35:
                                zza2 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzz(zza2);
                                break;
                            case 36:
                                zza3 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzD(zza3);
                                break;
                            case 37:
                                zza4 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzG(zza4);
                                break;
                            case 38:
                                zza5 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzO(zza5);
                                break;
                            case 39:
                                zza6 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzF(zza6);
                                break;
                            case 40:
                                zza7 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzC(zza7);
                                break;
                            case 41:
                                zza8 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzB(zza8);
                                break;
                            case 42:
                                zza9 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzx(zza9);
                                break;
                            case 43:
                                zza10 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzN(zza10);
                                break;
                            case 44:
                                zza11 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzA(zza11);
                                zzw = zzw(zzq);
                                obj2 = zzadz.zzn(obj, zzc, zza11, zzw, obj2, zzaemVar);
                                break;
                            case 45:
                                zza12 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzI(zza12);
                                break;
                            case 46:
                                zza13 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzJ(zza13);
                                break;
                            case 47:
                                zza14 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzK(zza14);
                                break;
                            case 48:
                                zza15 = zzacy.zza(obj, zzu & 1048575);
                                zzadwVar.zzL(zza15);
                                break;
                            case 49:
                                zzadwVar.zzE(zzacy.zza(obj, zzu & 1048575), zzx(zzq), zzabqVar);
                                break;
                            case 50:
                                Object zzz = zzz(zzq);
                                long zzu2 = zzu(zzq) & 1048575;
                                Object zzf2 = zzaet.zzf(obj, zzu2);
                                if (zzf2 == null) {
                                    zzf2 = zzadf.zza().zzb();
                                    zzaet.zzs(obj, zzu2, zzf2);
                                } else if (zzadg.zza(zzf2)) {
                                    Object zzb2 = zzadf.zza().zzb();
                                    zzadg.zzb(zzb2, zzf2);
                                    zzaet.zzs(obj, zzu2, zzb2);
                                    zzf2 = zzb2;
                                }
                                zzadf zzadfVar = (zzadf) zzf2;
                                zzade zzadeVar = (zzade) zzz;
                                throw null;
                                break;
                            case 51:
                                zzaet.zzs(obj, zzu & 1048575, Double.valueOf(zzadwVar.zza()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 52:
                                zzaet.zzs(obj, zzu & 1048575, Float.valueOf(zzadwVar.zzb()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 53:
                                zzaet.zzs(obj, zzu & 1048575, Long.valueOf(zzadwVar.zzl()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 54:
                                zzaet.zzs(obj, zzu & 1048575, Long.valueOf(zzadwVar.zzo()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 55:
                                zzaet.zzs(obj, zzu & 1048575, Integer.valueOf(zzadwVar.zzg()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 56:
                                zzaet.zzs(obj, zzu & 1048575, Long.valueOf(zzadwVar.zzk()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 57:
                                zzaet.zzs(obj, zzu & 1048575, Integer.valueOf(zzadwVar.zzf()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 58:
                                zzaet.zzs(obj, zzu & 1048575, Boolean.valueOf(zzadwVar.zzP()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 59:
                                zzG(obj, zzu, zzadwVar);
                                zzI(obj, zzc, zzq);
                                break;
                            case 60:
                                zzadlVar2 = (zzadl) zzB(obj, zzc, zzq);
                                zzadwVar.zzw(zzadlVar2, zzx(zzq), zzabqVar);
                                zzK(obj, zzc, zzq, zzadlVar2);
                                break;
                            case 61:
                                zzaet.zzs(obj, zzu & 1048575, zzadwVar.zzp());
                                zzI(obj, zzc, zzq);
                                break;
                            case 62:
                                zzaet.zzs(obj, zzu & 1048575, Integer.valueOf(zzadwVar.zzj()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 63:
                                zze = zzadwVar.zze();
                                zzacj zzw3 = zzw(zzq);
                                if (zzw3 != null && !zzw3.zza(zze)) {
                                    obj2 = zzadz.zzo(obj, zzc, zze, obj2, zzaemVar);
                                    break;
                                }
                                zzaet.zzs(obj, zzu & 1048575, Integer.valueOf(zze));
                                zzI(obj, zzc, zzq);
                                break;
                            case 64:
                                zzaet.zzs(obj, zzu & 1048575, Integer.valueOf(zzadwVar.zzh()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 65:
                                zzaet.zzs(obj, zzu & 1048575, Long.valueOf(zzadwVar.zzm()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 66:
                                zzaet.zzs(obj, zzu & 1048575, Integer.valueOf(zzadwVar.zzi()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 67:
                                zzaet.zzs(obj, zzu & 1048575, Long.valueOf(zzadwVar.zzn()));
                                zzI(obj, zzc, zzq);
                                break;
                            case 68:
                                zzadlVar2 = (zzadl) zzB(obj, zzc, zzq);
                                zzadwVar.zzv(zzadlVar2, zzx(zzq), zzabqVar);
                                zzK(obj, zzc, zzq, zzadlVar2);
                                break;
                            default:
                                if (obj2 == null) {
                                    obj2 = zzaemVar.zza(obj);
                                }
                                if (zzaemVar.zzk(obj2, zzadwVar, 0)) {
                                    break;
                                } else {
                                    for (int i = this.zzk; i < this.zzl; i++) {
                                        zzy(obj, this.zzj[i], obj2, zzaemVar, obj);
                                    }
                                    break;
                                }
                        }
                    } catch (zzacp unused) {
                        if (obj2 == null) {
                            obj2 = zzaemVar.zza(obj);
                        }
                        if (!zzaemVar.zzk(obj2, zzadwVar, 0)) {
                            for (int i2 = this.zzk; i2 < this.zzl; i2++) {
                                zzy(obj, this.zzj[i2], obj2, zzaemVar, obj);
                            }
                        }
                    }
                } else if (zzc == Integer.MAX_VALUE) {
                    for (int i3 = this.zzk; i3 < this.zzl; i3++) {
                        zzy(obj, this.zzj[i3], obj2, zzaemVar, obj);
                    }
                } else {
                    zzace zzb3 = !this.zzh ? null : zzabqVar.zzb(this.zzg, zzc);
                    if (zzb3 != null) {
                        if (zzabvVar == null) {
                            zzabvVar = ((zzacc) obj).zzU();
                        }
                        zzacd zzacdVar = zzb3.zzd;
                        zzaex zzaexVar = zzaex.zzn;
                        zzaex zzaexVar2 = zzacdVar.zzc;
                        if (zzaexVar2 != zzaexVar) {
                            switch (zzaexVar2.ordinal()) {
                                case 0:
                                    valueOf = Double.valueOf(zzadwVar.zza());
                                    break;
                                case 1:
                                    valueOf = Float.valueOf(zzadwVar.zzb());
                                    break;
                                case 2:
                                    zzl = zzadwVar.zzl();
                                    valueOf = Long.valueOf(zzl);
                                    break;
                                case 3:
                                    zzl = zzadwVar.zzo();
                                    valueOf = Long.valueOf(zzl);
                                    break;
                                case 4:
                                    zzg = zzadwVar.zzg();
                                    valueOf = Integer.valueOf(zzg);
                                    break;
                                case 5:
                                    zzl = zzadwVar.zzk();
                                    valueOf = Long.valueOf(zzl);
                                    break;
                                case 6:
                                    zzg = zzadwVar.zzf();
                                    valueOf = Integer.valueOf(zzg);
                                    break;
                                case 7:
                                    valueOf = Boolean.valueOf(zzadwVar.zzP());
                                    break;
                                case 8:
                                    valueOf = zzadwVar.zzt();
                                    break;
                                case 9:
                                    zzacd zzacdVar2 = zzb3.zzd;
                                    if (!zzacdVar2.zzd) {
                                        Object zzf3 = zzabvVar.zzf(zzacdVar2);
                                        if (zzf3 instanceof zzacf) {
                                            zzadx zzb4 = zzadt.zza().zzb(zzf3.getClass());
                                            if (!((zzacf) zzf3).zzar()) {
                                                Object zze2 = zzb4.zze();
                                                zzb4.zzg(zze2, zzf3);
                                                zzabvVar.zzk(zzb3.zzd, zze2);
                                                zzf3 = zze2;
                                            }
                                            zzadwVar.zzv(zzf3, zzb4, zzabqVar);
                                            break;
                                        }
                                    }
                                    valueOf = zzadwVar.zzr(zzb3.zzc.getClass(), zzabqVar);
                                    break;
                                case 10:
                                    zzacd zzacdVar3 = zzb3.zzd;
                                    if (!zzacdVar3.zzd) {
                                        Object zzf4 = zzabvVar.zzf(zzacdVar3);
                                        if (zzf4 instanceof zzacf) {
                                            zzadx zzb5 = zzadt.zza().zzb(zzf4.getClass());
                                            if (!((zzacf) zzf4).zzar()) {
                                                Object zze3 = zzb5.zze();
                                                zzb5.zzg(zze3, zzf4);
                                                zzabvVar.zzk(zzb3.zzd, zze3);
                                                zzf4 = zze3;
                                            }
                                            zzadwVar.zzw(zzf4, zzb5, zzabqVar);
                                            break;
                                        }
                                    }
                                    valueOf = zzadwVar.zzs(zzb3.zzc.getClass(), zzabqVar);
                                    break;
                                case 11:
                                    valueOf = zzadwVar.zzp();
                                    break;
                                case 12:
                                    zzg = zzadwVar.zzj();
                                    valueOf = Integer.valueOf(zzg);
                                    break;
                                case 13:
                                    throw new IllegalStateException("Shouldn't reach here.");
                                case 14:
                                    zzg = zzadwVar.zzh();
                                    valueOf = Integer.valueOf(zzg);
                                    break;
                                case 15:
                                    zzl = zzadwVar.zzm();
                                    valueOf = Long.valueOf(zzl);
                                    break;
                                case 16:
                                    zzg = zzadwVar.zzi();
                                    valueOf = Integer.valueOf(zzg);
                                    break;
                                case 17:
                                    zzl = zzadwVar.zzn();
                                    valueOf = Long.valueOf(zzl);
                                    break;
                                default:
                                    valueOf = null;
                                    break;
                            }
                        } else {
                            int zzg2 = zzadwVar.zzg();
                            if (zzb3.zzd.zza.zza(zzg2) == null) {
                                obj2 = zzadz.zzo(obj, zzacdVar.zzb, zzg2, obj2, zzaemVar);
                            } else {
                                valueOf = Integer.valueOf(zzg2);
                            }
                        }
                        zzacd zzacdVar4 = zzb3.zzd;
                        if (zzacdVar4.zzd) {
                            zzabvVar.zzh(zzacdVar4, valueOf);
                        } else {
                            int ordinal = zzacdVar4.zzc.ordinal();
                            if ((ordinal == 9 || ordinal == 10) && (zzf = zzabvVar.zzf(zzb3.zzd)) != null) {
                                byte[] bArr = zzaco.zzb;
                                valueOf = ((zzadl) zzf).zzaw().zzx((zzadl) valueOf).zzE();
                            }
                            zzabvVar.zzk(zzb3.zzd, valueOf);
                        }
                    } else {
                        if (obj2 == null) {
                            obj2 = zzaemVar.zza(obj);
                        }
                        if (!zzaemVar.zzk(obj2, zzadwVar, 0)) {
                            for (int i4 = this.zzk; i4 < this.zzl; i4++) {
                                zzy(obj, this.zzj[i4], obj2, zzaemVar, obj);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.zzk; i5 < this.zzl; i5++) {
                    zzy(obj, this.zzj[i5], obj2, zzaemVar, obj);
                }
                if (obj2 != null) {
                    zzaemVar.zzj(obj, obj2);
                }
                throw th;
            }
        }
        if (obj2 != null) {
            zzaemVar.zzj(obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzyl zzylVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzylVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x067e  */
    @Override // com.google.android.gms.internal.gtm.zzadx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzj(java.lang.Object r24, com.google.android.gms.internal.gtm.zzaez r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzado.zzj(java.lang.Object, com.google.android.gms.internal.gtm.zzaez):void");
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final boolean zzk(Object obj, Object obj2) {
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzu = zzu(i);
            long j = zzu & 1048575;
            switch (zzt(zzu)) {
                case 0:
                    if (zzL(obj, obj2, i) && Double.doubleToLongBits(zzaet.zza(obj, j)) == Double.doubleToLongBits(zzaet.zza(obj2, j))) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzL(obj, obj2, i) && Float.floatToIntBits(zzaet.zzb(obj, j)) == Float.floatToIntBits(zzaet.zzb(obj2, j))) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzL(obj, obj2, i) && zzaet.zzd(obj, j) == zzaet.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzL(obj, obj2, i) && zzaet.zzd(obj, j) == zzaet.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzL(obj, obj2, i) && zzaet.zzc(obj, j) == zzaet.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzL(obj, obj2, i) && zzaet.zzd(obj, j) == zzaet.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzL(obj, obj2, i) && zzaet.zzc(obj, j) == zzaet.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzL(obj, obj2, i) && zzaet.zzw(obj, j) == zzaet.zzw(obj2, j)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzL(obj, obj2, i) && zzadz.zzJ(zzaet.zzf(obj, j), zzaet.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzL(obj, obj2, i) && zzadz.zzJ(zzaet.zzf(obj, j), zzaet.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzL(obj, obj2, i) && zzadz.zzJ(zzaet.zzf(obj, j), zzaet.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzL(obj, obj2, i) && zzaet.zzc(obj, j) == zzaet.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzL(obj, obj2, i) && zzaet.zzc(obj, j) == zzaet.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzL(obj, obj2, i) && zzaet.zzc(obj, j) == zzaet.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzL(obj, obj2, i) && zzaet.zzd(obj, j) == zzaet.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzL(obj, obj2, i) && zzaet.zzc(obj, j) == zzaet.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzL(obj, obj2, i) && zzaet.zzd(obj, j) == zzaet.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzL(obj, obj2, i) && zzadz.zzJ(zzaet.zzf(obj, j), zzaet.zzf(obj2, j))) {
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
                    if (zzadz.zzJ(zzaet.zzf(obj, j), zzaet.zzf(obj2, j))) {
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
                    long zzr = zzr(i) & 1048575;
                    if (zzaet.zzc(obj, zzr) == zzaet.zzc(obj2, zzr) && zzadz.zzJ(zzaet.zzf(obj, j), zzaet.zzf(obj2, j))) {
                        break;
                    }
                    return false;
            }
        }
        if (((zzacf) obj).zzc.equals(((zzacf) obj2).zzc)) {
            if (this.zzh) {
                return ((zzacc) obj).zza.equals(((zzacc) obj2).zza);
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i6 = iArr[i4];
            int i7 = iArr2[i6];
            int zzu = zzu(i6);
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
            if ((268435456 & zzu) != 0 && !zzO(obj, i6, i, i2, i10)) {
                return false;
            }
            int zzt = zzt(zzu);
            if (zzt != 9 && zzt != 17) {
                if (zzt != 27) {
                    if (zzt == 60 || zzt == 68) {
                        if (zzR(obj, i7, i6) && !zzP(obj, zzu, zzx(i6))) {
                            return false;
                        }
                    } else if (zzt != 49) {
                        if (zzt == 50 && !((zzadf) zzaet.zzf(obj, zzu & 1048575)).isEmpty()) {
                            zzade zzadeVar = (zzade) zzz(i6);
                            throw null;
                        }
                    }
                }
                List list = (List) zzaet.zzf(obj, zzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzadx zzx = zzx(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzx.zzl(list.get(i11))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (zzO(obj, i6, i, i2, i10) && !zzP(obj, zzu, zzx(i6))) {
                return false;
            }
            i4++;
            i5 = i;
            i3 = i2;
        }
        return !this.zzh || ((zzacc) obj).zza.zzm();
    }
}
