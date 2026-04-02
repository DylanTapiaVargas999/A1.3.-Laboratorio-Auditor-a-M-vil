package com.google.android.gms.internal.wearable;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbf {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(byte[] bArr, int i, zzbe zzbeVar) throws zzcx {
        int zzh = zzh(bArr, i, zzbeVar);
        int i2 = zzbeVar.zza;
        if (i2 >= 0) {
            if (i2 <= bArr.length - zzh) {
                if (i2 == 0) {
                    zzbeVar.zzc = zzbp.zzb;
                    return zzh;
                }
                zzbeVar.zzc = zzbp.zzk(bArr, zzh, i2);
                return zzh + i2;
            }
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzcx("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(byte[] bArr, int i) {
        int i2 = (bArr[i + 1] & 255) << 8;
        return ((bArr[i + 3] & 255) << 24) | i2 | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(zzed zzedVar, byte[] bArr, int i, int i2, int i3, zzbe zzbeVar) throws IOException {
        Object zze = zzedVar.zze();
        int zzl = zzl(zze, zzedVar, bArr, i, i2, i3, zzbeVar);
        zzedVar.zzf(zze);
        zzbeVar.zzc = zze;
        return zzl;
    }

    static int zzd(zzed zzedVar, byte[] bArr, int i, int i2, zzbe zzbeVar) throws IOException {
        Object zze = zzedVar.zze();
        int zzm = zzm(zze, zzedVar, bArr, i, i2, zzbeVar);
        zzedVar.zzf(zze);
        zzbeVar.zzc = zze;
        return zzm;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(zzed zzedVar, int i, byte[] bArr, int i2, int i3, zzcu zzcuVar, zzbe zzbeVar) throws IOException {
        int zzd = zzd(zzedVar, bArr, i2, i3, zzbeVar);
        while (true) {
            zzcuVar.add(zzbeVar.zzc);
            if (zzd >= i3) {
                break;
            }
            int zzh = zzh(bArr, zzd, zzbeVar);
            if (i != zzbeVar.zza) {
                break;
            }
            zzd = zzd(zzedVar, bArr, zzh, i3, zzbeVar);
        }
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(byte[] bArr, int i, zzcu zzcuVar, zzbe zzbeVar) throws IOException {
        zzcp zzcpVar = (zzcp) zzcuVar;
        int zzh = zzh(bArr, i, zzbeVar);
        int i2 = zzbeVar.zza + zzh;
        while (zzh < i2) {
            zzh = zzh(bArr, zzh, zzbeVar);
            zzcpVar.zzf(zzbeVar.zza);
        }
        if (zzh == i2) {
            return zzh;
        }
        throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(int i, byte[] bArr, int i2, int i3, zzeq zzeqVar, zzbe zzbeVar) throws zzcx {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int zzk = zzk(bArr, i2, zzbeVar);
                zzeqVar.zzj(i, Long.valueOf(zzbeVar.zzb));
                return zzk;
            } else if (i4 == 1) {
                zzeqVar.zzj(i, Long.valueOf(zzn(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int zzh = zzh(bArr, i2, zzbeVar);
                int i5 = zzbeVar.zza;
                if (i5 >= 0) {
                    if (i5 <= bArr.length - zzh) {
                        zzeqVar.zzj(i, i5 == 0 ? zzbp.zzb : zzbp.zzk(bArr, zzh, i5));
                        return zzh + i5;
                    }
                    throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                throw new zzcx("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            } else if (i4 != 3) {
                if (i4 == 5) {
                    zzeqVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
                    return i2 + 4;
                }
                throw new zzcx("Protocol message contained an invalid tag (zero).");
            } else {
                int i6 = (i & (-8)) | 4;
                zzeq zzf = zzeq.zzf();
                int i7 = zzbeVar.zze + 1;
                zzbeVar.zze = i7;
                zzo(i7);
                int i8 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int zzh2 = zzh(bArr, i2, zzbeVar);
                    i8 = zzbeVar.zza;
                    if (i8 == i6) {
                        i2 = zzh2;
                        break;
                    }
                    i2 = zzg(i8, bArr, zzh2, i3, zzf, zzbeVar);
                }
                zzbeVar.zze--;
                if (i2 > i3 || i8 != i6) {
                    throw new zzcx("Failed to parse the message.");
                }
                zzeqVar.zzj(i, zzf);
                return i2;
            }
        }
        throw new zzcx("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(byte[] bArr, int i, zzbe zzbeVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            zzbeVar.zza = b;
            return i2;
        }
        return zzi(b, bArr, i2, zzbeVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(int i, byte[] bArr, int i2, zzbe zzbeVar) {
        int i3;
        byte b = bArr[i2];
        int i4 = i2 + 1;
        int i5 = i & 127;
        if (b >= 0) {
            i3 = b << 7;
        } else {
            int i6 = i5 | ((b & Byte.MAX_VALUE) << 7);
            int i7 = i2 + 2;
            byte b2 = bArr[i4];
            if (b2 >= 0) {
                zzbeVar.zza = i6 | (b2 << 14);
                return i7;
            }
            i5 = i6 | ((b2 & Byte.MAX_VALUE) << 14);
            i4 = i2 + 3;
            byte b3 = bArr[i7];
            if (b3 >= 0) {
                i3 = b3 << 21;
            } else {
                int i8 = i5 | ((b3 & Byte.MAX_VALUE) << 21);
                int i9 = i2 + 4;
                byte b4 = bArr[i4];
                if (b4 >= 0) {
                    zzbeVar.zza = i8 | (b4 << 28);
                    return i9;
                }
                int i10 = i8 | ((b4 & Byte.MAX_VALUE) << 28);
                while (true) {
                    int i11 = i9 + 1;
                    if (bArr[i9] >= 0) {
                        zzbeVar.zza = i10;
                        return i11;
                    }
                    i9 = i11;
                }
            }
        }
        zzbeVar.zza = i5 | i3;
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(int i, byte[] bArr, int i2, int i3, zzcu zzcuVar, zzbe zzbeVar) {
        zzcp zzcpVar = (zzcp) zzcuVar;
        int zzh = zzh(bArr, i2, zzbeVar);
        while (true) {
            zzcpVar.zzf(zzbeVar.zza);
            if (zzh >= i3) {
                break;
            }
            int zzh2 = zzh(bArr, zzh, zzbeVar);
            if (i != zzbeVar.zza) {
                break;
            }
            zzh = zzh(bArr, zzh2, zzbeVar);
        }
        return zzh;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(byte[] bArr, int i, zzbe zzbeVar) {
        byte b;
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzbeVar.zzb = j;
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
        zzbeVar.zzb = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(Object obj, zzed zzedVar, byte[] bArr, int i, int i2, int i3, zzbe zzbeVar) throws IOException {
        zzdv zzdvVar = (zzdv) zzedVar;
        int i4 = zzbeVar.zze + 1;
        zzbeVar.zze = i4;
        zzo(i4);
        int zzc = zzdvVar.zzc(obj, bArr, i, i2, i3, zzbeVar);
        zzbeVar.zze--;
        zzbeVar.zzc = obj;
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzm(Object obj, zzed zzedVar, byte[] bArr, int i, int i2, zzbe zzbeVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = zzi(i4, bArr, i3, zzbeVar);
            i4 = zzbeVar.zza;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = zzbeVar.zze + 1;
        zzbeVar.zze = i6;
        zzo(i6);
        int i7 = i4 + i5;
        zzedVar.zzh(obj, bArr, i5, i7, zzbeVar);
        zzbeVar.zze--;
        zzbeVar.zzc = obj;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long zzn(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    private static void zzo(int i) throws zzcx {
        if (i >= zzb) {
            throw new zzcx("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
