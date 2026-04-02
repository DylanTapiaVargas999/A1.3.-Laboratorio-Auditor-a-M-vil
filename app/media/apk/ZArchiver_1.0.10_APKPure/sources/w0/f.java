package w0;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import g0.h;
import java.io.File;
import w0.c;
/* loaded from: classes.dex */
public final class f {
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
        if (r6 == null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] a(java.lang.String r7) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            r2 = 0
            if (r0 >= r1) goto L8
            return r2
        L8:
            java.lang.String r0 = "/Android/data"
            int r0 = r7.indexOf(r0)
            r1 = 0
            r3 = 1
            if (r0 >= r3) goto L1a
            java.lang.String r0 = "/Android/obb"
            int r0 = r7.indexOf(r0)
            r4 = r3
            goto L1b
        L1a:
            r4 = r1
        L1b:
            if (r0 >= r3) goto L1e
            return r2
        L1e:
            java.lang.String r5 = r7.substring(r1, r0)
            w0.c$a r6 = w0.c.g(r5)
            if (r6 != 0) goto L38
            java.io.File r6 = new java.io.File     // Catch: java.lang.Exception -> L37
            r6.<init>(r5)     // Catch: java.lang.Exception -> L37
            java.lang.String r6 = r6.getCanonicalPath()     // Catch: java.lang.Exception -> L37
            w0.c$a r6 = w0.c.g(r6)     // Catch: java.lang.Exception -> L37
            if (r6 != 0) goto L38
        L37:
            return r2
        L38:
            java.lang.String r7 = r7.substring(r0)
            java.lang.String r7 = b.d.a0(r7)
            r0 = 4
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r2 = r6.a()
            r0[r1] = r2
            if (r4 != 0) goto L4e
            java.lang.String r1 = "Android/data"
            goto L50
        L4e:
            java.lang.String r1 = "Android/obb"
        L50:
            r0[r3] = r1
            r1 = 2
            r0[r1] = r7
            r7 = 3
            r0[r7] = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.f.a(java.lang.String):java.lang.String[]");
    }

    public static byte b(h hVar) {
        if (!hVar.l() && !hVar.h()) {
            if (!hVar.m() && !hVar.k() && !hVar.i()) {
                return c(hVar.r());
            }
            return (byte) 1;
        }
        return (byte) 2;
    }

    public static byte c(String str) {
        if (str.startsWith("/SAF")) {
            return (byte) 1;
        }
        if (!str.startsWith("/storage/") && !str.startsWith("/sdcard")) {
            if (Build.VERSION.SDK_INT >= 30 && c.e(str) != null) {
                return (byte) 1;
            }
            return (byte) 2;
        }
        int g2 = g(str);
        if (g2 != 0 && s0.b.f(67108864)) {
            return (byte) 2;
        }
        if (g2 != 2 || Build.VERSION.SDK_INT < 33) {
            return (byte) 1;
        }
        try {
            if (!Os.access(str, OsConstants.W_OK)) {
                return (byte) 3;
            }
            if (!str.startsWith("/storage/emu") && !str.startsWith("/sdcard")) {
                Os.mkdir(str.concat("/test\\|:<*>?rw"), 511);
            }
            return (byte) 1;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message != null && message.contains("EINVAL")) {
                return (byte) 1;
            }
            return (byte) 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00aa, code lost:
        r8 = r4.f2047d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ac, code lost:
        if (r8 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b4, code lost:
        if (r8.contains("rw") == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b6, code lost:
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ba, code lost:
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00bb, code lost:
        if (r8 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00bf, code lost:
        if (r4.f2048e == 2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c2, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c4, code lost:
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c7, code lost:
        r9 = r9.getParentFile();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte d(g0.h r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.f.d(g0.h, boolean):byte");
    }

    public static boolean e(String str) {
        return f(str) != null;
    }

    public static c.a f(String str) {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        int indexOf = str.indexOf("/Android/data");
        if (indexOf < 1) {
            indexOf = str.indexOf("/Android/obb");
        }
        if (indexOf < 1) {
            return null;
        }
        String substring = str.substring(0, indexOf);
        c.a g2 = c.g(substring);
        if (g2 != null) {
            return g2;
        }
        try {
            return c.g(new File(substring).getCanonicalPath());
        } catch (Exception unused) {
            return null;
        }
    }

    public static int g(String str) {
        if (f(str) != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                String Y = b.d.Y(str);
                if (Y.endsWith("Android/data") || Y.endsWith("Android/obb")) {
                    return 2;
                }
                return 1;
            }
            return 1;
        }
        return 0;
    }
}
