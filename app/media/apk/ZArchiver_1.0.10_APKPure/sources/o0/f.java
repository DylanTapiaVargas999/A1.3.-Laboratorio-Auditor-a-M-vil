package o0;

import g0.h;
/* loaded from: classes.dex */
public final class f {
    public static boolean a(h hVar) {
        String str = hVar.f923c;
        if (!str.startsWith("/data/") && !str.startsWith("/sys/") && !str.startsWith("/system/")) {
            return false;
        }
        return true;
    }
}
