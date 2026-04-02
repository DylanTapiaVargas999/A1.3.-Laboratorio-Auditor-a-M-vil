package com.google.android.gms.internal.cast;

import com.sonyericsson.music.proxyservice.worker.Task;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
/* loaded from: classes.dex */
final class zzvd<T> implements zzvk<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzwd.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final zzva zze;
    private final boolean zzf;
    private final int[] zzg;
    private final int zzh;
    private final zzvw zzi;
    private final zztm zzj;

    private zzvd(int[] iArr, Object[] objArr, int i, int i2, zzva zzvaVar, boolean z, int[] iArr2, int i3, int i4, zzvf zzvfVar, zzun zzunVar, zzvw zzvwVar, zztm zztmVar, zzuv zzuvVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        boolean z2 = false;
        if (zztmVar != null && (zzvaVar instanceof zztv)) {
            z2 = true;
        }
        this.zzf = z2;
        this.zzg = iArr2;
        this.zzh = i3;
        this.zzi = zzvwVar;
        this.zzj = zztmVar;
        this.zze = zzvaVar;
    }

    private static boolean zzA(Object obj, int i, zzvk zzvkVar) {
        return zzvkVar.zzh(zzwd.zzf(obj, i & 1048575));
    }

    private static boolean zzB(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zztx) {
            return ((zztx) obj).zzM();
        }
        return true;
    }

    private final boolean zzC(Object obj, int i, int i2) {
        return zzwd.zzc(obj, (long) (zzm(i2) & 1048575)) == i;
    }

    private static boolean zzD(Object obj, long j) {
        return ((Boolean) zzwd.zzf(obj, j)).booleanValue();
    }

    private static final void zzE(int i, Object obj, zzwi zzwiVar) throws IOException {
        if (obj instanceof String) {
            zzwiVar.zzE(i, (String) obj);
        } else {
            zzwiVar.zzd(i, (zztc) obj);
        }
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
    public static com.google.android.gms.internal.cast.zzvd zzi(java.lang.Class r34, com.google.android.gms.internal.cast.zzux r35, com.google.android.gms.internal.cast.zzvf r36, com.google.android.gms.internal.cast.zzun r37, com.google.android.gms.internal.cast.zzvw r38, com.google.android.gms.internal.cast.zztm r39, com.google.android.gms.internal.cast.zzuv r40) {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.zzvd.zzi(java.lang.Class, com.google.android.gms.internal.cast.zzux, com.google.android.gms.internal.cast.zzvf, com.google.android.gms.internal.cast.zzun, com.google.android.gms.internal.cast.zzvw, com.google.android.gms.internal.cast.zztm, com.google.android.gms.internal.cast.zzuv):com.google.android.gms.internal.cast.zzvd");
    }

    private static double zzj(Object obj, long j) {
        return ((Double) zzwd.zzf(obj, j)).doubleValue();
    }

    private static float zzk(Object obj, long j) {
        return ((Float) zzwd.zzf(obj, j)).floatValue();
    }

    private static int zzl(Object obj, long j) {
        return ((Integer) zzwd.zzf(obj, j)).intValue();
    }

    private final int zzm(int i) {
        return this.zzc[i + 2];
    }

    private static int zzn(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzo(int i) {
        return this.zzc[i + 1];
    }

    private static long zzp(Object obj, long j) {
        return ((Long) zzwd.zzf(obj, j)).longValue();
    }

    private final zzvk zzq(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzvk zzvkVar = (zzvk) objArr[i3];
        if (zzvkVar != null) {
            return zzvkVar;
        }
        zzvk zzb2 = zzvh.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzr(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzs(Class cls, String str) {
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

    private final void zzt(Object obj, Object obj2, int i) {
        if (zzy(obj2, i)) {
            Unsafe unsafe = zzb;
            long zzo = zzo(i) & 1048575;
            Object object = unsafe.getObject(obj2, zzo);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzvk zzq = zzq(i);
            if (!zzy(obj, i)) {
                if (zzB(object)) {
                    Object zzc = zzq.zzc();
                    zzq.zze(zzc, object);
                    unsafe.putObject(obj, zzo, zzc);
                } else {
                    unsafe.putObject(obj, zzo, object);
                }
                zzv(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzo);
            if (!zzB(object2)) {
                Object zzc2 = zzq.zzc();
                zzq.zze(zzc2, object2);
                unsafe.putObject(obj, zzo, zzc2);
                object2 = zzc2;
            }
            zzq.zze(object2, object);
        }
    }

    private final void zzu(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzC(obj2, i2, i)) {
            Unsafe unsafe = zzb;
            long zzo = zzo(i) & 1048575;
            Object object = unsafe.getObject(obj2, zzo);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzvk zzq = zzq(i);
            if (!zzC(obj, i2, i)) {
                if (zzB(object)) {
                    Object zzc = zzq.zzc();
                    zzq.zze(zzc, object);
                    unsafe.putObject(obj, zzo, zzc);
                } else {
                    unsafe.putObject(obj, zzo, object);
                }
                zzw(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzo);
            if (!zzB(object2)) {
                Object zzc2 = zzq.zzc();
                zzq.zze(zzc2, object2);
                unsafe.putObject(obj, zzo, zzc2);
                object2 = zzc2;
            }
            zzq.zze(object2, object);
        }
    }

    private final void zzv(Object obj, int i) {
        int zzm = zzm(i);
        long j = 1048575 & zzm;
        if (j == 1048575) {
            return;
        }
        zzwd.zzq(obj, j, (1 << (zzm >>> 20)) | zzwd.zzc(obj, j));
    }

    private final void zzw(Object obj, int i, int i2) {
        zzwd.zzq(obj, zzm(i2) & 1048575, i);
    }

    private final boolean zzx(Object obj, Object obj2, int i) {
        return zzy(obj, i) == zzy(obj2, i);
    }

    private final boolean zzy(Object obj, int i) {
        int zzm = zzm(i);
        long j = zzm & 1048575;
        if (j != 1048575) {
            return (zzwd.zzc(obj, j) & (1 << (zzm >>> 20))) != 0;
        }
        int zzo = zzo(i);
        long j2 = zzo & 1048575;
        switch (zzn(zzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzwd.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzwd.zzb(obj, j2)) != 0;
            case 2:
                return zzwd.zzd(obj, j2) != 0;
            case 3:
                return zzwd.zzd(obj, j2) != 0;
            case 4:
                return zzwd.zzc(obj, j2) != 0;
            case 5:
                return zzwd.zzd(obj, j2) != 0;
            case 6:
                return zzwd.zzc(obj, j2) != 0;
            case 7:
                return zzwd.zzw(obj, j2);
            case 8:
                Object zzf = zzwd.zzf(obj, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                } else if (zzf instanceof zztc) {
                    return !zztc.zzb.equals(zzf);
                } else {
                    throw new IllegalArgumentException();
                }
            case 9:
                return zzwd.zzf(obj, j2) != null;
            case 10:
                return !zztc.zzb.equals(zzwd.zzf(obj, j2));
            case 11:
                return zzwd.zzc(obj, j2) != 0;
            case 12:
                return zzwd.zzc(obj, j2) != 0;
            case 13:
                return zzwd.zzc(obj, j2) != 0;
            case 14:
                return zzwd.zzd(obj, j2) != 0;
            case 15:
                return zzwd.zzc(obj, j2) != 0;
            case 16:
                return zzwd.zzd(obj, j2) != 0;
            case 17:
                return zzwd.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzz(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzy(obj, i) : (i3 & i4) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:249:0x0535, code lost:
        if ((r1 instanceof com.google.android.gms.internal.cast.zztc) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0128, code lost:
        if ((r1 instanceof com.google.android.gms.internal.cast.zztc) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012b, code lost:
        r0 = com.google.android.gms.internal.cast.zztj.zzz(r0);
        r1 = com.google.android.gms.internal.cast.zztj.zzy((java.lang.String) r1);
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
    @Override // com.google.android.gms.internal.cast.zzvk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zza(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 1726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.zzvd.zza(java.lang.Object):int");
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
    @Override // com.google.android.gms.internal.cast.zzvk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.zzvd.zzb(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final Object zzc() {
        return ((zztx) this.zze).zzA();
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final void zzd(Object obj) {
        int i;
        if (zzB(obj)) {
            if (obj instanceof zztx) {
                zztx zztxVar = (zztx) obj;
                zztxVar.zzK(Integer.MAX_VALUE);
                zztxVar.zza = 0;
                zztxVar.zzI();
            }
            int[] iArr = this.zzc;
            while (i < iArr.length) {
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
                                ((zzuc) zzwd.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object == null) {
                                    break;
                                } else {
                                    ((zzuu) object).zzb();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                }
                        }
                    } else {
                        if (!zzC(obj, this.zzc[i], i)) {
                        }
                        zzq(i).zzd(zzb.getObject(obj, j));
                    }
                }
                i = zzy(obj, i) ? 0 : i + 3;
                zzq(i).zzd(zzb.getObject(obj, j));
            }
            this.zzi.zza(obj);
            if (this.zzf) {
                this.zzj.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final void zze(Object obj, Object obj2) {
        if (!zzB(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzo = zzo(i);
            int i2 = 1048575 & zzo;
            int[] iArr = this.zzc;
            int zzn = zzn(zzo);
            int i3 = iArr[i];
            long j = i2;
            switch (zzn) {
                case 0:
                    if (zzy(obj2, i)) {
                        zzwd.zzo(obj, j, zzwd.zza(obj2, j));
                        zzv(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzy(obj2, i)) {
                        zzwd.zzp(obj, j, zzwd.zzb(obj2, j));
                        zzv(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzr(obj, j, zzwd.zzd(obj2, j));
                    zzv(obj, i);
                    break;
                case 3:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzr(obj, j, zzwd.zzd(obj2, j));
                    zzv(obj, i);
                    break;
                case 4:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzq(obj, j, zzwd.zzc(obj2, j));
                    zzv(obj, i);
                    break;
                case 5:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzr(obj, j, zzwd.zzd(obj2, j));
                    zzv(obj, i);
                    break;
                case 6:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzq(obj, j, zzwd.zzc(obj2, j));
                    zzv(obj, i);
                    break;
                case 7:
                    if (zzy(obj2, i)) {
                        zzwd.zzm(obj, j, zzwd.zzw(obj2, j));
                        zzv(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzs(obj, j, zzwd.zzf(obj2, j));
                    zzv(obj, i);
                    break;
                case 9:
                case 17:
                    zzt(obj, obj2, i);
                    break;
                case 10:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzs(obj, j, zzwd.zzf(obj2, j));
                    zzv(obj, i);
                    break;
                case 11:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzq(obj, j, zzwd.zzc(obj2, j));
                    zzv(obj, i);
                    break;
                case 12:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzq(obj, j, zzwd.zzc(obj2, j));
                    zzv(obj, i);
                    break;
                case 13:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzq(obj, j, zzwd.zzc(obj2, j));
                    zzv(obj, i);
                    break;
                case 14:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzr(obj, j, zzwd.zzd(obj2, j));
                    zzv(obj, i);
                    break;
                case 15:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzq(obj, j, zzwd.zzc(obj2, j));
                    zzv(obj, i);
                    break;
                case 16:
                    if (!zzy(obj2, i)) {
                        break;
                    }
                    zzwd.zzr(obj, j, zzwd.zzd(obj2, j));
                    zzv(obj, i);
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
                    zzuc zzucVar = (zzuc) zzwd.zzf(obj, j);
                    zzuc zzucVar2 = (zzuc) zzwd.zzf(obj2, j);
                    int size = zzucVar.size();
                    int size2 = zzucVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzucVar.zzc()) {
                            zzucVar = zzucVar.zzd(size2 + size);
                        }
                        zzucVar.addAll(zzucVar2);
                    }
                    if (size > 0) {
                        zzucVar2 = zzucVar;
                    }
                    zzwd.zzs(obj, j, zzucVar2);
                    break;
                case 50:
                    int i4 = zzvm.zza;
                    zzuu zzuuVar = (zzuu) zzwd.zzf(obj, j);
                    zzuu zzuuVar2 = (zzuu) zzwd.zzf(obj2, j);
                    if (!zzuuVar2.isEmpty()) {
                        if (!zzuuVar.zzd()) {
                            zzuuVar = zzuuVar.zza();
                        }
                        zzuuVar.zzc(zzuuVar2);
                    }
                    zzwd.zzs(obj, j, zzuuVar);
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
                    if (!zzC(obj2, i3, i)) {
                        break;
                    }
                    zzwd.zzs(obj, j, zzwd.zzf(obj2, j));
                    zzw(obj, i3, i);
                    break;
                case 60:
                case 68:
                    zzu(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzC(obj2, i3, i)) {
                        break;
                    }
                    zzwd.zzs(obj, j, zzwd.zzf(obj2, j));
                    zzw(obj, i3, i);
                    break;
            }
        }
        zzvm.zzo(this.zzi, obj, obj2);
        if (this.zzf) {
            zzvm.zzn(this.zzj, obj, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05bd  */
    @Override // com.google.android.gms.internal.cast.zzvk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzf(java.lang.Object r20, com.google.android.gms.internal.cast.zzwi r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.zzvd.zzf(java.lang.Object, com.google.android.gms.internal.cast.zzwi):void");
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final boolean zzg(Object obj, Object obj2) {
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzo = zzo(i);
            long j = zzo & 1048575;
            switch (zzn(zzo)) {
                case 0:
                    if (zzx(obj, obj2, i) && Double.doubleToLongBits(zzwd.zza(obj, j)) == Double.doubleToLongBits(zzwd.zza(obj2, j))) {
                        break;
                    }
                    return false;
                case 1:
                    if (zzx(obj, obj2, i) && Float.floatToIntBits(zzwd.zzb(obj, j)) == Float.floatToIntBits(zzwd.zzb(obj2, j))) {
                        break;
                    }
                    return false;
                case 2:
                    if (zzx(obj, obj2, i) && zzwd.zzd(obj, j) == zzwd.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 3:
                    if (zzx(obj, obj2, i) && zzwd.zzd(obj, j) == zzwd.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 4:
                    if (zzx(obj, obj2, i) && zzwd.zzc(obj, j) == zzwd.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 5:
                    if (zzx(obj, obj2, i) && zzwd.zzd(obj, j) == zzwd.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 6:
                    if (zzx(obj, obj2, i) && zzwd.zzc(obj, j) == zzwd.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 7:
                    if (zzx(obj, obj2, i) && zzwd.zzw(obj, j) == zzwd.zzw(obj2, j)) {
                        break;
                    }
                    return false;
                case 8:
                    if (zzx(obj, obj2, i) && zzvm.zzD(zzwd.zzf(obj, j), zzwd.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 9:
                    if (zzx(obj, obj2, i) && zzvm.zzD(zzwd.zzf(obj, j), zzwd.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 10:
                    if (zzx(obj, obj2, i) && zzvm.zzD(zzwd.zzf(obj, j), zzwd.zzf(obj2, j))) {
                        break;
                    }
                    return false;
                case 11:
                    if (zzx(obj, obj2, i) && zzwd.zzc(obj, j) == zzwd.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 12:
                    if (zzx(obj, obj2, i) && zzwd.zzc(obj, j) == zzwd.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 13:
                    if (zzx(obj, obj2, i) && zzwd.zzc(obj, j) == zzwd.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 14:
                    if (zzx(obj, obj2, i) && zzwd.zzd(obj, j) == zzwd.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 15:
                    if (zzx(obj, obj2, i) && zzwd.zzc(obj, j) == zzwd.zzc(obj2, j)) {
                        break;
                    }
                    return false;
                case 16:
                    if (zzx(obj, obj2, i) && zzwd.zzd(obj, j) == zzwd.zzd(obj2, j)) {
                        break;
                    }
                    return false;
                case 17:
                    if (zzx(obj, obj2, i) && zzvm.zzD(zzwd.zzf(obj, j), zzwd.zzf(obj2, j))) {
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
                    if (zzvm.zzD(zzwd.zzf(obj, j), zzwd.zzf(obj2, j))) {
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
                    long zzm = zzm(i) & 1048575;
                    if (zzwd.zzc(obj, zzm) == zzwd.zzc(obj2, zzm) && zzvm.zzD(zzwd.zzf(obj, j), zzwd.zzf(obj2, j))) {
                        break;
                    }
                    return false;
            }
        }
        if (((zztx) obj).zzc.equals(((zztx) obj2).zzc)) {
            if (this.zzf) {
                return ((zztv) obj).zzb.equals(((zztv) obj2).zzb);
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final boolean zzh(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.zzh) {
            int[] iArr = this.zzg;
            int[] iArr2 = this.zzc;
            int i6 = iArr[i4];
            int i7 = iArr2[i6];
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
            if ((268435456 & zzo) != 0 && !zzz(obj, i6, i, i2, i10)) {
                return false;
            }
            int zzn = zzn(zzo);
            if (zzn != 9 && zzn != 17) {
                if (zzn != 27) {
                    if (zzn == 60 || zzn == 68) {
                        if (zzC(obj, i7, i6) && !zzA(obj, zzo, zzq(i6))) {
                            return false;
                        }
                    } else if (zzn != 49) {
                        if (zzn == 50 && !((zzuu) zzwd.zzf(obj, zzo & 1048575)).isEmpty()) {
                            zzut zzutVar = (zzut) zzr(i6);
                            throw null;
                        }
                    }
                }
                List list = (List) zzwd.zzf(obj, zzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzvk zzq = zzq(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzq.zzh(list.get(i11))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (zzz(obj, i6, i, i2, i10) && !zzA(obj, zzo, zzq(i6))) {
                return false;
            }
            i4++;
            i5 = i;
            i3 = i2;
        }
        return !this.zzf || ((zztv) obj).zzb.zzh();
    }
}
