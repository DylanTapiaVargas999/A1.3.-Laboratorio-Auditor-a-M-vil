package b;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: d  reason: collision with root package name */
    public float f125d;

    /* renamed from: e  reason: collision with root package name */
    public int f126e;

    /* renamed from: a  reason: collision with root package name */
    public int f122a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f123b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f124c = 0;

    /* renamed from: f  reason: collision with root package name */
    public b[] f127f = new b[8];

    /* renamed from: g  reason: collision with root package name */
    public int f128g = 0;

    public g(int i2) {
        this.f126e = i2;
    }

    public final void a(b bVar) {
        int i2 = 0;
        for (int i3 = 0; i3 < this.f128g; i3++) {
            if (this.f127f[i3] == bVar) {
                while (true) {
                    int i4 = this.f128g;
                    if (i2 < (i4 - i3) - 1) {
                        b[] bVarArr = this.f127f;
                        int i5 = i3 + i2;
                        bVarArr[i5] = bVarArr[i5 + 1];
                        i2++;
                    } else {
                        this.f128g = i4 - 1;
                        return;
                    }
                }
            }
        }
    }

    public final void b() {
        this.f126e = 5;
        this.f124c = 0;
        this.f122a = -1;
        this.f123b = -1;
        this.f125d = 0.0f;
        this.f128g = 0;
    }

    public final String toString() {
        return "null";
    }
}
