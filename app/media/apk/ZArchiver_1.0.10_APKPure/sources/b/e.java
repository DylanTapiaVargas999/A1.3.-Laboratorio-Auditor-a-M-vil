package b;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b  reason: collision with root package name */
    public b f108b;

    /* renamed from: j  reason: collision with root package name */
    public final c f116j;

    /* renamed from: a  reason: collision with root package name */
    public int f107a = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f109c = 32;

    /* renamed from: d  reason: collision with root package name */
    public int f110d = 32;

    /* renamed from: f  reason: collision with root package name */
    public boolean[] f112f = new boolean[32];

    /* renamed from: g  reason: collision with root package name */
    public int f113g = 1;

    /* renamed from: h  reason: collision with root package name */
    public int f114h = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f115i = 32;

    /* renamed from: k  reason: collision with root package name */
    public final g[] f117k = new g[1000];

    /* renamed from: l  reason: collision with root package name */
    public int f118l = 0;

    /* renamed from: m  reason: collision with root package name */
    public b[] f119m = new b[32];

    /* renamed from: e  reason: collision with root package name */
    public b[] f111e = new b[32];

    public e() {
        int i2 = 0;
        while (true) {
            b[] bVarArr = this.f111e;
            if (i2 < bVarArr.length) {
                b bVar = bVarArr[i2];
                if (bVar != null) {
                    f fVar = (f) this.f116j.f91b;
                    int i3 = fVar.f121b;
                    Object[] objArr = fVar.f120a;
                    if (i3 < objArr.length) {
                        objArr[i3] = bVar;
                        fVar.f121b = i3 + 1;
                    }
                }
                bVarArr[i2] = null;
                i2++;
            } else {
                this.f116j = new c(0);
                return;
            }
        }
    }

    public static int n(c.b bVar) {
        g gVar = bVar.f241i;
        if (gVar != null) {
            return (int) (gVar.f125d + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    public final g a(int i2) {
        f fVar = (f) this.f116j.f92c;
        int i3 = fVar.f121b;
        g gVar = null;
        if (i3 > 0) {
            int i4 = i3 - 1;
            ?? r3 = fVar.f120a;
            ?? r4 = r3[i4];
            r3[i4] = 0;
            fVar.f121b = i4;
            gVar = r4;
        }
        g gVar2 = gVar;
        if (gVar2 == null) {
            gVar2 = new g(i2);
        }
        gVar2.b();
        gVar2.f126e = i2;
        int i5 = this.f118l;
        this.f118l = i5 + 1;
        this.f117k[i5] = gVar2;
        return gVar2;
    }

    public final void b(g gVar, g gVar2, int i2, float f2, g gVar3, g gVar4, int i3) {
        b k2 = k();
        k2.a(gVar, gVar2, i2, f2, gVar3, gVar4, i3);
        g i4 = i();
        g i5 = i();
        i4.f124c = 2;
        i5.f124c = 2;
        a aVar = k2.f88c;
        aVar.c(i4, 1.0f);
        aVar.c(i5, -1.0f);
        c(k2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x009c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(b.b r13) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.e.c(b.b):void");
    }

    public final void d(g gVar, int i2) {
        int i3 = gVar.f123b;
        if (i3 != -1) {
            b bVar = this.f111e[i3];
            if (bVar.f89d) {
                bVar.f87b = i2;
                return;
            }
            b k2 = k();
            k2.c(gVar, i2);
            c(k2);
            return;
        }
        b k3 = k();
        k3.f86a = gVar;
        float f2 = i2;
        gVar.f125d = f2;
        k3.f87b = f2;
        k3.f89d = true;
        c(k3);
    }

    public final void e(g gVar, g gVar2, int i2, int i3) {
        b k2 = k();
        k2.d(gVar, gVar2, i2);
        g i4 = i();
        g i5 = i();
        i4.f124c = i3;
        i5.f124c = i3;
        a aVar = k2.f88c;
        aVar.c(i4, 1.0f);
        aVar.c(i5, -1.0f);
        c(k2);
    }

    public final void f(g gVar, g gVar2, int i2, int i3) {
        b k2 = k();
        g l2 = l();
        l2.f124c = i3;
        k2.e(gVar, gVar2, l2, i2);
        c(k2);
    }

    public final void g(g gVar, g gVar2, int i2, int i3) {
        b k2 = k();
        g l2 = l();
        l2.f124c = i3;
        k2.f(gVar, gVar2, l2, i2);
        c(k2);
    }

    public final void h() {
        for (int i2 = 0; i2 < this.f114h; i2++) {
            b bVar = this.f111e[i2];
            bVar.f86a.f125d = bVar.f87b;
        }
    }

    public final g i() {
        if (this.f113g + 1 >= this.f110d) {
            o();
        }
        g a2 = a(4);
        int i2 = this.f107a + 1;
        this.f107a = i2;
        this.f113g++;
        a2.f122a = i2;
        ((g[]) this.f116j.f94e)[i2] = a2;
        return a2;
    }

    public final g j(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f113g + 1 >= this.f110d) {
            o();
        }
        if (obj instanceof c.b) {
            c.b bVar = (c.b) obj;
            gVar = bVar.f241i;
            if (gVar == null) {
                bVar.d();
                gVar = bVar.f241i;
            }
            int i2 = gVar.f122a;
            c cVar = this.f116j;
            if (i2 == -1 || i2 > this.f107a || ((g[]) cVar.f94e)[i2] == null) {
                if (i2 != -1) {
                    gVar.b();
                }
                int i3 = this.f107a + 1;
                this.f107a = i3;
                this.f113g++;
                gVar.f122a = i3;
                gVar.f126e = 1;
                ((g[]) cVar.f94e)[i3] = gVar;
            }
        }
        return gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final b k() {
        b bVar;
        c cVar = this.f116j;
        f fVar = (f) cVar.f91b;
        int i2 = fVar.f121b;
        if (i2 > 0) {
            int i3 = i2 - 1;
            ?? r5 = fVar.f120a;
            ?? r6 = r5[i3];
            r5[i3] = 0;
            fVar.f121b = i3;
            bVar = r6;
        } else {
            bVar = null;
        }
        b bVar2 = bVar;
        if (bVar2 == null) {
            return new b(cVar);
        }
        bVar2.f86a = null;
        a aVar = bVar2.f88c;
        aVar.f83h = -1;
        aVar.f84i = -1;
        aVar.f85j = false;
        aVar.f76a = 0;
        bVar2.f87b = 0.0f;
        bVar2.f89d = false;
        return bVar2;
    }

    public final g l() {
        if (this.f113g + 1 >= this.f110d) {
            o();
        }
        g a2 = a(3);
        int i2 = this.f107a + 1;
        this.f107a = i2;
        this.f113g++;
        a2.f122a = i2;
        ((g[]) this.f116j.f94e)[i2] = a2;
        return a2;
    }

    public final void m(b bVar) {
        int i2;
        boolean z2;
        a aVar;
        c cVar;
        int i3 = 0;
        while (true) {
            i2 = 1;
            if (i3 < this.f114h) {
                b bVar2 = this.f111e[i3];
                if (bVar2.f86a.f126e != 1 && bVar2.f87b < 0.0f) {
                    z2 = true;
                    break;
                }
                i3++;
            } else {
                z2 = false;
                break;
            }
        }
        if (z2) {
            boolean z3 = false;
            while (!z3) {
                float f2 = Float.MAX_VALUE;
                int i4 = Integer.MAX_VALUE;
                int i5 = -1;
                int i6 = -1;
                int i7 = 0;
                while (true) {
                    int i8 = this.f114h;
                    aVar = bVar.f88c;
                    cVar = this.f116j;
                    if (i7 >= i8) {
                        break;
                    }
                    b bVar3 = this.f111e[i7];
                    if (bVar3.f86a.f126e != i2 && bVar3.f87b < 0.0f) {
                        for (int i9 = i2; i9 < this.f113g; i9++) {
                            g gVar = ((g[]) cVar.f94e)[i9];
                            float b2 = bVar3.f88c.b(gVar);
                            if (b2 > 0.0f) {
                                float b3 = aVar.b(gVar) / b2;
                                int i10 = gVar.f124c;
                                if (i10 <= i4 && b3 < f2) {
                                    i4 = i10;
                                    i5 = i7;
                                    i6 = i9;
                                    f2 = b3;
                                }
                            }
                        }
                    }
                    i7++;
                    i2 = 1;
                }
                if (i5 != -1) {
                    b bVar4 = this.f111e[i5];
                    bVar4.f86a.f123b = -1;
                    bVar4.g(((g[]) cVar.f94e)[i6]);
                    bVar4.f86a.f123b = i5;
                    for (int i11 = 0; i11 < this.f114h; i11++) {
                        b bVar5 = this.f111e[i11];
                        bVar5.f88c.e(bVar5, bVar4);
                    }
                    aVar.e(bVar, bVar4);
                } else {
                    z3 = true;
                }
                i2 = 1;
            }
        }
        for (int i12 = 0; i12 < this.f114h; i12++) {
            b bVar6 = this.f111e[i12];
            if (bVar6.f86a.f126e != 1 && bVar6.f87b < 0.0f) {
                return;
            }
        }
    }

    public final void o() {
        int i2 = this.f109c * 2;
        this.f109c = i2;
        this.f111e = (b[]) Arrays.copyOf(this.f111e, i2);
        c cVar = this.f116j;
        cVar.f94e = (g[]) Arrays.copyOf((g[]) cVar.f94e, this.f109c);
        int i3 = this.f109c;
        this.f112f = new boolean[i3];
        this.f110d = i3;
        this.f115i = i3;
        b bVar = this.f108b;
        if (bVar != null) {
            f fVar = (f) cVar.f91b;
            int i4 = fVar.f121b;
            Object[] objArr = fVar.f120a;
            if (i4 < objArr.length) {
                objArr[i4] = bVar;
                fVar.f121b = i4 + 1;
            }
        }
        this.f108b = null;
    }

    public final void p() {
        b bVar = this.f108b;
        boolean z2 = false;
        if (bVar != null) {
            bVar.f86a = null;
            a aVar = bVar.f88c;
            aVar.f83h = -1;
            aVar.f84i = -1;
            aVar.f85j = false;
            aVar.f76a = 0;
            bVar.f87b = 0.0f;
            bVar.f89d = false;
        } else {
            this.f108b = k();
        }
        for (int i2 = 1; i2 < this.f113g; i2++) {
            g gVar = ((g[]) this.f116j.f94e)[i2];
            if (gVar.f126e == 4) {
                this.f108b.f88c.c(gVar, 1.0f);
            }
        }
        b bVar2 = this.f108b;
        bVar2.f88c.f(bVar2, this.f111e);
        a aVar2 = bVar2.f88c;
        int i3 = aVar2.f83h;
        int i4 = 0;
        while (true) {
            if (i3 == -1 || i4 >= aVar2.f76a) {
                break;
            } else if (aVar2.f82g[i3] > 0.0f) {
                z2 = true;
                break;
            } else {
                i3 = aVar2.f81f[i3];
                i4++;
            }
        }
        if (!z2) {
            h();
            return;
        }
        try {
            m(bVar2);
            q(bVar2);
            h();
        } catch (Exception e2) {
            h();
            throw e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(b.b r17) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.e.q(b.b):void");
    }

    public final void r() {
        c cVar;
        int i2 = 0;
        while (true) {
            cVar = this.f116j;
            g[] gVarArr = (g[]) cVar.f94e;
            if (i2 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i2];
            if (gVar != null) {
                gVar.b();
            }
            i2++;
        }
        f fVar = (f) cVar.f92c;
        int i3 = this.f118l;
        fVar.getClass();
        for (int i4 = 0; i4 < i3; i4++) {
            g gVar2 = this.f117k[i4];
            int i5 = fVar.f121b;
            Object[] objArr = fVar.f120a;
            if (i5 < objArr.length) {
                objArr[i5] = gVar2;
                fVar.f121b = i5 + 1;
            }
        }
        this.f118l = 0;
        Arrays.fill((g[]) cVar.f94e, (Object) null);
        this.f107a = 0;
        b bVar = this.f108b;
        if (bVar != null) {
            f fVar2 = (f) cVar.f91b;
            int i6 = fVar2.f121b;
            Object[] objArr2 = fVar2.f120a;
            if (i6 < objArr2.length) {
                objArr2[i6] = bVar;
                fVar2.f121b = i6 + 1;
            }
        }
        this.f108b = null;
        this.f113g = 1;
        for (int i7 = 0; i7 < this.f114h; i7++) {
            this.f111e[i7].getClass();
        }
        int i8 = 0;
        while (true) {
            b[] bVarArr = this.f111e;
            if (i8 < bVarArr.length) {
                b bVar2 = bVarArr[i8];
                if (bVar2 != null) {
                    f fVar3 = (f) cVar.f91b;
                    int i9 = fVar3.f121b;
                    Object[] objArr3 = fVar3.f120a;
                    if (i9 < objArr3.length) {
                        objArr3[i9] = bVar2;
                        fVar3.f121b = i9 + 1;
                    }
                }
                bVarArr[i8] = null;
                i8++;
            } else {
                this.f114h = 0;
                return;
            }
        }
    }
}
