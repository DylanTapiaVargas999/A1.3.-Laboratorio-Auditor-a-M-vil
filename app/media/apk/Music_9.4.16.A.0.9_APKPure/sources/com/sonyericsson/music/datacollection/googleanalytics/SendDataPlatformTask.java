package com.sonyericsson.music.datacollection.googleanalytics;

import android.content.Context;
import com.sonyericsson.music.datacollection.dataplatform.DataPlatformUtils;
/* loaded from: classes.dex */
public class SendDataPlatformTask extends GACustomDimensionsTask {
    public SendDataPlatformTask(Context context) {
        super(context);
    }

    @Override // com.sonyericsson.music.datacollection.googleanalytics.GACustomDimensionsTask
    public boolean permissionsGranted() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataPlatformUtils.sendDataPlatformUserData(this.mAppContext);
    }
}
