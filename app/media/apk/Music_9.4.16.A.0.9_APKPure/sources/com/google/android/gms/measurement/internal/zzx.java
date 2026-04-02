package com.google.android.gms.measurement.internal;

import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzgg;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzx {
    private String zza;
    private boolean zzb;
    private zzgg.zzm zzc;
    private BitSet zzd;
    private BitSet zze;
    private Map zzf;
    private Map zzg;
    private final /* synthetic */ zzv zzh;

    private zzx(zzv zzvVar, String str) {
        this.zzh = zzvVar;
        this.zza = str;
        this.zzb = true;
        this.zzd = new BitSet();
        this.zze = new BitSet();
        this.zzf = new ArrayMap();
        this.zzg = new ArrayMap();
    }

    private zzx(zzv zzvVar, String str, zzgg.zzm zzmVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2) {
        this.zzh = zzvVar;
        this.zza = str;
        this.zzd = bitSet;
        this.zze = bitSet2;
        this.zzf = map;
        this.zzg = new ArrayMap();
        if (map2 != null) {
            for (Integer num : map2.keySet()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add((Long) map2.get(num));
                this.zzg.put(num, arrayList);
            }
        }
        this.zzb = false;
        this.zzc = zzmVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ BitSet zza(zzx zzxVar) {
        return zzxVar.zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Iterable] */
    public final zzgg.zzd zza(int i) {
        ArrayList arrayList;
        ?? arrayList2;
        zzgg.zzd.zza zzb = zzgg.zzd.zzb();
        zzb.zza(i);
        zzb.zza(this.zzb);
        zzgg.zzm zzmVar = this.zzc;
        if (zzmVar != null) {
            zzb.zza(zzmVar);
        }
        zzgg.zzm.zza zzd = zzgg.zzm.zze().zzb(zzpz.zza(this.zzd)).zzd(zzpz.zza(this.zze));
        if (this.zzf == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(this.zzf.size());
            for (Integer num : this.zzf.keySet()) {
                int intValue = num.intValue();
                Long l = (Long) this.zzf.get(num);
                if (l != null) {
                    arrayList.add((zzgg.zze) ((com.google.android.gms.internal.measurement.zzki) zzgg.zze.zzc().zza(intValue).zza(l.longValue()).zzaj()));
                }
            }
        }
        if (arrayList != null) {
            zzd.zza(arrayList);
        }
        if (this.zzg == null) {
            arrayList2 = Collections.emptyList();
        } else {
            arrayList2 = new ArrayList(this.zzg.size());
            for (Integer num2 : this.zzg.keySet()) {
                zzgg.zzn.zza zza = zzgg.zzn.zzc().zza(num2.intValue());
                List list = (List) this.zzg.get(num2);
                if (list != null) {
                    Collections.sort(list);
                    zza.zza(list);
                }
                arrayList2.add((zzgg.zzn) ((com.google.android.gms.internal.measurement.zzki) zza.zzaj()));
            }
        }
        zzd.zzc(arrayList2);
        zzb.zza(zzd);
        return (zzgg.zzd) ((com.google.android.gms.internal.measurement.zzki) zzb.zzaj());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(zzac zzacVar) {
        int zza = zzacVar.zza();
        Boolean bool = zzacVar.zzc;
        if (bool != null) {
            this.zze.set(zza, bool.booleanValue());
        }
        Boolean bool2 = zzacVar.zzd;
        if (bool2 != null) {
            this.zzd.set(zza, bool2.booleanValue());
        }
        if (zzacVar.zze != null) {
            Long l = (Long) this.zzf.get(Integer.valueOf(zza));
            long longValue = zzacVar.zze.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                this.zzf.put(Integer.valueOf(zza), Long.valueOf(longValue));
            }
        }
        if (zzacVar.zzf != null) {
            List list = (List) this.zzg.get(Integer.valueOf(zza));
            if (list == null) {
                list = new ArrayList();
                this.zzg.put(Integer.valueOf(zza), list);
            }
            if (zzacVar.zzc()) {
                list.clear();
            }
            if (com.google.android.gms.internal.measurement.zzom.zza() && this.zzh.zze().zzf(this.zza, zzbl.zzcd) && zzacVar.zzb()) {
                list.clear();
            }
            if (!com.google.android.gms.internal.measurement.zzom.zza() || !this.zzh.zze().zzf(this.zza, zzbl.zzcd)) {
                list.add(Long.valueOf(zzacVar.zzf.longValue() / 1000));
                return;
            }
            long longValue2 = zzacVar.zzf.longValue() / 1000;
            if (list.contains(Long.valueOf(longValue2))) {
                return;
            }
            list.add(Long.valueOf(longValue2));
        }
    }
}
