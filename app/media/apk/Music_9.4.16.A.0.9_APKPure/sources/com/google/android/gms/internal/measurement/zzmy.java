package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class zzmy {
    private static final zzmy zza = new zzmy(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzmy() {
        this(0, new int[8], new Object[8], true);
    }

    private zzmy(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzmy zza(zzmy zzmyVar, zzmy zzmyVar2) {
        int i = zzmyVar.zzb + zzmyVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzmyVar.zzc, i);
        System.arraycopy(zzmyVar2.zzc, 0, copyOf, zzmyVar.zzb, zzmyVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzmyVar.zzd, i);
        System.arraycopy(zzmyVar2.zzd, 0, copyOf2, zzmyVar.zzb, zzmyVar2.zzb);
        return new zzmy(i, copyOf, copyOf2, true);
    }

    private final void zza(int i) {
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

    private static void zza(int i, Object obj, zznq zznqVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            zznqVar.zzb(i2, ((Long) obj).longValue());
        } else if (i3 == 1) {
            zznqVar.zza(i2, ((Long) obj).longValue());
        } else if (i3 == 2) {
            zznqVar.zza(i2, (zziz) obj);
        } else if (i3 != 3) {
            if (i3 != 5) {
                throw new RuntimeException(zzkq.zza());
            }
            zznqVar.zzb(i2, ((Integer) obj).intValue());
        } else if (zznqVar.zza() == 1) {
            zznqVar.zzb(i2);
            ((zzmy) obj).zzb(zznqVar);
            zznqVar.zza(i2);
        } else {
            zznqVar.zza(i2);
            ((zzmy) obj).zzb(zznqVar);
            zznqVar.zzb(i2);
        }
    }

    public static zzmy zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzmy zzd() {
        return new zzmy();
    }

    private final void zzf() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zzmy)) {
            zzmy zzmyVar = (zzmy) obj;
            int i = this.zzb;
            if (i == zzmyVar.zzb) {
                int[] iArr = this.zzc;
                int[] iArr2 = zzmyVar.zzc;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        Object[] objArr = this.zzd;
                        Object[] objArr2 = zzmyVar.zzd;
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
        int i2 = (i + 527) * 31;
        int[] iArr = this.zzc;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public final int zza() {
        int zzg;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                zzg = zzjr.zzg(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 == 1) {
                zzg = zzjr.zzc(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 == 2) {
                zzg = zzjr.zzc(i5, (zziz) this.zzd[i3]);
            } else if (i6 == 3) {
                zzg = (zzjr.zzi(i5) << 1) + ((zzmy) this.zzd[i3]).zza();
            } else if (i6 != 5) {
                throw new IllegalStateException(zzkq.zza());
            } else {
                zzg = zzjr.zzf(i5, ((Integer) this.zzd[i3]).intValue());
            }
            i2 += zzg;
        }
        this.zze = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzmy zza(zzmy zzmyVar) {
        if (zzmyVar.equals(zza)) {
            return this;
        }
        zzf();
        int i = this.zzb + zzmyVar.zzb;
        zza(i);
        System.arraycopy(zzmyVar.zzc, 0, this.zzc, this.zzb, zzmyVar.zzb);
        System.arraycopy(zzmyVar.zzd, 0, this.zzd, this.zzb, zzmyVar.zzb);
        this.zzb = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(int i, Object obj) {
        zzf();
        zza(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(zznq zznqVar) throws IOException {
        if (zznqVar.zza() == 2) {
            for (int i = this.zzb - 1; i >= 0; i--) {
                zznqVar.zza(this.zzc[i] >>> 3, this.zzd[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zznqVar.zza(this.zzc[i2] >>> 3, this.zzd[i2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzls.zza(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            i2 += zzjr.zzd(this.zzc[i3] >>> 3, (zziz) this.zzd[i3]);
        }
        this.zze = i2;
        return i2;
    }

    public final void zzb(zznq zznqVar) throws IOException {
        if (this.zzb == 0) {
            return;
        }
        if (zznqVar.zza() == 1) {
            for (int i = 0; i < this.zzb; i++) {
                zza(this.zzc[i], this.zzd[i], zznqVar);
            }
            return;
        }
        for (int i2 = this.zzb - 1; i2 >= 0; i2--) {
            zza(this.zzc[i2], this.zzd[i2], zznqVar);
        }
    }

    public final void zze() {
        if (this.zzf) {
            this.zzf = false;
        }
    }
}
