package com.google.android.gms.internal.cast;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class zzhk implements Map, Serializable {
    private transient zzhl zza;
    private transient zzhl zzb;
    private transient zzhd zzc;

    public static zzhk zzc(Iterable iterable) {
        zzhj zzhjVar = new zzhj(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        zzhjVar.zza(iterable);
        zzhi zzhiVar = zzhjVar.zzc;
        if (zzhiVar == null) {
            zzht zzh = zzht.zzh(zzhjVar.zzb, zzhjVar.zza, zzhjVar);
            zzhi zzhiVar2 = zzhjVar.zzc;
            if (zzhiVar2 == null) {
                return zzh;
            }
            throw zzhiVar2.zza();
        }
        throw zzhiVar.zza();
    }

    public static zzhk zzd() {
        return zzht.zza;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzhv.zza(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        zzhl zzhlVar = this.zzb;
        if (zzhlVar == null) {
            zzhl zzf = zzf();
            this.zzb = zzf;
            return zzf;
        }
        return zzhlVar;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException("size cannot be negative but was: " + size);
        }
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    abstract zzhd zza();

    @Override // java.util.Map
    /* renamed from: zzb */
    public final zzhd values() {
        zzhd zzhdVar = this.zzc;
        if (zzhdVar == null) {
            zzhd zza = zza();
            this.zzc = zza;
            return zza;
        }
        return zzhdVar;
    }

    abstract zzhl zze();

    abstract zzhl zzf();

    @Override // java.util.Map
    /* renamed from: zzg */
    public final zzhl entrySet() {
        zzhl zzhlVar = this.zza;
        if (zzhlVar == null) {
            zzhl zze = zze();
            this.zza = zze;
            return zze;
        }
        return zzhlVar;
    }
}
