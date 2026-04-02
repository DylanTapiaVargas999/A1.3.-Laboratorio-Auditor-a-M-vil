package com.google.android.gms.internal.gtm;

import com.sonyericsson.music.ui.ExpLinearShadow;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class zztp extends zzti implements Set {
    private transient zztl zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzf(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return ExpLinearShadow.BASE_COLOR;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int highestOneBit = Integer.highestOneBit(max - 1);
        do {
            highestOneBit += highestOneBit;
        } while (highestOneBit * 0.7d < max);
        return highestOneBit;
    }

    public static zztp zzi(Object obj, Object obj2, Object obj3) {
        return zzl(3, GoogleAnalyticsConstants.EMPTY_LABEL, "0", "false");
    }

    public static zztp zzj(Object obj, Object obj2, Object obj3, Object obj4) {
        return zzl(4, "GET", "HEAD", "POST", "PUT");
    }

    private static zztp zzl(int i, Object... objArr) {
        if (i != 0) {
            if (i == 1) {
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                return new zztz(obj);
            }
            int zzf = zzf(i);
            Object[] objArr2 = new Object[zzf];
            int i2 = zzf - 1;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                Object obj2 = objArr[i5];
                if (obj2 == null) {
                    throw new NullPointerException("at index " + i5);
                }
                int hashCode = obj2.hashCode();
                int zza = zzth.zza(hashCode);
                while (true) {
                    int i6 = zza & i2;
                    Object obj3 = objArr2[i6];
                    if (obj3 == null) {
                        objArr[i4] = obj2;
                        objArr2[i6] = obj2;
                        i3 += hashCode;
                        i4++;
                        break;
                    } else if (!obj3.equals(obj2)) {
                        zza++;
                    }
                }
            }
            Arrays.fill(objArr, i4, i, (Object) null);
            if (i4 == 1) {
                Object obj4 = objArr[0];
                Objects.requireNonNull(obj4);
                return new zztz(obj4);
            }
            if (zzf(i4) < zzf / 2) {
                return zzl(i4, objArr);
            }
            int length = objArr.length;
            if (i4 < (length >> 1) + (length >> 2)) {
                objArr = Arrays.copyOf(objArr, i4);
            }
            return new zztx(objArr, i3, objArr2, i2, i4);
        }
        return zztx.zza;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zztp) && zzk() && ((zztp) obj).zzk() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzty.zza(this);
    }

    @Override // com.google.android.gms.internal.gtm.zzti, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: zzd */
    public abstract zzua iterator();

    public final zztl zzg() {
        zztl zztlVar = this.zza;
        if (zztlVar == null) {
            zztl zzh = zzh();
            this.zza = zzh;
            return zzh;
        }
        return zztlVar;
    }

    zztl zzh() {
        Object[] array = toArray();
        int i = zztl.zzd;
        return zztl.zzg(array, array.length);
    }

    boolean zzk() {
        return false;
    }
}
