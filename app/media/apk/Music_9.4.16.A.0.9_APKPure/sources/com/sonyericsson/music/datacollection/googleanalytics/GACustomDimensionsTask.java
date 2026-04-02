package com.sonyericsson.music.datacollection.googleanalytics;

import android.content.Context;
/* loaded from: classes.dex */
public abstract class GACustomDimensionsTask implements Runnable {
    protected final Context mAppContext;

    /* JADX INFO: Access modifiers changed from: protected */
    public GACustomDimensionsTask(Context context) {
        this.mAppContext = context.getApplicationContext();
    }

    public String getIdentifier() {
        return getClass().getSimpleName();
    }

    public abstract boolean permissionsGranted();
}
