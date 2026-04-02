package t;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class a extends b {

    /* renamed from: f  reason: collision with root package name */
    public static final x.a f1902f = new x.a();

    /* renamed from: c  reason: collision with root package name */
    public int f1904c;

    /* renamed from: b  reason: collision with root package name */
    public final x.b f1903b = new x.b(f1902f);

    /* renamed from: d  reason: collision with root package name */
    public final v.a f1905d = new v.a();

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f1906e = new byte[2];

    public a() {
        e();
    }

    @Override // t.b
    public final String a() {
        return s.a.f1844g;
    }

    @Override // t.b
    public final float b() {
        return this.f1905d.a();
    }

    @Override // t.b
    public final int c() {
        return this.f1904c;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        byte[] bArr2;
        v.a aVar;
        boolean z2 = false;
        int i3 = i2 + 0;
        int i4 = 0;
        while (true) {
            bArr2 = this.f1906e;
            aVar = this.f1905d;
            if (i4 >= i3) {
                break;
            }
            byte b2 = bArr[i4];
            x.b bVar = this.f1903b;
            int a2 = bVar.a(b2);
            if (a2 == 1) {
                this.f1904c = 3;
                break;
            } else if (a2 == 2) {
                this.f1904c = 2;
                break;
            } else {
                if (a2 == 0) {
                    int i5 = bVar.f2066c;
                    if (i4 == 0) {
                        bArr2[1] = bArr[0];
                        aVar.c(bArr2, 0, i5);
                    } else {
                        aVar.c(bArr, i4 - 1, i5);
                    }
                }
                i4++;
            }
        }
        bArr2[0] = bArr[i3 - 1];
        if (this.f1904c == 1) {
            if (aVar.f1997b > 1024) {
                z2 = true;
            }
            if (z2 && b() > 0.95f) {
                this.f1904c = 2;
            }
        }
        return this.f1904c;
    }

    @Override // t.b
    public final void e() {
        this.f1903b.f2065b = 0;
        this.f1904c = 1;
        this.f1905d.d();
        Arrays.fill(this.f1906e, (byte) 0);
    }
}
