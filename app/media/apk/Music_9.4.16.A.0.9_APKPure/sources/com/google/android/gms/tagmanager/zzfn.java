package com.google.android.gms.tagmanager;

import java.util.Map;
/* loaded from: classes.dex */
abstract class zzfn extends zzbp {
    public zzfn(String str, String... strArr) {
        super(str, strArr);
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public final com.google.android.gms.internal.gtm.zzap zza(Map map) {
        zzc(map);
        return zzfp.zza();
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public boolean zzb() {
        return false;
    }

    public abstract void zzc(Map map);
}
