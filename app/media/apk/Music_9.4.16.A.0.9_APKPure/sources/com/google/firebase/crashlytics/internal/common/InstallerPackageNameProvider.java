package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
class InstallerPackageNameProvider {
    private String installerPackageName;

    private static String loadInstallerPackageName(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? GoogleAnalyticsConstants.EMPTY_LABEL : installerPackageName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String getInstallerPackageName(Context context) {
        try {
            if (this.installerPackageName == null) {
                this.installerPackageName = loadInstallerPackageName(context);
            }
        } finally {
        }
        return GoogleAnalyticsConstants.EMPTY_LABEL.equals(this.installerPackageName) ? null : this.installerPackageName;
    }
}
