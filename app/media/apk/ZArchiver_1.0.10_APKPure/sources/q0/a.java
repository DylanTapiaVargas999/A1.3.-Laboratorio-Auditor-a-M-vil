package q0;

import b.d;
import g0.e;
import g0.h;
import java.util.ArrayList;
import java.util.Iterator;
import w0.a;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<n0.a> f1227a = new ArrayList<>(2);

    public static boolean a(n0.a aVar, String str, String str2, String str3, String str4) {
        if (!aVar.f()) {
            return false;
        }
        b(aVar);
        String b2 = u0.c.b(str);
        String b3 = u0.c.b(str4);
        String g2 = g(aVar, b2, true);
        boolean g02 = d.g0(b2, e(str2), e(str3), b3, aVar, true);
        if (g2 != null) {
            g(aVar, g2, false);
        }
        d(aVar);
        return g02;
    }

    public static void b(n0.a aVar) {
        ArrayList<n0.a> arrayList = f1227a;
        synchronized (arrayList) {
            arrayList.add(aVar);
        }
    }

    public static int c(n0.a aVar, h hVar, h hVar2, int i2) {
        if (!aVar.f()) {
            return -1;
        }
        b(aVar);
        int c2 = o0.b.c(aVar, false, i2, d.K(e.c(hVar2), 4), u0.c.b(hVar.f923c), u0.c.b(hVar2.f923c));
        d(aVar);
        return c2;
    }

    public static void d(n0.a aVar) {
        ArrayList<n0.a> arrayList = f1227a;
        synchronized (arrayList) {
            arrayList.remove(aVar);
        }
    }

    public static String e(String str) {
        int length = str.length();
        if (length == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(length);
        sb.append('\'');
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\\') {
                if (i2 != 0) {
                    sb.append("' '");
                }
            } else if (charAt == '\'') {
                sb.append("'\\''");
            } else {
                sb.append(charAt);
            }
        }
        if (sb.charAt(sb.length() - 1) != '\'') {
            sb.append('\'');
        }
        return sb.toString();
    }

    public static int f(n0.a aVar, h hVar, h hVar2, int i2) {
        if (!aVar.f()) {
            return -1;
        }
        b(aVar);
        int c2 = o0.b.c(aVar, true, i2, d.K(e.c(hVar2), 4), u0.c.b(hVar.f923c), u0.c.b(hVar2.f923c));
        d(aVar);
        return c2;
    }

    public static String g(n0.a aVar, String str, boolean z2) {
        a.C0039a c0039a;
        if (!aVar.f()) {
            return null;
        }
        if (z2) {
            boolean z3 = true;
            a.C0039a b2 = w0.a.b(u0.c.b(str), true);
            if (b2 != null) {
                String str2 = b2.f2047d;
                if (!((str2 == null || !str2.contains("rw")) ? false : false) && b2.a() != 5) {
                    c0039a = b2;
                    str = b2.f2045b;
                }
            }
            return null;
        }
        c0039a = null;
        if (o0.e.a(aVar, str, c0039a, z2) != 0) {
            return null;
        }
        return str;
    }

    public static void h(int i2) {
        ArrayList<n0.a> arrayList = f1227a;
        synchronized (arrayList) {
            Iterator<n0.a> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n0.a next = it.next();
                if (next.f1091a == i2) {
                    String str = next.f1092b;
                    if (str != null) {
                        next.m(str);
                    }
                }
            }
        }
    }
}
