package com.sonyericsson.music.datacollection.firebase;

import android.content.Context;
import android.os.Build;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
/* loaded from: classes.dex */
public class FirebaseBuildTypeTask extends FirebaseUserPropertiesTask {
    public FirebaseBuildTypeTask(Context context) {
        super(context);
    }

    @Override // com.sonyericsson.music.datacollection.firebase.FirebaseUserPropertiesTask
    public boolean permissionsGranted() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        FirebaseAnalyticsProxy.setUserProperty(this.mAppContext, FirebaseConstants.UserProperties.DEVICE_BUILD_TYPE, Build.TYPE);
    }
}
