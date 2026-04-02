package com.google.android.gms.internal.cast;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zztt implements zzuy {
    private static final zztt zza = new zztt();

    private zztt() {
    }

    public static zztt zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.cast.zzuy
    public final zzux zzb(Class cls) {
        if (zztx.class.isAssignableFrom(cls)) {
            try {
                return (zzux) zztx.zzz(cls.asSubclass(zztx.class)).zzb(3, null, null);
            } catch (Exception e) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
            }
        }
        throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.cast.zzuy
    public final boolean zzc(Class cls) {
        return zztx.class.isAssignableFrom(cls);
    }
}
