package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzym {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(byte[] bArr, int i, zzyl zzylVar) throws zzacq {
        int zzi = zzi(bArr, i, zzylVar);
        int i2 = zzylVar.zza;
        if (i2 >= 0) {
            if (i2 <= bArr.length - zzi) {
                if (i2 == 0) {
                    zzylVar.zzc = zzyx.zzb;
                    return zzi;
                }
                zzylVar.zzc = zzyx.zzj(bArr, zzi, i2);
                return zzi + i2;
            }
            throw new zzacq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzacq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(byte[] bArr, int i) {
        int i2 = (bArr[i + 1] & 255) << 8;
        return ((bArr[i + 3] & 255) << 24) | i2 | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(zzadx zzadxVar, byte[] bArr, int i, int i2, int i3, zzyl zzylVar) throws IOException {
        Object zze = zzadxVar.zze();
        int zzm = zzm(zze, zzadxVar, bArr, i, i2, i3, zzylVar);
        zzadxVar.zzf(zze);
        zzylVar.zzc = zze;
        return zzm;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzd(zzadx zzadxVar, byte[] bArr, int i, int i2, zzyl zzylVar) throws IOException {
        Object zze = zzadxVar.zze();
        int zzn = zzn(zze, zzadxVar, bArr, i, i2, zzylVar);
        zzadxVar.zzf(zze);
        zzylVar.zzc = zze;
        return zzn;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zze(zzadx zzadxVar, int i, byte[] bArr, int i2, int i3, zzacn zzacnVar, zzyl zzylVar) throws IOException {
        int zzd = zzd(zzadxVar, bArr, i2, i3, zzylVar);
        while (true) {
            zzacnVar.add(zzylVar.zzc);
            if (zzd >= i3) {
                break;
            }
            int zzi = zzi(bArr, zzd, zzylVar);
            if (i != zzylVar.zza) {
                break;
            }
            zzd = zzd(zzadxVar, bArr, zzi, i3, zzylVar);
        }
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(byte[] bArr, int i, zzacn zzacnVar, zzyl zzylVar) throws IOException {
        zzacg zzacgVar = (zzacg) zzacnVar;
        int zzi = zzi(bArr, i, zzylVar);
        int i2 = zzylVar.zza + zzi;
        while (zzi < i2) {
            zzi = zzi(bArr, zzi, zzylVar);
            zzacgVar.zzh(zzylVar.zza);
        }
        if (zzi == i2) {
            return zzi;
        }
        throw new zzacq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzg(byte[] bArr, int i, zzyl zzylVar) throws zzacq {
        int zzi = zzi(bArr, i, zzylVar);
        int i2 = zzylVar.zza;
        if (i2 >= 0) {
            if (i2 == 0) {
                zzylVar.zzc = GoogleAnalyticsConstants.EMPTY_LABEL;
                return zzi;
            }
            zzylVar.zzc = new String(bArr, zzi, i2, zzaco.zza);
            return zzi + i2;
        }
        throw new zzacq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i, byte[] bArr, int i2, int i3, zzaen zzaenVar, zzyl zzylVar) throws zzacq {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int zzl = zzl(bArr, i2, zzylVar);
                zzaenVar.zzj(i, Long.valueOf(zzylVar.zzb));
                return zzl;
            } else if (i4 == 1) {
                zzaenVar.zzj(i, Long.valueOf(zzp(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int zzi = zzi(bArr, i2, zzylVar);
                int i5 = zzylVar.zza;
                if (i5 >= 0) {
                    if (i5 <= bArr.length - zzi) {
                        zzaenVar.zzj(i, i5 == 0 ? zzyx.zzb : zzyx.zzj(bArr, zzi, i5));
                        return zzi + i5;
                    }
                    throw new zzacq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                throw new zzacq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            } else if (i4 != 3) {
                if (i4 == 5) {
                    zzaenVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
                    return i2 + 4;
                }
                throw new zzacq("Protocol message contained an invalid tag (zero).");
            } else {
                int i6 = (i & (-8)) | 4;
                zzaen zzf = zzaen.zzf();
                int i7 = zzylVar.zze + 1;
                zzylVar.zze = i7;
                zzq(i7);
                int i8 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int zzi2 = zzi(bArr, i2, zzylVar);
                    i8 = zzylVar.zza;
                    if (i8 == i6) {
                        i2 = zzi2;
                        break;
                    }
                    i2 = zzh(i8, bArr, zzi2, i3, zzf, zzylVar);
                }
                zzylVar.zze--;
                if (i2 > i3 || i8 != i6) {
                    throw new zzacq("Failed to parse the message.");
                }
                zzaenVar.zzj(i, zzf);
                return i2;
            }
        }
        throw new zzacq("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzi(byte[] bArr, int i, zzyl zzylVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            zzylVar.zza = b;
            return i2;
        }
        return zzj(b, bArr, i2, zzylVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(int i, byte[] bArr, int i2, zzyl zzylVar) {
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
                zzylVar.zza = i6 | (b2 << 14);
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
                    zzylVar.zza = i8 | (b4 << 28);
                    return i9;
                }
                int i10 = i8 | ((b4 & Byte.MAX_VALUE) << 28);
                while (true) {
                    int i11 = i9 + 1;
                    if (bArr[i9] >= 0) {
                        zzylVar.zza = i10;
                        return i11;
                    }
                    i9 = i11;
                }
            }
        }
        zzylVar.zza = i5 | i3;
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzk(int i, byte[] bArr, int i2, int i3, zzacn zzacnVar, zzyl zzylVar) {
        zzacg zzacgVar = (zzacg) zzacnVar;
        int zzi = zzi(bArr, i2, zzylVar);
        while (true) {
            zzacgVar.zzh(zzylVar.zza);
            if (zzi >= i3) {
                break;
            }
            int zzi2 = zzi(bArr, zzi, zzylVar);
            if (i != zzylVar.zza) {
                break;
            }
            zzi = zzi(bArr, zzi2, zzylVar);
        }
        return zzi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzl(byte[] bArr, int i, zzyl zzylVar) {
        byte b;
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzylVar.zzb = j;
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
        zzylVar.zzb = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzm(Object obj, zzadx zzadxVar, byte[] bArr, int i, int i2, int i3, zzyl zzylVar) throws IOException {
        zzado zzadoVar = (zzado) zzadxVar;
        int i4 = zzylVar.zze + 1;
        zzylVar.zze = i4;
        zzq(i4);
        int zzc = zzadoVar.zzc(obj, bArr, i, i2, i3, zzylVar);
        zzylVar.zze--;
        zzylVar.zzc = obj;
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzn(Object obj, zzadx zzadxVar, byte[] bArr, int i, int i2, zzyl zzylVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = zzj(i4, bArr, i3, zzylVar);
            i4 = zzylVar.zza;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw new zzacq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = zzylVar.zze + 1;
        zzylVar.zze = i6;
        zzq(i6);
        int i7 = i4 + i5;
        zzadxVar.zzi(obj, bArr, i5, i7, zzylVar);
        zzylVar.zze--;
        zzylVar.zzc = obj;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzo(int i, byte[] bArr, int i2, int i3, zzyl zzylVar) throws zzacq {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 5) {
                                return i2 + 4;
                            }
                            throw new zzacq("Protocol message contained an invalid tag (zero).");
                        }
                        int i5 = (i & (-8)) | 4;
                        int i6 = 0;
                        while (i2 < i3) {
                            i2 = zzi(bArr, i2, zzylVar);
                            i6 = zzylVar.zza;
                            if (i6 == i5) {
                                break;
                            }
                            i2 = zzo(i6, bArr, i2, i3, zzylVar);
                        }
                        if (i2 > i3 || i6 != i5) {
                            throw new zzacq("Failed to parse the message.");
                        }
                        return i2;
                    }
                    return zzi(bArr, i2, zzylVar) + zzylVar.zza;
                }
                return i2 + 8;
            }
            return zzl(bArr, i2, zzylVar);
        }
        throw new zzacq("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long zzp(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    private static void zzq(int i) throws zzacq {
        if (i >= zzb) {
            throw new zzacq("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
