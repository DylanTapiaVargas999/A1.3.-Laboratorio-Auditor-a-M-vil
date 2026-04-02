package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzmf {
    private static final zzmf zza = new zzmf();
    private final ConcurrentMap<Class<?>, zzmj<?>> zzc = new ConcurrentHashMap();
    private final zzmi zzb = new zzlf();

    private zzmf() {
    }

    public static zzmf zza() {
        return zza;
    }

    public final <T> zzmj<T> zza(Class<T> cls) {
        zzkk.zza(cls, "messageType");
        zzmj<T> zzmjVar = (zzmj<T>) this.zzc.get(cls);
        if (zzmjVar == null) {
            zzmj<T> zza2 = this.zzb.zza(cls);
            zzkk.zza(cls, "messageType");
            zzkk.zza(zza2, "schema");
            zzmj<T> zzmjVar2 = (zzmj<T>) this.zzc.putIfAbsent(cls, zza2);
            return zzmjVar2 != null ? zzmjVar2 : zza2;
        }
        return zzmjVar;
    }

    public final <T> zzmj<T> zza(T t) {
        return zza((Class) t.getClass());
    }
}
