package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzki;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zziv {
    private static volatile int zza = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static double zza(byte[] bArr, int i) {
        return Double.longBitsToDouble(zzd(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, byte[] bArr, int i2, int i3, zziy zziyVar) throws zzkq {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 5) {
                                return i2 + 4;
                            }
                            throw zzkq.zzc();
                        }
                        int i5 = (i & (-8)) | 4;
                        int i6 = 0;
                        while (i2 < i3) {
                            i2 = zzc(bArr, i2, zziyVar);
                            i6 = zziyVar.zza;
                            if (i6 == i5) {
                                break;
                            }
                            i2 = zza(i6, bArr, i2, i3, zziyVar);
                        }
                        if (i2 > i3 || i6 != i5) {
                            throw zzkq.zzg();
                        }
                        return i2;
                    }
                    return zzc(bArr, i2, zziyVar) + zziyVar.zza;
                }
                return i2 + 8;
            }
            return zzd(bArr, i2, zziyVar);
        }
        throw zzkq.zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, byte[] bArr, int i2, int i3, zzkr<?> zzkrVar, zziy zziyVar) {
        zzkl zzklVar = (zzkl) zzkrVar;
        int zzc = zzc(bArr, i2, zziyVar);
        while (true) {
            zzklVar.zzd(zziyVar.zza);
            if (zzc >= i3) {
                break;
            }
            int zzc2 = zzc(bArr, zzc, zziyVar);
            if (i != zziyVar.zza) {
                break;
            }
            zzc = zzc(bArr, zzc2, zziyVar);
        }
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, byte[] bArr, int i2, int i3, zzmy zzmyVar, zziy zziyVar) throws zzkq {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int zzd = zzd(bArr, i2, zziyVar);
                zzmyVar.zza(i, Long.valueOf(zziyVar.zzb));
                return zzd;
            } else if (i4 == 1) {
                zzmyVar.zza(i, Long.valueOf(zzd(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int zzc = zzc(bArr, i2, zziyVar);
                int i5 = zziyVar.zza;
                if (i5 >= 0) {
                    if (i5 <= bArr.length - zzc) {
                        zzmyVar.zza(i, i5 == 0 ? zziz.zza : zziz.zza(bArr, zzc, i5));
                        return zzc + i5;
                    }
                    throw zzkq.zzi();
                }
                throw zzkq.zzf();
            } else if (i4 != 3) {
                if (i4 == 5) {
                    zzmyVar.zza(i, Integer.valueOf(zzc(bArr, i2)));
                    return i2 + 4;
                }
                throw zzkq.zzc();
            } else {
                zzmy zzd2 = zzmy.zzd();
                int i6 = (i & (-8)) | 4;
                int i7 = zziyVar.zze + 1;
                zziyVar.zze = i7;
                zza(i7);
                int i8 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int zzc2 = zzc(bArr, i2, zziyVar);
                    int i9 = zziyVar.zza;
                    i8 = i9;
                    if (i9 == i6) {
                        i2 = zzc2;
                        break;
                    }
                    int zza2 = zza(i8, bArr, zzc2, i3, zzd2, zziyVar);
                    i8 = i9;
                    i2 = zza2;
                }
                zziyVar.zze--;
                if (i2 > i3 || i8 != i6) {
                    throw zzkq.zzg();
                }
                zzmyVar.zza(i, zzd2);
                return i2;
            }
        }
        throw zzkq.zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, byte[] bArr, int i2, int i3, Object obj, zzlr zzlrVar, zzmz<zzmy, zzmy> zzmzVar, zziy zziyVar) throws IOException {
        if (zziyVar.zzd.zza(zzlrVar, i >>> 3) == null) {
            return zza(i, bArr, i2, i3, zzlv.zzc(obj), zziyVar);
        }
        zzki.zzd zzdVar = (zzki.zzd) obj;
        zzdVar.zza();
        zzkb<zzki.zzc> zzkbVar = zzdVar.zzc;
        throw new NoSuchMethodError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(int i, byte[] bArr, int i2, zziy zziyVar) {
        int i3;
        int i4 = i & 127;
        int i5 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            i3 = b << 7;
        } else {
            int i6 = i4 | ((b & Byte.MAX_VALUE) << 7);
            int i7 = i2 + 2;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                zziyVar.zza = i6 | (b2 << 14);
                return i7;
            }
            i4 = i6 | ((b2 & Byte.MAX_VALUE) << 14);
            i5 = i2 + 3;
            byte b3 = bArr[i7];
            if (b3 >= 0) {
                i3 = b3 << 21;
            } else {
                int i8 = i4 | ((b3 & Byte.MAX_VALUE) << 21);
                int i9 = i2 + 4;
                byte b4 = bArr[i5];
                if (b4 >= 0) {
                    zziyVar.zza = i8 | (b4 << 28);
                    return i9;
                }
                int i10 = i8 | ((b4 & Byte.MAX_VALUE) << 28);
                while (true) {
                    int i11 = i9 + 1;
                    if (bArr[i9] >= 0) {
                        zziyVar.zza = i10;
                        return i11;
                    }
                    i9 = i11;
                }
            }
        }
        zziyVar.zza = i4 | i3;
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(zzmj<?> zzmjVar, int i, byte[] bArr, int i2, int i3, zzkr<Object> zzkrVar, zziy zziyVar) throws IOException {
        int i4 = (i & (-8)) | 4;
        int zza2 = zza(zzmjVar, bArr, i2, i3, i4, zziyVar);
        while (true) {
            zzkrVar.add(zziyVar.zzc);
            if (zza2 >= i3) {
                break;
            }
            int zzc = zzc(bArr, zza2, zziyVar);
            if (i != zziyVar.zza) {
                break;
            }
            zza2 = zza(zzmjVar, bArr, zzc, i3, i4, zziyVar);
        }
        return zza2;
    }

    private static <T> int zza(zzmj<T> zzmjVar, byte[] bArr, int i, int i2, int i3, zziy zziyVar) throws IOException {
        T zza2 = zzmjVar.zza();
        int zza3 = zza(zza2, zzmjVar, bArr, i, i2, i3, zziyVar);
        zzmjVar.zzd(zza2);
        zziyVar.zzc = zza2;
        return zza3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> int zza(zzmj<T> zzmjVar, byte[] bArr, int i, int i2, zziy zziyVar) throws IOException {
        T zza2 = zzmjVar.zza();
        int zza3 = zza(zza2, zzmjVar, bArr, i, i2, zziyVar);
        zzmjVar.zzd(zza2);
        zziyVar.zzc = zza2;
        return zza3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> int zza(Object obj, zzmj<T> zzmjVar, byte[] bArr, int i, int i2, int i3, zziy zziyVar) throws IOException {
        zzlv zzlvVar = (zzlv) zzmjVar;
        int i4 = zziyVar.zze + 1;
        zziyVar.zze = i4;
        zza(i4);
        int zza2 = zzlvVar.zza((zzlv) obj, bArr, i, i2, i3, zziyVar);
        zziyVar.zze--;
        zziyVar.zzc = obj;
        return zza2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> int zza(Object obj, zzmj<T> zzmjVar, byte[] bArr, int i, int i2, zziy zziyVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = zza(i4, bArr, i3, zziyVar);
            i4 = zziyVar.zza;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw zzkq.zzi();
        }
        int i6 = zziyVar.zze + 1;
        zziyVar.zze = i6;
        zza(i6);
        int i7 = i4 + i5;
        zzmjVar.zza(obj, bArr, i5, i7, zziyVar);
        zziyVar.zze--;
        zziyVar.zzc = obj;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(byte[] bArr, int i, zziy zziyVar) throws zzkq {
        int zzc = zzc(bArr, i, zziyVar);
        int i2 = zziyVar.zza;
        if (i2 >= 0) {
            if (i2 <= bArr.length - zzc) {
                if (i2 == 0) {
                    zziyVar.zzc = zziz.zza;
                    return zzc;
                }
                zziyVar.zzc = zziz.zza(bArr, zzc, i2);
                return zzc + i2;
            }
            throw zzkq.zzi();
        }
        throw zzkq.zzf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(byte[] bArr, int i, zzkr<?> zzkrVar, zziy zziyVar) throws IOException {
        zzkl zzklVar = (zzkl) zzkrVar;
        int zzc = zzc(bArr, i, zziyVar);
        int i2 = zziyVar.zza + zzc;
        while (zzc < i2) {
            zzc = zzc(bArr, zzc, zziyVar);
            zzklVar.zzd(zziyVar.zza);
        }
        if (zzc == i2) {
            return zzc;
        }
        throw zzkq.zzi();
    }

    private static void zza(int i) throws zzkq {
        if (i >= zza) {
            throw zzkq.zzh();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float zzb(byte[] bArr, int i) {
        return Float.intBitsToFloat(zzc(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(zzmj<?> zzmjVar, int i, byte[] bArr, int i2, int i3, zzkr<?> zzkrVar, zziy zziyVar) throws IOException {
        int zza2 = zza(zzmjVar, bArr, i2, i3, zziyVar);
        while (true) {
            zzkrVar.add(zziyVar.zzc);
            if (zza2 >= i3) {
                break;
            }
            int zzc = zzc(bArr, zza2, zziyVar);
            if (i != zziyVar.zza) {
                break;
            }
            zza2 = zza(zzmjVar, bArr, zzc, i3, zziyVar);
        }
        return zza2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(byte[] bArr, int i, zziy zziyVar) throws zzkq {
        int zzc = zzc(bArr, i, zziyVar);
        int i2 = zziyVar.zza;
        if (i2 >= 0) {
            if (i2 == 0) {
                zziyVar.zzc = GoogleAnalyticsConstants.EMPTY_LABEL;
                return zzc;
            }
            zziyVar.zzc = zzne.zzb(bArr, zzc, i2);
            return zzc + i2;
        }
        throw zzkq.zzf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(byte[] bArr, int i, zziy zziyVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            zziyVar.zza = b;
            return i2;
        }
        return zza(b, bArr, i2, zziyVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(byte[] bArr, int i, zziy zziyVar) {
        byte b;
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zziyVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (b & Byte.MAX_VALUE) << i4;
            b2 = bArr[i3];
            i3 = i5;
        }
        zziyVar.zzb = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long zzd(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }
}
