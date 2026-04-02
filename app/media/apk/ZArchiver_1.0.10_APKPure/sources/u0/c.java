package u0;

import android.os.Process;
import java.io.File;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1984a = System.getenv("EMULATED_STORAGE_SOURCE");

    /* renamed from: b  reason: collision with root package name */
    public static final String f1985b = System.getenv("EMULATED_STORAGE_TARGET");

    /* renamed from: c  reason: collision with root package name */
    public static final String f1986c = System.getenv("EXTERNAL_STORAGE");

    /* renamed from: d  reason: collision with root package name */
    public static String f1987d = null;

    public static String a(String str) {
        String str2 = f1984a;
        if (!h.e(str2)) {
            String str3 = f1985b;
            if (!h.e(str3)) {
                String str4 = f1986c;
                if (!h.e(str4)) {
                    if (str.startsWith(str2)) {
                        str = str.replace(str2, str3);
                    }
                    if (str.startsWith(str4)) {
                        return str.replace(str4, new File(str3, String.valueOf(Process.myUid() / 100000)).getAbsolutePath());
                    }
                    return str;
                }
                return str;
            }
            return str;
        }
        return str;
    }

    public static String b(String str) {
        if (str.startsWith("/SAF")) {
            String j2 = w0.c.j(str);
            if (j2 != null) {
                return j2;
            }
            return str;
        }
        String str2 = f1984a;
        if (!h.e(str2)) {
            String str3 = f1985b;
            if (!h.e(str3)) {
                String str4 = f1986c;
                if (!h.e(str4)) {
                    if (str.startsWith(str2)) {
                        str = str.replace(str2, str3);
                    }
                    if (f1987d == null) {
                        f1987d = new File(str3, String.valueOf(Process.myUid() / 100000)).getAbsolutePath();
                    }
                    if (str.startsWith(f1987d)) {
                        return str.replace(f1987d, str4);
                    }
                    return str;
                }
                return str;
            }
            return str;
        }
        return str;
    }
}
