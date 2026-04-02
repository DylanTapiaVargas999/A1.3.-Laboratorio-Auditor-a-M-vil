package r0;

import java.util.List;
import ru.zdevs.zarchiver.archiver.C2JBridge;
import ru.zdevs.zarchiver.service.ZArchiverService;
/* loaded from: classes.dex */
public final class h extends g {

    /* renamed from: i  reason: collision with root package name */
    public g0.h f1267i;

    /* renamed from: j  reason: collision with root package name */
    public g0.h f1268j;

    /* renamed from: k  reason: collision with root package name */
    public List<String> f1269k;

    /* renamed from: l  reason: collision with root package name */
    public List<g0.h> f1270l;

    /* renamed from: m  reason: collision with root package name */
    public long f1271m;

    /* renamed from: n  reason: collision with root package name */
    public long f1272n;

    /* renamed from: o  reason: collision with root package name */
    public int f1273o;

    /* renamed from: p  reason: collision with root package name */
    public long f1274p;

    /* renamed from: q  reason: collision with root package name */
    public long f1275q;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h(ru.zdevs.zarchiver.service.ZArchiverService r1, boolean r2, int r3) {
        /*
            r0 = this;
            if (r2 == 0) goto L5
            r2 = 10
            goto L6
        L5:
            r2 = 4
        L6:
            r0.<init>(r1, r2, r3)
            r1 = 0
            r0.f1272n = r1
            r0.f1271m = r1
            r0.f1275q = r1
            r0.f1274p = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.h.<init>(ru.zdevs.zarchiver.service.ZArchiverService, boolean, int):void");
    }

    @Override // r0.g, r0.a
    public final void a(String str) {
        String[] strArr = C2JBridge.f1464g;
        int i2 = this.f1261c;
        strArr[i2] = str;
        try {
            this.f1259a.a(i2, str);
        } catch (Exception unused) {
        }
    }

    @Override // r0.g, r0.a
    public final void c(long j2) {
        int i2;
        if (this.f1271m == 0) {
            return;
        }
        this.f1272n += j2;
        long currentTimeMillis = System.currentTimeMillis();
        long j3 = this.f1272n;
        int i3 = (int) ((100 * j3) / this.f1271m);
        if (i3 > 100) {
            i3 = 100;
        }
        int[] iArr = C2JBridge.f1465h;
        int i4 = this.f1261c;
        if (i3 != iArr[i4] || currentTimeMillis > this.f1275q + 2000) {
            iArr[i4] = i3;
            long j4 = this.f1275q;
            if (currentTimeMillis > 500 + j4) {
                if (j4 == 0) {
                    this.f1273o = 0;
                } else {
                    int i5 = (int) ((((float) (j3 - this.f1274p)) / ((float) (currentTimeMillis - j4))) * 100.0f);
                    long j5 = currentTimeMillis - j4;
                    if (j5 < 2000) {
                        this.f1273o = (int) (((j5 * (i5 - i2)) / 2000) + this.f1273o);
                    } else {
                        this.f1273o = i5;
                    }
                }
                this.f1274p = j3;
                this.f1275q = currentTimeMillis;
            }
            try {
                ZArchiverService zArchiverService = this.f1259a;
                int i6 = this.f1273o;
                synchronized (zArchiverService) {
                    zArchiverService.f1563d.obtainMessage(i4, 4, i3, Integer.valueOf(i6)).sendToTarget();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:294:0x03bc A[EDGE_INSN: B:294:0x03bc->B:223:0x03bc ?: BREAK  , SYNTHETIC] */
    @Override // r0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.h.p():void");
    }

    public final void s(String str) {
        StringBuilder sb = new StringBuilder("Can't ");
        sb.append(this.f1260b == 10 ? "move" : "copy");
        sb.append(" a directory to its own subdirectory!");
        m(str, sb.toString());
    }
}
