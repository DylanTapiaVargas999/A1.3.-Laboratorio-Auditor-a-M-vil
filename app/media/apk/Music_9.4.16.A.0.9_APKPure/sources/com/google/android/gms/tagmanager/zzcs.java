package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class zzcs {
    static final Map zza = new HashMap();
    private static String zzb;

    public static String zza(String str, String str2) {
        if (str2 == null) {
            if (str.length() > 0) {
                return str;
            }
            return null;
        }
        return Uri.parse("http://hostname/?".concat(String.valueOf(str))).getQueryParameter(str2);
    }

    public static String zzb(Context context, String str) {
        if (zzb == null) {
            synchronized (zzcs.class) {
                try {
                    if (zzb == null) {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_install_referrer", 0);
                        zzb = sharedPreferences != null ? sharedPreferences.getString("referrer", GoogleAnalyticsConstants.EMPTY_LABEL) : GoogleAnalyticsConstants.EMPTY_LABEL;
                    }
                } finally {
                }
            }
        }
        return zza(zzb, str);
    }

    public static void zzc(Context context, String str) {
        String zza2 = zza(str, "conv");
        if (zza2 == null || zza2.length() <= 0) {
            return;
        }
        zza.put(zza2, str);
        zzfb.zza(context, "gtm_click_referrers", zza2, str);
    }
}
