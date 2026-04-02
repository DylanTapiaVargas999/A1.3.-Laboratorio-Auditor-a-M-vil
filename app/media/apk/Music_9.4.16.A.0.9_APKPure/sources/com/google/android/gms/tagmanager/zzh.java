package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzh extends zzbp {
    private static final String zza = com.google.android.gms.internal.gtm.zza.ADWORDS_CLICK_REFERRER.toString();
    private static final String zzb = com.google.android.gms.internal.gtm.zzb.COMPONENT.toString();
    private static final String zzc = com.google.android.gms.internal.gtm.zzb.CONVERSION_ID.toString();
    private final Context zzd;

    public zzh(Context context) {
        super(zza, zzc);
        this.zzd = context;
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public final com.google.android.gms.internal.gtm.zzap zza(Map map) {
        com.google.android.gms.internal.gtm.zzap zzapVar = (com.google.android.gms.internal.gtm.zzap) map.get(zzc);
        if (zzapVar == null) {
            return zzfp.zza();
        }
        String zzm = zzfp.zzm(zzfp.zzk(zzapVar));
        com.google.android.gms.internal.gtm.zzap zzapVar2 = (com.google.android.gms.internal.gtm.zzap) map.get(zzb);
        String zzm2 = zzapVar2 != null ? zzfp.zzm(zzfp.zzk(zzapVar2)) : null;
        Context context = this.zzd;
        Map map2 = zzcs.zza;
        String str = (String) map2.get(zzm);
        if (str == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_click_referrers", 0);
            str = GoogleAnalyticsConstants.EMPTY_LABEL;
            if (sharedPreferences != null) {
                str = sharedPreferences.getString(zzm, GoogleAnalyticsConstants.EMPTY_LABEL);
            }
            map2.put(zzm, str);
        }
        String zza2 = zzcs.zza(str, zzm2);
        return zza2 != null ? zzfp.zzb(zza2) : zzfp.zza();
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public final boolean zzb() {
        return true;
    }
}
