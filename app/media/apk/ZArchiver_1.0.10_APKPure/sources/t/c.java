package t;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class c extends b {

    /* renamed from: g  reason: collision with root package name */
    public static final x.c f1908g = new x.c();

    /* renamed from: c  reason: collision with root package name */
    public int f1910c;

    /* renamed from: b  reason: collision with root package name */
    public final x.b f1909b = new x.b(f1908g);

    /* renamed from: d  reason: collision with root package name */
    public final u.a f1911d = new u.a();

    /* renamed from: e  reason: collision with root package name */
    public final v.c f1912e = new v.c(0);

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f1913f = new byte[2];

    public c() {
        e();
    }

    @Override // t.b
    public final String a() {
        return s.a.f1846i;
    }

    @Override // t.b
    public final float b() {
        float f2;
        u.a aVar = this.f1911d;
        int i2 = aVar.f1981b;
        if (i2 > 4) {
            f2 = (i2 - aVar.f1980a[0]) / i2;
        } else {
            f2 = -1.0f;
        }
        return Math.max(f2, this.f1912e.a());
    }

    @Override // t.b
    public final int c() {
        return this.f1910c;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        u.a aVar;
        byte[] bArr2;
        boolean z2 = false;
        int i3 = i2 + 0;
        int i4 = 0;
        while (true) {
            aVar = this.f1911d;
            bArr2 = this.f1913f;
            if (i4 >= i3) {
                break;
            }
            byte b2 = bArr[i4];
            x.b bVar = this.f1909b;
            int a2 = bVar.a(b2);
            if (a2 == 1) {
                this.f1910c = 3;
                break;
            } else if (a2 == 2) {
                this.f1910c = 2;
                break;
            } else {
                if (a2 == 0) {
                    int i5 = bVar.f2066c;
                    v.c cVar = this.f1912e;
                    if (i4 == 0) {
                        bArr2[1] = bArr[0];
                        aVar.b(bArr2, 0, i5);
                        cVar.c(bArr2, 0, i5);
                    } else {
                        int i6 = i4 - 1;
                        aVar.b(bArr, i6, i5);
                        cVar.c(bArr, i6, i5);
                    }
                }
                i4++;
            }
        }
        bArr2[0] = bArr[i3 - 1];
        if (this.f1910c == 1) {
            if (aVar.f1981b > 100) {
                z2 = true;
            }
            if (z2 && b() > 0.95f) {
                this.f1910c = 2;
            }
        }
        return this.f1910c;
    }

    @Override // t.b
    public final void e() {
        this.f1909b.f2065b = 0;
        this.f1910c = 1;
        this.f1911d.c();
        this.f1912e.d();
        Arrays.fill(this.f1913f, (byte) 0);
    }
}
