package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.wrappers.Wrappers;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public abstract class WorkSourceUtil {
    private static final int zza = Process.myUid();
    private static final Method zzb;
    private static final Method zzc;
    private static final Method zzd;
    private static final Method zze;
    private static final Method zzf;
    private static final Method zzg;
    private static final Method zzh;
    private static final Method zzi;
    private static Boolean zzj;

    /* JADX WARN: Removed duplicated region for block: B:46:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = "add"
            java.lang.Class<android.os.WorkSource> r2 = android.os.WorkSource.class
            int r3 = android.os.Process.myUid()
            com.google.android.gms.common.util.WorkSourceUtil.zza = r3
            r3 = 1
            r4 = 0
            r5 = 0
            java.lang.Class[] r6 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L1a
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L1a
            r6[r4] = r7     // Catch: java.lang.Exception -> L1a
            java.lang.reflect.Method r6 = r2.getMethod(r1, r6)     // Catch: java.lang.Exception -> L1a
            goto L1b
        L1a:
            r6 = r5
        L1b:
            com.google.android.gms.common.util.WorkSourceUtil.zzb = r6
            r6 = 2
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L2b
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L2b
            r7[r4] = r8     // Catch: java.lang.Exception -> L2b
            r7[r3] = r0     // Catch: java.lang.Exception -> L2b
            java.lang.reflect.Method r1 = r2.getMethod(r1, r7)     // Catch: java.lang.Exception -> L2b
            goto L2c
        L2b:
            r1 = r5
        L2c:
            com.google.android.gms.common.util.WorkSourceUtil.zzc = r1
            java.lang.String r1 = "size"
            java.lang.Class[] r7 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L37
            java.lang.reflect.Method r1 = r2.getMethod(r1, r7)     // Catch: java.lang.Exception -> L37
            goto L38
        L37:
            r1 = r5
        L38:
            com.google.android.gms.common.util.WorkSourceUtil.zzd = r1
            java.lang.String r1 = "get"
            java.lang.Class[] r7 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L47
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L47
            r7[r4] = r8     // Catch: java.lang.Exception -> L47
            java.lang.reflect.Method r1 = r2.getMethod(r1, r7)     // Catch: java.lang.Exception -> L47
            goto L48
        L47:
            r1 = r5
        L48:
            com.google.android.gms.common.util.WorkSourceUtil.zze = r1
            java.lang.String r1 = "getName"
            java.lang.Class[] r7 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L57
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L57
            r7[r4] = r8     // Catch: java.lang.Exception -> L57
            java.lang.reflect.Method r1 = r2.getMethod(r1, r7)     // Catch: java.lang.Exception -> L57
            goto L58
        L57:
            r1 = r5
        L58:
            com.google.android.gms.common.util.WorkSourceUtil.zzf = r1
            boolean r1 = com.google.android.gms.common.util.PlatformVersion.isAtLeastP()
            java.lang.String r7 = "WorkSourceUtil"
            if (r1 == 0) goto L71
            java.lang.String r1 = "createWorkChain"
            java.lang.Class[] r8 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L6b
            java.lang.reflect.Method r1 = r2.getMethod(r1, r8)     // Catch: java.lang.Exception -> L6b
            goto L72
        L6b:
            r1 = move-exception
            java.lang.String r8 = "Missing WorkChain API createWorkChain"
            android.util.Log.w(r7, r8, r1)
        L71:
            r1 = r5
        L72:
            com.google.android.gms.common.util.WorkSourceUtil.zzg = r1
            boolean r1 = com.google.android.gms.common.util.PlatformVersion.isAtLeastP()
            if (r1 == 0) goto L95
            java.lang.String r1 = "android.os.WorkSource$WorkChain"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L8f
            java.lang.String r8 = "addNode"
            java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L8f
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L8f
            r6[r4] = r9     // Catch: java.lang.Exception -> L8f
            r6[r3] = r0     // Catch: java.lang.Exception -> L8f
            java.lang.reflect.Method r0 = r1.getMethod(r8, r6)     // Catch: java.lang.Exception -> L8f
            goto L96
        L8f:
            r0 = move-exception
            java.lang.String r1 = "Missing WorkChain class"
            android.util.Log.w(r7, r1, r0)
        L95:
            r0 = r5
        L96:
            com.google.android.gms.common.util.WorkSourceUtil.zzh = r0
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastP()
            if (r0 == 0) goto Laa
            java.lang.String r0 = "isEmpty"
            java.lang.Class[] r1 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> Laa
            java.lang.reflect.Method r0 = r2.getMethod(r0, r1)     // Catch: java.lang.Exception -> Laa
            r0.setAccessible(r3)     // Catch: java.lang.Exception -> Lab
            goto Lab
        Laa:
            r0 = r5
        Lab:
            com.google.android.gms.common.util.WorkSourceUtil.zzi = r0
            com.google.android.gms.common.util.WorkSourceUtil.zzj = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.WorkSourceUtil.<clinit>():void");
    }

    public static void add(WorkSource workSource, int i, String str) {
        Method method = zzc;
        if (method != null) {
            if (str == null) {
                str = GoogleAnalyticsConstants.EMPTY_LABEL;
            }
            try {
                method.invoke(workSource, Integer.valueOf(i), str);
                return;
            } catch (Exception e) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                return;
            }
        }
        Method method2 = zzb;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i));
            } catch (Exception e2) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
            }
        }
    }

    public static WorkSource fromPackage(Context context, String str) {
        String str2;
        ApplicationInfo applicationInfo;
        if (context == null || context.getPackageManager() == null || str == null) {
            return null;
        }
        try {
            applicationInfo = Wrappers.packageManager(context).getApplicationInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "Could not find package: ";
        }
        if (applicationInfo == null) {
            str2 = "Could not get applicationInfo from package: ";
            Log.e("WorkSourceUtil", str2.concat(str));
            return null;
        }
        int i = applicationInfo.uid;
        WorkSource workSource = new WorkSource();
        add(workSource, i, str);
        return workSource;
    }

    public static synchronized boolean hasWorkSourcePermission(Context context) {
        synchronized (WorkSourceUtil.class) {
            Boolean bool = zzj;
            if (bool != null) {
                return bool.booleanValue();
            }
            if (context == null) {
                return false;
            }
            boolean z = ContextCompat.checkSelfPermission(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
            zzj = Boolean.valueOf(z);
            return z;
        }
    }
}
