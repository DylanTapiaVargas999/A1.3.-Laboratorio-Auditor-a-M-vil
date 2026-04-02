package m0;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import g0.e;
import java.io.File;
import java.nio.file.Files;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class c {
    public static void a(File file, long j2, boolean z2) {
        File[] listFiles;
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.lastModified() < j2) {
                    a(file2, j2, true);
                }
            }
        }
        if (z2) {
            file.delete();
        }
    }

    public static void b(boolean z2) {
        long currentTimeMillis;
        File file = new File(d.g());
        if (file.exists()) {
            if (z2) {
                currentTimeMillis = Long.MAX_VALUE;
            } else {
                currentTimeMillis = System.currentTimeMillis() - 10800000;
            }
            a(file, currentTimeMillis, false);
        }
    }

    public static void c(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    c(file2);
                }
                file2.delete();
            }
        }
    }

    public static void d(File file, e.b bVar, u0.d dVar) {
        int i2;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                AtomicInteger atomicInteger = new AtomicInteger(0);
                AtomicLong atomicLong = new AtomicLong(0L);
                try {
                    Files.walkFileTree(file.toPath(), new b(atomicInteger, atomicLong, dVar));
                    bVar.f905c = atomicLong.get() + bVar.f905c;
                    bVar.f906d = atomicInteger.get() + bVar.f906d;
                    z2 = true;
                } catch (Exception unused) {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            } catch (Exception unused2) {
            }
            bVar.f905c = 0L;
            bVar.f906d = 0;
        }
        byte a2 = w0.a.a(file);
        if (a2 != 1 && a2 != 3) {
            i2 = 1;
        } else {
            i2 = 9;
        }
        if (a2 == 2) {
            i2 |= 2;
        }
        if (a2 == 2 || a2 == 1) {
            i2 |= 4;
        }
        e(file, bVar, dVar, 0, b.d.K(i2, 4));
    }

    public static void e(File file, e.b bVar, u0.d dVar, int i2, boolean z2) {
        File[] listFiles;
        if (i2 > 30 || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (int i3 = 0; i3 < listFiles.length; i3++) {
            if (dVar == null || !dVar.isCancelled()) {
                if (z2) {
                    if (f(listFiles[i3])) {
                    }
                }
                if (listFiles[i3].isDirectory()) {
                    e(listFiles[i3], bVar, dVar, i2 + 1, z2);
                } else {
                    bVar.f905c = listFiles[i3].length() + bVar.f905c;
                    bVar.f906d++;
                }
            } else {
                return;
            }
        }
    }

    public static boolean f(File file) {
        try {
            return OsConstants.S_ISLNK(Os.lstat(file.getAbsolutePath()).st_mode);
        } catch (Exception unused) {
            return false;
        }
    }
}
