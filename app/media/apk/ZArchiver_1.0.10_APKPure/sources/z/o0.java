package z;

import p0.a;
import v0.a;
/* loaded from: classes.dex */
public final class o0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final g0.h f2235e;

    /* renamed from: f  reason: collision with root package name */
    public final ru.zdevs.zarchiver.c f2236f;

    public o0(ru.zdevs.zarchiver.c cVar, g0.h hVar) {
        this.f2236f = cVar;
        this.f2235e = hVar;
    }

    @Override // v0.c
    public final a.b f() {
        String message;
        int i2;
        g0.h hVar = this.f2235e;
        try {
            i2 = p0.a.l(this.f2236f, hVar);
            message = null;
        } catch (a.C0023a e2) {
            message = e2.getMessage();
            i2 = 0;
        }
        return new a0(i2, message, hVar);
    }

    @Override // v0.c
    public final int j() {
        return 110;
    }
}
