package t;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class l extends b {

    /* renamed from: g  reason: collision with root package name */
    public static final x.k f1955g = new x.k();

    /* renamed from: c  reason: collision with root package name */
    public int f1957c;

    /* renamed from: b  reason: collision with root package name */
    public final x.b f1956b = new x.b(f1955g);

    /* renamed from: d  reason: collision with root package name */
    public final u.c f1958d = new u.c();

    /* renamed from: e  reason: collision with root package name */
    public final v.c f1959e = new v.c(1);

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f1960f = new byte[2];

    public l() {
        e();
    }

    @Override // t.b
    public final String a() {
        return s.a.f1849l;
    }

    @Override // t.b
    public final float b() {
        float f2;
        u.c cVar = this.f1958d;
        int i2 = cVar.f1981b;
        if (i2 > 4) {
            f2 = (i2 - cVar.f1980a[0]) / i2;
        } else {
            f2 = -1.0f;
        }
        return Math.max(f2, this.f1959e.a());
    }

    @Override // t.b
    public final int c() {
        return this.f1957c;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        u.c cVar;
        byte[] bArr2;
        boolean z2 = false;
        int i3 = i2 + 0;
        int i4 = 0;
        while (true) {
            cVar = this.f1958d;
            bArr2 = this.f1960f;
            if (i4 >= i3) {
                break;
            }
            byte b2 = bArr[i4];
            x.b bVar = this.f1956b;
            int a2 = bVar.a(b2);
            if (a2 == 1) {
                this.f1957c = 3;
                break;
            } else if (a2 == 2) {
                this.f1957c = 2;
                break;
            } else {
                if (a2 == 0) {
                    int i5 = bVar.f2066c;
                    v.c cVar2 = this.f1959e;
                    if (i4 == 0) {
                        bArr2[1] = bArr[0];
                        cVar.b(bArr2, 2 - i5, i5);
                        cVar2.c(bArr2, 0, i5);
                    } else {
                        cVar.b(bArr, (i4 + 1) - i5, i5);
                        cVar2.c(bArr, i4 - 1, i5);
                    }
                }
                i4++;
            }
        }
        bArr2[0] = bArr[i3 - 1];
        if (this.f1957c == 1) {
            if (cVar.f1981b > 100) {
                z2 = true;
            }
            if (z2 && b() > 0.95f) {
                this.f1957c = 2;
            }
        }
        return this.f1957c;
    }

    @Override // t.b
    public final void e() {
        this.f1956b.f2065b = 0;
        this.f1957c = 1;
        this.f1958d.c();
        this.f1959e.d();
        Arrays.fill(this.f1960f, (byte) 0);
    }
}
