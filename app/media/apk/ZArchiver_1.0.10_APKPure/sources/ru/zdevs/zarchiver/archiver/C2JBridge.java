package ru.zdevs.zarchiver.archiver;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import d0.b;
import d0.c;
import d0.i;
import dalvik.annotation.optimization.FastNative;
import e0.d;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.service.ZArchiverService;
import u0.h;
/* loaded from: classes.dex */
public class C2JBridge {

    /* renamed from: a  reason: collision with root package name */
    public static ZArchiverService f1458a = null;

    /* renamed from: b  reason: collision with root package name */
    public static ContextWrapper f1459b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f1460c = false;

    /* renamed from: d  reason: collision with root package name */
    public static String f1461d;

    /* renamed from: e  reason: collision with root package name */
    public static d f1462e;

    /* renamed from: f  reason: collision with root package name */
    public static final String[] f1463f = new String[5];

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f1464g = new String[5];

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f1465h = new int[5];

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f1466i = new int[5];

    /* renamed from: j  reason: collision with root package name */
    public static final c[] f1467j = new c[5];

    /* renamed from: k  reason: collision with root package name */
    public static final String[] f1468k = new String[5];

    /* renamed from: l  reason: collision with root package name */
    public static final i[] f1469l = new i[5];

    /* renamed from: m  reason: collision with root package name */
    public static final Object[] f1470m = new Object[5];

    /* renamed from: n  reason: collision with root package name */
    public static final Object[] f1471n = new Object[5];

    /* loaded from: classes.dex */
    public interface a {
        void a(int i2, String str);

        void d(int i2, int i3);

        void e(int i2, int i3, String str);
    }

    public static void a(int i2, int i3) {
        Object[] objArr = f1470m;
        Object obj = objArr[i2];
        if (obj == null) {
            return;
        }
        try {
            f1466i[i2] = i3;
            synchronized (obj) {
                objArr[i2].notifyAll();
            }
        } catch (Exception unused) {
            Log.e("C2JBridge", "Error on set overwrite");
        }
    }

    public static void b(int i2, String str) {
        Object[] objArr = f1471n;
        if (objArr[i2] == null) {
            return;
        }
        if (str != null) {
            try {
                f1463f[i2] = str;
            } catch (Exception unused) {
                Log.e("SetPassword", "Error on set pass");
                return;
            }
        }
        synchronized (objArr[i2]) {
            objArr[i2].notifyAll();
        }
    }

    public static void c(Context context) {
        try {
            f1461d = ZApp.c(context).getApplicationInfo().nativeLibraryDir;
        } catch (Exception unused) {
            f1461d = null;
        }
    }

    public static native boolean cAddFiles(int i2, String str, String str2, String str3, String str4);

    public static native boolean cCompress(int i2, String str, String str2, String str3, String str4);

    public static native boolean cDelFiles(int i2, String str, String str2, String str3, String str4);

    public static native boolean cExtract(int i2, String str, String str2, String str3, String str4, int i3);

    @FastNative
    public static native int cIsExist(String str);

    public static native boolean cList(int i2, String str, String str2);

    public static native boolean cRename(int i2, String str, String str2, String str3, String str4);

    @FastNative
    public static native int cSetMTime(int i2, int i3);

    @FastNative
    public static native void cSetOption(int i2, int i3);

    @FastNative
    public static native void cSetStatus(int i2, int i3);

    public static native boolean cTest(int i2, String str, String str2);

    public static void d(int i2) {
        f1463f[i2] = "";
        f1464g[i2] = "";
        f1465h[i2] = 0;
        f1466i[i2] = 0;
        f1468k[i2] = "";
        f1470m[i2] = null;
        f1471n[i2] = null;
    }

    public static boolean e() {
        try {
            System.loadLibrary("handler");
            System.loadLibrary("mime");
            System.loadLibrary("control");
            System.loadLibrary("iconv");
            f1460c = true;
        } catch (UnsatisfiedLinkError unused) {
            f1460c = false;
        }
        return f1460c;
    }

    public static int jAddFileToList(int i2, String str, int i3, long j2, int i4, int i5) {
        d dVar;
        if (i2 < 5 && (dVar = f1462e) != null) {
            dVar.c(str, j2, i4, i5);
            return 0;
        }
        return -1;
    }

    public static void jArchiveInfo(int i2, String str, String str2, int i3, long j2, int i4) {
        if (i2 < 5) {
            if (((byte) (b.d.f99e[i2] & Byte.MAX_VALUE)) == 11) {
                i[] iVarArr = f1469l;
                if (iVarArr[i2] == null) {
                    return;
                }
                if (!h.e(str)) {
                    iVarArr[i2].f449b = str;
                }
                if (!h.e(str2)) {
                    iVarArr[i2].f450c = str2;
                }
                if (i3 >= 0) {
                    iVarArr[i2].f451d = i3;
                }
                if (j2 >= 0) {
                    iVarArr[i2].f452e = j2;
                }
                if (i4 >= 0) {
                    iVarArr[i2].f453f = i4;
                    return;
                }
                return;
            }
            d dVar = f1462e;
            if (dVar != null) {
                dVar.s(str, str2, i3, j2, i4);
                return;
            }
            return;
        }
        b.a aVar = new b.a();
        b.f407a = aVar;
        aVar.f408a = str;
        aVar.f409b = i3;
        aVar.f410c = j2;
        aVar.f411d = i4;
    }

    public static int jAskOverwrite(int i2, String str, long j2, int i3, String str2, long j3, int i4) {
        if (i2 >= 5) {
            return 18;
        }
        if (!ZArchiverService.i(1)) {
            f1466i[i2] = 17;
            return 17;
        } else if (f1458a == null) {
            return 18;
        } else {
            if (b.d.f99e[i2] == 5) {
                f1466i[i2] = 1;
                return 1;
            }
            Object[] objArr = f1470m;
            if (objArr[i2] != null) {
                int[] iArr = f1466i;
                if (b.d.K(iArr[i2], 16)) {
                    return iArr[i2];
                }
            }
            c[] cVarArr = f1467j;
            c cVar = new c();
            cVarArr[i2] = cVar;
            cVar.f418a = str;
            cVar.f419b = j2;
            cVar.f420c = i3;
            cVar.f421d = str2;
            cVar.f422e = j3;
            cVar.f423f = i4;
            if (objArr[i2] == null) {
                objArr[i2] = new Object();
            }
            f1458a.n(i2, 2);
            synchronized (objArr[i2]) {
                try {
                    objArr[i2].wait();
                } catch (Exception unused) {
                }
            }
            f1458a.g(i2, 2);
            return f1466i[i2];
        }
    }

    public static void jFileExtracted(int i2, String str) {
        if (i2 >= 5 || f1458a == null || b.d.f99e[i2] != 5 || h.e(str)) {
            return;
        }
        b.d.f100f[i2] = b.d.y(str);
    }

    public static String jGetNativePath() {
        return f1461d;
    }

    public static String jGetPassword(int i2) {
        if (i2 >= 5) {
            return d0.h.d().c(false);
        }
        if (f1462e != null) {
            if (d0.h.d().e(f1462e.l())) {
                return d0.h.d().c(false);
            }
            String g2 = b.g(f1462e);
            if (h.e(g2) && f1460c) {
                cSetStatus(0, 15);
            }
            return g2;
        }
        Object[] objArr = f1471n;
        if (objArr[i2] == null) {
            objArr[i2] = new Object();
        }
        ZArchiverService zArchiverService = f1458a;
        if (zArchiverService != null) {
            zArchiverService.n(i2, 1);
        }
        synchronized (objArr[i2]) {
            try {
                objArr[i2].wait();
            } catch (Exception unused) {
            }
        }
        ZArchiverService zArchiverService2 = f1458a;
        if (zArchiverService2 != null) {
            zArchiverService2.g(i2, 1);
        }
        return f1463f[i2];
    }

    public static void jSetComment(int i2, String str) {
        d dVar;
        if (i2 < 5 && (dVar = f1462e) != null) {
            dVar.w(str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [ru.zdevs.zarchiver.archiver.C2JBridge$a, android.content.ContextWrapper] */
    public static void jSetProcessPercent(int i2, int i3) {
        if (i2 >= 5) {
            return;
        }
        f1465h[i2] = i3;
        ?? r02 = f1459b;
        if (r02 != 0) {
            r02.d(i2, i3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [ru.zdevs.zarchiver.archiver.C2JBridge$a, android.content.ContextWrapper] */
    public static void jSetProcessText(int i2, String str) {
        if (i2 >= 5) {
            return;
        }
        f1464g[i2] = str;
        ?? r02 = f1459b;
        if (r02 != 0) {
            r02.a(i2, str);
        }
    }

    public static void jSetTaskCompleted(int i2, boolean z2) {
        boolean z3;
        int i3;
        if (i2 >= 5) {
            return;
        }
        boolean K = b.d.K(f1466i[i2], 8);
        if ((b.d.f99e[i2] & Byte.MIN_VALUE) == -128) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            if (K) {
                b.d.h0(f1458a, i2, 15);
            }
            ZArchiverService zArchiverService = f1458a;
            if (z2) {
                i3 = 1179648;
            } else {
                i3 = 1114112;
            }
            b.d.h0(zArchiverService, i2, i3);
        }
        if (!z2 && !b.d.K(b.d.f98d[i2], 15)) {
            d0.a.c(i2, K);
        }
        Object[] objArr = f1470m;
        if (objArr[i2] != null && !z3) {
            objArr[i2] = null;
        }
        Object[] objArr2 = f1471n;
        if (objArr2[i2] != null) {
            objArr2[i2] = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ru.zdevs.zarchiver.archiver.C2JBridge$a, android.content.ContextWrapper] */
    public static void jShowMessage(int i2, int i3, String str) {
        ?? r02;
        if (i2 >= 5) {
            return;
        }
        if (i3 == 2) {
            d0.h.d().a();
            d dVar = f1462e;
            if (dVar != null) {
                dVar.n(2);
            }
        }
        if (!d0.a.d(i2, i3, str) && (r02 = f1459b) != 0) {
            r02.e(i2, i3, str);
        }
    }
}
