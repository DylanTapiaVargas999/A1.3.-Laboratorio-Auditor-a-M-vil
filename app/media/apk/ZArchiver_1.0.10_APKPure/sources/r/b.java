package r;

import b.d;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import n.f;
import o.b;
import o.c;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f1236a = Charset.forName("UTF-8");

    public static o.b a(ByteBuffer byteBuffer, e.b bVar) {
        byteBuffer.getShort();
        byteBuffer.get();
        short s2 = (short) (byteBuffer.get() & 255);
        if (s2 != 0) {
            if (s2 != 1) {
                if (s2 != 3) {
                    if (s2 != 5) {
                        if (s2 != 6) {
                            switch (s2) {
                                case 16:
                                    return new b.C0022b(byteBuffer.getInt());
                                case 17:
                                    return new b.e(byteBuffer.getInt());
                                case 18:
                                    return new b.a(byteBuffer.getInt());
                                default:
                                    switch (s2) {
                                        case 28:
                                        case 30:
                                            return new b.g(byteBuffer.getInt(), 8);
                                        case 29:
                                        case 31:
                                            return new b.g(byteBuffer.getInt(), 6);
                                        default:
                                            return new b.h(byteBuffer.getInt(), s2);
                                    }
                            }
                        }
                        return new b.d(byteBuffer.getInt());
                    }
                    return new b.c(byteBuffer.getInt());
                }
                int i2 = byteBuffer.getInt();
                if (i2 >= 0) {
                    return new b.j(i2, bVar);
                }
                return null;
            }
            return new b.i(byteBuffer.getInt());
        }
        return b.f.f1118b;
    }

    public static e.b b(ByteBuffer byteBuffer, c cVar) {
        boolean z2;
        short s2;
        int i2;
        String sb;
        long position = byteBuffer.position();
        int i3 = cVar.f1122d;
        int[] iArr = new int[i3];
        if (i3 > 0) {
            for (int i4 = 0; i4 < cVar.f1122d; i4++) {
                iArr[i4] = (int) d.V(byteBuffer);
            }
        }
        if ((cVar.f1123e & 256) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        long j2 = (cVar.f1124f + position) - cVar.f1115b;
        d.R(byteBuffer, j2);
        f[] fVarArr = new f[i3];
        int i5 = 0;
        while (i5 < i3) {
            fVarArr[i5] = new f(i5, (iArr[i5] & 4294967295L) + j2);
            i5++;
            z2 = z2;
        }
        boolean z3 = z2;
        e.b bVar = new e.b(cVar.f1122d, 1);
        String str = null;
        long j3 = -1;
        int i6 = 0;
        while (i6 < i3) {
            f fVar = fVarArr[i6];
            long j4 = fVar.f1090b;
            int i7 = (j4 > j3 ? 1 : (j4 == j3 ? 0 : -1));
            int i8 = i3;
            Object obj = bVar.f478a;
            long j5 = j3;
            int i9 = fVar.f1089a;
            if (i7 == 0) {
                ((String[]) obj)[i9] = str;
                j3 = j5;
            } else {
                d.R(byteBuffer, j4);
                if (z3) {
                    if ((((short) (byteBuffer.get() & 255)) & 128) != 0) {
                        byteBuffer.get();
                    }
                    int i10 = (short) (byteBuffer.get() & 255);
                    if ((i10 & 128) != 0) {
                        i10 = (((i10 & 127) << 8) | 0) + ((short) (byteBuffer.get() & 255));
                    }
                    byte[] bArr = new byte[i10];
                    byteBuffer.get(bArr);
                    sb = new String(bArr, f1236a);
                    byteBuffer.get();
                } else {
                    int i11 = byteBuffer.getShort() & 65535;
                    if ((32768 & i11) != 0) {
                        i2 = 0;
                        i11 = (((i11 & 32767) << 16) | 0) + (65535 & byteBuffer.getShort());
                    } else {
                        i2 = 0;
                    }
                    StringBuilder sb2 = new StringBuilder(i11);
                    for (int i12 = i2; i12 < i11; i12++) {
                        sb2.append(byteBuffer.getChar());
                    }
                    sb = sb2.toString();
                    byteBuffer.getShort();
                }
                ((String[]) obj)[i9] = sb;
                str = sb;
                j3 = fVar.f1090b;
            }
            i6++;
            i3 = i8;
        }
        d.R(byteBuffer, position + (cVar.f1116c - s2));
        return bVar;
    }
}
