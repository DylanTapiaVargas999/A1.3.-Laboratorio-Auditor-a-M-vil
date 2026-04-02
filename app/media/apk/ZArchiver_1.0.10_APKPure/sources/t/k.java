package t;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class k extends b {

    /* renamed from: b  reason: collision with root package name */
    public int f1951b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f1952c;

    /* renamed from: d  reason: collision with root package name */
    public b f1953d;

    /* renamed from: e  reason: collision with root package name */
    public int f1954e;

    public k() {
        ArrayList arrayList = new ArrayList();
        this.f1952c = arrayList;
        arrayList.add(new m(new w.m()));
        arrayList.add(new m(new w.f()));
        arrayList.add(new m(new w.h()));
        arrayList.add(new m(new w.j()));
        arrayList.add(new m(new w.e()));
        arrayList.add(new m(new w.d()));
        arrayList.add(new m(new w.i()));
        arrayList.add(new m(new w.n()));
        arrayList.add(new m(new w.g()));
        arrayList.add(new m(new w.l()));
        arrayList.add(new m(new w.b()));
        w.a aVar = new w.a();
        h hVar = new h();
        m mVar = new m(aVar, false, hVar);
        m mVar2 = new m(aVar, true, hVar);
        hVar.f1940f = mVar;
        hVar.f1941g = mVar2;
        arrayList.add(hVar);
        arrayList.add(mVar);
        arrayList.add(mVar2);
        e();
    }

    @Override // t.b
    public final String a() {
        if (this.f1953d == null) {
            b();
            if (this.f1953d == null) {
                this.f1953d = (b) this.f1952c.get(0);
            }
        }
        return this.f1953d.a();
    }

    @Override // t.b
    public final float b() {
        int i2 = this.f1951b;
        if (i2 == 2) {
            return 0.99f;
        }
        if (i2 == 3) {
            return 0.01f;
        }
        Iterator it = this.f1952c.iterator();
        float f2 = 0.0f;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f1907a) {
                float b2 = bVar.b();
                if (f2 < b2) {
                    this.f1953d = bVar;
                    f2 = b2;
                }
            }
        }
        return f2;
    }

    @Override // t.b
    public final int c() {
        return this.f1951b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0096, code lost:
        r8.f1953d = r10;
        r8.f1951b = 2;
     */
    @Override // t.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(byte[] r9, int r10) {
        /*
            r8 = this;
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r10)
            r1 = 0
            int r10 = r10 + r1
            r2 = r1
            r3 = r2
            r4 = r3
        L9:
            r5 = 1
            if (r2 >= r10) goto L46
            r6 = r9[r2]
            r7 = r6 & 128(0x80, float:1.794E-43)
            if (r7 != 0) goto L14
            r7 = r5
            goto L15
        L14:
            r7 = r1
        L15:
            if (r7 != 0) goto L19
            r3 = r5
            goto L43
        L19:
            r6 = r6 & 255(0xff, float:3.57E-43)
            r7 = 65
            if (r6 < r7) goto L2d
            r7 = 90
            if (r6 <= r7) goto L27
            r7 = 97
            if (r6 < r7) goto L2d
        L27:
            r7 = 122(0x7a, float:1.71E-43)
            if (r6 <= r7) goto L2c
            goto L2d
        L2c:
            r5 = r1
        L2d:
            if (r5 == 0) goto L43
            if (r3 == 0) goto L41
            if (r2 <= r4) goto L41
            int r3 = r2 - r4
            r0.put(r9, r4, r3)
            r3 = 32
            r0.put(r3)
            int r4 = r2 + 1
            r3 = r1
            goto L43
        L41:
            int r4 = r2 + 1
        L43:
            int r2 = r2 + 1
            goto L9
        L46:
            if (r3 == 0) goto L4e
            if (r2 <= r4) goto L4e
            int r2 = r2 - r4
            r0.put(r9, r4, r2)
        L4e:
            int r9 = r0.position()
            if (r9 != 0) goto L55
            goto L9a
        L55:
            java.util.ArrayList r9 = r8.f1952c
            java.util.Iterator r9 = r9.iterator()
        L5b:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L9a
            java.lang.Object r10 = r9.next()
            t.b r10 = (t.b) r10
            boolean r2 = r10.f1907a
            if (r2 != 0) goto L6c
            goto L5b
        L6c:
            byte[] r2 = r0.array()
            int r3 = r0.position()
            int r2 = r10.d(r2, r3)
            r3 = 2
            if (r2 == r3) goto L96
            r4 = 1065185444(0x3f7d70a4, float:0.99)
            float r6 = r10.b()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L87
            goto L96
        L87:
            r3 = 3
            if (r2 != r3) goto L5b
            r10.f1907a = r1
            int r10 = r8.f1954e
            int r10 = r10 - r5
            r8.f1954e = r10
            if (r10 > 0) goto L5b
            r8.f1951b = r3
            goto L9a
        L96:
            r8.f1953d = r10
            r8.f1951b = r3
        L9a:
            int r9 = r8.f1951b
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: t.k.d(byte[], int):int");
    }

    @Override // t.b
    public final void e() {
        this.f1954e = 0;
        Iterator it = this.f1952c.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            bVar.e();
            bVar.f1907a = true;
            this.f1954e++;
        }
        this.f1953d = null;
        this.f1951b = 1;
    }
}
