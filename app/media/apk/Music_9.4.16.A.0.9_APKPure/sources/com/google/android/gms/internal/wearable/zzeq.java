package com.google.android.gms.internal.wearable;

import java.io.IOException;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class zzeq {
    private static final zzeq zza = new zzeq(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzeq() {
        this(0, new int[8], new Object[8], true);
    }

    private zzeq(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzeq zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzeq zze(zzeq zzeqVar, zzeq zzeqVar2) {
        int i = zzeqVar.zzb + zzeqVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzeqVar.zzc, i);
        System.arraycopy(zzeqVar2.zzc, 0, copyOf, zzeqVar.zzb, zzeqVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzeqVar.zzd, i);
        System.arraycopy(zzeqVar2.zzd, 0, copyOf2, zzeqVar.zzb, zzeqVar2.zzb);
        return new zzeq(i, copyOf, copyOf2, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzeq zzf() {
        return new zzeq(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zzeq)) {
            zzeq zzeqVar = (zzeq) obj;
            int i = this.zzb;
            if (i == zzeqVar.zzb) {
                int[] iArr = this.zzc;
                int[] iArr2 = zzeqVar.zzc;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        Object[] objArr = this.zzd;
                        Object[] objArr2 = zzeqVar.zzd;
                        int i3 = this.zzb;
                        for (int i4 = 0; i4 < i3; i4++) {
                            if (objArr[i4].equals(objArr2[i4])) {
                            }
                        }
                        return true;
                    } else if (iArr[i2] != iArr2[i2]) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + 527;
        int[] iArr = this.zzc;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = ((i2 * 31) + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public final int zza() {
        int zzz;
        int zzA;
        int i;
        int i2 = this.zze;
        if (i2 == -1) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.zzb; i4++) {
                int i5 = this.zzc[i4];
                int i6 = i5 >>> 3;
                int i7 = i5 & 7;
                if (i7 != 0) {
                    if (i7 == 1) {
                        ((Long) this.zzd[i4]).longValue();
                        i = zzbw.zzz(i6 << 3) + 8;
                    } else if (i7 == 2) {
                        int zzz2 = zzbw.zzz(i6 << 3);
                        int zzd = ((zzbp) this.zzd[i4]).zzd();
                        i = zzz2 + zzbw.zzz(zzd) + zzd;
                    } else if (i7 == 3) {
                        int zzz3 = zzbw.zzz(i6 << 3);
                        zzz = zzz3 + zzz3;
                        zzA = ((zzeq) this.zzd[i4]).zza();
                    } else if (i7 != 5) {
                        throw new IllegalStateException(new zzcw("Protocol message tag had invalid wire type."));
                    } else {
                        ((Integer) this.zzd[i4]).intValue();
                        i = zzbw.zzz(i6 << 3) + 4;
                    }
                    i3 += i;
                } else {
                    int i8 = i6 << 3;
                    long longValue = ((Long) this.zzd[i4]).longValue();
                    zzz = zzbw.zzz(i8);
                    zzA = zzbw.zzA(longValue);
                }
                i = zzz + zzA;
                i3 += i;
            }
            this.zze = i3;
            return i3;
        }
        return i2;
    }

    public final int zzb() {
        int i = this.zze;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < this.zzb; i3++) {
                int zzz = zzbw.zzz(8);
                int zzz2 = zzbw.zzz(16) + zzbw.zzz(this.zzc[i3] >>> 3);
                int zzz3 = zzbw.zzz(24);
                int zzd = ((zzbp) this.zzd[i3]).zzd();
                i2 += zzz + zzz + zzz2 + zzz3 + zzbw.zzz(zzd) + zzd;
            }
            this.zze = i2;
            return i2;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzeq zzd(zzeq zzeqVar) {
        if (zzeqVar.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzeqVar.zzb;
        zzm(i);
        System.arraycopy(zzeqVar.zzc, 0, this.zzc, this.zzb, zzeqVar.zzb);
        System.arraycopy(zzeqVar.zzd, 0, this.zzd, this.zzb, zzeqVar.zzb);
        this.zzb = i;
        return this;
    }

    final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzi(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzdu.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzj(int i, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzk(zzfc zzfcVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzfcVar.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzl(zzfc zzfcVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzfcVar.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzfcVar.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzfcVar.zzd(i4, (zzbp) obj);
                } else if (i3 == 3) {
                    zzfcVar.zzF(i4);
                    ((zzeq) obj).zzl(zzfcVar);
                    zzfcVar.zzh(i4);
                } else if (i3 != 5) {
                    throw new RuntimeException(new zzcw("Protocol message tag had invalid wire type."));
                } else {
                    zzfcVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }
}
