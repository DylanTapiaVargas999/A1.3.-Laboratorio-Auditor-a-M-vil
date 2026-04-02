package t;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class d extends b {

    /* renamed from: f  reason: collision with root package name */
    public static final x.d f1914f = new x.d();

    /* renamed from: c  reason: collision with root package name */
    public int f1916c;

    /* renamed from: b  reason: collision with root package name */
    public final x.b f1915b = new x.b(f1914f);

    /* renamed from: d  reason: collision with root package name */
    public final v.d f1917d = new v.d();

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f1918e = new byte[2];

    public d() {
        e();
    }

    @Override // t.b
    public final String a() {
        return s.a.f1847j;
    }

    @Override // t.b
    public final float b() {
        return this.f1917d.a();
    }

    @Override // t.b
    public final int c() {
        return this.f1916c;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        byte[] bArr2;
        v.d dVar;
        boolean z2 = false;
        int i3 = i2 + 0;
        int i4 = 0;
        while (true) {
            bArr2 = this.f1918e;
            dVar = this.f1917d;
            if (i4 >= i3) {
                break;
            }
            byte b2 = bArr[i4];
            x.b bVar = this.f1915b;
            int a2 = bVar.a(b2);
            if (a2 == 1) {
                this.f1916c = 3;
                break;
            } else if (a2 == 2) {
                this.f1916c = 2;
                break;
            } else {
                if (a2 == 0) {
                    int i5 = bVar.f2066c;
                    if (i4 == 0) {
                        bArr2[1] = bArr[0];
                        dVar.c(bArr2, 0, i5);
                    } else {
                        dVar.c(bArr, i4 - 1, i5);
                    }
                }
                i4++;
            }
        }
        bArr2[0] = bArr[i3 - 1];
        if (this.f1916c == 1) {
            if (dVar.f1997b > 1024) {
                z2 = true;
            }
            if (z2 && b() > 0.95f) {
                this.f1916c = 2;
            }
        }
        return this.f1916c;
    }

    @Override // t.b
    public final void e() {
        this.f1915b.f2065b = 0;
        this.f1916c = 1;
        this.f1917d.d();
        Arrays.fill(this.f1918e, (byte) 0);
    }
}
