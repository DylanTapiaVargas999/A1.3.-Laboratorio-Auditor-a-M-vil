package i0;

import android.os.Build;
import g0.e;
import java.io.File;
import java.util.Locale;
import java.util.regex.Pattern;
import u0.h;
/* loaded from: classes.dex */
public class a implements g0.b {

    /* renamed from: b  reason: collision with root package name */
    public static g1.b f955b;

    /* renamed from: c  reason: collision with root package name */
    public static g1.b f956c;

    /* renamed from: a  reason: collision with root package name */
    public int f957a = 0;

    public static byte l(String str, byte b2) {
        if (b2 == 0) {
            return (byte) 0;
        }
        if (b2 != 1) {
            if (b2 != 3) {
                if (b2 != 6) {
                    return (byte) 0;
                }
                return (byte) 126;
            }
            if (f955b == null) {
                o();
            }
            return f955b.a(h.i(str));
        }
        if (f956c == null) {
            synchronized (a.class) {
                g1.b bVar = new g1.b(17);
                f956c = bVar;
                bVar.b("alarms", (byte) 2);
                f956c.b("android", (byte) 1);
                f956c.b("dcim", (byte) 5);
                f956c.b("documents", (byte) 7);
                f956c.b("download", (byte) 8);
                f956c.b("movies", (byte) 20);
                f956c.b("music", (byte) 10);
                f956c.b("notifications", (byte) 11);
                f956c.b("pictures", (byte) 13);
                f956c.b("podcasts", (byte) 14);
                f956c.b("ringtones", (byte) 15);
                f956c.b("bluetooth", (byte) 21);
                f956c.b("book", (byte) 24);
                f956c.b("books", (byte) 24);
                f956c.b("audio", (byte) 10);
            }
        }
        return f956c.a(h.i(str));
    }

    public static byte m(String str) {
        if (str.equals(s0.b.f1880a)) {
            return (byte) 25;
        }
        String[] strArr = s0.b.f1881b;
        if (!str.equals(strArr[0]) && !str.equals(strArr[1])) {
            if (!str.equals("/storage/emulated/999")) {
                return (byte) 0;
            }
            return (byte) 27;
        }
        return (byte) 9;
    }

    public static byte n(String str, boolean z2) {
        try {
            if (!str.startsWith("/storage/") && !str.startsWith("/mnt/")) {
                if (!str.equals("/") && !str.equals("/vendor")) {
                    if (!str.startsWith("/system") && !str.startsWith("/product")) {
                        if (str.startsWith("/data")) {
                            if (str.length() < 6) {
                                return (byte) 3;
                            }
                            String substring = str.substring(6);
                            if (substring.equals("system")) {
                                return (byte) 3;
                            }
                            if (substring.equals("app") || substring.equals("data")) {
                                return (byte) 6;
                            }
                        } else if ("/SAF".equals(str)) {
                            return (byte) 1;
                        } else {
                            if (!z2 && w0.c.g(str) != null) {
                                return (byte) 1;
                            }
                        }
                        return (byte) 0;
                    }
                    int indexOf = str.indexOf(47, 6);
                    if (indexOf == -1) {
                        return (byte) 3;
                    }
                    String substring2 = str.substring(indexOf + 1);
                    if (substring2.equals("vendor")) {
                        return (byte) 3;
                    }
                    if (substring2.equals("media")) {
                        return (byte) 1;
                    }
                    if (substring2.equals("app") || substring2.equals("priv-app")) {
                        return (byte) 6;
                    }
                    return (byte) 0;
                }
                return (byte) 3;
            }
            if (!str.endsWith("/Android/data") && !str.endsWith("/Android/obb") && !str.endsWith("/Android/media")) {
                String A = b.d.A(str);
                if (A.equals("/storage") || A.equals("/storage/emulated") || A.equals("/mnt")) {
                    return (byte) 1;
                }
                return (byte) 0;
            }
            return (byte) 6;
        } catch (Exception unused) {
            return (byte) 0;
        }
    }

    public static synchronized void o() {
        synchronized (a.class) {
            if (f955b != null) {
                return;
            }
            g1.b bVar = new g1.b(20);
            f955b = bVar;
            bVar.b("cache", (byte) 1);
            f955b.b("dev", (byte) 6);
            f955b.b("etc", (byte) 17);
            f955b.b("mnt", (byte) 18);
            f955b.b("proc", (byte) 6);
            f955b.b("storage", (byte) 18);
            f955b.b("bin", (byte) 4);
            f955b.b("sbin", (byte) 4);
            f955b.b("system", (byte) 26);
            f955b.b("sdcard", (byte) 12);
            f955b.b("xbin", (byte) 4);
            f955b.b("app", (byte) 3);
            f955b.b("priv-app", (byte) 3);
            f955b.b("lost+found", (byte) 19);
            f955b.b("framework", (byte) 22);
            f955b.b("fonts", (byte) 23);
            f955b.b("data", (byte) 26);
            f955b.b("vendor", (byte) 26);
            if (Build.VERSION.SDK_INT >= 30) {
                f955b.b("system_ext", (byte) 26);
                f955b.b("product", (byte) 26);
            } else {
                f955b.b("root", (byte) 16);
            }
        }
    }

    public static void p(File file, Pattern pattern, int[] iArr, int i2, e.c cVar, u0.d dVar) {
        File[] listFiles;
        long j2;
        if (dVar != null) {
            try {
                if (dVar.isCancelled()) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        String lowerCase = file.getName().toLowerCase(Locale.getDefault());
        if (pattern.matcher(lowerCase).matches() && g0.e.g(lowerCase, iArr)) {
            e.b bVar = new e.b();
            bVar.f903a = file.isFile();
            bVar.f904b = file.lastModified();
            if (bVar.f903a) {
                j2 = file.length();
            } else {
                j2 = -1;
            }
            bVar.f905c = j2;
            String parent = file.getParent();
            if (parent == null) {
                return;
            }
            cVar.d(bVar, new g0.h(parent), file.getName(), null);
        }
        if (!file.isDirectory() || b.d.K(i2, 1) || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            p(file2, pattern, iArr, i2, cVar, dVar);
            if (dVar != null && dVar.isCancelled()) {
                return;
            }
        }
    }

    @Override // g0.b
    public final int a(String str, g0.h hVar) {
        String[] list = new File(hVar.f923c, str).list();
        if (list == null) {
            return -1;
        }
        return list.length;
    }

    @Override // g0.b
    public final int d() {
        return this.f957a;
    }

    @Override // g0.b
    public e.b e(g0.h hVar, u0.d dVar) {
        if (hVar != null && hVar.j() && !hVar.l()) {
            try {
                File file = hVar.toFile();
                if (file != null && file.exists()) {
                    e.b bVar = new e.b();
                    bVar.f903a = file.isFile();
                    bVar.f904b = file.lastModified();
                    if (file.isDirectory()) {
                        m0.c.d(file, bVar, dVar);
                    } else {
                        bVar.f905c = file.length();
                        bVar.f906d++;
                    }
                    boolean f2 = m0.c.f(file);
                    bVar.f907e = f2;
                    if (f2) {
                        bVar.f908f = file.getCanonicalFile().getAbsolutePath();
                    }
                    return bVar;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // g0.b
    public final int f(g0.h hVar) {
        byte a2;
        int i2;
        File file = hVar.toFile();
        if (file == null) {
            a2 = 0;
        } else {
            a2 = w0.a.a(file);
        }
        if (!hVar.l()) {
            i2 = 17;
        } else {
            i2 = 1;
        }
        if (a2 == 1 || a2 == 3) {
            i2 |= 8;
        }
        if (a2 == 2) {
            i2 |= 2;
        }
        if (a2 == 2 || a2 == 1) {
            return i2 | 4;
        }
        return i2;
    }

    @Override // g0.b
    public final e.b g(g0.h[] hVarArr, String[] strArr, u0.d dVar) {
        if (!hVarArr[0].j()) {
            return null;
        }
        e.b bVar = new e.b();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (hVarArr[i2] != null && strArr[i2] != null) {
                File file = new File(hVarArr[i2].r(), strArr[i2]);
                if (file.isDirectory()) {
                    m0.c.d(file, bVar, dVar);
                } else {
                    bVar.f905c = file.length() + bVar.f905c;
                }
            }
        }
        return bVar;
    }

    @Override // g0.b
    public final boolean i(g0.h hVar, String str, int[] iArr, int i2, e.c cVar, u0.d dVar) {
        File file;
        File[] listFiles;
        if (hVar.l() || (file = hVar.toFile()) == null || !file.isDirectory()) {
            return false;
        }
        Pattern compile = Pattern.compile(h.c(str, false)[0]);
        try {
            listFiles = file.listFiles();
        } catch (Exception unused) {
        }
        if (listFiles == null) {
            return false;
        }
        int length = listFiles.length;
        int i3 = 0;
        for (File file2 : listFiles) {
            p(file2, compile, iArr, i2, cVar, dVar);
            if (dVar != null && dVar.isCancelled()) {
                return false;
            }
            i3++;
            cVar.b((i3 * 100) / length);
        }
        return true;
    }

    @Override // g0.b
    public final boolean j(g0.h hVar) {
        return hVar.j();
    }

    @Override // g0.b
    public final e.b k(g0.h hVar, String[] strArr, u0.d dVar) {
        File file;
        if (hVar.j() && !hVar.l() && (file = hVar.toFile()) != null && strArr != null) {
            e.b bVar = new e.b();
            for (String str : strArr) {
                if (str != null) {
                    File file2 = new File(file, str);
                    if (file2.isDirectory()) {
                        m0.c.d(file2, bVar, dVar);
                    } else {
                        bVar.f905c = file2.length() + bVar.f905c;
                        bVar.f906d++;
                    }
                }
            }
            return bVar;
        }
        return null;
    }
}
