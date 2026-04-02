package t;
/* loaded from: classes.dex */
public final class n extends b {

    /* renamed from: e  reason: collision with root package name */
    public static final x.m f1970e = new x.m();

    /* renamed from: c  reason: collision with root package name */
    public int f1972c;

    /* renamed from: d  reason: collision with root package name */
    public int f1973d = 0;

    /* renamed from: b  reason: collision with root package name */
    public final x.b f1971b = new x.b(f1970e);

    public n() {
        e();
    }

    @Override // t.b
    public final String a() {
        return s.a.f1858u;
    }

    @Override // t.b
    public final float b() {
        float f2 = 0.99f;
        if (this.f1973d >= 6) {
            return 0.99f;
        }
        for (int i2 = 0; i2 < this.f1973d; i2++) {
            f2 *= 0.5f;
        }
        return 1.0f - f2;
    }

    @Override // t.b
    public final int c() {
        return this.f1972c;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        int i3 = 0;
        int i4 = i2 + 0;
        while (true) {
            if (i3 >= i4) {
                break;
            }
            byte b2 = bArr[i3];
            x.b bVar = this.f1971b;
            int a2 = bVar.a(b2);
            if (a2 == 1) {
                this.f1972c = 3;
                break;
            } else if (a2 == 2) {
                this.f1972c = 2;
                break;
            } else {
                if (a2 == 0 && bVar.f2066c >= 2) {
                    this.f1973d++;
                }
                i3++;
            }
        }
        if (this.f1972c == 1 && b() > 0.95f) {
            this.f1972c = 2;
        }
        return this.f1972c;
    }

    @Override // t.b
    public final void e() {
        this.f1971b.f2065b = 0;
        this.f1973d = 0;
        this.f1972c = 1;
    }
}
