package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzki;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class zzjv {
    static final zzjv zza = new zzjv(true);
    private static volatile boolean zzb = false;
    private static volatile zzjv zzc;
    private final Map<zza, zzki.zzf<?, ?>> zzd;

    /* loaded from: classes.dex */
    private static final class zza {
        private final Object zza;
        private final int zzb;

        zza(Object obj, int i) {
            this.zza = obj;
            this.zzb = i;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof zza) {
                zza zzaVar = (zza) obj;
                return this.zza == zzaVar.zza && this.zzb == zzaVar.zzb;
            }
            return false;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.zza) * 65535) + this.zzb;
        }
    }

    zzjv() {
        this.zzd = new HashMap();
    }

    private zzjv(boolean z) {
        this.zzd = Collections.emptyMap();
    }

    public static zzjv zza() {
        zzjv zzjvVar = zzc;
        if (zzjvVar != null) {
            return zzjvVar;
        }
        synchronized (zzjv.class) {
            try {
                zzjv zzjvVar2 = zzc;
                if (zzjvVar2 != null) {
                    return zzjvVar2;
                }
                zzjv zza2 = zzkg.zza(zzjv.class);
                zzc = zza2;
                return zza2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <ContainingType extends zzlr> zzki.zzf<ContainingType, ?> zza(ContainingType containingtype, int i) {
        return (zzki.zzf<ContainingType, ?>) this.zzd.get(new zza(containingtype, i));
    }
}
