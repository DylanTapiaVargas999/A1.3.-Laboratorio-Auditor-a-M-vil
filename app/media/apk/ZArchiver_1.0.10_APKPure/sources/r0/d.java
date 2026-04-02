package r0;

import ru.zdevs.zarchiver.service.ZArchiverService;
/* loaded from: classes.dex */
public final class d extends g {

    /* renamed from: i  reason: collision with root package name */
    public g0.h f1246i;

    /* renamed from: j  reason: collision with root package name */
    public String f1247j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f1248k;

    /* renamed from: l  reason: collision with root package name */
    public String f1249l;

    public d(ZArchiverService zArchiverService, int i2) {
        super(zArchiverService, (byte) 12, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
        if (r3 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r2.mkdir() != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
        d0.a.b(r5, false, r9.f1246i.f923c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        if (isCancelled() == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        if (k(1) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
        r0 = q0.a.a(j(), r9.f1246i.f923c, r9.f1249l, r9.f1247j, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
        if (h() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
        r3 = q0.c.c(new g0.h(r9.f1246i.f923c), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
        if (r3 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
        r7 = b.d.f99e;
        r7[r5] = (byte) (r7[r5] | Byte.MIN_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
        if (r3.b(r9) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
        d0.a.d(r5, 0, "Failed to write to archive");
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
        if (r3 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
        r6 = r3.f1232b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        r6 = r9.f1246i.f923c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
        r0 = ru.zdevs.zarchiver.archiver.C2JBridge.cAddFiles(r5, r6, r9.f1249l, r9.f1247j, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
        if (r3 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0092, code lost:
        r3.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
        n();
        r2.delete();
     */
    @Override // r0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            r9 = this;
            g0.h r0 = r9.f1246i
            r1 = 1
            boolean r0 = r9.d(r0, r1)
            if (r0 != 0) goto La
            return
        La:
            java.lang.String r0 = m0.d.g()
            java.io.File r2 = new java.io.File
            java.lang.String r3 = r9.f1247j
            r2.<init>(r0, r3)
            boolean r3 = r9.f1248k
            r4 = 0
            int r5 = r9.f1261c
            r6 = 0
            if (r3 == 0) goto L25
            boolean r3 = r2.createNewFile()     // Catch: java.lang.Exception -> L22
            goto L23
        L22:
            r3 = r6
        L23:
            if (r3 != 0) goto L2f
        L25:
            boolean r3 = r9.f1248k
            if (r3 != 0) goto L9c
            boolean r3 = r2.mkdir()
            if (r3 == 0) goto L9c
        L2f:
            g0.h r3 = r9.f1246i
            java.lang.String r3 = r3.f923c
            d0.a.b(r5, r6, r3)
            boolean r3 = r9.isCancelled()
            if (r3 == 0) goto L3d
            goto L96
        L3d:
            boolean r3 = r9.k(r1)
            if (r3 == 0) goto L55
            n0.a r3 = r9.j()
            g0.h r6 = r9.f1246i
            java.lang.String r6 = r6.f923c
            java.lang.String r7 = r9.f1249l
            java.lang.String r8 = r9.f1247j
            boolean r0 = q0.a.a(r3, r6, r7, r8, r0)
        L53:
            r6 = r0
            goto L96
        L55:
            boolean r3 = r9.h()
            if (r3 == 0) goto L96
            g0.h r3 = new g0.h
            g0.h r7 = r9.f1246i
            java.lang.String r7 = r7.f923c
            r3.<init>(r7)
            q0.c r3 = q0.c.c(r3, r1)
            if (r3 == 0) goto L7f
            byte[] r7 = b.d.f99e
            r8 = r7[r5]
            r8 = r8 | (-128(0xffffffffffffff80, float:NaN))
            byte r8 = (byte) r8
            r7[r5] = r8
            boolean r7 = r3.b(r9)
            if (r7 != 0) goto L7f
            java.lang.String r3 = "Failed to write to archive"
            d0.a.d(r5, r6, r3)
            r3 = r4
        L7f:
            if (r3 == 0) goto L84
            java.lang.String r6 = r3.f1232b
            goto L88
        L84:
            g0.h r6 = r9.f1246i
            java.lang.String r6 = r6.f923c
        L88:
            java.lang.String r7 = r9.f1249l
            java.lang.String r8 = r9.f1247j
            boolean r0 = ru.zdevs.zarchiver.archiver.C2JBridge.cAddFiles(r5, r6, r7, r8, r0)
            if (r3 == 0) goto L53
            r3.a(r9)
            goto L53
        L96:
            r9.n()
            r2.delete()
        L9c:
            if (r6 == 0) goto La1
            r0 = 1179648(0x120000, float:1.653039E-39)
            goto La3
        La1:
            r0 = 1114112(0x110000, float:1.561203E-39)
        La3:
            r9.q(r0)
            java.util.ArrayList<d0.a$b> r0 = r9.f1266h
            ru.zdevs.zarchiver.service.ZArchiverService r2 = r9.f1259a
            r2.l(r9, r6, r0, r4)
            if (r6 == 0) goto Lb2
            r2.m(r5, r1, r4)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.d.p():void");
    }
}
