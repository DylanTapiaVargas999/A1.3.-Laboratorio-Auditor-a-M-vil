package c;

import c.f;
import java.util.ArrayList;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class d extends g {
    public f O;
    public final b.e N = new b.e();
    public int P = 0;
    public int Q = 0;
    public c[] R = new c[4];
    public c[] S = new c[4];
    public c[] T = new c[4];
    public boolean U = true;

    @Override // c.g, c.c
    public final void g() {
        this.N.r();
        super.g();
    }

    @Override // c.g
    public final void s() {
        int i2 = this.f268r;
        int i3 = this.f269s;
        c cVar = this.f263m;
        b.e eVar = this.N;
        if (cVar != null) {
            if (this.O == null) {
                this.O = new f(this);
            }
            f fVar = this.O;
            fVar.getClass();
            fVar.f277a = this.f268r;
            fVar.f278b = this.f269s;
            fVar.f279c = e();
            fVar.f280d = d();
            ArrayList<f.a> arrayList = fVar.f281e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                f.a aVar = arrayList.get(i4);
                b c2 = c(aVar.f282a.f234b);
                aVar.f282a = c2;
                if (c2 != null) {
                    aVar.f283b = c2.f235c;
                    aVar.f284c = c2.b();
                    b bVar = aVar.f282a;
                    aVar.f285d = bVar.f238f;
                    aVar.f286e = bVar.f240h;
                } else {
                    aVar.f283b = null;
                    aVar.f284c = 0;
                    aVar.f285d = 2;
                    aVar.f286e = 0;
                }
            }
            this.f268r = 0;
            this.f269s = 0;
            c cVar2 = this.f263m;
            if (cVar2 != null && (cVar2 instanceof d)) {
                d dVar = (d) cVar2;
            }
            ArrayList<b> arrayList2 = this.f262l;
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                arrayList2.get(i5).c();
            }
            h(eVar.f116j);
        } else {
            this.f268r = 0;
            this.f269s = 0;
        }
        this.P = 0;
        this.Q = 0;
        ArrayList<c> arrayList3 = this.M;
        int size3 = arrayList3.size();
        for (int i6 = 0; i6 < size3; i6++) {
            c cVar3 = arrayList3.get(i6);
            if (cVar3 instanceof g) {
                ((g) cVar3).s();
            }
        }
        boolean z2 = true;
        try {
            eVar.r();
            z2 = u(eVar);
            if (z2) {
                eVar.p();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (z2) {
            r(eVar);
            int size4 = arrayList3.size();
            for (int i7 = 0; i7 < size4; i7++) {
                arrayList3.get(i7).r(eVar);
            }
        } else {
            r(eVar);
        }
        if (this.f263m != null) {
            int e3 = e();
            int d2 = d();
            f fVar2 = this.O;
            this.f268r = fVar2.f277a;
            this.f269s = fVar2.f278b;
            p(fVar2.f279c);
            j(fVar2.f280d);
            ArrayList<f.a> arrayList4 = fVar2.f281e;
            int size5 = arrayList4.size();
            for (int i8 = 0; i8 < size5; i8++) {
                f.a aVar2 = arrayList4.get(i8);
                c(aVar2.f282a.f234b).a(aVar2.f283b, aVar2.f284c, -1, aVar2.f285d, aVar2.f286e, false);
            }
            p(e3 + 0 + 0);
            j(d2 + 0 + 0);
        } else {
            this.f268r = i2;
            this.f269s = i3;
        }
        h(eVar.f116j);
        c cVar4 = this.f263m;
        d dVar2 = this;
        while (cVar4 != null) {
            c cVar5 = cVar4.f263m;
            if (cVar4 instanceof d) {
                dVar2 = cVar4;
            }
            cVar4 = cVar5;
        }
        if (this == dVar2) {
            q();
        }
    }

    public final void t(c cVar, int i2) {
        int i3 = 0;
        if (i2 == 0) {
            while (true) {
                b bVar = cVar.f254d;
                b bVar2 = bVar.f235c;
                if (bVar2 == null) {
                    break;
                }
                c cVar2 = bVar2.f233a;
                b bVar3 = cVar2.f256f.f235c;
                if (bVar3 == null || bVar3 != bVar || cVar2 == cVar) {
                    break;
                }
                cVar = cVar2;
            }
            while (true) {
                int i4 = this.P;
                if (i3 < i4) {
                    if (this.T[i3] != cVar) {
                        i3++;
                    } else {
                        return;
                    }
                } else {
                    int i5 = i4 + 1;
                    c[] cVarArr = this.T;
                    if (i5 >= cVarArr.length) {
                        this.T = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
                    }
                    c[] cVarArr2 = this.T;
                    int i6 = this.P;
                    cVarArr2[i6] = cVar;
                    this.P = i6 + 1;
                    return;
                }
            }
        } else if (i2 != 1) {
        } else {
            while (true) {
                b bVar4 = cVar.f255e;
                b bVar5 = bVar4.f235c;
                if (bVar5 == null) {
                    break;
                }
                c cVar3 = bVar5.f233a;
                b bVar6 = cVar3.f257g.f235c;
                if (bVar6 == null || bVar6 != bVar4 || cVar3 == cVar) {
                    break;
                }
                cVar = cVar3;
            }
            while (true) {
                int i7 = this.Q;
                if (i3 < i7) {
                    if (this.S[i3] != cVar) {
                        i3++;
                    } else {
                        return;
                    }
                } else {
                    int i8 = i7 + 1;
                    c[] cVarArr3 = this.S;
                    if (i8 >= cVarArr3.length) {
                        this.S = (c[]) Arrays.copyOf(cVarArr3, cVarArr3.length * 2);
                    }
                    c[] cVarArr4 = this.S;
                    int i9 = this.Q;
                    cVarArr4[i9] = cVar;
                    this.Q = i9 + 1;
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:412:0x084f, code lost:
        r8 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0889, code lost:
        if (r10.G != 1) goto L471;
     */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x08e7 A[LOOP:10: B:406:0x0842->B:459:0x08e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x08f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u(b.e r36) {
        /*
            Method dump skipped, instructions count: 2362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.u(b.e):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0383 A[LOOP:5: B:168:0x02d9->B:218:0x0383, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x038e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(b.e r34) {
        /*
            Method dump skipped, instructions count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.v(b.e):void");
    }

    public final int w(c cVar, int i2) {
        c cVar2;
        int i3;
        b bVar;
        c cVar3;
        b bVar2;
        boolean z2 = true;
        boolean z3 = false;
        if (i2 == 0) {
            b bVar3 = cVar.f254d.f235c;
            if (bVar3 != null && bVar3.f233a != this) {
                cVar3 = cVar;
                z2 = false;
                i3 = 0;
            } else {
                cVar3 = cVar;
                i3 = 0;
            }
            while (true) {
                bVar2 = cVar3.f256f;
                if (bVar2.f235c != null) {
                    if (cVar3.C == 3) {
                        int i4 = i3 + 1;
                        c[] cVarArr = this.R;
                        if (i4 >= cVarArr.length) {
                            this.R = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
                        }
                        this.R[i3] = cVar3;
                        i3 = i4;
                    }
                    c cVar4 = bVar2.f235c.f233a;
                    b bVar4 = cVar4.f254d.f235c;
                    if (bVar4 == null || bVar4.f233a != cVar3 || cVar4 == cVar3) {
                        break;
                    }
                    cVar3 = cVar4;
                } else {
                    break;
                }
            }
            b bVar5 = bVar2.f235c;
            if (bVar5 == null || bVar5.f233a == this) {
                z3 = z2;
            }
            cVar.I = z3;
        } else {
            b bVar6 = cVar.f255e.f235c;
            if (bVar6 != null && bVar6.f233a != this) {
                cVar2 = cVar;
                z2 = false;
                i3 = 0;
            } else {
                cVar2 = cVar;
                i3 = 0;
            }
            while (true) {
                bVar = cVar2.f257g;
                if (bVar.f235c != null) {
                    if (cVar2.D == 3) {
                        int i5 = i3 + 1;
                        c[] cVarArr2 = this.R;
                        if (i5 >= cVarArr2.length) {
                            this.R = (c[]) Arrays.copyOf(cVarArr2, cVarArr2.length * 2);
                        }
                        this.R[i3] = cVar2;
                        i3 = i5;
                    }
                    c cVar5 = bVar.f235c.f233a;
                    b bVar7 = cVar5.f255e.f235c;
                    if (bVar7 == null || bVar7.f233a != cVar2 || cVar5 == cVar2) {
                        break;
                    }
                    cVar2 = cVar5;
                } else {
                    break;
                }
            }
            b bVar8 = bVar.f235c;
            if (bVar8 == null || bVar8.f233a == this) {
                z3 = z2;
            }
            cVar.J = z3;
        }
        return i3;
    }
}
