package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzj {
    public static zzaq zza(zzgo.zzd zzdVar) {
        if (zzdVar == null) {
            return zzaq.zzc;
        }
        int i = zzi.zza[zzdVar.zzb().ordinal()];
        if (i == 1) {
            return zzdVar.zzj() ? new zzas(zzdVar.zze()) : zzaq.zzj;
        } else if (i == 2) {
            return zzdVar.zzi() ? new zzai(Double.valueOf(zzdVar.zza())) : new zzai(null);
        } else if (i == 3) {
            return zzdVar.zzh() ? new zzag(Boolean.valueOf(zzdVar.zzg())) : new zzag(null);
        } else if (i != 4) {
            if (i != 5) {
                String valueOf = String.valueOf(zzdVar);
                throw new IllegalStateException("Invalid entity: " + valueOf);
            }
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        } else {
            List<zzgo.zzd> zzf = zzdVar.zzf();
            ArrayList arrayList = new ArrayList();
            for (zzgo.zzd zzdVar2 : zzf) {
                arrayList.add(zza(zzdVar2));
            }
            return new zzat(zzdVar.zzd(), arrayList);
        }
    }

    public static zzaq zza(Object obj) {
        if (obj == null) {
            return zzaq.zzd;
        }
        if (obj instanceof String) {
            return new zzas((String) obj);
        }
        if (obj instanceof Double) {
            return new zzai((Double) obj);
        }
        if (obj instanceof Long) {
            return new zzai(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new zzai(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new zzag((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof List) {
                zzaf zzafVar = new zzaf();
                for (Object obj2 : (List) obj) {
                    zzafVar.zza(zza(obj2));
                }
                return zzafVar;
            }
            throw new IllegalArgumentException("Invalid value type");
        }
        zzap zzapVar = new zzap();
        Map map = (Map) obj;
        for (Object obj3 : map.keySet()) {
            zzaq zza = zza(map.get(obj3));
            if (obj3 != null) {
                if (!(obj3 instanceof String)) {
                    obj3 = obj3.toString();
                }
                zzapVar.zza((String) obj3, zza);
            }
        }
        return zzapVar;
    }
}
