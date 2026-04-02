package t;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class g extends b {

    /* renamed from: f  reason: collision with root package name */
    public static final x.f f1931f = new x.f();

    /* renamed from: c  reason: collision with root package name */
    public int f1933c;

    /* renamed from: b  reason: collision with root package name */
    public final x.b f1932b = new x.b(f1931f);

    /* renamed from: d  reason: collision with root package name */
    public final v.f f1934d = new v.f();

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f1935e = new byte[2];

    public g() {
        e();
    }

    @Override // t.b
    public final String a() {
        return s.a.f1845h;
    }

    @Override // t.b
    public final float b() {
        return this.f1934d.a();
    }

    @Override // t.b
    public final int c() {
        return this.f1933c;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        byte[] bArr2;
        v.f fVar;
        boolean z2 = false;
        int i3 = i2 + 0;
        int i4 = 0;
        while (true) {
            bArr2 = this.f1935e;
            fVar = this.f1934d;
            if (i4 >= i3) {
                break;
            }
            byte b2 = bArr[i4];
            x.b bVar = this.f1932b;
            int a2 = bVar.a(b2);
            if (a2 == 1) {
                this.f1933c = 3;
                break;
            } else if (a2 == 2) {
                this.f1933c = 2;
                break;
            } else {
                if (a2 == 0) {
                    int i5 = bVar.f2066c;
                    if (i4 == 0) {
                        bArr2[1] = bArr[0];
                        fVar.c(bArr2, 0, i5);
                    } else {
                        fVar.c(bArr, i4 - 1, i5);
                    }
                }
                i4++;
            }
        }
        bArr2[0] = bArr[i3 - 1];
        if (this.f1933c == 1) {
            if (fVar.f1997b > 1024) {
                z2 = true;
            }
            if (z2 && b() > 0.95f) {
                this.f1933c = 2;
            }
        }
        return this.f1933c;
    }

    @Override // t.b
    public final void e() {
        this.f1932b.f2065b = 0;
        this.f1933c = 1;
        this.f1934d.d();
        Arrays.fill(this.f1935e, (byte) 0);
    }
}
