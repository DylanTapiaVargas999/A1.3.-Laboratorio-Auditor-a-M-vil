package androidx.mediarouter.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.media.MediaRouter2;
import android.os.Build;
/* loaded from: classes.dex */
public abstract class SystemOutputSwitcherDialogController {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Api30Impl {
        static MediaRouter2 getInstance(Context context) {
            return MediaRouter2.getInstance(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Api34Impl {
        static boolean showSystemOutputSwitcher(MediaRouter2 mediaRouter2) {
            return mediaRouter2.showSystemOutputSwitcher();
        }
    }

    private static boolean isRunningOnWear(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    private static boolean showBluetoothSettingsFragment(Context context) {
        ApplicationInfo applicationInfo;
        Intent putExtra = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(268468224).putExtra("EXTRA_CONNECTION_ONLY", true).putExtra("android.bluetooth.devicepicker.extra.FILTER_TYPE", 1);
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(putExtra, 0)) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                context.startActivity(putExtra);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
        if (showDialogForAndroidR(r3) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
        if (r0 != false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean showDialog(android.content.Context r3) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            r2 = 1
            if (r0 < r1) goto Lc
            boolean r0 = showDialogForAndroidUAndAbove(r3)
            goto L25
        Lc:
            r1 = 31
            if (r0 < r1) goto L1d
            boolean r0 = showDialogForAndroidSAndT(r3)
            if (r0 != 0) goto L27
            boolean r0 = showDialogForAndroidR(r3)
            if (r0 == 0) goto L28
            goto L27
        L1d:
            r1 = 30
            if (r0 != r1) goto L28
            boolean r0 = showDialogForAndroidR(r3)
        L25:
            if (r0 == 0) goto L28
        L27:
            return r2
        L28:
            boolean r0 = isRunningOnWear(r3)
            if (r0 == 0) goto L35
            boolean r3 = showBluetoothSettingsFragment(r3)
            if (r3 == 0) goto L35
            return r2
        L35:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.mediarouter.app.SystemOutputSwitcherDialogController.showDialog(android.content.Context):boolean");
    }

    private static boolean showDialogForAndroidR(Context context) {
        ApplicationInfo applicationInfo;
        Intent putExtra = new Intent().addFlags(268435456).setAction("com.android.settings.panel.action.MEDIA_OUTPUT").putExtra("com.android.settings.panel.extra.PACKAGE_NAME", context.getPackageName());
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(putExtra, 0)) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                context.startActivity(putExtra);
                return true;
            }
        }
        return false;
    }

    private static boolean showDialogForAndroidSAndT(Context context) {
        ApplicationInfo applicationInfo;
        Intent putExtra = new Intent().setAction("com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_DIALOG").setPackage("com.android.systemui").putExtra("package_name", context.getPackageName());
        for (ResolveInfo resolveInfo : context.getPackageManager().queryBroadcastReceivers(putExtra, 0)) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                context.sendBroadcast(putExtra);
                return true;
            }
        }
        return false;
    }

    private static boolean showDialogForAndroidUAndAbove(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            MediaRouter2 api30Impl = Api30Impl.getInstance(context);
            if (i >= 34) {
                return Api34Impl.showSystemOutputSwitcher(api30Impl);
            }
            return false;
        }
        return false;
    }
}
