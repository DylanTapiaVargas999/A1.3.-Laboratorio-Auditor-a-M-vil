package t;

import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class i extends b {

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f1942e = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 1, 1, 0, 1, 7, 1, 1, 1, 1, 1, 1, 5, 1, 5, 0, 5, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 7, 1, 7, 0, 7, 5, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 4, 4, 4, 4, 4, 4, 5, 5, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 4, 4, 4, 4, 4, 1, 4, 4, 4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 6, 6, 6, 6, 6, 1, 6, 6, 6, 6, 6, 7, 7, 7};

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f1943f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 1, 1, 3, 3, 0, 3, 3, 3, 1, 2, 1, 2, 0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 1, 3, 1, 1, 1, 3, 0, 3, 1, 3, 1, 1, 3, 3};

    /* renamed from: b  reason: collision with root package name */
    public int f1944b;

    /* renamed from: c  reason: collision with root package name */
    public byte f1945c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f1946d = new int[4];

    public i() {
        e();
    }

    @Override // t.b
    public final String a() {
        return s.a.f1855r;
    }

    @Override // t.b
    public final float b() {
        int[] iArr;
        float f2;
        if (this.f1944b == 3) {
            return 0.01f;
        }
        int i2 = 0;
        for (int i3 : this.f1946d) {
            i2 += i3;
        }
        float f3 = 0.0f;
        if (i2 <= 0) {
            f2 = 0.0f;
        } else {
            float f4 = i2;
            f2 = ((iArr[3] * 1.0f) / f4) - ((iArr[1] * 20.0f) / f4);
        }
        if (f2 >= 0.0f) {
            f3 = f2;
        }
        return f3 * 0.5f;
    }

    @Override // t.b
    public final int c() {
        return this.f1944b;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        boolean z2;
        ByteBuffer allocate = ByteBuffer.allocate(i2);
        int i3 = 0;
        int i4 = i2 + 0;
        int i5 = 0;
        boolean z3 = false;
        int i6 = 0;
        while (true) {
            boolean z4 = true;
            if (i5 >= i4) {
                break;
            }
            byte b2 = bArr[i5];
            if (b2 == 62) {
                z3 = false;
            } else if (b2 == 60) {
                z3 = true;
            }
            if ((b2 & 128) == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                int i7 = b2 & 255;
                if (i7 >= 65 && ((i7 <= 90 || i7 >= 97) && i7 <= 122)) {
                    z4 = false;
                }
                if (z4) {
                    if (i5 > i6 && !z3) {
                        allocate.put(bArr, i6, i5 - i6);
                        allocate.put((byte) 32);
                    }
                    i6 = i5 + 1;
                }
            }
            i5++;
        }
        if (!z3 && i5 > i6) {
            allocate.put(bArr, i6, i5 - i6);
        }
        byte[] array = allocate.array();
        int position = allocate.position();
        while (true) {
            if (i3 >= position) {
                break;
            }
            byte b3 = f1942e[array[i3] & 255];
            byte b4 = f1943f[(this.f1945c * 8) + b3];
            if (b4 == 0) {
                this.f1944b = 3;
                break;
            }
            int[] iArr = this.f1946d;
            iArr[b4] = iArr[b4] + 1;
            this.f1945c = b3;
            i3++;
        }
        return this.f1944b;
    }

    @Override // t.b
    public final void e() {
        this.f1944b = 1;
        this.f1945c = (byte) 1;
        int i2 = 0;
        while (true) {
            int[] iArr = this.f1946d;
            if (i2 < iArr.length) {
                iArr[i2] = 0;
                i2++;
            } else {
                return;
            }
        }
    }
}
