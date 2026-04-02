package h0;

import android.os.Build;
import c0.i;
import g0.d;
import g0.g;
import g0.h;
/* loaded from: classes.dex */
public final class c implements d {
    public static boolean d(c0.b bVar, h hVar, int[] iArr) {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        long j2 = 0;
        for (int i2 : iArr) {
            if (bVar.get(i2).f()) {
                return false;
            }
            j2 = Math.max(j2, bVar.get(i2).f310d);
        }
        return d0.b.h(hVar, j2);
    }

    @Override // g0.d
    public final boolean a(g gVar, h hVar, byte b2, int[] iArr, i iVar, boolean z2) {
        boolean z3 = false;
        if (!hVar.g() || iArr.length == 0) {
            return false;
        }
        String str = hVar.f923c;
        if (iArr.length == 1 && (!z2 || s0.b.l(4096))) {
            byte d2 = iVar.get(iArr[0]).d();
            if (d2 == 6 || d2 == 20) {
                z3 = true;
            }
            if (z3) {
                gVar.a(12);
            } else {
                gVar.a(3);
            }
        }
        gVar.a(5);
        if (z2) {
            gVar.a(22);
            if (b.d.N(1, str)) {
                gVar.a(56);
                if (iArr.length == 1) {
                    gVar.a(57);
                }
            }
            gVar.a(24);
            if (d(iVar, hVar, iArr)) {
                gVar.a(20);
            }
        }
        return true;
    }

    @Override // g0.d
    public final boolean b(g gVar, h hVar, byte b2, int[] iArr, c0.b bVar) {
        if (!hVar.g()) {
            return false;
        }
        String str = hVar.f923c;
        if (s0.b.l(4096)) {
            gVar.a(5);
        }
        gVar.a(22);
        gVar.a(24);
        if (iArr.length == 1 && b.d.N(4, str)) {
            gVar.a(57);
        }
        if (b.d.N(1, str)) {
            gVar.a(56);
        }
        if (d(bVar, hVar, iArr)) {
            gVar.a(20);
        }
        return true;
    }

    @Override // g0.d
    public final boolean c(g gVar, h hVar, byte b2, int[] iArr, c0.b bVar) {
        boolean z2 = false;
        if (!hVar.g()) {
            return false;
        }
        if (iArr.length == 1) {
            byte d2 = bVar.get(iArr[0]).d();
            if (d2 == 6 || d2 == 20) {
                z2 = true;
            }
            if (z2) {
                gVar.a(12);
            } else {
                gVar.a(3);
            }
        }
        gVar.a(5);
        return true;
    }
}
