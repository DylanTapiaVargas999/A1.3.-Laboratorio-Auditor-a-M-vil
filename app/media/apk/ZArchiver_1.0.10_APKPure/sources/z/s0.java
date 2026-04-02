package z;

import d0.b;
import g0.e;
import ru.zdevs.zarchiver.archiver.C2JBridge;
import v0.a;
/* loaded from: classes.dex */
public final class s0 extends v0.c implements e.c {

    /* renamed from: e  reason: collision with root package name */
    public final ru.zdevs.zarchiver.b f2259e;

    /* renamed from: f  reason: collision with root package name */
    public c0.i f2260f = null;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f2261g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f2262h;

    public s0(ru.zdevs.zarchiver.b bVar, boolean z2, boolean z3) {
        this.f2259e = bVar;
        this.f2262h = z3;
        this.f2261g = z2;
    }

    @Override // g0.e.c
    public final void b(int i2) {
    }

    @Override // g0.e.c
    public final void d(e.b bVar, g0.h hVar, String str, String str2) {
        byte b2;
        if (bVar.f903a) {
            b2 = -1;
        } else {
            b2 = 4;
        }
        this.f2260f.i(new c0.f(hVar, str, str2, b2, bVar.f905c, bVar.f904b));
    }

    @Override // v0.c
    public final void e() {
        ru.zdevs.zarchiver.b bVar = this.f2259e;
        if (bVar.g(4)) {
            String str = bVar.f1500c.f923c;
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

    @Override // v0.c
    public final a.b f() {
        boolean z2;
        c0.i iVar;
        int i2;
        Thread currentThread = Thread.currentThread();
        int priority = currentThread.getPriority();
        currentThread.setPriority(10);
        ru.zdevs.zarchiver.b bVar = this.f2259e;
        boolean z3 = true;
        if (bVar.f1515r.f289a > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c0.i iVar2 = null;
        if (!this.f2261g) {
            if (!this.f2262h) {
                currentThread.setPriority(priority);
                return null;
            }
            synchronized (bVar.f1498a) {
                this.f2260f = new c0.i(this.f2259e.f1515r);
            }
        } else if (bVar.g(4)) {
            e0.a.m().a();
            try {
                d0.b.d(this.f2259e.f1500c);
            } catch (b.C0008b unused) {
            }
        } else {
            synchronized (this.f2259e.f1498a) {
                iVar = new c0.i(this.f2259e.f1515r);
            }
            g0.h hVar = this.f2259e.f1500c;
            g0.b[] b2 = g0.e.b();
            int length = b2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                g0.b bVar2 = b2[i3];
                if (bVar2.j(hVar)) {
                    iVar2 = bVar2.c(iVar);
                    break;
                } else if (isCancelled()) {
                    break;
                } else {
                    i3++;
                }
            }
            this.f2260f = iVar2;
        }
        if (this.f2260f == null) {
            try {
                this.f2260f = new c0.i(0);
                ru.zdevs.zarchiver.b bVar3 = this.f2259e;
                g0.h hVar2 = bVar3.f1500c;
                String str = bVar3.f1512o;
                int[] a2 = g0.e.a(bVar3.f1513p);
                String[] strArr = this.f2259e.f1513p;
                if (strArr != null) {
                    for (String str2 : strArr) {
                        if ("[SF]".equals(str2)) {
                            i2 = 1;
                            break;
                        }
                    }
                }
                i2 = 0;
                g0.e.h(hVar2, str, a2, i2, this, this);
            } catch (Exception unused2) {
            }
        }
        if (this.f2262h) {
            g0.e.i(this.f2259e.f1505h, this.f2260f);
        }
        synchronized (this.f2259e.f1498a) {
            this.f2259e.f1515r = this.f2260f;
        }
        currentThread.setPriority(priority);
        return new v(this.f2259e, (z2 && this.f2260f.f289a == 0) ? false : false);
    }

    @Override // v0.c
    public final int i() {
        return this.f2259e.f1499b;
    }

    @Override // v0.c
    public final int j() {
        return 2;
    }
}
