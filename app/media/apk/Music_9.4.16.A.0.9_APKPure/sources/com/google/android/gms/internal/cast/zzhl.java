package com.google.android.gms.internal.cast;

import com.sonyericsson.music.ui.ExpLinearShadow;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class zzhl extends zzhd implements Set {
    private transient zzhh zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzh(int i) {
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

    public static zzhl zzj(Collection collection) {
        Object[] array = collection.toArray();
        return zzm(array.length, array);
    }

    public static zzhl zzk() {
        return zzhu.zza;
    }

    private static zzhl zzm(int i, Object... objArr) {
        if (i != 0) {
            if (i == 1) {
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                return new zzhw(obj);
            }
            int zzh = zzh(i);
            Object[] objArr2 = new Object[zzh];
            int i2 = zzh - 1;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                Object obj2 = objArr[i5];
                zzhn.zza(obj2, i5);
                int hashCode = obj2.hashCode();
                int zza = zzha.zza(hashCode);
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
                return new zzhw(obj4);
            }
            if (zzh(i4) < zzh / 2) {
                return zzm(i4, objArr);
            }
            int length = objArr.length;
            if (i4 < (length >> 1) + (length >> 2)) {
                objArr = Arrays.copyOf(objArr, i4);
            }
            return new zzhu(objArr, i3, objArr2, i2, i4);
        }
        return zzhu.zza;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzhl) && zzl() && ((zzhl) obj).zzl() && hashCode() != obj.hashCode()) {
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
        return zzhv.zza(this);
    }

    @Override // com.google.android.gms.internal.cast.zzhd
    public zzhh zzd() {
        zzhh zzhhVar = this.zza;
        if (zzhhVar == null) {
            zzhh zzi = zzi();
            this.zza = zzi;
            return zzi;
        }
        return zzhhVar;
    }

    @Override // com.google.android.gms.internal.cast.zzhd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: zze */
    public abstract zzhx iterator();

    zzhh zzi() {
        Object[] array = toArray();
        int i = zzhh.zzd;
        return zzhh.zzi(array, array.length);
    }

    boolean zzl() {
        return false;
    }
}
