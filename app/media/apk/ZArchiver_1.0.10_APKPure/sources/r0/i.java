package r0;

import ru.zdevs.zarchiver.archiver.C2JBridge;
import ru.zdevs.zarchiver.service.ZArchiverService;
/* loaded from: classes.dex */
public final class i extends g {

    /* renamed from: i  reason: collision with root package name */
    public g0.h f1276i;

    /* renamed from: j  reason: collision with root package name */
    public long f1277j;

    /* renamed from: k  reason: collision with root package name */
    public long f1278k;

    public i(ZArchiverService zArchiverService, int i2) {
        super(zArchiverService, (byte) 13, i2);
    }

    @Override // r0.g, r0.a
    public final void c(long j2) {
        long j3 = this.f1277j;
        if (j3 == 0) {
            return;
        }
        long j4 = this.f1278k + j2;
        this.f1278k = j4;
        int i2 = (int) ((j4 * 100) / j3);
        int[] iArr = C2JBridge.f1465h;
        int i3 = this.f1261c;
        if (i2 != iArr[i3]) {
            iArr[i3] = i2;
            try {
                this.f1259a.d(i3, i2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0064, code lost:
        if (isCancelled() != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
        if (isCancelled() == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
        q0.b.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0048, code lost:
        if (isCancelled() != false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    @Override // r0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            r12 = this;
            g0.h r0 = new g0.h
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = m0.d.g()
            r1.append(r2)
            r2 = 47
            r1.append(r2)
            g0.h r2 = r12.f1276i
            java.lang.String r2 = r2.e()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            g0.h r1 = r12.f1276i
            g0.f r1 = g0.f.u(r1)
            long r2 = r1.o()
            r12.f1277j = r2
            g0.f r0 = g0.f.u(r0)
            r2 = 0
            r3 = 0
            boolean r9 = r0.d()     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            r4 = -1
            java.io.OutputStream r10 = r0.x(r4)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            if (r10 != 0) goto L4b
            m0.d.d(r10)
            boolean r1 = r12.isCancelled()
            if (r1 == 0) goto L8a
            goto L87
        L4b:
            java.io.InputStream r11 = r1.w()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            long r6 = r1.o()     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> Lba
            r4 = r12
            r5 = r11
            r8 = r10
            boolean r3 = q0.b.c(r4, r5, r6, r8, r9)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> Lba
            m0.d.d(r11)
            m0.d.d(r10)
            boolean r1 = r12.isCancelled()
            if (r1 == 0) goto L8a
            goto L87
        L67:
            r4 = move-exception
            goto L74
        L69:
            r1 = move-exception
            goto Lbc
        L6b:
            r4 = move-exception
            r11 = r2
            goto L74
        L6e:
            r1 = move-exception
            r10 = r2
            goto Lbc
        L71:
            r4 = move-exception
            r10 = r2
            r11 = r10
        L74:
            java.lang.String r1 = r1.i()     // Catch: java.lang.Throwable -> Lba
            q0.b.k(r12, r1, r4)     // Catch: java.lang.Throwable -> Lba
            m0.d.d(r11)
            m0.d.d(r10)
            boolean r1 = r12.isCancelled()
            if (r1 == 0) goto L8a
        L87:
            q0.b.f(r0)
        L8a:
            if (r3 == 0) goto L8f
            r0 = 1179648(0x120000, float:1.653039E-39)
            goto L91
        L8f:
            r0 = 1114112(0x110000, float:1.561203E-39)
        L91:
            r12.q(r0)
            java.util.ArrayList<d0.a$b> r0 = r12.f1266h
            ru.zdevs.zarchiver.service.ZArchiverService r1 = r12.f1259a
            r1.l(r12, r3, r0, r2)
            long r3 = r12.f1277j
            r5 = 5242880(0x500000, double:2.590327E-317)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto Lab
            g0.h r2 = r12.f1276i
            java.lang.String r0 = "plglocal"
            r2.q(r0)
        Lab:
            g0.h r0 = r12.f1276i
            r0.e()
            int r0 = r12.f1262d
            r0 = r0 & 8
            int r3 = r12.f1261c
            r1.k(r3, r2, r0)
            return
        Lba:
            r1 = move-exception
            r2 = r11
        Lbc:
            m0.d.d(r2)
            m0.d.d(r10)
            boolean r2 = r12.isCancelled()
            if (r2 == 0) goto Lcb
            q0.b.f(r0)
        Lcb:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.i.p():void");
    }
}
