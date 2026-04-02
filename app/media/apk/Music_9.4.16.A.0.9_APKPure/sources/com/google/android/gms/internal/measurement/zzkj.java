package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzki;
/* loaded from: classes.dex */
final class zzkj implements zzlo {
    private static final zzkj zza = new zzkj();

    private zzkj() {
    }

    public static zzkj zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzlo
    public final zzlp zza(Class<?> cls) {
        if (!zzki.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException("Unsupported message type: " + name);
        }
        try {
            return (zzlp) zzki.zza((Class<zzki>) cls.asSubclass(zzki.class)).zza(zzki.zze.zzc, (Object) null, (Object) null);
        } catch (Exception e) {
            String name2 = cls.getName();
            throw new RuntimeException("Unable to get message info for " + name2, e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlo
    public final boolean zzb(Class<?> cls) {
        return zzki.class.isAssignableFrom(cls);
    }
}
