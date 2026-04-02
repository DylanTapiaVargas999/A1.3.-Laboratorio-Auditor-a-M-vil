package c;

import c.a;
import c.b;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class c {
    public float A;
    public float B;
    public int C;
    public int D;
    public Object E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public boolean J;
    public float K;
    public float L;

    /* renamed from: a  reason: collision with root package name */
    public final a f251a = new a(this);

    /* renamed from: b  reason: collision with root package name */
    public int f252b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f253c = -1;

    /* renamed from: d  reason: collision with root package name */
    public final b f254d;

    /* renamed from: e  reason: collision with root package name */
    public final b f255e;

    /* renamed from: f  reason: collision with root package name */
    public final b f256f;

    /* renamed from: g  reason: collision with root package name */
    public final b f257g;

    /* renamed from: h  reason: collision with root package name */
    public final b f258h;

    /* renamed from: i  reason: collision with root package name */
    public final b f259i;

    /* renamed from: j  reason: collision with root package name */
    public final b f260j;

    /* renamed from: k  reason: collision with root package name */
    public final b f261k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList<b> f262l;

    /* renamed from: m  reason: collision with root package name */
    public c f263m;

    /* renamed from: n  reason: collision with root package name */
    public int f264n;

    /* renamed from: o  reason: collision with root package name */
    public int f265o;

    /* renamed from: p  reason: collision with root package name */
    public float f266p;

    /* renamed from: q  reason: collision with root package name */
    public int f267q;

    /* renamed from: r  reason: collision with root package name */
    public int f268r;

    /* renamed from: s  reason: collision with root package name */
    public int f269s;

    /* renamed from: t  reason: collision with root package name */
    public int f270t;

    /* renamed from: u  reason: collision with root package name */
    public int f271u;

    /* renamed from: v  reason: collision with root package name */
    public int f272v;

    /* renamed from: w  reason: collision with root package name */
    public int f273w;

    /* renamed from: x  reason: collision with root package name */
    public int f274x;

    /* renamed from: y  reason: collision with root package name */
    public int f275y;

    /* renamed from: z  reason: collision with root package name */
    public int f276z;

    public c() {
        b bVar = new b(this, b.a.f242a);
        this.f254d = bVar;
        b bVar2 = new b(this, b.a.f243b);
        this.f255e = bVar2;
        b bVar3 = new b(this, b.a.f244c);
        this.f256f = bVar3;
        b bVar4 = new b(this, b.a.f245d);
        this.f257g = bVar4;
        b bVar5 = new b(this, b.a.f246e);
        this.f258h = bVar5;
        b bVar6 = new b(this, b.a.f248g);
        this.f259i = bVar6;
        b bVar7 = new b(this, b.a.f249h);
        this.f260j = bVar7;
        this.f261k = new b(this, b.a.f247f);
        ArrayList<b> arrayList = new ArrayList<>();
        this.f262l = arrayList;
        this.f263m = null;
        this.f264n = 0;
        this.f265o = 0;
        this.f266p = 0.0f;
        this.f267q = -1;
        this.f268r = 0;
        this.f269s = 0;
        this.f270t = 0;
        this.f271u = 0;
        this.f272v = 0;
        this.f273w = 0;
        this.f274x = 0;
        this.f275y = 0;
        this.f276z = 0;
        this.A = 0.5f;
        this.B = 0.5f;
        this.C = 1;
        this.D = 1;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.K = 0.0f;
        this.L = 0.0f;
        arrayList.add(bVar);
        arrayList.add(bVar2);
        arrayList.add(bVar3);
        arrayList.add(bVar4);
        arrayList.add(bVar6);
        arrayList.add(bVar7);
        arrayList.add(bVar5);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0238 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(b.e r38) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.c.a(b.e):void");
    }

    public final void b(b.e eVar, boolean z2, boolean z3, b bVar, b bVar2, int i2, int i3, int i4, float f2, boolean z4, boolean z5) {
        b.g j2 = eVar.j(bVar);
        b.g j3 = eVar.j(bVar2);
        b.g j4 = eVar.j(bVar.f235c);
        b.g j5 = eVar.j(bVar2.f235c);
        int b2 = bVar.b();
        int b3 = bVar2.b();
        int i5 = this.F == 8 ? 0 : i4;
        if (j4 == null && j5 == null) {
            b.b k2 = eVar.k();
            k2.c(j2, i2);
            eVar.c(k2);
            if (z4) {
                return;
            }
            if (z2) {
                eVar.c(b.d.k(eVar, j3, j2, 0, true));
            } else if (z3) {
                eVar.c(b.d.k(eVar, j3, j2, i5, false));
            } else {
                b.b k3 = eVar.k();
                k3.c(j3, i3);
                eVar.c(k3);
            }
        } else if (j4 != null && j5 == null) {
            b.b k4 = eVar.k();
            k4.d(j2, j4, b2);
            eVar.c(k4);
            if (z2) {
                eVar.c(b.d.k(eVar, j3, j2, 0, true));
            } else if (z4) {
            } else {
                if (z3) {
                    b.b k5 = eVar.k();
                    k5.d(j3, j2, i5);
                    eVar.c(k5);
                    return;
                }
                b.b k6 = eVar.k();
                k6.c(j3, i3);
                eVar.c(k6);
            }
        } else if (j4 == null && j5 != null) {
            b.b k7 = eVar.k();
            k7.d(j3, j5, b3 * (-1));
            eVar.c(k7);
            if (z2) {
                eVar.c(b.d.k(eVar, j3, j2, 0, true));
            } else if (z4) {
            } else {
                if (z3) {
                    b.b k8 = eVar.k();
                    k8.d(j3, j2, i5);
                    eVar.c(k8);
                    return;
                }
                b.b k9 = eVar.k();
                k9.c(j2, i2);
                eVar.c(k9);
            }
        } else if (!z3) {
            if (!z4) {
                if (z5) {
                    return;
                }
                b.b k10 = eVar.k();
                k10.d(j2, j4, b2);
                eVar.c(k10);
                b.b k11 = eVar.k();
                k11.d(j3, j5, b3 * (-1));
                eVar.c(k11);
                return;
            }
            b.g l2 = eVar.l();
            b.b k12 = eVar.k();
            k12.e(j2, j4, l2, b2);
            b.a aVar = k12.f88c;
            aVar.c(eVar.i(), (int) (aVar.b(l2) * (-1.0f)));
            eVar.c(k12);
            b.g l3 = eVar.l();
            b.b k13 = eVar.k();
            k13.f(j3, j5, l3, b3 * (-1));
            b.a aVar2 = k13.f88c;
            aVar2.c(eVar.i(), (int) (aVar2.b(l3) * (-1.0f)));
            eVar.c(k13);
            eVar.c(b.d.j(eVar, j2, j4, b2, f2, j5, j3, b3, true));
        } else {
            if (z2) {
                eVar.c(b.d.k(eVar, j3, j2, 0, true));
            } else {
                b.b k14 = eVar.k();
                k14.d(j3, j2, i5);
                eVar.c(k14);
            }
            int i6 = bVar.f238f;
            if (i6 != bVar2.f238f) {
                if (i6 == 2) {
                    b.b k15 = eVar.k();
                    k15.d(j2, j4, b2);
                    eVar.c(k15);
                    b.g l4 = eVar.l();
                    b.b k16 = eVar.k();
                    k16.f(j3, j5, l4, b3 * (-1));
                    eVar.c(k16);
                    return;
                }
                b.g l5 = eVar.l();
                b.b k17 = eVar.k();
                k17.e(j2, j4, l5, b2);
                eVar.c(k17);
                b.b k18 = eVar.k();
                k18.d(j3, j5, b3 * (-1));
                eVar.c(k18);
            } else if (j4 == j5) {
                eVar.c(b.d.j(eVar, j2, j4, 0, 0.5f, j5, j3, 0, true));
            } else if (z5) {
            } else {
                boolean z6 = bVar.f239g != 2;
                b.g l6 = eVar.l();
                b.b k19 = eVar.k();
                k19.e(j2, j4, l6, b2);
                if (z6) {
                    b.a aVar3 = k19.f88c;
                    aVar3.c(eVar.i(), (int) (aVar3.b(l6) * (-1.0f)));
                }
                eVar.c(k19);
                boolean z7 = bVar2.f239g != 2;
                b.g l7 = eVar.l();
                b.b k20 = eVar.k();
                k20.f(j3, j5, l7, b3 * (-1));
                if (z7) {
                    b.a aVar4 = k20.f88c;
                    aVar4.c(eVar.i(), (int) (aVar4.b(l7) * (-1.0f)));
                }
                eVar.c(k20);
                eVar.c(b.d.j(eVar, j2, j4, b2, f2, j5, j3, b3, false));
            }
        }
    }

    public b c(b.a aVar) {
        switch (aVar.ordinal()) {
            case 1:
                return this.f254d;
            case 2:
                return this.f255e;
            case 3:
                return this.f256f;
            case 4:
                return this.f257g;
            case 5:
                return this.f258h;
            case 6:
                return this.f261k;
            case 7:
                return this.f259i;
            case 8:
                return this.f260j;
            default:
                return null;
        }
    }

    public final int d() {
        if (this.F == 8) {
            return 0;
        }
        return this.f265o;
    }

    public final int e() {
        if (this.F == 8) {
            return 0;
        }
        return this.f264n;
    }

    public final void f(b.a aVar, c cVar, b.a aVar2, int i2, int i3) {
        c(aVar).a(cVar.c(aVar2), i2, i3, 2, 0, true);
    }

    public void g() {
        this.f254d.c();
        this.f255e.c();
        this.f256f.c();
        this.f257g.c();
        this.f258h.c();
        this.f259i.c();
        this.f260j.c();
        this.f261k.c();
        this.f263m = null;
        this.f264n = 0;
        this.f265o = 0;
        this.f266p = 0.0f;
        this.f267q = -1;
        this.f268r = 0;
        this.f269s = 0;
        this.f270t = 0;
        this.f271u = 0;
        this.f272v = 0;
        this.f273w = 0;
        this.f274x = 0;
        this.f275y = 0;
        this.f276z = 0;
        this.A = 0.5f;
        this.B = 0.5f;
        this.C = 1;
        this.D = 1;
        this.E = null;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = false;
        this.J = false;
        this.K = 0.0f;
        this.L = 0.0f;
        this.f252b = -1;
        this.f253c = -1;
    }

    public void h(b.c cVar) {
        this.f254d.d();
        this.f255e.d();
        this.f256f.d();
        this.f257g.d();
        this.f258h.d();
        this.f261k.d();
        this.f259i.d();
        this.f260j.d();
    }

    public final void i(int i2, int i3, int i4, int i5) {
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        if (this.C == 1 && i6 < e()) {
            i6 = e();
        }
        if (this.D == 1 && i7 < d()) {
            i7 = d();
        }
        this.f268r = i2;
        this.f269s = i3;
        this.f264n = i6;
        if (i6 < 0) {
            this.f264n = 0;
        }
        this.f265o = i7;
        if (i7 < 0) {
            this.f265o = 0;
        }
    }

    public final void j(int i2) {
        this.f265o = i2;
        if (i2 < 0) {
            this.f265o = 0;
        }
    }

    public final void k(int i2, int i3) {
        this.f268r = i2;
        int i4 = i3 - i2;
        this.f264n = i4;
        if (i4 < 0) {
            this.f264n = 0;
        }
    }

    public final void l(int i2) {
        this.C = i2;
        if (i2 == 2) {
            p(0);
        }
    }

    public void m(int i2, int i3) {
        this.f274x = i2;
        this.f275y = i3;
    }

    public final void n(int i2, int i3) {
        this.f269s = i2;
        int i4 = i3 - i2;
        this.f265o = i4;
        if (i4 < 0) {
            this.f265o = 0;
        }
    }

    public final void o(int i2) {
        this.D = i2;
        if (i2 == 2) {
            j(0);
        }
    }

    public final void p(int i2) {
        this.f264n = i2;
        if (i2 < 0) {
            this.f264n = 0;
        }
    }

    public void q() {
        c cVar;
        int i2;
        int i3;
        int i4 = this.f268r;
        int i5 = this.f269s;
        int i6 = this.f264n + i4;
        int i7 = this.f265o + i5;
        if (a.f222g) {
            a aVar = this.f251a;
            a.C0003a c0003a = aVar.f226d;
            c0003a.f229a = i4;
            c0003a.f231c = i5;
            c0003a.f230b = i6;
            c0003a.f232d = i7;
            boolean z2 = aVar.f228f;
            a.C0003a c0003a2 = aVar.f225c;
            if (!z2 && (i4 != (i2 = (cVar = aVar.f223a).f270t) || i5 != (i3 = cVar.f271u) || i6 != cVar.f272v + i2 || i7 != i3 + cVar.f273w)) {
                int i8 = cVar.f271u;
                c0003a2.f229a = i2;
                c0003a2.f231c = i8;
                c0003a2.f230b = cVar.f272v + i2;
                c0003a2.f232d = cVar.f273w + i8;
                aVar.f227e = System.currentTimeMillis();
                aVar.f228f = true;
            }
            if (aVar.f228f) {
                a.C0003a c0003a3 = aVar.f224b;
                c0003a3.f229a = i4;
                c0003a3.f231c = i5;
                c0003a3.f230b = i6;
                c0003a3.f232d = i7;
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = aVar.f227e;
                if (currentTimeMillis <= 350 + j2 && currentTimeMillis >= j2) {
                    float f2 = ((float) (currentTimeMillis - j2)) / 350.0f;
                    c0003a.f229a = a.a(f2, c0003a2.f229a, c0003a3.f229a);
                    c0003a.f230b = a.a(f2, c0003a2.f230b, c0003a3.f230b);
                    c0003a.f231c = a.a(f2, c0003a2.f231c, c0003a3.f231c);
                    c0003a.f232d = a.a(f2, c0003a2.f232d, c0003a3.f232d);
                } else {
                    c0003a.f229a = c0003a3.f229a;
                    c0003a.f231c = c0003a3.f231c;
                    c0003a.f230b = c0003a3.f230b;
                    c0003a.f232d = c0003a3.f232d;
                    aVar.f228f = false;
                }
            }
            a.C0003a c0003a4 = aVar.f226d;
            int i9 = c0003a4.f229a;
            int i10 = c0003a4.f231c;
            int i11 = c0003a4.f230b;
            i7 = c0003a4.f232d;
            i4 = i9;
            i5 = i10;
            i6 = i11;
        }
        this.f270t = i4;
        this.f271u = i5;
        this.f272v = i6 - i4;
        this.f273w = i7 - i5;
    }

    public void r(b.e eVar) {
        eVar.getClass();
        i(b.e.n(this.f254d), b.e.n(this.f255e), b.e.n(this.f256f), b.e.n(this.f257g));
    }

    public final String toString() {
        return "(" + this.f268r + ", " + this.f269s + ") - (" + this.f264n + " x " + this.f265o + ") wrap: (0 x 0)";
    }
}
