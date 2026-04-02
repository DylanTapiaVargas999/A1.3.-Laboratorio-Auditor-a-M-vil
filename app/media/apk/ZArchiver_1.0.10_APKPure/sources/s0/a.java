package s0;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Environment;
import android.preference.PreferenceManager;
import b0.e;
import g0.e;
import g0.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k0.c;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZArchiver;
import w0.c;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: c  reason: collision with root package name */
    public static ArrayList<e> f1875c;

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<e> f1873a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    public static final ReentrantReadWriteLock f1874b = new ReentrantReadWriteLock();

    /* renamed from: d  reason: collision with root package name */
    public static boolean f1876d = false;

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f1877e = {Environment.DIRECTORY_DOWNLOADS, Environment.DIRECTORY_MUSIC, "Documents"};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f1878f = {5, 6, 4};

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f1879g = {R.string.FVR_DOWNLOAD, R.string.FVR_MUSIC, R.string.FVR_DOCUMENTS};

    public static void a(int i2, ZArchiver zArchiver, String str, String str2) {
        ReentrantReadWriteLock reentrantReadWriteLock = f1874b;
        e eVar = new e(i2, 4, str, new h(str2));
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(zArchiver);
        String str3 = defaultSharedPreferences.getString("sFavorite", "") + eVar + "|";
        SharedPreferences.Editor edit = defaultSharedPreferences.edit();
        edit.putString("sFavorite", str3);
        edit.apply();
        try {
            reentrantReadWriteLock.writeLock().lock();
            f1873a.add(eVar);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    public static void b() {
        int i2;
        File externalStoragePublicDirectory;
        int i3;
        Iterator it;
        String replace;
        int i4;
        Context c2 = ZApp.c(null);
        if (c2 == null) {
            return;
        }
        Resources resources = c2.getResources();
        ArrayList k2 = c.k();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(c2);
        ArrayList<e> arrayList = f1873a;
        arrayList.clear();
        f1876d = false;
        String[] strArr = b.f1881b;
        int i5 = 2;
        byte b2 = 1;
        if (c.g(strArr[0]) == null || c.g(strArr[1]) == null) {
            arrayList.add(new e(2, 33, resources.getString(R.string.FVR_HOME), new h(strArr[0])));
        }
        if (b.f(16777216)) {
            arrayList.add(new e(-2, 1, "ROOT", new h("/")));
        }
        if (f1875c == null) {
            String string = defaultSharedPreferences.getString("sFavoriteCustomName", null);
            if (u0.h.e(string)) {
                f1875c = new ArrayList<>(0);
            } else {
                String[] h2 = u0.h.h(string, '|');
                f1875c = new ArrayList<>(h2.length);
                for (String str : h2) {
                    e a2 = e.a(64, str);
                    if (a2 != null) {
                        f1875c.add(a2);
                    }
                }
            }
        }
        Iterator it2 = k2.iterator();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (it2.hasNext()) {
            byte b3 = ((c.a) it2.next()).f2056d;
            if (b3 != 0) {
                if (b3 != 2) {
                    if (b3 == 4) {
                        i8++;
                    }
                } else {
                    i7++;
                }
            } else {
                i6++;
            }
        }
        Iterator it3 = k2.iterator();
        int i9 = 1;
        int i10 = 1;
        int i11 = 1;
        while (it3.hasNext()) {
            c.a aVar = (c.a) it3.next();
            e e2 = e(i5, aVar.f2054b);
            if (e2 == null) {
                byte b4 = aVar.f2056d;
                it = it3;
                String str2 = "";
                if (b4 != 0) {
                    if (b4 != b2) {
                        if (b4 != 2) {
                            if (b4 == 4) {
                                String string2 = resources.getString(R.string.FVR_EXTERNAL_USB);
                                if (i8 > 1) {
                                    str2 = "" + i10;
                                }
                                replace = string2.replace("%1", str2);
                                i10++;
                                i4 = 0;
                            } else {
                                it3 = it;
                                i5 = 2;
                                b2 = 1;
                            }
                        } else {
                            String string3 = resources.getString(R.string.FVR_EXTERNAL);
                            if (i7 > 1) {
                                str2 = "" + i11;
                            }
                            replace = string3.replace("%1", str2);
                            i11++;
                            i4 = 1;
                        }
                        e2 = new e(i4, 2, replace, new h(aVar.f2054b));
                    } else {
                        replace = resources.getString(R.string.FVR_INTERNAL);
                    }
                } else {
                    String string4 = resources.getString(R.string.FVR_DEVICE);
                    if (i6 > 1) {
                        str2 = "" + i9;
                    }
                    replace = string4.replace("%1", str2);
                    i9++;
                }
                i4 = -1;
                e2 = new e(i4, 2, replace, new h(aVar.f2054b));
            } else {
                it = it3;
            }
            arrayList.add(e2);
            it3 = it;
            i5 = 2;
            b2 = 1;
        }
        String str3 = b.f1880a;
        if (str3 != null && c.g(str3) == null) {
            e e3 = e(16, b.f1880a);
            if (e3 == null) {
                e3 = new e(3, 16, resources.getString(R.string.FVR_ARCHIVE), new h(b.f1880a));
            }
            arrayList.add(e3);
        }
        String string5 = defaultSharedPreferences.getString("sFavorite", null);
        if (!u0.h.e(string5)) {
            for (String str4 : u0.h.h(string5, '|')) {
                e a3 = e.a(4, str4);
                if (a3 != null) {
                    arrayList.add(a3);
                }
            }
            i2 = 0;
        } else {
            i2 = 0;
            if (!defaultSharedPreferences.getBoolean("sFavoGenerated", false)) {
                StringBuilder sb = new StringBuilder();
                int i12 = 0;
                while (true) {
                    String[] strArr2 = f1877e;
                    if (i12 >= strArr2.length) {
                        break;
                    }
                    try {
                        externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(strArr2[i12]);
                    } catch (Exception unused) {
                    }
                    if (externalStoragePublicDirectory.exists()) {
                        e eVar = new e(f1878f[i12], 4, resources.getString(f1879g[i12]), new h(externalStoragePublicDirectory.getAbsolutePath()));
                        arrayList.add(eVar);
                        sb.append(eVar);
                        sb.append('|');
                        i12++;
                    }
                    i12++;
                }
                SharedPreferences.Editor edit = defaultSharedPreferences.edit();
                edit.putBoolean("sFavoGenerated", true);
                edit.putString("sFavorite", sb.toString());
                edit.apply();
            }
        }
        k0.c.h(c2);
        Iterator<c.C0021c> it4 = k0.c.f988d.iterator();
        while (it4.hasNext()) {
            c.C0021c next = it4.next();
            int i13 = next.f1001d & 255;
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        i3 = 10;
                    } else {
                        i3 = 12;
                    }
                } else {
                    i3 = 11;
                }
            } else {
                i3 = i2;
            }
            e eVar2 = new e(i3, 8, next.f998a, new h("plugin", "/", next.f1000c, next.f999b));
            Objects.toString(eVar2.f167c);
            arrayList.add(eVar2);
        }
    }

    public static void c() {
        ReentrantReadWriteLock reentrantReadWriteLock = f1874b;
        try {
            reentrantReadWriteLock.readLock().lock();
            ArrayList<e> arrayList = f1873a;
            if (arrayList.isEmpty()) {
                try {
                    reentrantReadWriteLock.writeLock().lock();
                    if (arrayList.isEmpty()) {
                        b();
                    }
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public static ArrayList<e> d(boolean z2) {
        ArrayList<e> arrayList;
        ReentrantReadWriteLock reentrantReadWriteLock = f1874b;
        c();
        try {
            reentrantReadWriteLock.readLock().lock();
            ArrayList<e> arrayList2 = f1873a;
            if (z2) {
                arrayList = new ArrayList<>(arrayList2.size());
                Iterator<e> it = arrayList2.iterator();
                while (it.hasNext()) {
                    e next = it.next();
                    if (next.f167c.o()) {
                        arrayList.add(next);
                    }
                }
            } else {
                arrayList = new ArrayList<>(arrayList2);
            }
            return arrayList;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public static e e(int i2, String str) {
        ArrayList<e> arrayList = f1875c;
        if (arrayList == null) {
            return null;
        }
        Iterator<e> it = arrayList.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (str.equals(next.f167c.r())) {
                next.f169e = i2 | 64;
                return next;
            }
        }
        return null;
    }

    public static e f(int i2) {
        e eVar;
        ReentrantReadWriteLock reentrantReadWriteLock = f1874b;
        try {
            reentrantReadWriteLock.readLock().lock();
            ArrayList<e> arrayList = f1873a;
            if (i2 < arrayList.size() && i2 >= 0) {
                eVar = arrayList.get(i2);
                return eVar;
            }
            eVar = null;
            return eVar;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
        if (r2.get(r5).b(4) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean g(int r5) {
        /*
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = s0.a.f1874b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r0.readLock()     // Catch: java.lang.Throwable -> L3b
            r1.lock()     // Catch: java.lang.Throwable -> L3b
            r1 = 1
            if (r5 < r1) goto L32
            java.util.ArrayList<b0.e> r2 = s0.a.f1873a     // Catch: java.lang.Throwable -> L3b
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L3b
            if (r5 >= r3) goto L32
            int r3 = r5 + (-1)
            java.lang.Object r3 = r2.get(r3)     // Catch: java.lang.Throwable -> L3b
            b0.e r3 = (b0.e) r3     // Catch: java.lang.Throwable -> L3b
            r4 = 19
            boolean r3 = r3.b(r4)     // Catch: java.lang.Throwable -> L3b
            if (r3 != 0) goto L32
            java.lang.Object r5 = r2.get(r5)     // Catch: java.lang.Throwable -> L3b
            b0.e r5 = (b0.e) r5     // Catch: java.lang.Throwable -> L3b
            r2 = 4
            boolean r5 = r5.b(r2)     // Catch: java.lang.Throwable -> L3b
            if (r5 == 0) goto L32
            goto L33
        L32:
            r1 = 0
        L33:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r5 = r0.readLock()
            r5.unlock()
            return r1
        L3b:
            r5 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.a.g(int):boolean");
    }

    public static boolean h(int i2) {
        boolean z2;
        ReentrantReadWriteLock reentrantReadWriteLock = f1874b;
        try {
            reentrantReadWriteLock.readLock().lock();
            if (i2 >= 0) {
                ArrayList<e> arrayList = f1873a;
                if (i2 < arrayList.size()) {
                    if (arrayList.get(i2).b(4)) {
                        z2 = true;
                        return z2;
                    }
                }
            }
            z2 = false;
            return z2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public static boolean i(int i2) {
        boolean z2;
        ReentrantReadWriteLock reentrantReadWriteLock = f1874b;
        try {
            reentrantReadWriteLock.readLock().lock();
            if (i2 >= 0) {
                ArrayList<e> arrayList = f1873a;
                if (i2 < arrayList.size()) {
                    if (arrayList.get(i2).b(22)) {
                        z2 = true;
                        return z2;
                    }
                }
            }
            z2 = false;
            return z2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public static void j(ZArchiver zArchiver, int i2, int i3, String str) {
        e f2;
        ArrayList<e> arrayList;
        if (!i(i2) || (f2 = f(i2)) == null) {
            return;
        }
        boolean z2 = false;
        if (f2.b(4)) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(zArchiver);
            String string = defaultSharedPreferences.getString("sFavorite", "");
            if (u0.h.e(string)) {
                return;
            }
            f2.f166b = str;
            f2.f165a = i3;
            String[] h2 = u0.h.h(string, '|');
            StringBuilder sb = new StringBuilder();
            for (String str2 : h2) {
                e a2 = e.a(0, str2);
                if (a2 != null) {
                    if (a2.f167c.equals(f2.f167c)) {
                        str2 = f2.toString();
                    }
                    sb.append(str2);
                    sb.append('|');
                }
            }
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.putString("sFavorite", sb.toString());
            edit.apply();
        } else if (f2.b(18) && (arrayList = f1875c) != null) {
            if ((f2.f169e & 64) != 0) {
                z2 = true;
            }
            if (z2) {
                f2.f166b = str;
                f2.f165a = i3;
            } else {
                arrayList.add(new e(i3, 64, str, f2.f167c));
            }
            SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(zArchiver);
            if (f1875c != null) {
                StringBuilder sb2 = new StringBuilder();
                Iterator<e> it = f1875c.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next().toString());
                    sb2.append('|');
                }
                SharedPreferences.Editor edit2 = defaultSharedPreferences2.edit();
                edit2.putString("sFavoriteCustomName", sb2.toString());
                edit2.apply();
            }
        }
    }

    public static void k() {
        e.a d2;
        ReentrantReadWriteLock reentrantReadWriteLock = f1874b;
        boolean z2 = f1876d;
        try {
            reentrantReadWriteLock.readLock().lock();
            f1876d = true;
            Iterator<b0.e> it = f1873a.iterator();
            while (it.hasNext()) {
                b0.e next = it.next();
                next.f168d = "";
                if (next.b(2) && (d2 = g0.e.d(next.f167c)) != null) {
                    next.f168d = u0.h.b(d2.f900a, 0, null) + "/\n" + u0.h.b(d2.f901b, 0, null);
                }
            }
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }
}
