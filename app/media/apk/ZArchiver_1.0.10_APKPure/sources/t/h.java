package t;
/* loaded from: classes.dex */
public final class h extends b {

    /* renamed from: b  reason: collision with root package name */
    public int f1936b;

    /* renamed from: c  reason: collision with root package name */
    public int f1937c;

    /* renamed from: d  reason: collision with root package name */
    public byte f1938d;

    /* renamed from: e  reason: collision with root package name */
    public byte f1939e;

    /* renamed from: f  reason: collision with root package name */
    public b f1940f = null;

    /* renamed from: g  reason: collision with root package name */
    public b f1941g = null;

    public h() {
        e();
    }

    @Override // t.b
    public final String a() {
        int i2 = this.f1936b - this.f1937c;
        if (i2 >= 5) {
            return s.a.f1857t;
        }
        if (i2 <= -5) {
            return s.a.f1843f;
        }
        float b2 = this.f1940f.b() - this.f1941g.b();
        if (b2 > 0.01f) {
            return s.a.f1857t;
        }
        if (b2 < -0.01f) {
            return s.a.f1843f;
        }
        if (i2 < 0) {
            return s.a.f1843f;
        }
        return s.a.f1857t;
    }

    @Override // t.b
    public final float b() {
        return 0.0f;
    }

    @Override // t.b
    public final int c() {
        if (this.f1940f.c() == 3 && this.f1941g.c() == 3) {
            return 3;
        }
        return 1;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        if (c() == 3) {
            return 3;
        }
        int i3 = i2 + 0;
        for (int i4 = 0; i4 < i3; i4++) {
            byte b2 = bArr[i4];
            if (b2 == 32) {
                if (this.f1939e != 32) {
                    byte b3 = this.f1938d;
                    int i5 = b3 & 255;
                    if (i5 != 234 && i5 != 237 && i5 != 239 && i5 != 243 && i5 != 245) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        this.f1936b++;
                    } else {
                        int i6 = b3 & 255;
                        if (i6 != 235 && i6 != 238 && i6 != 240 && i6 != 244) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            this.f1937c++;
                        }
                    }
                }
            } else if (this.f1939e == 32) {
                int i7 = this.f1938d & 255;
                if (i7 != 234 && i7 != 237 && i7 != 239 && i7 != 243 && i7 != 245) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 && b2 != 32) {
                    this.f1937c++;
                }
            }
            this.f1939e = this.f1938d;
            this.f1938d = b2;
        }
        return 1;
    }

    @Override // t.b
    public final void e() {
        this.f1936b = 0;
        this.f1937c = 0;
        this.f1938d = (byte) 32;
        this.f1939e = (byte) 32;
    }
}
