package z;

import android.content.Context;
import f0.i;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZArchiver;
import ru.zdevs.zarchiver.archiver.NArc;
/* loaded from: classes.dex */
public final class t0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final int f2265e;

    /* renamed from: f  reason: collision with root package name */
    public final g0.h f2266f;

    /* renamed from: g  reason: collision with root package name */
    public final String f2267g;

    /* renamed from: h  reason: collision with root package name */
    public f0.y f2268h;

    /* renamed from: i  reason: collision with root package name */
    public NArc f2269i = null;

    /* loaded from: classes.dex */
    public class a implements i.b {
        public a() {
        }

        @Override // f0.i.b
        public final void a(f0.i iVar) {
            NArc nArc = t0.this.f2269i;
            if (nArc != null) {
                nArc.a();
            }
        }
    }

    public t0(int i2, String str, g0.h hVar) {
        this.f2265e = i2;
        this.f2266f = hVar;
        this.f2267g = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
        if (r0 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0064, code lost:
        if (r0 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0066, code lost:
        r0.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0069, code lost:
        return null;
     */
    @Override // v0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v0.a.b f() {
        /*
            r3 = this;
            g0.h r0 = r3.f2266f
            boolean r1 = r0.g()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.String r0 = r0.f923c     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            java.lang.String r1 = b.d.u(r0)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            ru.zdevs.zarchiver.archiver.NArc r0 = ru.zdevs.zarchiver.archiver.NArc.k(r0, r1, r2)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            r3.f2269i = r0     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            if (r0 == 0) goto L1f
            java.lang.String r1 = r3.f2267g     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            int r0 = r0.n(r1)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            goto L20
        L1f:
            r0 = -1
        L20:
            if (r0 != 0) goto L3f
            e0.a r0 = e0.a.m()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            r0.a()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            z.z r0 = new z.z     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            int r1 = r3.f2265e     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5b
            ru.zdevs.zarchiver.archiver.NArc r1 = r3.f2269i
            if (r1 == 0) goto L37
            r1.close()
        L37:
            f0.y r1 = r3.f2268h
            if (r1 == 0) goto L3e
            r1.e()
        L3e:
            return r0
        L3f:
            ru.zdevs.zarchiver.archiver.NArc r0 = r3.f2269i
            if (r0 == 0) goto L46
            r0.close()
        L46:
            f0.y r0 = r3.f2268h
            if (r0 == 0) goto L69
            goto L66
        L4b:
            r0 = move-exception
            ru.zdevs.zarchiver.archiver.NArc r1 = r3.f2269i
            if (r1 == 0) goto L53
            r1.close()
        L53:
            f0.y r1 = r3.f2268h
            if (r1 == 0) goto L5a
            r1.e()
        L5a:
            throw r0
        L5b:
            ru.zdevs.zarchiver.archiver.NArc r0 = r3.f2269i
            if (r0 == 0) goto L62
            r0.close()
        L62:
            f0.y r0 = r3.f2268h
            if (r0 == 0) goto L69
        L66:
            r0.e()
        L69:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: z.t0.f():v0.a$b");
    }

    @Override // v0.c
    public final int j() {
        return 103;
    }

    @Override // v0.c
    public final void k() {
        f0.y yVar = this.f2268h;
        if (yVar != null) {
            yVar.d();
        }
    }

    @Override // v0.c
    public final void l(Context context) {
        if (context == null) {
            return;
        }
        f0.y yVar = new f0.y(((ZArchiver) context).f1292h, context, (int) R.string.MES_COMPRESS_FILE_PROCESS, 0);
        this.f2268h = yVar;
        yVar.f670c = 0;
        yVar.f668a = new a();
        yVar.r();
    }
}
