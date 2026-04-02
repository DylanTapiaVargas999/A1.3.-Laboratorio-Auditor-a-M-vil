package i0;

import c0.i;
import g0.h;
/* loaded from: classes.dex */
public final class f implements g0.d {
    public static int d(int[] iArr, c0.b bVar) {
        boolean z2;
        String str;
        boolean z3;
        int length = iArr.length;
        int i2 = 7;
        boolean z4 = false;
        boolean z5 = true;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                c0.d dVar = bVar.get(iArr[i3]);
                if (dVar.f()) {
                    i2 = (i2 & 32) | 16;
                    break;
                }
                byte d2 = dVar.d();
                byte b2 = dVar.f312f;
                if (d2 != 6) {
                    i2 &= -5;
                }
                if (d2 != 6 && d2 != 20) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    i2 |= 32;
                } else if (!b.d.G(d2) && d2 != 2 && b2 != 30) {
                    if (d2 == 27) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i2 |= 256;
                    } else {
                        i2 &= -3;
                    }
                } else if (z5 && (b2 == 29 || b2 == 30)) {
                    if (b2 == 30) {
                        i2 |= 256;
                    }
                    if (dVar.f307a.lastIndexOf(46) < str.length() - 5) {
                        z5 = false;
                    }
                }
                i3++;
            } else {
                z4 = z5;
                break;
            }
        }
        if (z4) {
            return i2 | 512;
        }
        return i2;
    }

    @Override // g0.d
    public final boolean a(g0.g gVar, h hVar, byte b2, int[] iArr, i iVar, boolean z2) {
        h hVar2;
        Object[] objArr;
        byte b3 = b2;
        if (!hVar.j()) {
            return false;
        }
        try {
            int d2 = d(iArr, iVar);
            if (hVar.l()) {
                hVar2 = hVar;
                objArr = 2;
            } else {
                hVar2 = hVar;
                objArr = 1;
            }
            boolean i2 = s0.b.i(hVar2.f923c);
            if (iArr.length == 1 && b.d.K(d2, 1) && (!z2 || s0.b.l(4096))) {
                if (b.d.K(d2, 32)) {
                    gVar.a(12);
                }
                if (!b.d.K(d2, 2) || b.d.K(d2, 256)) {
                    gVar.a(3);
                    if (b.d.K(d2, 256)) {
                        gVar.a(0);
                    }
                    if (b.d.K(d2, 32)) {
                        gVar.a(18);
                    }
                }
            }
            if (b.d.K(d2, 2) && (iArr.length > 1 || !z2 || (s0.b.l(2048) && !b.d.K(d2, 32)))) {
                if (iArr.length == 1) {
                    gVar.a(!b.d.K(d2, 256) ? 1 : 0);
                }
                gVar.a(5);
                if (!hVar.l()) {
                    gVar.a(11);
                }
            }
            gVar.a(8);
            if (z2) {
                if (iArr.length == 1 && b.d.K(d2, 1)) {
                    gVar.a(22);
                }
                gVar.a(24);
                if (b3 != 1 && (!i2 || b3 != 3)) {
                    for (int i3 : iArr) {
                        byte d3 = w0.f.d(iVar.get(i3).f320k, false);
                        if (d3 != 1 && (!i2 || d3 != 3)) {
                            b3 = 4;
                            break;
                        }
                    }
                    b3 = 1;
                }
                if (b3 == 1 || (i2 && b3 == 3)) {
                    gVar.a(25);
                    gVar.a(23);
                    if (iArr.length == 1) {
                        gVar.a(27);
                    }
                }
                if (iArr.length > 1 || !b.d.K(d2, 1)) {
                    gVar.a(22);
                }
                if (b.d.K(d2, 1) && objArr == 1) {
                    gVar.a(20);
                }
            }
            return true;
        } catch (IndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // g0.d
    public final boolean b(g0.g gVar, h hVar, byte b2, int[] iArr, c0.b bVar) {
        boolean z2;
        if (!hVar.j()) {
            return false;
        }
        try {
            int d2 = d(iArr, bVar);
            if (hVar.l()) {
                z2 = true;
            } else {
                z2 = true;
            }
            boolean i2 = s0.b.i(hVar.f923c);
            if (iArr.length == 1) {
                if ((b.d.K(d2, 2) && !b.d.L(d2, 288) && s0.b.l(2048)) || (b.d.L(d2, 288) && s0.b.l(4096))) {
                    boolean L = b.d.L(d2, 288);
                    if (L) {
                        gVar.a(1);
                    } else if (z2) {
                        gVar.a(11);
                    }
                    if (b2 == 1 || (i2 && b2 == 3)) {
                        if (b2 == 1) {
                            if (!L) {
                                gVar.a(6);
                            }
                            gVar.a(7);
                        }
                        gVar.a(5);
                    }
                }
                if (!b.d.L(d2, 18)) {
                    gVar.a(18);
                }
                if ((b.d.K(d2, 16) || (s0.b.l(4096) && !b.d.L(d2, 2))) && (b2 == 1 || s0.b.f1880a != null)) {
                    gVar.b(9, "*.zip");
                    gVar.b(10, "*.7z");
                }
            }
            gVar.a(8);
            if (!b.d.K(d2, 16)) {
                gVar.a(22);
            }
            gVar.a(24);
            if (b2 != 1 && (!i2 || b2 != 3)) {
                if (b2 == 2 && iArr.length == 1) {
                    gVar.a(23);
                    gVar.a(27);
                }
            } else {
                gVar.a(25);
                gVar.a(23);
                if (iArr.length == 1) {
                    gVar.a(27);
                }
            }
            if (b.d.K(d2, 16)) {
                gVar.a(22);
            }
            if (b2 != 1 && i2 && b.d.K(g0.e.c(hVar), 8)) {
                gVar.a(98);
            }
            if (b.d.K(d2, 1) && z2) {
                gVar.a(20);
            }
            if (iArr.length == 1 && b.d.K(d2, 16)) {
                gVar.a(70);
            }
            return true;
        } catch (IndexOutOfBoundsException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ec, code lost:
        if (r10 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fd, code lost:
        if (r10.equals(r7.f1087b) != false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0105  */
    @Override // g0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(g0.g r18, g0.h r19, byte r20, int[] r21, c0.b r22) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.f.c(g0.g, g0.h, byte, int[], c0.b):boolean");
    }
}
