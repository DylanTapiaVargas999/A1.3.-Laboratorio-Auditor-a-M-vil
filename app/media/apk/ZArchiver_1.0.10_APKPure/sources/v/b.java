package v;
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public int f1996a;

    /* renamed from: b  reason: collision with root package name */
    public int f1997b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f1998c;

    /* renamed from: d  reason: collision with root package name */
    public float f1999d;

    public b() {
        d();
    }

    public final float a() {
        int i2;
        int i3 = this.f1997b;
        if (i3 > 0 && (i2 = this.f1996a) > 4) {
            if (i3 != i2) {
                float f2 = i2 / ((i3 - i2) * this.f1999d);
                if (f2 < 0.99f) {
                    return f2;
                }
            }
            return 0.99f;
        }
        return 0.01f;
    }

    public abstract int b(byte[] bArr, int i2);

    public final void c(byte[] bArr, int i2, int i3) {
        int i4;
        if (i3 == 2) {
            i4 = b(bArr, i2);
        } else {
            i4 = -1;
        }
        if (i4 >= 0) {
            this.f1997b++;
            int[] iArr = this.f1998c;
            if (i4 < iArr.length && 512 > iArr[i4]) {
                this.f1996a++;
            }
        }
    }

    public final void d() {
        this.f1997b = 0;
        this.f1996a = 0;
    }
}
