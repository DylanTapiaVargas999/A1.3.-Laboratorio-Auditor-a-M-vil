package o0;

import g0.e;
import u0.h;
/* loaded from: classes.dex */
public final class c extends a {
    public static boolean c(n0.a aVar, String str, e.b bVar) {
        String str2;
        int i2;
        if (str == null) {
            return false;
        }
        boolean b2 = a.b();
        if (b2) {
            str2 = a.a() + " du -s '" + str.replace("'", "'\\''") + "'";
        } else {
            str2 = "du -s -d 10 '" + str.replace("'", "'\\''") + "'";
        }
        if (!aVar.b(str2)) {
            return false;
        }
        if (b2 && "/".equals(str)) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        while (true) {
            try {
                String k2 = aVar.k(true);
                if (k2 == null) {
                    break;
                } else if (!k2.isEmpty()) {
                    String[] h2 = h.h(k2, '\t');
                    if (h2.length >= i2) {
                        bVar.f905c = b.d.j0(0L, h2[0]);
                        if (b2) {
                            bVar.f906d = b.d.i0(0, h2[1]);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (aVar.f1098h != 0) {
            return false;
        }
        return true;
    }
}
