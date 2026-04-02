package n;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import p.h;
import p.k;
import p.m;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1082a = 1;

    /* renamed from: b  reason: collision with root package name */
    public Object f1083b;

    /* renamed from: c  reason: collision with root package name */
    public Comparable f1084c;

    /* renamed from: d  reason: collision with root package name */
    public Object f1085d;

    public d() {
    }

    public final o.a a() {
        long position = ((ByteBuffer) this.f1084c).position();
        int W = b.d.W((ByteBuffer) this.f1084c);
        int W2 = b.d.W((ByteBuffer) this.f1084c);
        int V = (int) b.d.V((ByteBuffer) this.f1084c);
        if (W != 0) {
            if (W != 1) {
                if (W != 2) {
                    switch (W) {
                        case 512:
                            p.b bVar = new p.b(W2, V);
                            bVar.f1140d = (int) b.d.V((ByteBuffer) this.f1084c);
                            ByteBuffer byteBuffer = (ByteBuffer) this.f1084c;
                            Charset charset = r.b.f1236a;
                            StringBuilder sb = new StringBuilder(128);
                            for (int i2 = 0; i2 < 128; i2++) {
                                sb.append(byteBuffer.getChar());
                            }
                            String sb2 = sb.toString();
                            int i3 = 0;
                            while (true) {
                                if (i3 < sb2.length()) {
                                    if (sb2.charAt(i3) == 0) {
                                        sb2.substring(0, i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                            bVar.f1141e = b.d.m(b.d.V((ByteBuffer) this.f1084c));
                            b.d.m(b.d.V((ByteBuffer) this.f1084c));
                            bVar.f1142f = b.d.m(b.d.V((ByteBuffer) this.f1084c));
                            b.d.m(b.d.V((ByteBuffer) this.f1084c));
                            b.d.R((ByteBuffer) this.f1084c, position + W2);
                            return bVar;
                        case 513:
                            k kVar = new k(W2, V);
                            kVar.f1168d = (byte) b.d.U((ByteBuffer) this.f1084c);
                            b.d.U((ByteBuffer) this.f1084c);
                            b.d.W((ByteBuffer) this.f1084c);
                            kVar.f1169e = b.d.m(b.d.V((ByteBuffer) this.f1084c));
                            kVar.f1170f = b.d.m(b.d.V((ByteBuffer) this.f1084c));
                            long position2 = ((ByteBuffer) this.f1084c).position();
                            p.c cVar = new p.c();
                            long V2 = b.d.V((ByteBuffer) this.f1084c);
                            ((ByteBuffer) this.f1084c).getShort();
                            ((ByteBuffer) this.f1084c).getShort();
                            byte[] bArr = new byte[2];
                            ((ByteBuffer) this.f1084c).get(bArr);
                            new String(bArr).replace("\u0000", "");
                            byte[] bArr2 = new byte[2];
                            ((ByteBuffer) this.f1084c).get(bArr2);
                            new String(bArr2).replace("\u0000", "");
                            b.d.U((ByteBuffer) this.f1084c);
                            b.d.U((ByteBuffer) this.f1084c);
                            cVar.f1143a = (short) b.d.W((ByteBuffer) this.f1084c);
                            long position3 = ((ByteBuffer) this.f1084c).position();
                            ByteBuffer byteBuffer2 = (ByteBuffer) this.f1084c;
                            byteBuffer2.position(byteBuffer2.position() + ((int) (V2 - (position3 - position2))));
                            kVar.f1171g = cVar;
                            b.d.R((ByteBuffer) this.f1084c, position + W2);
                            return kVar;
                        case 514:
                            m mVar = new m(W2, V);
                            mVar.f1175d = (byte) b.d.U((ByteBuffer) this.f1084c);
                            b.d.U((ByteBuffer) this.f1084c);
                            b.d.W((ByteBuffer) this.f1084c);
                            mVar.f1176e = b.d.m(b.d.V((ByteBuffer) this.f1084c));
                            b.d.R((ByteBuffer) this.f1084c, position + W2);
                            return mVar;
                        case 515:
                            p.a aVar = new p.a(W2, V);
                            b.d.m(b.d.V((ByteBuffer) this.f1084c));
                            b.d.R((ByteBuffer) this.f1084c, position + W2);
                            return aVar;
                        case 516:
                        case 517:
                        case 518:
                            break;
                        default:
                            throw new m.a("Unexpected chunk Type: 0x" + Integer.toHexString(W));
                    }
                } else {
                    h hVar = new h(W2, V);
                    hVar.f1160d = (int) b.d.V((ByteBuffer) this.f1084c);
                    b.d.R((ByteBuffer) this.f1084c, position + W2);
                    return hVar;
                }
            } else {
                o.c cVar2 = new o.c(W2, V);
                cVar2.f1122d = b.d.m(b.d.V((ByteBuffer) this.f1084c));
                b.d.m(b.d.V((ByteBuffer) this.f1084c));
                cVar2.f1123e = b.d.V((ByteBuffer) this.f1084c);
                cVar2.f1124f = b.d.V((ByteBuffer) this.f1084c);
                b.d.V((ByteBuffer) this.f1084c);
                b.d.R((ByteBuffer) this.f1084c, position + W2);
                return cVar2;
            }
        }
        b.d.R((ByteBuffer) this.f1084c, position + W2);
        return new p.a(W2, V);
    }

    public final String toString() {
        switch (this.f1082a) {
            case 1:
                StringBuilder sb = new StringBuilder("<");
                String str = (String) this.f1083b;
                if (str != null) {
                    sb.append(str);
                    sb.append(":");
                }
                sb.append((String) this.f1084c);
                sb.append('>');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public d(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        this.f1084c = duplicate;
        duplicate.order(ByteOrder.LITTLE_ENDIAN);
    }
}
