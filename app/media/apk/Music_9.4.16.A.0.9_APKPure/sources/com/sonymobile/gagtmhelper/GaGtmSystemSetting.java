package com.sonymobile.gagtmhelper;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;
/* loaded from: classes.dex */
public abstract class GaGtmSystemSetting {
    public static int readSomcGaSetting(Context context) {
        int i = Settings.System.getInt(context.getContentResolver(), "somc.google_analytics_enabled", -1);
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "readSomcGaSetting values=" + i);
        }
        if (i != -1) {
            return i != 1 ? 0 : 1;
        }
        return -1;
    }
}
