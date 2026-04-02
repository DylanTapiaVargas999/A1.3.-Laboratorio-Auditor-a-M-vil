package t;
/* loaded from: classes.dex */
public final class f extends b {

    /* renamed from: f  reason: collision with root package name */
    public static final x.g f1924f = new x.g();

    /* renamed from: g  reason: collision with root package name */
    public static final x.h f1925g = new x.h();

    /* renamed from: h  reason: collision with root package name */
    public static final x.i f1926h = new x.i();

    /* renamed from: b  reason: collision with root package name */
    public final x.b[] f1927b;

    /* renamed from: c  reason: collision with root package name */
    public int f1928c;

    /* renamed from: d  reason: collision with root package name */
    public int f1929d;

    /* renamed from: e  reason: collision with root package name */
    public String f1930e;

    public f() {
        this.f1927b = r0;
        x.b[] bVarArr = {new x.b(f1924f), new x.b(f1925g), new x.b(f1926h)};
        e();
    }

    @Override // t.b
    public final String a() {
        return this.f1930e;
    }

    @Override // t.b
    public final float b() {
        return 0.99f;
    }

    @Override // t.b
    public final int c() {
        return this.f1929d;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        int i3 = i2 + 0;
        for (int i4 = 0; i4 < i3 && this.f1929d == 1; i4++) {
            for (int i5 = this.f1928c - 1; i5 >= 0; i5--) {
                x.b[] bVarArr = this.f1927b;
                int a2 = bVarArr[i5].a(bArr[i4]);
                if (a2 == 1) {
                    int i6 = this.f1928c - 1;
                    this.f1928c = i6;
                    if (i6 <= 0) {
                        this.f1929d = 3;
                        return 3;
                    } else if (i5 != i6) {
                        x.b bVar = bVarArr[i6];
                        bVarArr[i6] = bVarArr[i5];
                        bVarArr[i5] = bVar;
                    }
                } else if (a2 == 2) {
                    this.f1929d = 2;
                    this.f1930e = bVarArr[i5].f2064a.f2096e;
                    return 2;
                }
            }
        }
        return this.f1929d;
    }

    @Override // t.b
    public final void e() {
        this.f1929d = 1;
        x.b[] bVarArr = this.f1927b;
        for (x.b bVar : bVarArr) {
            bVar.f2065b = 0;
        }
        this.f1928c = bVarArr.length;
        this.f1930e = null;
    }
}
