package com.google.android.gms.internal.gtm;

import java.util.List;
/* loaded from: classes.dex */
final class zzacy {
    public static final List zza(Object obj, long j) {
        zzacn zzacnVar = (zzacn) zzaet.zzf(obj, j);
        if (zzacnVar.zzc()) {
            return zzacnVar;
        }
        int size = zzacnVar.size();
        zzacn zzd = zzacnVar.zzd(size == 0 ? 10 : size + size);
        zzaet.zzs(obj, j, zzd);
        return zzd;
    }
}
