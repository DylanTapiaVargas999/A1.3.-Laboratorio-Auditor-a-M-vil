package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzau;
import com.google.android.gms.internal.gtm.zzbd;
import com.google.android.gms.internal.gtm.zzbq;
import com.google.android.gms.internal.gtm.zzbs;
import com.google.android.gms.internal.gtm.zzbu;
import com.google.android.gms.internal.gtm.zzbw;
import com.google.android.gms.internal.gtm.zzek;
import com.google.android.gms.internal.gtm.zzff;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzb extends zzbq implements zzt {
    private static DecimalFormat zza;
    private final zzbu zzb;
    private final String zzc;
    private final Uri zzd;

    public zzb(zzbu zzbuVar, String str) {
        super(zzbuVar);
        Preconditions.checkNotEmpty(str);
        this.zzb = zzbuVar;
        this.zzc = str;
        this.zzd = zza(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Uri zza(String str) {
        Preconditions.checkNotEmpty(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("google-analytics.com");
        builder.path(str);
        return builder.build();
    }

    static String zzc(double d) {
        if (zza == null) {
            zza = new DecimalFormat("0.######");
        }
        return zza.format(d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
        if (android.text.TextUtils.isEmpty(r6) != false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x001e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map zzd(com.google.android.gms.analytics.zzh r10) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.zzb.zzd(com.google.android.gms.analytics.zzh):java.util.Map");
    }

    private static void zzf(Map map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    private static void zzg(Map map, String str, boolean z) {
        if (z) {
            map.put(str, "1");
        }
    }

    @Override // com.google.android.gms.analytics.zzt
    public final Uri zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.analytics.zzt
    public final void zze(zzh zzhVar) {
        Preconditions.checkNotNull(zzhVar);
        Preconditions.checkArgument(zzhVar.zzm(), "Can't deliver not submitted measurement");
        Preconditions.checkNotMainThread("deliver should be called on worker thread");
        zzh zzhVar2 = new zzh(zzhVar);
        zzbd zzbdVar = (zzbd) zzhVar2.zzb(zzbd.class);
        if (TextUtils.isEmpty(zzbdVar.zzf())) {
            zzz().zzc(zzd(zzhVar2), "Ignoring measurement without type");
        } else if (TextUtils.isEmpty(zzbdVar.zze())) {
            zzz().zzc(zzd(zzhVar2), "Ignoring measurement without client id");
        } else if (!this.zzb.zzc().getAppOptOut()) {
            if (zzff.zzj(0.0d, zzbdVar.zze())) {
                zzF("Sampling enabled. Hit sampled out. sampling rate", Double.valueOf(0.0d));
                return;
            }
            Map zzd = zzd(zzhVar2);
            zzd.put("v", "1");
            zzd.put("_v", zzbs.zzb);
            zzd.put("tid", this.zzc);
            if (this.zzb.zzc().isDryRunEnabled()) {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry entry : zzd.entrySet()) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    sb.append((String) entry.getKey());
                    sb.append("=");
                    sb.append((String) entry.getValue());
                }
                zzM("Dry run is enabled. GoogleAnalytics would have sent", sb.toString());
                return;
            }
            HashMap hashMap = new HashMap();
            zzff.zzg(hashMap, "uid", zzbdVar.zzg());
            zzau zzauVar = (zzau) zzhVar.zzc(zzau.class);
            if (zzauVar != null) {
                zzff.zzg(hashMap, "an", zzauVar.zzf());
                zzff.zzg(hashMap, "aid", zzauVar.zzd());
                zzff.zzg(hashMap, "av", zzauVar.zzg());
                zzff.zzg(hashMap, "aiid", zzauVar.zze());
            }
            zzd.put("_s", String.valueOf(zzs().zza(new zzbw(0L, zzbdVar.zze(), this.zzc, !TextUtils.isEmpty(zzbdVar.zzd()), 0L, hashMap))));
            zzs().zzh(new zzek(zzz(), zzd, zzhVar.zza(), true));
        }
    }
}
