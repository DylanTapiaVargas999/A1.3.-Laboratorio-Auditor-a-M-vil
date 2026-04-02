package k;

import android.os.Build;
import java.io.Closeable;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import m0.e;
import p.f;
import p.g;
import p.h;
import p.j;
import p.k;
import p.l;
import p.m;
/* loaded from: classes.dex */
public class a implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f972a;

    /* renamed from: b  reason: collision with root package name */
    public final InputStream f973b;

    /* renamed from: c  reason: collision with root package name */
    public g f974c;

    /* renamed from: d  reason: collision with root package name */
    public l.a f975d;

    /* renamed from: e  reason: collision with root package name */
    public List<l.b> f976e;

    public a(InputStream inputStream, int i2) {
        this.f972a = new HashMap();
        if (inputStream.markSupported()) {
            inputStream.mark(Integer.MAX_VALUE);
            this.f973b = inputStream;
        } else {
            this.f973b = null;
        }
        boolean z2 = Build.VERSION.SDK_INT >= 24;
        ZipInputStream zipInputStream = new ZipInputStream(inputStream == this.f973b ? new e(inputStream, 0) : inputStream);
        boolean z3 = false;
        char c2 = 0;
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                break;
            }
            String name = nextEntry.getName();
            if ("AndroidManifest.xml".equals(name)) {
                z3 = true;
            } else if (i2 == 1) {
                if (!"resources.arsc".equals(name)) {
                    if (c2 == 0) {
                        if (name.startsWith("res/")) {
                            c2 = 1;
                        } else if (name.startsWith("r/")) {
                            c2 = 2;
                        }
                    }
                    if (c2 != 1) {
                        long size = nextEntry.getSize();
                        if (size <= 5120 && size >= 1024) {
                            boolean endsWith = name.endsWith(".xml");
                            boolean z4 = !endsWith && name.endsWith(".png");
                            if (!endsWith && !z4) {
                            }
                        }
                    } else if (z2) {
                        if (!name.contains("/mipmap")) {
                            if (name.contains("/drawable")) {
                                boolean endsWith2 = name.endsWith(".xml");
                                boolean z5 = !endsWith2 && name.contains("/ic_launcher");
                                boolean z6 = !z5 && name.endsWith("icon.png");
                                if (!endsWith2 && !z5 && !z6) {
                                }
                            }
                        }
                    } else {
                        boolean endsWith3 = name.endsWith(".png");
                        boolean z7 = endsWith3 && name.contains("/ic_launcher");
                        boolean z8 = endsWith3 && name.endsWith("icon.png");
                        if (!z7 && !z8) {
                        }
                    }
                }
            }
            this.f972a.put(name, b.d.T(zipInputStream));
        }
        zipInputStream.close();
        if (z3) {
            c();
            b();
        }
    }

    public byte[] a(String str) {
        InputStream inputStream;
        byte[] bArr = (byte[]) this.f972a.get(str);
        if (bArr == null && (inputStream = this.f973b) != null) {
            inputStream.reset();
            ZipInputStream zipInputStream = new ZipInputStream(new e(inputStream, 0));
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    if (str.equals(nextEntry.getName())) {
                        bArr = b.d.T(zipInputStream);
                        break;
                    }
                } else {
                    break;
                }
            }
            zipInputStream.close();
        }
        return bArr;
    }

    public final void b() {
        byte[] a2 = a("AndroidManifest.xml");
        if (a2 == null) {
            return;
        }
        g gVar = this.f974c;
        Locale locale = Locale.US;
        n.c cVar = new n.c(gVar, locale);
        n.b bVar = new n.b(ByteBuffer.wrap(a2), this.f974c);
        if (locale != null) {
            bVar.f1077f = locale;
        }
        bVar.f1075d = cVar;
        bVar.a();
        this.f975d = cVar.f1078a;
        this.f976e = cVar.f1079b;
    }

    public final void c() {
        short s2;
        byte[] a2 = a("resources.arsc");
        if (a2 != null) {
            n.d dVar = new n.d(ByteBuffer.wrap(a2));
            h hVar = (h) dVar.a();
            dVar.f1083b = r.b.b((ByteBuffer) dVar.f1084c, (o.c) dVar.a());
            dVar.f1085d = new g();
            if ((hVar.f1160d & 4294967295L) != 0) {
                p.b bVar = (p.b) dVar.a();
                int i2 = 0;
                for (long j2 = 4294967295L; i2 < (hVar.f1160d & j2); j2 = 4294967295L) {
                    f fVar = new f(bVar);
                    long position = ((ByteBuffer) dVar.f1084c).position();
                    int i3 = bVar.f1141e;
                    short s3 = bVar.f1115b;
                    if (i3 > 0) {
                        b.d.R((ByteBuffer) dVar.f1084c, (i3 + position) - s3);
                        fVar.f1152b = r.b.b((ByteBuffer) dVar.f1084c, (o.c) dVar.a());
                    }
                    int i4 = bVar.f1142f;
                    if (i4 > 0) {
                        b.d.R((ByteBuffer) dVar.f1084c, (position + i4) - s3);
                        fVar.f1153c = r.b.b((ByteBuffer) dVar.f1084c, (o.c) dVar.a());
                    }
                    while (true) {
                        if (((ByteBuffer) dVar.f1084c).hasRemaining()) {
                            o.a a3 = dVar.a();
                            long position2 = ((ByteBuffer) dVar.f1084c).position();
                            short s4 = a3.f1114a;
                            if (s4 != 0) {
                                switch (s4) {
                                    case 512:
                                        bVar = (p.b) a3;
                                        break;
                                    case 513:
                                        k kVar = (k) a3;
                                        long[] jArr = new long[kVar.f1169e];
                                        for (int i5 = 0; i5 < kVar.f1169e; i5++) {
                                            jArr[i5] = b.d.V((ByteBuffer) dVar.f1084c);
                                        }
                                        j jVar = new j(kVar);
                                        jVar.f1161a = fVar.f1152b.a(((short) (kVar.f1168d & 255)) - 1);
                                        b.d.R((ByteBuffer) dVar.f1084c, (kVar.f1170f + position2) - kVar.f1115b);
                                        ByteBuffer slice = ((ByteBuffer) dVar.f1084c).slice();
                                        slice.order(ByteOrder.LITTLE_ENDIAN);
                                        jVar.f1164d = slice;
                                        jVar.f1163c = fVar.f1153c;
                                        jVar.f1165e = jArr;
                                        jVar.f1166f = (e.b) dVar.f1083b;
                                        HashMap hashMap = fVar.f1155e;
                                        short s5 = jVar.f1162b;
                                        List list = (List) hashMap.get(Short.valueOf(s5));
                                        if (list == null) {
                                            list = new ArrayList();
                                            hashMap.put(Short.valueOf(s5), list);
                                        }
                                        list.add(jVar);
                                        b.d.R((ByteBuffer) dVar.f1084c, position2 + (kVar.f1116c - s2));
                                        break;
                                    case 514:
                                        m mVar = (m) a3;
                                        long[] jArr2 = new long[mVar.f1176e];
                                        for (int i6 = 0; i6 < mVar.f1176e; i6++) {
                                            jArr2[i6] = b.d.V((ByteBuffer) dVar.f1084c);
                                        }
                                        l lVar = new l(mVar);
                                        lVar.f1172a = jArr2;
                                        lVar.f1173b = fVar.f1152b.a(((short) (mVar.f1175d & 255)) - 1);
                                        fVar.f1154d.put(Short.valueOf(lVar.f1174c), lVar);
                                        b.d.R((ByteBuffer) dVar.f1084c, position2 + (mVar.f1116c - mVar.f1115b));
                                        break;
                                    case 515:
                                        b.d.R((ByteBuffer) dVar.f1084c, position2 + (a3.f1116c - a3.f1115b));
                                        break;
                                    default:
                                        throw new m.a("unexpected chunk type: 0x" + ((int) s4));
                                }
                            } else {
                                ByteBuffer byteBuffer = (ByteBuffer) dVar.f1084c;
                                byteBuffer.position(((ByteBuffer) dVar.f1084c).remaining() + byteBuffer.position());
                            }
                        } else {
                            bVar = null;
                        }
                    }
                    ((g) dVar.f1085d).f1156a.put(Short.valueOf(fVar.f1151a), fVar);
                    i2++;
                }
            }
            this.f974c = (g) dVar.f1085d;
            return;
        }
        this.f974c = new g();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f974c = null;
        HashMap hashMap = this.f972a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void finalize() {
        close();
    }

    public a() {
        this.f972a = null;
        this.f973b = null;
    }
}
