package c;

import c.b;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class e extends c {
    public float M = -1.0f;
    public int N = -1;
    public int O = -1;
    public b P = this.f255e;
    public int Q = 0;

    public e() {
        this.f262l.clear();
        this.f262l.add(this.P);
    }

    @Override // c.c
    public final void a(b.e eVar) {
        d dVar = (d) this.f263m;
        if (dVar == null) {
            return;
        }
        b c2 = dVar.c(b.a.f242a);
        b c3 = dVar.c(b.a.f244c);
        if (this.Q == 0) {
            c2 = dVar.c(b.a.f243b);
            c3 = dVar.c(b.a.f245d);
        }
        if (this.N != -1) {
            eVar.c(b.d.k(eVar, eVar.j(this.P), eVar.j(c2), this.N, false));
        } else if (this.O != -1) {
            eVar.c(b.d.k(eVar, eVar.j(this.P), eVar.j(c3), -this.O, false));
        } else if (this.M != -1.0f) {
            b.g j2 = eVar.j(this.P);
            b.g j3 = eVar.j(c2);
            b.g j4 = eVar.j(c3);
            float f2 = this.M;
            b.b k2 = eVar.k();
            b.a aVar = k2.f88c;
            aVar.c(j2, -1.0f);
            aVar.c(j3, 1.0f - f2);
            aVar.c(j4, f2);
            eVar.c(k2);
        }
    }

    @Override // c.c
    public final b c(b.a aVar) {
        int ordinal = aVar.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        return null;
                    }
                }
            }
            if (this.Q == 0) {
                return this.P;
            }
            return null;
        }
        if (this.Q == 1) {
            return this.P;
        }
        return null;
    }

    @Override // c.c
    public final void r(b.e eVar) {
        if (this.f263m == null) {
            return;
        }
        b bVar = this.P;
        eVar.getClass();
        int n2 = b.e.n(bVar);
        if (this.Q == 1) {
            this.f268r = n2;
            this.f269s = 0;
            j(this.f263m.d());
            p(0);
            return;
        }
        this.f268r = 0;
        this.f269s = n2;
        p(this.f263m.e());
        j(0);
    }

    public final void s(int i2) {
        if (this.Q == i2) {
            return;
        }
        this.Q = i2;
        ArrayList<b> arrayList = this.f262l;
        arrayList.clear();
        if (this.Q == 1) {
            this.P = this.f254d;
        } else {
            this.P = this.f255e;
        }
        arrayList.add(this.P);
    }
}
