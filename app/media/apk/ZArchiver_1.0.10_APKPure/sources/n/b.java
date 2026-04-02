package n;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Locale;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public e.b f1072a;

    /* renamed from: b  reason: collision with root package name */
    public String[] f1073b;

    /* renamed from: c  reason: collision with root package name */
    public final ByteBuffer f1074c;

    /* renamed from: d  reason: collision with root package name */
    public g f1075d;

    /* renamed from: e  reason: collision with root package name */
    public final p.g f1076e;

    /* renamed from: f  reason: collision with root package name */
    public Locale f1077f = r.a.f1235a;

    public b(ByteBuffer byteBuffer, p.g gVar) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        this.f1074c = duplicate;
        duplicate.order(ByteOrder.LITTLE_ENDIAN);
        this.f1076e = gVar;
    }

    public final void a() {
        o.a b2;
        short s2;
        String[] strArr;
        if (b() == null || (b2 = b()) == null) {
            return;
        }
        Charset charset = r.b.f1236a;
        if (1 == b2.f1114a) {
            ByteBuffer byteBuffer = this.f1074c;
            this.f1072a = r.b.b(byteBuffer, (o.c) b2);
            o.a b3 = b();
            if (b3 == null) {
                return;
            }
            if (b3.f1114a == 384) {
                q.b bVar = (q.b) b3;
                int i2 = (bVar.f1116c - bVar.f1115b) / 4;
                long[] jArr = new long[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    jArr[i3] = b.d.V(byteBuffer);
                }
                this.f1073b = new String[i2];
                for (int i4 = 0; i4 < i2; i4++) {
                    String[] strArr2 = this.f1073b;
                    long j2 = jArr[i4];
                    strArr2[i4] = "AttrId:0x" + Long.toHexString(j2);
                }
                b3 = b();
            }
            while (b3 != null) {
                long position = byteBuffer.position();
                short s3 = b3.f1115b;
                int i5 = b3.f1116c;
                short s4 = b3.f1114a;
                switch (s4) {
                    case 256:
                        int i6 = byteBuffer.getInt();
                        int i7 = byteBuffer.getInt();
                        if (i6 > 0) {
                            this.f1072a.a(i6);
                        }
                        if (i7 > 0) {
                            this.f1072a.a(i7);
                        }
                        this.f1075d.d();
                        break;
                    case 257:
                        int i8 = byteBuffer.getInt();
                        int i9 = byteBuffer.getInt();
                        if (i8 > 0) {
                            this.f1072a.a(i8);
                        }
                        if (i9 > 0) {
                            this.f1072a.a(i9);
                        }
                        this.f1075d.c();
                        break;
                    case 258:
                        int i10 = byteBuffer.getInt();
                        int i11 = byteBuffer.getInt();
                        d dVar = new d();
                        if (i10 > 0) {
                            dVar.f1083b = this.f1072a.a(i10);
                        }
                        dVar.f1084c = this.f1072a.a(i11);
                        byteBuffer.getShort();
                        byteBuffer.getShort();
                        int i12 = byteBuffer.getShort() & 65535;
                        byteBuffer.getShort();
                        byteBuffer.getShort();
                        byteBuffer.getShort();
                        e.b bVar2 = new e.b(i12, 2);
                        for (int i13 = 0; i13 < i12; i13++) {
                            int i14 = byteBuffer.getInt();
                            int i15 = byteBuffer.getInt();
                            q.a aVar = new q.a();
                            if (i14 > 0) {
                                e.b bVar3 = this.f1072a;
                                if (i14 < ((String[]) bVar3.f478a).length) {
                                    aVar.f1222a = bVar3.a(i14);
                                }
                            }
                            String a2 = this.f1072a.a(i15);
                            aVar.f1223b = a2;
                            if (a2.isEmpty() && (strArr = this.f1073b) != null && i15 < strArr.length) {
                                aVar.f1223b = strArr[i15];
                            }
                            int i16 = byteBuffer.getInt();
                            if (i16 > 0) {
                                aVar.f1224c = this.f1072a.a(i16);
                            }
                            o.b a3 = r.b.a(byteBuffer, this.f1072a);
                            aVar.f1225d = a3;
                            if (this.f1075d != null) {
                                Locale locale = this.f1077f;
                                String str = aVar.f1224c;
                                if (str == null) {
                                    if (a3 != null) {
                                        str = a3.c(this.f1076e, locale);
                                    } else {
                                        str = "";
                                    }
                                }
                                aVar.f1226e = str;
                                ((q.a[]) bVar2.f478a)[i13] = aVar;
                            }
                        }
                        dVar.f1085d = bVar2;
                        g gVar = this.f1075d;
                        if (gVar != null) {
                            gVar.b(dVar);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 259:
                        int i17 = byteBuffer.getInt();
                        int i18 = byteBuffer.getInt();
                        if (i17 > 0) {
                            this.f1072a.a(i17);
                        }
                        this.f1072a.a(i18);
                        g gVar2 = this.f1075d;
                        if (gVar2 != null) {
                            gVar2.a();
                            break;
                        } else {
                            break;
                        }
                    case 260:
                        int i19 = byteBuffer.getInt();
                        if (i19 > 0) {
                            this.f1072a.a(i19);
                        }
                        r.b.a(byteBuffer, this.f1072a);
                        break;
                    default:
                        if (s4 >= 256 && s4 <= 383) {
                            byteBuffer.position(byteBuffer.position() + (i5 - s3));
                            break;
                        } else {
                            throw new m.a("Unexpected chunk type:" + ((int) s4));
                        }
                        break;
                }
                b.d.R(byteBuffer, position + (i5 - s3));
                b3 = b();
            }
            return;
        }
        throw new m.a("Expect chunk type:" + Integer.toHexString(1) + ", but got:" + Integer.toHexString(s2));
    }

    public final o.a b() {
        ByteBuffer byteBuffer = this.f1074c;
        if (!byteBuffer.hasRemaining()) {
            return null;
        }
        long position = byteBuffer.position();
        int i2 = byteBuffer.getShort() & 65535;
        int i3 = 65535 & byteBuffer.getShort();
        long V = b.d.V(byteBuffer);
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 != 384) {
                        switch (i2) {
                            case 256:
                            case 257:
                            case 258:
                            case 259:
                            case 260:
                                p.a aVar = new p.a(i2, i3, V);
                                b.d.V(byteBuffer);
                                b.d.V(byteBuffer);
                                b.d.R(byteBuffer, position + i3);
                                return aVar;
                            default:
                                throw new m.a("Unexpected chunk type:" + i2);
                        }
                    }
                    b.d.R(byteBuffer, position + i3);
                    return new q.b(i2, i3, V);
                }
                return new p.a(i2, i3, V);
            }
            o.c cVar = new o.c(i3, V);
            cVar.f1122d = b.d.m(b.d.V(byteBuffer));
            b.d.m(b.d.V(byteBuffer));
            cVar.f1123e = b.d.V(byteBuffer);
            cVar.f1124f = b.d.V(byteBuffer);
            b.d.V(byteBuffer);
            b.d.R(byteBuffer, position + i3);
            return cVar;
        }
        return new p.a(i2, i3, V);
    }
}
