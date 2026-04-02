package com.sonymobile.gagtmhelper;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import com.google.android.gms.analytics.GoogleAnalytics;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class GaGtmSubscriber extends ContentObserver {
    private static final Uri GA_URI = Settings.System.getUriFor("somc.google_analytics_enabled");
    private final Context mContext;

    public GaGtmSubscriber(Context context) {
        super(null);
        if (context == null) {
            throw new IllegalArgumentException("context is not allowed to be null");
        }
        this.mContext = context;
        context.getContentResolver().registerContentObserver(GA_URI, false, this);
        readSomcGaAndManageOptInOut();
    }

    private void readSomcGaAndManageOptInOut() {
        int readSomcGaSetting = GaGtmSystemSetting.readSomcGaSetting(this.mContext);
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "readSomcGaAndManageOptInOut settingsValue=" + readSomcGaSetting);
        }
        boolean z = true;
        if (readSomcGaSetting != 0) {
            if (readSomcGaSetting == 1) {
                z = false;
            } else if (GaGtmLog.isEnabled()) {
                Log.d("GaGtmHelper", "unexpected value=" + readSomcGaSetting);
            }
        }
        GoogleAnalytics.getInstance(this.mContext).setAppOptOut(z);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "onChange");
        }
        readSomcGaAndManageOptInOut();
    }
}
