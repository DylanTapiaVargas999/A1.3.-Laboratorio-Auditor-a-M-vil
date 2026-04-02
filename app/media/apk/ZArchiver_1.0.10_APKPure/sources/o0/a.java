package o0;

import android.util.Log;
import java.io.File;
import ru.zdevs.zarchiver.archiver.C2JBridge;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f1125a = {"/data/data/ru.zdevs.zarchiver/lib/libcoreutils.so", "/system/lib/ru.zdevs.zarchiver/libcoreutils.so", "/system/lib/libcoreutils.so"};

    /* renamed from: b  reason: collision with root package name */
    public static int f1126b = 0;

    public static String a() {
        int i2 = f1126b;
        if (i2 < 2) {
            StringBuilder sb = new StringBuilder();
            if (C2JBridge.f1461d == null) {
                C2JBridge.c(null);
            }
            sb.append(C2JBridge.f1461d);
            sb.append("/libcoreutils.so");
            return sb.toString();
        }
        return f1125a[i2 - 2];
    }

    public static boolean b() {
        String str;
        if (f1126b == 0) {
            f1126b = -1;
            int i2 = -1;
            while (true) {
                try {
                    String[] strArr = f1125a;
                    if (i2 >= 3) {
                        break;
                    }
                    if (i2 == -1) {
                        StringBuilder sb = new StringBuilder();
                        if (C2JBridge.f1461d == null) {
                            C2JBridge.c(null);
                        }
                        sb.append(C2JBridge.f1461d);
                        sb.append("/libcoreutils.so");
                        str = sb.toString();
                    } else {
                        str = strArr[i2];
                    }
                    File file = new File(str);
                    if (file.exists()) {
                        if (file.canExecute()) {
                            f1126b = i2 + 2;
                        } else {
                            n0.b bVar = new n0.b();
                            bVar.b("chmod 755 '" + str + "'");
                            bVar.close();
                            if (new File(str).canExecute()) {
                                f1126b = i2 + 2;
                            }
                        }
                    } else {
                        i2++;
                    }
                } catch (Exception unused) {
                }
            }
            if (f1126b == -1) {
                Log.w("coreutils", "Internal operation don't supported!");
            }
        }
        if (f1126b != -1) {
            return true;
        }
        return false;
    }
}
