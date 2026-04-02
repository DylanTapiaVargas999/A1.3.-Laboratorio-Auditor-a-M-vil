package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzo extends zzfn {
    static final String zza;
    private static final String zzb;
    private static final String zzc;
    private static final String zzd;
    private static final String zze;
    private static final Set zzf;
    private final zzn zzg;
    private final Context zzh;

    static {
        String zzaVar = com.google.android.gms.internal.gtm.zza.ARBITRARY_PIXEL.toString();
        zzb = zzaVar;
        zzc = com.google.android.gms.internal.gtm.zzb.URL.toString();
        zzd = com.google.android.gms.internal.gtm.zzb.ADDITIONAL_PARAMS.toString();
        zze = com.google.android.gms.internal.gtm.zzb.UNREPEATABLE.toString();
        zza = "gtm_" + zzaVar + "_unrepeatable";
        zzf = new HashSet();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzo(Context context) {
        super(zzb, zzc);
        zzm zzmVar = new zzm(context);
        this.zzg = zzmVar;
        this.zzh = context;
    }

    private final synchronized boolean zzd(String str) {
        Set set = zzf;
        if (set.contains(str)) {
            return true;
        }
        if (this.zzh.getSharedPreferences(zza, 0).contains(str)) {
            set.add(str);
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzfn
    public final void zzc(Map map) {
        String valueOf;
        String str;
        String str2 = zze;
        String zzm = map.get(str2) != null ? zzfp.zzm(zzfp.zzk((com.google.android.gms.internal.gtm.zzap) map.get(str2))) : null;
        if (zzm == null || !zzd(zzm)) {
            Uri.Builder buildUpon = Uri.parse(zzfp.zzm(zzfp.zzk((com.google.android.gms.internal.gtm.zzap) map.get(zzc)))).buildUpon();
            com.google.android.gms.internal.gtm.zzap zzapVar = (com.google.android.gms.internal.gtm.zzap) map.get(zzd);
            if (zzapVar != null) {
                Object zzk = zzfp.zzk(zzapVar);
                if (zzk instanceof List) {
                    for (Object obj : (List) zzk) {
                        if (obj instanceof Map) {
                            for (Map.Entry entry : ((Map) obj).entrySet()) {
                                buildUpon.appendQueryParameter(entry.getKey().toString(), entry.getValue().toString());
                            }
                        } else {
                            valueOf = String.valueOf(buildUpon.build().toString());
                            str = "ArbitraryPixel: additional params contains non-map: not sending partial hit: ";
                        }
                    }
                } else {
                    valueOf = String.valueOf(buildUpon.build().toString());
                    str = "ArbitraryPixel: additional params not a list: not sending partial hit: ";
                }
                Log.e("GoogleTagManager", str.concat(valueOf));
                return;
            }
            String uri = buildUpon.build().toString();
            zzbc.zzb(((zzm) this.zzg).zza).zza(uri);
            zzdc.zzb.zzd("ArbitraryPixel: url = ".concat(String.valueOf(uri)));
            if (zzm != null) {
                synchronized (zzo.class) {
                    zzf.add(zzm);
                    zzfb.zza(this.zzh, zza, zzm, "true");
                }
            }
        }
    }
}
