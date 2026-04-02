package z;

import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class c0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final g0.h f2167e;

    /* renamed from: f  reason: collision with root package name */
    public final c0.b f2168f;

    /* renamed from: g  reason: collision with root package name */
    public final int f2169g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicBoolean f2170h = new AtomicBoolean(false);

    /* renamed from: i  reason: collision with root package name */
    public final int f2171i;

    public c0(g0.h hVar, c0.b bVar, int i2, int i3) {
        this.f2167e = hVar;
        this.f2168f = bVar;
        this.f2171i = i2;
        this.f2169g = i3;
    }

    @Override // v0.c
    public final void e() {
        this.f2170h.set(true);
        super.e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0091, code lost:
        r7.a(r0);
     */
    @Override // v0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v0.a.b f() {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            g0.h r1 = r11.f2167e
            java.lang.String r2 = r1.f923c
            r0.append(r2)
            java.lang.String r2 = "/"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            int r2 = r11.f2171i
            r3 = 256(0x100, float:3.59E-43)
            boolean r3 = b.d.K(r2, r3)
            r4 = 512(0x200, float:7.175E-43)
            boolean r2 = b.d.K(r2, r4)
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L4c
            g0.b[] r6 = g0.e.b()
            int r7 = r6.length
            r8 = r4
        L2d:
            if (r8 >= r7) goto L3b
            r9 = r6[r8]
            boolean r10 = r9.j(r1)
            if (r10 == 0) goto L38
            goto L3c
        L38:
            int r8 = r8 + 1
            goto L2d
        L3b:
            r9 = r5
        L3c:
            if (r9 == 0) goto L4a
            int r6 = r9.f(r1)
            r7 = 16
            boolean r6 = b.d.K(r6, r7)
            if (r6 != 0) goto L4d
        L4a:
            r2 = r4
            goto L4d
        L4c:
            r9 = r5
        L4d:
            c0.b r6 = r11.f2168f
            java.util.Iterator r6 = r6.iterator()
        L53:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L95
            java.lang.Object r7 = r6.next()
            c0.d r7 = (c0.d) r7
            java.util.concurrent.atomic.AtomicBoolean r8 = r11.f2170h
            boolean r8 = r8.get()
            if (r8 == 0) goto L68
            goto L95
        L68:
            if (r2 == 0) goto L8f
            boolean r8 = r7.f()
            if (r8 == 0) goto L8f
            boolean r8 = r7.g()
            if (r8 != 0) goto L8f
            java.lang.Object r8 = r7.f314h
            if (r8 == 0) goto L7c
            r8 = 1
            goto L7d
        L7c:
            r8 = r4
        L7d:
            if (r8 != 0) goto L8f
            java.lang.String r8 = r7.f307a
            int r8 = r9.a(r8, r1)
            if (r8 < 0) goto L53
            p0.h r10 = new p0.h
            r10.<init>(r8)
            r7.f314h = r10
            goto L53
        L8f:
            if (r3 == 0) goto L53
            r7.a(r0)
            goto L53
        L95:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: z.c0.f():v0.a$b");
    }

    @Override // v0.c
    public final int i() {
        return this.f2169g;
    }

    @Override // v0.c
    public final int j() {
        return 0;
    }
}
