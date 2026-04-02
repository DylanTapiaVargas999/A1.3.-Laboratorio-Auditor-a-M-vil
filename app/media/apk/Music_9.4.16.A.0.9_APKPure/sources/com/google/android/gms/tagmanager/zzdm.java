package com.google.android.gms.tagmanager;

import java.util.Map;
/* loaded from: classes.dex */
abstract class zzdm extends zzdt {
    public zzdm(String str) {
        super(str);
    }

    protected abstract boolean zzc(zzfo zzfoVar, zzfo zzfoVar2, Map map);

    @Override // com.google.android.gms.tagmanager.zzdt
    protected final boolean zzd(com.google.android.gms.internal.gtm.zzap zzapVar, com.google.android.gms.internal.gtm.zzap zzapVar2, Map map) {
        zzfo zzd = zzfp.zzd(zzfp.zzk(zzapVar));
        zzfo zzd2 = zzfp.zzd(zzfp.zzk(zzapVar2));
        if (zzd == zzfp.zzc() || zzd2 == zzfp.zzc()) {
            return false;
        }
        return zzc(zzd, zzd2, map);
    }
}
