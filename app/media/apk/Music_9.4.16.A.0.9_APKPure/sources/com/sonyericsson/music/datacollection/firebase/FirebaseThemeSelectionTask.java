package com.sonyericsson.music.datacollection.firebase;

import android.content.Context;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
/* loaded from: classes.dex */
public class FirebaseThemeSelectionTask extends FirebaseUserPropertiesTask {
    public FirebaseThemeSelectionTask(Context context) {
        super(context);
    }

    @Override // com.sonyericsson.music.datacollection.firebase.FirebaseUserPropertiesTask
    public boolean permissionsGranted() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        FirebaseAnalyticsProxy.setUserProperty(this.mAppContext, FirebaseConstants.UserProperties.THEME_SETTING, UIUtils.isUseDarkTheme(this.mAppContext) ? "dark" : "light");
    }
}
