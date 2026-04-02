package z;

import g0.e;
import v0.a;
/* loaded from: classes.dex */
public final class d0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final int f2180e;

    /* renamed from: f  reason: collision with root package name */
    public final g0.h f2181f;

    public d0(g0.h hVar, int i2) {
        this.f2180e = i2;
        this.f2181f = hVar;
    }

    @Override // v0.c
    public final a.b f() {
        e.a d2 = g0.e.d(this.f2181f);
        if (d2 != null) {
            return new m(this.f2180e, d2);
        }
        return null;
    }

    @Override // v0.c
    public final int i() {
        return this.f2180e;
    }

    @Override // v0.c
    public final int j() {
        return 4;
    }
}
