package com.sonyericsson.music.datacollection.firebase;

import android.content.Context;
import com.sonyericsson.music.common.SettingsProviderWrapper;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
/* loaded from: classes.dex */
public class FirebaseDriveUsageTask extends FirebaseUserPropertiesTask {
    public FirebaseDriveUsageTask(Context context) {
        super(context);
    }

    @Override // com.sonyericsson.music.datacollection.firebase.FirebaseUserPropertiesTask
    public boolean permissionsGranted() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        FirebaseAnalyticsProxy.setUserProperty(this.mAppContext, FirebaseConstants.UserProperties.DRIVE_USAGE, SettingsProviderWrapper.get(this.mAppContext, SettingsProviderWrapper.GoogleDriveConstants.KEY_PREF_STATUS, SettingsProviderWrapper.GoogleDriveConstants.STATUS_DEFAULT));
    }
}
