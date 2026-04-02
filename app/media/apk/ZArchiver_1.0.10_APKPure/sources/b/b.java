package b;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c  reason: collision with root package name */
    public final a f88c;

    /* renamed from: a  reason: collision with root package name */
    public g f86a = null;

    /* renamed from: b  reason: collision with root package name */
    public float f87b = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    public boolean f89d = false;

    public b(c cVar) {
        this.f88c = new a(this, cVar);
    }

    public final void a(g gVar, g gVar2, int i2, float f2, g gVar3, g gVar4, int i3) {
        a aVar = this.f88c;
        if (gVar2 == gVar3) {
            aVar.c(gVar, 1.0f);
            aVar.c(gVar4, 1.0f);
            aVar.c(gVar2, -2.0f);
        } else if (f2 == 0.5f) {
            aVar.c(gVar, 1.0f);
            aVar.c(gVar2, -1.0f);
            aVar.c(gVar3, -1.0f);
            aVar.c(gVar4, 1.0f);
            if (i2 > 0 || i3 > 0) {
                this.f87b = (-i2) + i3;
            }
        } else {
            float f3 = 1.0f - f2;
            aVar.c(gVar, f3 * 1.0f);
            aVar.c(gVar2, f3 * (-1.0f));
            aVar.c(gVar3, (-1.0f) * f2);
            aVar.c(gVar4, 1.0f * f2);
            if (i2 > 0 || i3 > 0) {
                this.f87b = (i3 * f2) + ((-i2) * f3);
            }
        }
    }

    public final void b(float f2, float f3, float f4, g gVar, int i2, g gVar2, int i3, g gVar3, int i4, g gVar4, int i5) {
        int i6 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
        a aVar = this.f88c;
        if (i6 != 0 && f2 != f4) {
            float f5 = (f2 / f3) / (f4 / f3);
            this.f87b = (i5 * f5) + (i4 * f5) + ((-i2) - i3);
            aVar.c(gVar, 1.0f);
            aVar.c(gVar2, -1.0f);
            aVar.c(gVar4, f5);
            aVar.c(gVar3, -f5);
            return;
        }
        this.f87b = ((-i2) - i3) + i4 + i5;
        aVar.c(gVar, 1.0f);
        aVar.c(gVar2, -1.0f);
        aVar.c(gVar4, 1.0f);
        aVar.c(gVar3, -1.0f);
    }

    public final void c(g gVar, int i2) {
        a aVar = this.f88c;
        if (i2 < 0) {
            this.f87b = i2 * (-1);
            aVar.c(gVar, 1.0f);
            return;
        }
        this.f87b = i2;
        aVar.c(gVar, -1.0f);
    }

    public final void d(g gVar, g gVar2, int i2) {
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            }
            this.f87b = i2;
        }
        a aVar = this.f88c;
        if (!z2) {
            aVar.c(gVar, -1.0f);
            aVar.c(gVar2, 1.0f);
            return;
        }
        aVar.c(gVar, 1.0f);
        aVar.c(gVar2, -1.0f);
    }

    public final void e(g gVar, g gVar2, g gVar3, int i2) {
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            }
            this.f87b = i2;
        }
        a aVar = this.f88c;
        if (!z2) {
            aVar.c(gVar, -1.0f);
            aVar.c(gVar2, 1.0f);
            aVar.c(gVar3, 1.0f);
            return;
        }
        aVar.c(gVar, 1.0f);
        aVar.c(gVar2, -1.0f);
        aVar.c(gVar3, -1.0f);
    }

    public final void f(g gVar, g gVar2, g gVar3, int i2) {
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            }
            this.f87b = i2;
        }
        a aVar = this.f88c;
        if (!z2) {
            aVar.c(gVar, -1.0f);
            aVar.c(gVar2, 1.0f);
            aVar.c(gVar3, -1.0f);
            return;
        }
        aVar.c(gVar, 1.0f);
        aVar.c(gVar2, -1.0f);
        aVar.c(gVar3, 1.0f);
    }

    public final void g(g gVar) {
        g gVar2 = this.f86a;
        a aVar = this.f88c;
        if (gVar2 != null) {
            aVar.c(gVar2, -1.0f);
            this.f86a = null;
        }
        float d2 = aVar.d(gVar) * (-1.0f);
        this.f86a = gVar;
        if (d2 == 1.0f) {
            return;
        }
        this.f87b /= d2;
        int i2 = aVar.f83h;
        for (int i3 = 0; i2 != -1 && i3 < aVar.f76a; i3++) {
            float[] fArr = aVar.f82g;
            fArr[i2] = fArr[i2] / d2;
            i2 = aVar.f81f[i2];
        }
    }

    public final void h() {
        a aVar = this.f88c;
        int i2 = aVar.f83h;
        for (int i3 = 0; i2 != -1 && i3 < aVar.f76a; i3++) {
            g gVar = ((g[]) aVar.f78c.f94e)[aVar.f80e[i2]];
            int i4 = 0;
            while (true) {
                int i5 = gVar.f128g;
                if (i4 < i5) {
                    if (gVar.f127f[i4] == this) {
                        break;
                    }
                    i4++;
                } else {
                    b[] bVarArr = gVar.f127f;
                    if (i5 >= bVarArr.length) {
                        gVar.f127f = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                    }
                    b[] bVarArr2 = gVar.f127f;
                    int i6 = gVar.f128g;
                    bVarArr2[i6] = this;
                    gVar.f128g = i6 + 1;
                }
            }
            i2 = aVar.f81f[i2];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.toString():java.lang.String");
    }
}
