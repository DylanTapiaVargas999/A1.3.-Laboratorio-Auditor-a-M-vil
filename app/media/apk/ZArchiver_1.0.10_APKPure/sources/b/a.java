package b;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b  reason: collision with root package name */
    public final b f77b;

    /* renamed from: c  reason: collision with root package name */
    public final c f78c;

    /* renamed from: a  reason: collision with root package name */
    public int f76a = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f79d = 8;

    /* renamed from: e  reason: collision with root package name */
    public int[] f80e = new int[8];

    /* renamed from: f  reason: collision with root package name */
    public int[] f81f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    public float[] f82g = new float[8];

    /* renamed from: h  reason: collision with root package name */
    public int f83h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f84i = -1;

    /* renamed from: j  reason: collision with root package name */
    public boolean f85j = false;

    public a(b bVar, c cVar) {
        this.f77b = bVar;
        this.f78c = cVar;
    }

    public final void a(g gVar, float f2) {
        if (f2 == 0.0f) {
            return;
        }
        int i2 = this.f83h;
        if (i2 == -1) {
            this.f83h = 0;
            this.f82g[0] = f2;
            this.f80e[0] = gVar.f122a;
            this.f81f[0] = -1;
            this.f76a++;
            if (!this.f85j) {
                this.f84i++;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i2 != -1 && i4 < this.f76a; i4++) {
            int i5 = this.f80e[i2];
            int i6 = gVar.f122a;
            if (i5 == i6) {
                float[] fArr = this.f82g;
                float f3 = fArr[i2] + f2;
                fArr[i2] = f3;
                if (f3 == 0.0f) {
                    if (i2 == this.f83h) {
                        this.f83h = this.f81f[i2];
                    } else {
                        int[] iArr = this.f81f;
                        iArr[i3] = iArr[i2];
                    }
                    ((g[]) this.f78c.f94e)[i5].a(this.f77b);
                    if (this.f85j) {
                        this.f84i = i2;
                    }
                    this.f76a--;
                    return;
                }
                return;
            }
            if (i5 < i6) {
                i3 = i2;
            }
            i2 = this.f81f[i2];
        }
        int i7 = this.f84i;
        int i8 = i7 + 1;
        if (this.f85j) {
            int[] iArr2 = this.f80e;
            if (iArr2[i7] != -1) {
                i7 = iArr2.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr3 = this.f80e;
        if (i7 >= iArr3.length && this.f76a < iArr3.length) {
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.f80e;
                if (i9 >= iArr4.length) {
                    break;
                } else if (iArr4[i9] == -1) {
                    i7 = i9;
                    break;
                } else {
                    i9++;
                }
            }
        }
        int[] iArr5 = this.f80e;
        if (i7 >= iArr5.length) {
            i7 = iArr5.length;
            int i10 = this.f79d * 2;
            this.f79d = i10;
            this.f85j = false;
            this.f84i = i7 - 1;
            this.f82g = Arrays.copyOf(this.f82g, i10);
            this.f80e = Arrays.copyOf(this.f80e, this.f79d);
            this.f81f = Arrays.copyOf(this.f81f, this.f79d);
        }
        int[] iArr6 = this.f80e;
        iArr6[i7] = gVar.f122a;
        this.f82g[i7] = f2;
        if (i3 != -1) {
            int[] iArr7 = this.f81f;
            iArr7[i7] = iArr7[i3];
            iArr7[i3] = i7;
        } else {
            this.f81f[i7] = this.f83h;
            this.f83h = i7;
        }
        this.f76a++;
        if (!this.f85j) {
            this.f84i++;
        }
        if (this.f84i >= iArr6.length) {
            this.f85j = true;
            this.f84i = iArr6.length - 1;
        }
    }

    public final float b(g gVar) {
        int i2 = this.f83h;
        for (int i3 = 0; i2 != -1 && i3 < this.f76a; i3++) {
            if (this.f80e[i2] == gVar.f122a) {
                return this.f82g[i2];
            }
            i2 = this.f81f[i2];
        }
        return 0.0f;
    }

    public final void c(g gVar, float f2) {
        if (f2 == 0.0f) {
            d(gVar);
            return;
        }
        int i2 = this.f83h;
        if (i2 == -1) {
            this.f83h = 0;
            this.f82g[0] = f2;
            this.f80e[0] = gVar.f122a;
            this.f81f[0] = -1;
            this.f76a++;
            if (!this.f85j) {
                this.f84i++;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i2 != -1 && i4 < this.f76a; i4++) {
            int i5 = this.f80e[i2];
            int i6 = gVar.f122a;
            if (i5 == i6) {
                this.f82g[i2] = f2;
                return;
            }
            if (i5 < i6) {
                i3 = i2;
            }
            i2 = this.f81f[i2];
        }
        int i7 = this.f84i;
        int i8 = i7 + 1;
        if (this.f85j) {
            int[] iArr = this.f80e;
            if (iArr[i7] != -1) {
                i7 = iArr.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr2 = this.f80e;
        if (i7 >= iArr2.length && this.f76a < iArr2.length) {
            int i9 = 0;
            while (true) {
                int[] iArr3 = this.f80e;
                if (i9 >= iArr3.length) {
                    break;
                } else if (iArr3[i9] == -1) {
                    i7 = i9;
                    break;
                } else {
                    i9++;
                }
            }
        }
        int[] iArr4 = this.f80e;
        if (i7 >= iArr4.length) {
            i7 = iArr4.length;
            int i10 = this.f79d * 2;
            this.f79d = i10;
            this.f85j = false;
            this.f84i = i7 - 1;
            this.f82g = Arrays.copyOf(this.f82g, i10);
            this.f80e = Arrays.copyOf(this.f80e, this.f79d);
            this.f81f = Arrays.copyOf(this.f81f, this.f79d);
        }
        int[] iArr5 = this.f80e;
        iArr5[i7] = gVar.f122a;
        this.f82g[i7] = f2;
        if (i3 != -1) {
            int[] iArr6 = this.f81f;
            iArr6[i7] = iArr6[i3];
            iArr6[i3] = i7;
        } else {
            this.f81f[i7] = this.f83h;
            this.f83h = i7;
        }
        int i11 = this.f76a + 1;
        this.f76a = i11;
        if (!this.f85j) {
            this.f84i++;
        }
        if (i11 >= iArr5.length) {
            this.f85j = true;
        }
    }

    public final float d(g gVar) {
        int i2 = this.f83h;
        if (i2 == -1) {
            return 0.0f;
        }
        int i3 = 0;
        int i4 = -1;
        while (i2 != -1 && i3 < this.f76a) {
            int i5 = this.f80e[i2];
            if (i5 == gVar.f122a) {
                if (i2 == this.f83h) {
                    this.f83h = this.f81f[i2];
                } else {
                    int[] iArr = this.f81f;
                    iArr[i4] = iArr[i2];
                }
                ((g[]) this.f78c.f94e)[i5].a(this.f77b);
                this.f76a--;
                this.f80e[i2] = -1;
                if (this.f85j) {
                    this.f84i = i2;
                }
                return this.f82g[i2];
            }
            i3++;
            i4 = i2;
            i2 = this.f81f[i2];
        }
        return 0.0f;
    }

    public final void e(b bVar, b bVar2) {
        int i2 = this.f83h;
        while (true) {
            for (int i3 = 0; i2 != -1 && i3 < this.f76a; i3++) {
                int i4 = this.f80e[i2];
                g gVar = bVar2.f86a;
                if (i4 == gVar.f122a) {
                    float f2 = this.f82g[i2];
                    d(gVar);
                    a aVar = bVar2.f88c;
                    int i5 = aVar.f83h;
                    for (int i6 = 0; i5 != -1 && i6 < aVar.f76a; i6++) {
                        a(((g[]) this.f78c.f94e)[aVar.f80e[i5]], aVar.f82g[i5] * f2);
                        i5 = aVar.f81f[i5];
                    }
                    bVar.f87b = (bVar2.f87b * f2) + bVar.f87b;
                    bVar2.f86a.a(bVar);
                    i2 = this.f83h;
                } else {
                    i2 = this.f81f[i2];
                }
            }
            return;
        }
    }

    public final void f(b bVar, b[] bVarArr) {
        int i2 = this.f83h;
        while (true) {
            for (int i3 = 0; i2 != -1 && i3 < this.f76a; i3++) {
                c cVar = this.f78c;
                g gVar = ((g[]) cVar.f94e)[this.f80e[i2]];
                if (gVar.f123b != -1) {
                    float f2 = this.f82g[i2];
                    d(gVar);
                    b bVar2 = bVarArr[gVar.f123b];
                    if (!bVar2.f89d) {
                        a aVar = bVar2.f88c;
                        int i4 = aVar.f83h;
                        for (int i5 = 0; i4 != -1 && i5 < aVar.f76a; i5++) {
                            a(((g[]) cVar.f94e)[aVar.f80e[i4]], aVar.f82g[i4] * f2);
                            i4 = aVar.f81f[i4];
                        }
                    }
                    bVar.f87b = (bVar2.f87b * f2) + bVar.f87b;
                    bVar2.f86a.a(bVar);
                    i2 = this.f83h;
                } else {
                    i2 = this.f81f[i2];
                }
            }
            return;
        }
    }

    public final String toString() {
        int i2 = this.f83h;
        String str = "";
        for (int i3 = 0; i2 != -1 && i3 < this.f76a; i3++) {
            str = ((str + " -> ") + this.f82g[i2] + " : ") + ((g[]) this.f78c.f94e)[this.f80e[i2]];
            i2 = this.f81f[i2];
        }
        return str;
    }
}
