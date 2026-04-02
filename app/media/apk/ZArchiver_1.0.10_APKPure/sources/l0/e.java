package l0;

import c0.i;
import g0.g;
import g0.h;
import i0.f;
import ru.zdevs.zarchiver.io.SAF;
import w0.c;
/* loaded from: classes.dex */
public final class e implements g0.d {
    @Override // g0.d
    public final boolean a(g gVar, h hVar, byte b2, int[] iArr, i iVar, boolean z2) {
        if (!hVar.m()) {
            return false;
        }
        try {
            int d2 = f.d(iArr, iVar);
            if (iArr.length == 1 && b.d.K(d2, 1) && (!z2 || s0.b.l(4096))) {
                if (b.d.K(d2, 32)) {
                    gVar.a(12);
                }
                if (!b.d.K(d2, 2) || b.d.K(d2, 256) || b.d.K(d2, 32)) {
                    gVar.a(18);
                }
            }
            if (b.d.K(d2, 2) && (iArr.length > 1 || !z2 || (s0.b.l(2048) && !b.d.K(d2, 32)))) {
                if (iArr.length == 1) {
                    gVar.a(1);
                }
                gVar.a(11);
                gVar.a(5);
            }
            gVar.a(8);
            gVar.a(22);
            gVar.a(24);
            gVar.a(25);
            gVar.a(23);
            return true;
        } catch (IndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // g0.d
    public final boolean b(g gVar, h hVar, byte b2, int[] iArr, c0.b bVar) {
        String[] g2;
        c.a f2;
        if (!hVar.m()) {
            return false;
        }
        try {
            int d2 = f.d(iArr, bVar);
            if (iArr.length == 1) {
                if ((b.d.K(d2, 2) && !b.d.L(d2, 288) && s0.b.l(2048)) || (b.d.L(d2, 288) && s0.b.l(4096))) {
                    if (b.d.L(d2, 288)) {
                        gVar.a(1);
                    } else {
                        gVar.a(11);
                        gVar.a(6);
                    }
                    gVar.a(7);
                    gVar.a(5);
                }
                if (!b.d.L(d2, 18)) {
                    gVar.a(18);
                }
                if (b.d.K(d2, 16) || (s0.b.l(4096) && !b.d.L(d2, 2))) {
                    gVar.b(9, "*.zip");
                    gVar.b(10, "*.7z");
                }
                gVar.a(8);
                if (!b.d.K(d2, 16)) {
                    gVar.a(22);
                }
                gVar.a(24);
                gVar.a(25);
                gVar.a(23);
                gVar.a(27);
                if (b.d.K(d2, 16)) {
                    gVar.a(22);
                }
                if (b.d.K(d2, 16) && (g2 = SAF.g(hVar.f923c)) != null && (f2 = w0.c.f(g2[0])) != null && f2.f2056d != 4) {
                    gVar.a(70);
                }
            } else {
                gVar.a(8);
                gVar.a(22);
                gVar.a(24);
                gVar.a(25);
                gVar.a(23);
            }
            return true;
        } catch (IndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // g0.d
    public final boolean c(g gVar, h hVar, byte b2, int[] iArr, c0.b bVar) {
        if (!hVar.m()) {
            return false;
        }
        try {
            int d2 = f.d(iArr, bVar);
            if (iArr.length == 1 && b.d.K(d2, 1)) {
                if (b.d.K(d2, 32)) {
                    gVar.a(12);
                }
                if (!b.d.K(d2, 2) || b.d.K(d2, 256)) {
                    gVar.a(3);
                }
            }
            if (b.d.K(d2, 2)) {
                if (iArr.length == 1) {
                    gVar.a(!b.d.L(d2, 288) ? 1 : 0);
                }
                gVar.a(6);
                if (b.d.K(d2, 512)) {
                    gVar.a(7);
                }
                gVar.a(5);
                gVar.a(11);
            }
            if (!b.d.K(d2, 2) || b.d.K(d2, 32)) {
                gVar.b(9, "*.zip");
                gVar.b(10, "*.7z");
            }
            gVar.a(8);
            return true;
        } catch (IndexOutOfBoundsException unused) {
            return false;
        }
    }
}
