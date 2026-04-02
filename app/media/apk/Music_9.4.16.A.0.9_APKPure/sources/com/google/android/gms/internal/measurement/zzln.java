package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class zzln implements zzlk {
    @Override // com.google.android.gms.internal.measurement.zzlk
    public final int zza(int i, Object obj, Object obj2) {
        zzll zzllVar = (zzll) obj;
        zzlj zzljVar = (zzlj) obj2;
        if (zzllVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzllVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final zzli<?, ?> zza(Object obj) {
        zzlj zzljVar = (zzlj) obj;
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final Object zza(Object obj, Object obj2) {
        zzll zzllVar = (zzll) obj;
        zzll zzllVar2 = (zzll) obj2;
        if (!zzllVar2.isEmpty()) {
            if (!zzllVar.zzd()) {
                zzllVar = zzllVar.zzb();
            }
            zzllVar.zza(zzllVar2);
        }
        return zzllVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final Object zzb(Object obj) {
        return zzll.zza().zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final Object zzc(Object obj) {
        ((zzll) obj).zzc();
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final Map<?, ?> zzd(Object obj) {
        return (zzll) obj;
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final Map<?, ?> zze(Object obj) {
        return (zzll) obj;
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final boolean zzf(Object obj) {
        return !((zzll) obj).zzd();
    }
}
