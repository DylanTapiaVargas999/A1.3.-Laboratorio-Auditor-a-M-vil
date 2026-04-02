package com.sonyericsson.music.datacollection.firebase;

import android.content.Context;
import com.sonyericsson.music.common.ActivityProcessPreferenceUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
/* loaded from: classes.dex */
public class FirebaseQuickPlaySelectionTask extends FirebaseUserPropertiesTask {
    public FirebaseQuickPlaySelectionTask(Context context) {
        super(context);
    }

    @Override // com.sonyericsson.music.datacollection.firebase.FirebaseUserPropertiesTask
    public boolean permissionsGranted() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.mAppContext;
        FirebaseAnalyticsProxy.setUserProperty(context, FirebaseConstants.UserProperties.QUICK_PLAY_SETTING, ActivityProcessPreferenceUtils.getQuickPlayType(context).getSharedPrefsValue());
    }
}
