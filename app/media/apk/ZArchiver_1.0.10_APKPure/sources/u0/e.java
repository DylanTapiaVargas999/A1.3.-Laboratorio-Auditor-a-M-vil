package u0;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.FileUriExposedException;
import android.os.Parcelable;
import android.os.StrictMode;
import java.lang.reflect.Method;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZArchiver;
import ru.zdevs.zarchiver.activity.OpenAsDlg;
import ru.zdevs.zarchiver.io.KitKatExtSD;
import ru.zdevs.zarchiver.io.SAF;
/* loaded from: classes.dex */
public final class e {

    /* loaded from: classes.dex */
    public static class a extends Exception {
        public a() {
            super("Need file://");
        }
    }

    public static Uri a(ZArchiver zArchiver, g0.h hVar, long j2, String str) {
        if (!hVar.g() && !hVar.k() && !hVar.m() && !hVar.l()) {
            return SAF.h(zArchiver, hVar, true);
        }
        return b(zArchiver, hVar, j2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri b(android.content.Context r11, g0.h r12, long r13, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.e.b(android.content.Context, g0.h, long, java.lang.String):android.net.Uri");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(ru.zdevs.zarchiver.ZArchiver r10, g0.h r11, long r12, java.lang.String r14, t0.b r15, android.os.Bundle r16) {
        /*
            r0 = r10
            r1 = r15
            java.lang.String r2 = r11.e()
            java.lang.String r2 = b.d.s(r2)
            java.lang.String r2 = b.d.x(r2)
            java.lang.String r3 = "android.intent.action.VIEW"
            r4 = 1
            r5 = 0
            r6 = 0
            if (r1 == 0) goto L47
            int r7 = r1.f1977d
            if (r7 != 0) goto L2c
            android.net.Uri r7 = ru.zdevs.zarchiver.io.KitKatExtSD.c(r11)
            if (r7 != 0) goto L31
            boolean r8 = r11.g()
            if (r8 != 0) goto L26
            goto L31
        L26:
            u0.e$a r0 = new u0.e$a
            r0.<init>()
            throw r0
        L2c:
            android.net.Uri r7 = a(r10, r11, r12, r14)
            r6 = r4
        L31:
            if (r7 == 0) goto L45
            android.content.Intent r8 = new android.content.Intent
            r8.<init>(r3)
            java.lang.String r9 = r1.f1975b
            java.lang.String r1 = r1.f1976c
            r8.setClassName(r9, r1)
        */
        //  java.lang.String r1 = "*/*"
        /*
            r8.setDataAndType(r7, r1)
            goto L49
        L45:
            r8 = r5
            goto L49
        L47:
            r7 = r5
            r8 = r7
        L49:
            if (r7 != 0) goto L53
            android.net.Uri r7 = a(r10, r11, r12, r14)
            if (r7 != 0) goto L52
            return
        L52:
            r6 = r4
        L53:
            if (r8 != 0) goto L62
            android.content.Intent r8 = new android.content.Intent
            r8.<init>(r3)
            java.lang.String r1 = "android.intent.category.DEFAULT"
            r8.addCategory(r1)
            r8.setDataAndType(r7, r2)
        L62:
            r1 = 268435456(0x10000000, float:2.5243549E-29)
            r8.addFlags(r1)
            java.lang.String r1 = "isZA"
            r8.putExtra(r1, r4)
            r9 = r16
            r8.putExtras(r9)
            boolean r1 = r11.j()
            if (r1 == 0) goto L80
            java.lang.String r1 = "AbsolutePath"
            java.lang.String r2 = r11.r()
            r8.putExtra(r1, r2)
        L80:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 24
            if (r1 < r2) goto La9
            java.lang.String r1 = "file"
            java.lang.String r2 = r7.getScheme()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto La9
            r8.addFlags(r4)
            boolean r1 = r11.o()
            if (r1 == 0) goto La9
            r1 = r11
            java.lang.String r2 = r1.f923c
            boolean r2 = m0.d.k(r2)
            if (r2 != 0) goto Laa
            r2 = 2
            r8.addFlags(r2)
            goto Laa
        La9:
            r1 = r11
        Laa:
            int r2 = g(r10, r8)
            r3 = -2
            if (r2 != r3) goto Lc1
            android.net.Uri r7 = a(r10, r11, r12, r14)
            java.lang.String r2 = r8.getType()
            r8.setDataAndType(r7, r2)
            int r2 = g(r10, r8)
            goto Lc2
        Lc1:
            r4 = r6
        Lc2:
            if (r2 == 0) goto Ld2
            if (r4 == 0) goto Lc8
            r2 = r7
            goto Lc9
        Lc8:
            r2 = r5
        Lc9:
            r0 = r10
            r1 = r11
            r3 = r12
            r5 = r14
            r6 = r16
            d(r0, r1, r2, r3, r5, r6)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.e.c(ru.zdevs.zarchiver.ZArchiver, g0.h, long, java.lang.String, t0.b, android.os.Bundle):void");
    }

    public static void d(ZArchiver zArchiver, g0.h hVar, Uri uri, long j2, String str, Bundle bundle) {
        boolean z2;
        Uri uri2;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = zArchiver.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.putExtra("isZA", true);
        intent.setDataAndType(KitKatExtSD.c(hVar), "*/*");
        if (hVar.j() && f()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 131072)) {
                if (resolveInfo.activityInfo.applicationInfo.targetSdkVersion <= 28) {
                    Intent intent2 = new Intent(intent);
                    intent2.setPackage(resolveInfo.activityInfo.packageName);
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    intent2.setClassName(activityInfo.packageName, activityInfo.name);
                    arrayList.add(intent2);
                }
            }
        }
        if (uri == null) {
            uri2 = a(zArchiver, hVar, j2, str);
            if (uri2 == null) {
                return;
            }
        } else {
            uri2 = uri;
        }
        intent.setDataAndType(uri2, "*/*");
        intent.putExtra("AbsolutePath", hVar.r());
        if (Build.VERSION.SDK_INT >= 24 && !"file".equals(uri2.getScheme())) {
            intent.setFlags(1);
            if (hVar.o() && !m0.d.k(hVar.f923c)) {
                intent.addFlags(2);
            }
        }
        for (ResolveInfo resolveInfo2 : packageManager.queryIntentActivities(intent, 131072)) {
            Intent intent3 = new Intent(intent);
            intent3.setPackage(resolveInfo2.activityInfo.packageName);
            ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
            intent3.setClassName(activityInfo2.packageName, activityInfo2.name);
            arrayList.add(intent3);
        }
        Intent intent4 = new Intent(zArchiver, OpenAsDlg.class);
        intent4.addFlags(1077936128);
        intent4.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
        intent4.putExtra("OpenAsDlg.EXTRA_FILE_NAME", hVar.e());
        intent4.putExtra("OpenAsDlg.EXTRA_EXTRA", bundle);
        zArchiver.startActivity(intent4);
    }

    public static void e(Context context, Uri uri, String str) {
        if (uri == null) {
            ZApp.i(R.string.ERROR_UNSUPORTED_METOD);
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setFlags(268435456);
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.putExtra("android.intent.extra.SUBJECT", str);
        if (Build.VERSION.SDK_INT >= 24) {
            intent.setClipData(ClipData.newRawUri(null, uri));
            intent.addFlags(1);
        }
        g1.h.d(context, Intent.createChooser(intent, context.getResources().getString(R.string.MENU_SHARE)));
    }

    public static boolean f() {
        Object invoke;
        try {
            Method w2 = b.d.w(StrictMode.class, "disableDeathOnFileUriExposure", new Class[0]);
            if (w2 != null) {
                w2.invoke(null, new Object[0]);
                return true;
            }
        } catch (Exception unused) {
        }
        try {
            Method w3 = b.d.w(StrictMode.class, "vmFileUriExposureEnabled", new Class[0]);
            if (w3 != null && (invoke = w3.invoke(null, new Object[0])) != null) {
                return ((Boolean) invoke).booleanValue();
            }
        } catch (Exception unused2) {
        }
        return false;
    }

    public static int g(Context context, Intent intent) {
        try {
            context.startActivity(intent);
            return 0;
        } catch (ActivityNotFoundException unused) {
            return -1;
        } catch (SecurityException unused2) {
            ZApp.i(R.string.MES_ACCESS_DENIED);
            return -3;
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 24 && (th instanceof FileUriExposedException)) {
                return -2;
            }
            ZApp.j("Failed to start activity: " + th.getMessage());
            return -100;
        }
    }
}
