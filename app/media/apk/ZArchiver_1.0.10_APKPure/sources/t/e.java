package t;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class e extends b {

    /* renamed from: f  reason: collision with root package name */
    public static final x.e f1919f = new x.e();

    /* renamed from: c  reason: collision with root package name */
    public int f1921c;

    /* renamed from: b  reason: collision with root package name */
    public final x.b f1920b = new x.b(f1919f);

    /* renamed from: d  reason: collision with root package name */
    public final v.e f1922d = new v.e();

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f1923e = new byte[2];

    public e() {
        e();
    }

    @Override // t.b
    public final String a() {
        return s.a.f1848k;
    }

    @Override // t.b
    public final float b() {
        return this.f1922d.a();
    }

    @Override // t.b
    public final int c() {
        return this.f1921c;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        byte[] bArr2;
        v.e eVar;
        boolean z2 = false;
        int i3 = i2 + 0;
        int i4 = 0;
        while (true) {
            bArr2 = this.f1923e;
            eVar = this.f1922d;
            if (i4 >= i3) {
                break;
            }
            byte b2 = bArr[i4];
            x.b bVar = this.f1920b;
            int a2 = bVar.a(b2);
            if (a2 == 1) {
                this.f1921c = 3;
                break;
            } else if (a2 == 2) {
                this.f1921c = 2;
                break;
            } else {
                if (a2 == 0) {
                    int i5 = bVar.f2066c;
                    if (i4 == 0) {
                        bArr2[1] = bArr[0];
                        eVar.c(bArr2, 0, i5);
                    } else {
                        eVar.c(bArr, i4 - 1, i5);
                    }
                }
                i4++;
            }
        }
        bArr2[0] = bArr[i3 - 1];
        if (this.f1921c == 1) {
            if (eVar.f1997b > 1024) {
                z2 = true;
            }
            if (z2 && b() > 0.95f) {
                this.f1921c = 2;
            }
        }
        return this.f1921c;
    }

    @Override // t.b
    public final void e() {
        this.f1920b.f2065b = 0;
        this.f1921c = 1;
        this.f1922d.d();
        Arrays.fill(this.f1923e, (byte) 0);
    }
}
