package com.google.android.gms.tagmanager;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class zzdt extends zzbp {
    private static final String zza = com.google.android.gms.internal.gtm.zzb.ARG0.toString();
    private static final String zzb = com.google.android.gms.internal.gtm.zzb.ARG1.toString();

    public zzdt(String str) {
        super(str, zza, zzb);
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public final com.google.android.gms.internal.gtm.zzap zza(Map map) {
        Boolean valueOf;
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                com.google.android.gms.internal.gtm.zzap zzapVar = (com.google.android.gms.internal.gtm.zzap) map.get(zza);
                com.google.android.gms.internal.gtm.zzap zzapVar2 = (com.google.android.gms.internal.gtm.zzap) map.get(zzb);
                boolean z = false;
                if (zzapVar != null && zzapVar2 != null) {
                    z = zzd(zzapVar, zzapVar2, map);
                }
                valueOf = Boolean.valueOf(z);
            } else if (((com.google.android.gms.internal.gtm.zzap) it.next()) == zzfp.zza()) {
                valueOf = Boolean.FALSE;
                break;
            }
        }
        return zzfp.zzb(valueOf);
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public final boolean zzb() {
        return true;
    }

    protected abstract boolean zzd(com.google.android.gms.internal.gtm.zzap zzapVar, com.google.android.gms.internal.gtm.zzap zzapVar2, Map map);
}
