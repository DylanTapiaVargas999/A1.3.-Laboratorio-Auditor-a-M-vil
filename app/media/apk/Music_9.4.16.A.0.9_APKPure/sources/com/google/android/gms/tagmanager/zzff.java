package com.google.android.gms.tagmanager;

import java.util.Map;
/* loaded from: classes.dex */
abstract class zzff extends zzdt {
    public zzff(String str) {
        super(str);
    }

    protected abstract boolean zzc(String str, String str2, Map map);

    @Override // com.google.android.gms.tagmanager.zzdt
    protected final boolean zzd(com.google.android.gms.internal.gtm.zzap zzapVar, com.google.android.gms.internal.gtm.zzap zzapVar2, Map map) {
        String zzm = zzfp.zzm(zzfp.zzk(zzapVar));
        String zzm2 = zzfp.zzm(zzfp.zzk(zzapVar2));
        if (zzm == zzfp.zzl() || zzm2 == zzfp.zzl()) {
            return false;
        }
        return zzc(zzm, zzm2, map);
    }
}
