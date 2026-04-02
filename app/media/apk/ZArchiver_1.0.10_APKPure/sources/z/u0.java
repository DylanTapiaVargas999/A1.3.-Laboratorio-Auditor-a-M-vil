package z;

import f0.x;
/* loaded from: classes.dex */
public final class u0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final g0.h[] f2273e;

    /* renamed from: f  reason: collision with root package name */
    public final String[] f2274f;

    /* renamed from: g  reason: collision with root package name */
    public final x.c f2275g;

    public u0(g0.h[] hVarArr, String[] strArr, x.c cVar) {
        this.f2273e = hVarArr;
        this.f2274f = strArr;
        this.f2275g = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    @Override // v0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v0.a.b f() {
        /*
            r11 = this;
            int r0 = s0.b.f1892m
            n0.a r0 = n0.a.c(r0)
            boolean r1 = r0.f()
            if (r1 != 0) goto L15
            z.x r0 = new z.x
            r1 = 2131493230(0x7f0c016e, float:1.8609934E38)
            r0.<init>(r1)
            return r0
        L15:
            r1 = 1
            r2 = 0
            r4 = r1
            r3 = r2
        L19:
            java.lang.String[] r5 = r11.f2274f
            int r6 = r5.length
            if (r3 >= r6) goto Lb3
            g0.h[] r6 = r11.f2273e
            int r7 = r6.length
            if (r7 <= r1) goto L2d
            g0.h r7 = new g0.h
            r6 = r6[r3]
            r5 = r5[r3]
            r7.<init>(r5, r6)
            goto L36
        L2d:
            g0.h r7 = new g0.h
            r6 = r6[r2]
            r5 = r5[r3]
            r7.<init>(r5, r6)
        L36:
            f0.x$c r5 = r11.f2275g
            int r6 = r5.f777a
            boolean r6 = b.d.K(r6, r1)
            if (r6 == 0) goto L7d
            java.lang.String r6 = r7.r()
            int r8 = r5.f778b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "chmod "
            r9.<init>(r10)
            r9.append(r8)
            java.lang.String r8 = " '"
            r9.append(r8)
            java.lang.String r8 = "'"
            java.lang.String r10 = "'\\''"
            java.lang.String r6 = r6.replace(r8, r10)
            r9.append(r6)
            r6 = 39
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            boolean r6 = r0.b(r6)
            if (r6 != 0) goto L70
            goto L79
        L70:
            r0.k(r2)
            int r6 = r0.f1098h
            if (r6 != 0) goto L79
            r6 = r1
            goto L7a
        L79:
            r6 = r2
        L7a:
            if (r6 != 0) goto L7d
            r4 = r2
        L7d:
            int r6 = r5.f777a
            r8 = 2
            boolean r6 = b.d.K(r6, r8)
            if (r6 == 0) goto Laf
            java.lang.String r6 = r7.r()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = ""
            r7.<init>(r8)
            int r9 = r5.f779c
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r8)
            int r5 = r5.f780d
            r9.append(r5)
            java.lang.String r5 = r9.toString()
            boolean r5 = b.d.e0(r0, r6, r7, r5, r2)
            if (r5 != 0) goto Laf
            r4 = r2
        Laf:
            int r3 = r3 + 1
            goto L19
        Lb3:
            r0.close()
            if (r4 == 0) goto Lba
            r0 = 0
            return r0
        Lba:
            z.x r0 = new z.x
            r1 = 2131493095(0x7f0c00e7, float:1.860966E38)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z.u0.f():v0.a$b");
    }

    @Override // v0.c
    public final int j() {
        return 109;
    }
}
