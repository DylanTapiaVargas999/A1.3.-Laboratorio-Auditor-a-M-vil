package z;

import android.os.Build;
import java.io.File;
import ru.zdevs.zarchiver.ZApp;
import v0.a;
/* loaded from: classes.dex */
public final class i0 extends v0.c {
    @Override // v0.c
    public final a.b f() {
        ZApp zApp;
        Thread currentThread = Thread.currentThread();
        int priority = currentThread.getPriority();
        currentThread.setPriority(8);
        s0.a.c();
        s0.a.k();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 25 && (zApp = ZApp.f1281c) != null) {
            u0.g.a(zApp, s0.a.d(true));
        }
        if (m0.d.f1046a == null) {
            m0.d.g();
            if (i2 < 31) {
                try {
                    new File(m0.d.f1046a, ".nomedia").createNewFile();
                } catch (Exception unused) {
                }
            }
        }
        currentThread.setPriority(priority);
        return null;
    }

    @Override // v0.c
    public final int j() {
        return 1001;
    }
}
