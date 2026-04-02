package s;

import java.io.InputStream;
import t.f;
import t.i;
import t.j;
import t.k;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public int f1864a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1865b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1866c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1867d;

    /* renamed from: f  reason: collision with root package name */
    public byte f1869f;

    /* renamed from: g  reason: collision with root package name */
    public String f1870g;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1868e = true;

    /* renamed from: i  reason: collision with root package name */
    public f f1872i = null;

    /* renamed from: h  reason: collision with root package name */
    public final t.b[] f1871h = new t.b[3];

    public b() {
        c();
    }

    public static String a(InputStream inputStream) {
        boolean z2;
        boolean z3;
        String b2;
        byte[] bArr = new byte[4096];
        b bVar = new b();
        int read = inputStream.read(bArr);
        t.b[] bVarArr = bVar.f1871h;
        if (read > 0 && !(z2 = bVar.f1865b) && !z2) {
            if (read > 0) {
                bVar.f1867d = true;
            }
            if (bVar.f1866c) {
                bVar.f1866c = false;
                if (read > 3 && (b2 = b(bArr)) != null) {
                    bVar.f1870g = b2;
                    bVar.f1865b = true;
                }
            }
            int i2 = 0 + read;
            for (int i3 = 0; i3 < i2; i3++) {
                byte b3 = bArr[i3];
                int i4 = b3 & 255;
                if ((i4 & 128) != 0 && i4 != 160) {
                    if (bVar.f1864a != 3) {
                        bVar.f1864a = 3;
                        if (bVar.f1872i != null) {
                            bVar.f1872i = null;
                        }
                        if (bVarArr[0] == null) {
                            bVarArr[0] = new j();
                        }
                        if (bVarArr[1] == null) {
                            bVarArr[1] = new k();
                        }
                        if (bVarArr[2] == null) {
                            bVarArr[2] = new i();
                        }
                    }
                } else {
                    if (bVar.f1864a == 1 && (i4 == 27 || (i4 == 123 && bVar.f1869f == 126))) {
                        bVar.f1864a = 2;
                    }
                    if (bVar.f1864a == 1 && bVar.f1868e) {
                        if ((i4 < 32 || i4 > 126) && i4 != 10 && i4 != 13 && i4 != 9) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        bVar.f1868e = z3;
                    }
                    bVar.f1869f = b3;
                }
            }
            int i5 = bVar.f1864a;
            if (i5 == 2) {
                if (bVar.f1872i == null) {
                    bVar.f1872i = new f();
                }
                if (bVar.f1872i.d(bArr, read) != 2) {
                    bVar.f1872i.getClass();
                }
                bVar.f1865b = true;
                bVar.f1870g = bVar.f1872i.f1930e;
            } else if (i5 == 3) {
                int length = bVarArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        break;
                    }
                    t.b bVar2 = bVarArr[i6];
                    if (bVar2.d(bArr, read) == 2) {
                        bVar.f1865b = true;
                        bVar.f1870g = bVar2.a();
                        break;
                    }
                    i6++;
                }
            }
        }
        if (bVar.f1867d) {
            if (bVar.f1870g != null) {
                bVar.f1865b = true;
            } else {
                int i7 = bVar.f1864a;
                if (i7 == 3) {
                    float f2 = 0.0f;
                    int i8 = 0;
                    for (int i9 = 0; i9 < bVarArr.length; i9++) {
                        float b4 = bVarArr[i9].b();
                        if (b4 > f2) {
                            f2 = b4;
                            i8 = i9;
                        }
                    }
                    if (f2 > 0.2f) {
                        bVar.f1870g = bVarArr[i8].a();
                    }
                } else if (i7 != 2 && i7 == 1) {
                    bVar.f1870g = a.A;
                }
            }
        }
        String str = bVar.f1870g;
        bVar.c();
        return str;
    }

    public static String b(byte[] bArr) {
        if (bArr.length > 3) {
            int i2 = bArr[0] & 255;
            int i3 = bArr[1] & 255;
            int i4 = bArr[2] & 255;
            int i5 = bArr[3] & 255;
            if (i2 != 0) {
                if (i2 != 239) {
                    if (i2 != 254) {
                        if (i2 == 255) {
                            if (i3 == 254 && i4 == 0 && i5 == 0) {
                                return a.f1862y;
                            }
                            if (i3 == 254) {
                                return a.f1860w;
                            }
                            return null;
                        }
                        return null;
                    } else if ((i3 != 255 || i4 != 0 || i5 != 0) && i3 == 255) {
                        return a.f1859v;
                    } else {
                        return null;
                    }
                } else if (i3 == 187 && i4 == 191) {
                    return a.f1858u;
                } else {
                    return null;
                }
            } else if (i3 == 0 && i4 == 254 && i5 == 255) {
                return a.f1861x;
            } else {
                return null;
            }
        }
        return null;
    }

    public final void c() {
        t.b[] bVarArr;
        this.f1865b = false;
        this.f1866c = true;
        this.f1870g = null;
        this.f1867d = false;
        this.f1864a = 1;
        this.f1869f = (byte) 0;
        f fVar = this.f1872i;
        if (fVar != null) {
            fVar.e();
        }
        for (t.b bVar : this.f1871h) {
            if (bVar != null) {
                bVar.e();
            }
        }
    }
}
