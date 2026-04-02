package t;
/* loaded from: classes.dex */
public final class m extends b {

    /* renamed from: b  reason: collision with root package name */
    public int f1961b;

    /* renamed from: c  reason: collision with root package name */
    public final w.k f1962c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1963d;

    /* renamed from: e  reason: collision with root package name */
    public short f1964e;

    /* renamed from: f  reason: collision with root package name */
    public int f1965f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f1966g;

    /* renamed from: h  reason: collision with root package name */
    public int f1967h;

    /* renamed from: i  reason: collision with root package name */
    public int f1968i;

    /* renamed from: j  reason: collision with root package name */
    public final b f1969j;

    public m(w.k kVar) {
        this.f1962c = kVar;
        this.f1963d = false;
        this.f1969j = null;
        this.f1966g = new int[4];
        e();
    }

    @Override // t.b
    public final String a() {
        b bVar = this.f1969j;
        if (bVar == null) {
            return this.f1962c.f2033d;
        }
        return bVar.a();
    }

    @Override // t.b
    public final float b() {
        int i2 = this.f1965f;
        if (i2 > 0) {
            float f2 = ((((this.f1966g[3] * 1.0f) / i2) / this.f1962c.f2032c) * this.f1968i) / this.f1967h;
            if (f2 >= 1.0f) {
                return 0.99f;
            }
            return f2;
        }
        return 0.01f;
    }

    @Override // t.b
    public final int c() {
        return this.f1961b;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        int i3 = i2 + 0;
        for (int i4 = 0; i4 < i3; i4++) {
            w.k kVar = this.f1962c;
            short s2 = kVar.f2030a[bArr[i4] & 255];
            if (s2 < 250) {
                this.f1967h++;
            }
            if (s2 < 64) {
                this.f1968i++;
                short s3 = this.f1964e;
                if (s3 < 64) {
                    this.f1965f++;
                    byte[] bArr2 = kVar.f2031b;
                    boolean z2 = this.f1963d;
                    int[] iArr = this.f1966g;
                    if (!z2) {
                        byte b2 = bArr2[(s3 * 64) + s2];
                        iArr[b2] = iArr[b2] + 1;
                    } else {
                        byte b3 = bArr2[(s2 * 64) + s3];
                        iArr[b3] = iArr[b3] + 1;
                    }
                }
            }
            this.f1964e = s2;
        }
        if (this.f1961b == 1 && this.f1965f > 1024) {
            float b4 = b();
            if (b4 > 0.95f) {
                this.f1961b = 2;
            } else if (b4 < 0.05f) {
                this.f1961b = 3;
            }
        }
        return this.f1961b;
    }

    @Override // t.b
    public final void e() {
        this.f1961b = 1;
        this.f1964e = (short) 255;
        for (int i2 = 0; i2 < 4; i2++) {
            this.f1966g[i2] = 0;
        }
        this.f1965f = 0;
        this.f1967h = 0;
        this.f1968i = 0;
    }

    public m(w.a aVar, boolean z2, h hVar) {
        this.f1962c = aVar;
        this.f1963d = z2;
        this.f1969j = hVar;
        this.f1966g = new int[4];
        e();
    }
}
