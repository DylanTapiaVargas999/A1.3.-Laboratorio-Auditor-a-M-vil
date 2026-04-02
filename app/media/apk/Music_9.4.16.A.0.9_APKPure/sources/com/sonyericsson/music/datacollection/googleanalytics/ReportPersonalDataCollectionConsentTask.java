package com.sonyericsson.music.datacollection.googleanalytics;

import android.content.Context;
import com.sonyericsson.music.datacollection.DataCollectionUtils;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.GoogleAnalyticsProxy;
/* loaded from: classes.dex */
public class ReportPersonalDataCollectionConsentTask extends GACustomDimensionsTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ReportPersonalDataCollectionConsentTask(Context context) {
        super(context);
    }

    @Override // com.sonyericsson.music.datacollection.googleanalytics.GACustomDimensionsTask
    public boolean permissionsGranted() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        GoogleAnalyticsProxy.setCustomDimension(this.mAppContext, GoogleAnalyticsConstants.CustomDimensions.PERSONAL_DATA_COLLECTION, GoogleAnalyticsConstants.CustomDimensions.CustomDimensionVersion.addVersionPrefix(GoogleAnalyticsConstants.CustomDimensions.PERSONAL_DATA_COLLECTION, DataCollectionUtils.getPersonalDataCollectionSettingValue(this.mAppContext)));
    }
}
