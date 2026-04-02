package z;

import android.graphics.Point;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.archiver.C2JBridge;
/* loaded from: classes.dex */
public final class h0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final n f2191e;

    /* renamed from: f  reason: collision with root package name */
    public final ru.zdevs.zarchiver.b f2192f;

    /* renamed from: g  reason: collision with root package name */
    public int f2193g;

    /* renamed from: h  reason: collision with root package name */
    public final Point f2194h;

    /* renamed from: i  reason: collision with root package name */
    public final String f2195i;

    /* renamed from: j  reason: collision with root package name */
    public final c0.b f2196j;

    public h0(ru.zdevs.zarchiver.b bVar, g0.h hVar, boolean z2, String str, int i2, int i3, Point point, c0.b bVar2) {
        this.f2191e = new n(bVar.f1499b, hVar, z2, i2);
        this.f2192f = bVar;
        this.f2193g = i3;
        this.f2195i = str;
        this.f2194h = point;
        this.f2196j = bVar2;
    }

    @Override // v0.c
    public final void e() {
        n nVar = this.f2191e;
        if (nVar.f2219b.g()) {
            String str = nVar.f2219b.f923c;
            e0.d dVar = C2JBridge.f1462e;
            if (dVar != null && (str == null || dVar.m(str))) {
                if (C2JBridge.f1460c) {
                    C2JBridge.cSetStatus(0, 15);
                }
                C2JBridge.f1462e = null;
            }
        }
        super.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    @Override // v0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v0.a.b f() {
        /*
            Method dump skipped, instructions count: 1499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.h0.f():v0.a$b");
    }

    @Override // v0.c
    public final int i() {
        return this.f2191e.f2218a;
    }

    @Override // v0.c
    public final int j() {
        return 1;
    }

    @Override // v0.c
    public final void k() {
        n nVar;
        v0.a aVar = this.f2013a;
        if (aVar != null && (nVar = this.f2191e) != null) {
            aVar.b(nVar, false);
        }
    }

    public final int m() {
        Point point = this.f2194h;
        if (point == null) {
            return 10;
        }
        if (this.f2192f.f1504g == R.layout.item_file_grid) {
            int i2 = ((int) (s0.b.f1890k * 1.6f)) + 10;
            return (point.x / i2) * (point.y / ((s0.b.f1891l * 3) + i2));
        }
        return point.y / s0.b.f1890k;
    }
}
