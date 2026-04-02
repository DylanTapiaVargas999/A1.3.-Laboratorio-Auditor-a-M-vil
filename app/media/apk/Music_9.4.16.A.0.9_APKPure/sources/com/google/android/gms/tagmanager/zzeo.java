package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzre;
import com.google.android.gms.internal.gtm.zzri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
final class zzeo {
    private zzre zzf;
    private final Set zza = new HashSet();
    private final Map zzb = new HashMap();
    private final Map zzd = new HashMap();
    private final Map zzc = new HashMap();
    private final Map zze = new HashMap();

    public final zzre zza() {
        return this.zzf;
    }

    public final Map zzb() {
        return this.zzd;
    }

    public final Map zzc() {
        return this.zzb;
    }

    public final Map zzd() {
        return this.zze;
    }

    public final Map zze() {
        return this.zzc;
    }

    public final Set zzf() {
        return this.zza;
    }

    public final void zzg(zzri zzriVar, zzre zzreVar) {
        List list = (List) this.zzb.get(zzriVar);
        if (list == null) {
            list = new ArrayList();
            this.zzb.put(zzriVar, list);
        }
        list.add(zzreVar);
    }

    public final void zzh(zzri zzriVar, String str) {
        List list = (List) this.zzd.get(zzriVar);
        if (list == null) {
            list = new ArrayList();
            this.zzd.put(zzriVar, list);
        }
        list.add("Unknown");
    }

    public final void zzi(zzri zzriVar, zzre zzreVar) {
        List list = (List) this.zzc.get(zzriVar);
        if (list == null) {
            list = new ArrayList();
            this.zzc.put(zzriVar, list);
        }
        list.add(zzreVar);
    }

    public final void zzj(zzri zzriVar, String str) {
        List list = (List) this.zze.get(zzriVar);
        if (list == null) {
            list = new ArrayList();
            this.zze.put(zzriVar, list);
        }
        list.add("Unknown");
    }

    public final void zzk(zzri zzriVar) {
        this.zza.add(zzriVar);
    }

    public final void zzl(zzre zzreVar) {
        this.zzf = zzreVar;
    }
}
