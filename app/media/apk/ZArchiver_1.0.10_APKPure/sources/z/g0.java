package z;

import g0.e;
import v0.a;
/* loaded from: classes.dex */
public final class g0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final int f2188e;

    /* renamed from: f  reason: collision with root package name */
    public final g0.h f2189f;

    public g0(g0.h hVar, int i2) {
        this.f2188e = i2;
        this.f2189f = hVar;
    }

    @Override // v0.c
    public final void e() {
        n0.a aVar;
        String str;
        if (this.f2189f.l()) {
            g0.b[] bVarArr = g0.e.f899a;
            g0.b bVar = bVarArr[bVarArr.length - 1];
            if ((bVar instanceof i0.c) && (aVar = ((i0.c) bVar).f959b) != null && (str = aVar.f1092b) != null) {
                aVar.m(str);
            }
        }
        super.e();
    }

    @Override // v0.c
    public final a.b f() {
        e.b e2 = g0.e.e(this.f2189f, this);
        int i2 = this.f2188e;
        if (e2 != null) {
            return new o(i2, e2.f905c);
        }
        return new o(i2, -1L);
    }

    @Override // v0.c
    public final int i() {
        return this.f2188e;
    }

    @Override // v0.c
    public final int j() {
        return 3;
    }
}
