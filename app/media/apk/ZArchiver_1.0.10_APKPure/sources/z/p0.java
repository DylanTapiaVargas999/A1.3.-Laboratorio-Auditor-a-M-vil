package z;

import ru.zdevs.zarchiver.R;
import v0.a;
import w0.a;
/* loaded from: classes.dex */
public final class p0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final String f2238e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2239f;

    public p0(String str, boolean z2) {
        this.f2238e = str;
        this.f2239f = z2;
    }

    @Override // v0.c
    public final a.b f() {
        String str;
        n0.a c2 = n0.a.c(s0.b.f1892m);
        if (!c2.f()) {
            return new x((int) R.string.OPT_ROOT_NOT_FOUND);
        }
        String str2 = this.f2238e;
        boolean z2 = true;
        a.C0039a b2 = w0.a.b(str2, true);
        if (b2 != null) {
            str2 = b2.f2045b;
        }
        boolean z3 = this.f2239f;
        int a2 = o0.e.a(c2, str2, b2, z3);
        if (a2 == 0 && b2 != null && w0.a.d(c2) && (b2 = w0.a.b(str2, true)) != null) {
            String str3 = b2.f2047d;
            if (((str3 == null || !str3.contains("rw")) ? false : false) != z3) {
                a2 = -1;
            }
        }
        int i2 = a2;
        c2.close();
        String str4 = this.f2238e;
        if (b2 == null) {
            str = null;
        } else {
            str = b2.f2044a;
        }
        return new r(str4, str, this.f2239f, i2, c2.f1093c);
    }

    @Override // v0.c
    public final int j() {
        return 100;
    }
}
