package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
final class zzadg {
    public static final boolean zza(Object obj) {
        return !((zzadf) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzadf zzadfVar = (zzadf) obj;
        zzadf zzadfVar2 = (zzadf) obj2;
        if (!zzadfVar2.isEmpty()) {
            if (!zzadfVar.zze()) {
                zzadfVar = zzadfVar.zzb();
            }
            zzadfVar.zzd(zzadfVar2);
        }
        return zzadfVar;
    }
}
