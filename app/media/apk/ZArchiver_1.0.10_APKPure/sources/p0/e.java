package p0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.pdf.PdfRenderer;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.Locale;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.archiver.NArc;
/* loaded from: classes.dex */
public final class e {

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f1183a;

        /* renamed from: b  reason: collision with root package name */
        public final int[] f1184b;

        /* renamed from: c  reason: collision with root package name */
        public final String[] f1185c;

        /* renamed from: d  reason: collision with root package name */
        public int f1186d = 0;

        public a(Bitmap bitmap, int[] iArr, String[] strArr) {
            this.f1183a = bitmap;
            this.f1184b = iArr;
            this.f1185c = strArr;
        }
    }

    public static String a(String str) {
        Locale locale;
        int i2;
        int i3;
        if (str == null) {
            return null;
        }
        try {
            int parseLong = (int) (Long.parseLong(str) / 1000);
            String format = String.format(Locale.ENGLISH, "%02d", Integer.valueOf(parseLong % 60));
            String str2 = String.format(locale, "%02d", Integer.valueOf(i2 % 60)) + ":" + format;
            if ((parseLong / 60) / 60 > 0) {
                return String.format(locale, "%02d", Integer.valueOf(i3 % 60)) + ":" + str2;
            }
            return str2;
        } catch (Exception unused) {
            return "";
        }
    }

    public static a b(int i2, int i3, g0.h hVar) {
        Bitmap bitmap;
        if (hVar.o() && b.d.K(i2, 1)) {
            String r2 = hVar.r();
            try {
                try {
                    if ("apks".equals(b.d.s(r2))) {
                        bitmap = p0.a.e(i3, r2);
                    } else {
                        bitmap = p0.a.f(r2);
                        if (bitmap != null) {
                            try {
                                if (bitmap.getWidth() <= i3) {
                                    bitmap = Bitmap.createScaledBitmap(bitmap, i3, i3, true);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                } catch (OutOfMemoryError unused2) {
                    return null;
                }
            } catch (Exception unused3) {
                bitmap = null;
            }
            if (bitmap != null) {
                return new a(bitmap, null, null);
            }
        }
        return null;
    }

    public static a c(g0.h hVar, int i2, int i3, byte[] bArr) {
        int[] iArr;
        String[] strArr;
        InputStream inputStream;
        Bitmap bitmap;
        InputStream inputStream2 = null;
        if (b.d.K(i2, 2)) {
            iArr = new int[]{R.string.FINFO_BOOK_AUTOR, R.string.FINFO_BOOK_TITLE, R.string.FINFO_MEDIA_GENRE};
            strArr = new String[3];
        } else if (b.d.K(i2, 4)) {
            iArr = new int[]{R.string.FINFO_BOOK_TITLE};
            strArr = new String[1];
        } else {
            iArr = null;
            strArr = null;
        }
        String e2 = hVar.e();
        try {
            if (hVar.g()) {
                NArc c2 = e0.a.m().c();
                if (c2 == null) {
                    return null;
                }
                inputStream = c2.h(b.d.i0(-1, hVar.f924d), hVar.f925e);
            } else if (hVar.m()) {
                inputStream = g0.f.u(hVar).w();
            } else {
                inputStream = g0.f.u(hVar).w();
            }
            try {
            } catch (Exception | OutOfMemoryError unused) {
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                m0.d.d(inputStream2);
                throw th;
            }
        } catch (Exception | OutOfMemoryError unused2) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (inputStream == null) {
            hVar.e();
            m0.d.d(inputStream);
            return null;
        }
        b.c cVar = new b.c(1);
        cVar.b(inputStream, b.d.s(e2), true);
        byte[] bArr2 = (byte[]) cVar.f94e;
        if (bArr2 != null) {
            bitmap = b.c(bArr2, i3, bArr);
        } else {
            bitmap = null;
        }
        if (iArr != null) {
            if (iArr.length > 1) {
                strArr[0] = cVar.a(0);
                strArr[1] = cVar.a(2);
                strArr[2] = cVar.a(3);
            } else {
                String a2 = cVar.a(1);
                String a3 = cVar.a(2);
                if (a3 != null || a2 != null) {
                    StringBuilder sb = new StringBuilder();
                    if (a2 != null) {
                        sb.append(a2);
                        if (a3 != null) {
                            sb.append(" - ");
                            sb.append(a3);
                        }
                    } else {
                        sb.append(a3);
                    }
                    strArr[0] = sb.toString();
                }
            }
        }
        if (bitmap != null || iArr != null) {
            a aVar = new a(bitmap, iArr, strArr);
            m0.d.d(inputStream);
            return aVar;
        }
        m0.d.d(inputStream);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018d A[Catch: all -> 0x0104, Exception | OutOfMemoryError -> 0x0162, TryCatch #16 {Exception | OutOfMemoryError -> 0x0162, all -> 0x0104, blocks: (B:72:0x00f9, B:74:0x00ff, B:81:0x010f, B:84:0x0119, B:86:0x0121, B:88:0x0127, B:103:0x0155, B:109:0x016a, B:91:0x0136, B:94:0x013c, B:118:0x0185, B:121:0x018d, B:133:0x01bf, B:136:0x01d1, B:137:0x01e6, B:139:0x01ea, B:142:0x01ff, B:144:0x0205, B:146:0x020b, B:152:0x0222, B:154:0x0228, B:156:0x022d, B:160:0x0243, B:162:0x0258, B:163:0x025c, B:165:0x0261, B:178:0x028d, B:181:0x0294, B:183:0x0299, B:184:0x02b2, B:186:0x02b9, B:188:0x02ca, B:190:0x02d1, B:191:0x02e2, B:193:0x02e8, B:194:0x02eb, B:199:0x02f8, B:200:0x02fd, B:167:0x0267, B:168:0x0270, B:170:0x0276, B:177:0x028a, B:148:0x0214, B:150:0x0219, B:122:0x0193, B:125:0x0199, B:127:0x01a3, B:128:0x01ae, B:129:0x01b4), top: B:219:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0193 A[Catch: all -> 0x0104, Exception | OutOfMemoryError -> 0x0162, TryCatch #16 {Exception | OutOfMemoryError -> 0x0162, all -> 0x0104, blocks: (B:72:0x00f9, B:74:0x00ff, B:81:0x010f, B:84:0x0119, B:86:0x0121, B:88:0x0127, B:103:0x0155, B:109:0x016a, B:91:0x0136, B:94:0x013c, B:118:0x0185, B:121:0x018d, B:133:0x01bf, B:136:0x01d1, B:137:0x01e6, B:139:0x01ea, B:142:0x01ff, B:144:0x0205, B:146:0x020b, B:152:0x0222, B:154:0x0228, B:156:0x022d, B:160:0x0243, B:162:0x0258, B:163:0x025c, B:165:0x0261, B:178:0x028d, B:181:0x0294, B:183:0x0299, B:184:0x02b2, B:186:0x02b9, B:188:0x02ca, B:190:0x02d1, B:191:0x02e2, B:193:0x02e8, B:194:0x02eb, B:199:0x02f8, B:200:0x02fd, B:167:0x0267, B:168:0x0270, B:170:0x0276, B:177:0x028a, B:148:0x0214, B:150:0x0219, B:122:0x0193, B:125:0x0199, B:127:0x01a3, B:128:0x01ae, B:129:0x01b4), top: B:219:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0205 A[Catch: all -> 0x0104, Exception | OutOfMemoryError -> 0x0162, TryCatch #16 {Exception | OutOfMemoryError -> 0x0162, all -> 0x0104, blocks: (B:72:0x00f9, B:74:0x00ff, B:81:0x010f, B:84:0x0119, B:86:0x0121, B:88:0x0127, B:103:0x0155, B:109:0x016a, B:91:0x0136, B:94:0x013c, B:118:0x0185, B:121:0x018d, B:133:0x01bf, B:136:0x01d1, B:137:0x01e6, B:139:0x01ea, B:142:0x01ff, B:144:0x0205, B:146:0x020b, B:152:0x0222, B:154:0x0228, B:156:0x022d, B:160:0x0243, B:162:0x0258, B:163:0x025c, B:165:0x0261, B:178:0x028d, B:181:0x0294, B:183:0x0299, B:184:0x02b2, B:186:0x02b9, B:188:0x02ca, B:190:0x02d1, B:191:0x02e2, B:193:0x02e8, B:194:0x02eb, B:199:0x02f8, B:200:0x02fd, B:167:0x0267, B:168:0x0270, B:170:0x0276, B:177:0x028a, B:148:0x0214, B:150:0x0219, B:122:0x0193, B:125:0x0199, B:127:0x01a3, B:128:0x01ae, B:129:0x01b4), top: B:219:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0228 A[Catch: all -> 0x0104, Exception | OutOfMemoryError -> 0x0162, TryCatch #16 {Exception | OutOfMemoryError -> 0x0162, all -> 0x0104, blocks: (B:72:0x00f9, B:74:0x00ff, B:81:0x010f, B:84:0x0119, B:86:0x0121, B:88:0x0127, B:103:0x0155, B:109:0x016a, B:91:0x0136, B:94:0x013c, B:118:0x0185, B:121:0x018d, B:133:0x01bf, B:136:0x01d1, B:137:0x01e6, B:139:0x01ea, B:142:0x01ff, B:144:0x0205, B:146:0x020b, B:152:0x0222, B:154:0x0228, B:156:0x022d, B:160:0x0243, B:162:0x0258, B:163:0x025c, B:165:0x0261, B:178:0x028d, B:181:0x0294, B:183:0x0299, B:184:0x02b2, B:186:0x02b9, B:188:0x02ca, B:190:0x02d1, B:191:0x02e2, B:193:0x02e8, B:194:0x02eb, B:199:0x02f8, B:200:0x02fd, B:167:0x0267, B:168:0x0270, B:170:0x0276, B:177:0x028a, B:148:0x0214, B:150:0x0219, B:122:0x0193, B:125:0x0199, B:127:0x01a3, B:128:0x01ae, B:129:0x01b4), top: B:219:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x022d A[Catch: all -> 0x0104, Exception | OutOfMemoryError -> 0x0162, TryCatch #16 {Exception | OutOfMemoryError -> 0x0162, all -> 0x0104, blocks: (B:72:0x00f9, B:74:0x00ff, B:81:0x010f, B:84:0x0119, B:86:0x0121, B:88:0x0127, B:103:0x0155, B:109:0x016a, B:91:0x0136, B:94:0x013c, B:118:0x0185, B:121:0x018d, B:133:0x01bf, B:136:0x01d1, B:137:0x01e6, B:139:0x01ea, B:142:0x01ff, B:144:0x0205, B:146:0x020b, B:152:0x0222, B:154:0x0228, B:156:0x022d, B:160:0x0243, B:162:0x0258, B:163:0x025c, B:165:0x0261, B:178:0x028d, B:181:0x0294, B:183:0x0299, B:184:0x02b2, B:186:0x02b9, B:188:0x02ca, B:190:0x02d1, B:191:0x02e2, B:193:0x02e8, B:194:0x02eb, B:199:0x02f8, B:200:0x02fd, B:167:0x0267, B:168:0x0270, B:170:0x0276, B:177:0x028a, B:148:0x0214, B:150:0x0219, B:122:0x0193, B:125:0x0199, B:127:0x01a3, B:128:0x01ae, B:129:0x01b4), top: B:219:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0258 A[Catch: all -> 0x0104, Exception | OutOfMemoryError -> 0x0162, TryCatch #16 {Exception | OutOfMemoryError -> 0x0162, all -> 0x0104, blocks: (B:72:0x00f9, B:74:0x00ff, B:81:0x010f, B:84:0x0119, B:86:0x0121, B:88:0x0127, B:103:0x0155, B:109:0x016a, B:91:0x0136, B:94:0x013c, B:118:0x0185, B:121:0x018d, B:133:0x01bf, B:136:0x01d1, B:137:0x01e6, B:139:0x01ea, B:142:0x01ff, B:144:0x0205, B:146:0x020b, B:152:0x0222, B:154:0x0228, B:156:0x022d, B:160:0x0243, B:162:0x0258, B:163:0x025c, B:165:0x0261, B:178:0x028d, B:181:0x0294, B:183:0x0299, B:184:0x02b2, B:186:0x02b9, B:188:0x02ca, B:190:0x02d1, B:191:0x02e2, B:193:0x02e8, B:194:0x02eb, B:199:0x02f8, B:200:0x02fd, B:167:0x0267, B:168:0x0270, B:170:0x0276, B:177:0x028a, B:148:0x0214, B:150:0x0219, B:122:0x0193, B:125:0x0199, B:127:0x01a3, B:128:0x01ae, B:129:0x01b4), top: B:219:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0261 A[Catch: all -> 0x0104, Exception | OutOfMemoryError -> 0x0162, TryCatch #16 {Exception | OutOfMemoryError -> 0x0162, all -> 0x0104, blocks: (B:72:0x00f9, B:74:0x00ff, B:81:0x010f, B:84:0x0119, B:86:0x0121, B:88:0x0127, B:103:0x0155, B:109:0x016a, B:91:0x0136, B:94:0x013c, B:118:0x0185, B:121:0x018d, B:133:0x01bf, B:136:0x01d1, B:137:0x01e6, B:139:0x01ea, B:142:0x01ff, B:144:0x0205, B:146:0x020b, B:152:0x0222, B:154:0x0228, B:156:0x022d, B:160:0x0243, B:162:0x0258, B:163:0x025c, B:165:0x0261, B:178:0x028d, B:181:0x0294, B:183:0x0299, B:184:0x02b2, B:186:0x02b9, B:188:0x02ca, B:190:0x02d1, B:191:0x02e2, B:193:0x02e8, B:194:0x02eb, B:199:0x02f8, B:200:0x02fd, B:167:0x0267, B:168:0x0270, B:170:0x0276, B:177:0x028a, B:148:0x0214, B:150:0x0219, B:122:0x0193, B:125:0x0199, B:127:0x01a3, B:128:0x01ae, B:129:0x01b4), top: B:219:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ff A[Catch: all -> 0x0104, Exception | OutOfMemoryError -> 0x0162, TryCatch #16 {Exception | OutOfMemoryError -> 0x0162, all -> 0x0104, blocks: (B:72:0x00f9, B:74:0x00ff, B:81:0x010f, B:84:0x0119, B:86:0x0121, B:88:0x0127, B:103:0x0155, B:109:0x016a, B:91:0x0136, B:94:0x013c, B:118:0x0185, B:121:0x018d, B:133:0x01bf, B:136:0x01d1, B:137:0x01e6, B:139:0x01ea, B:142:0x01ff, B:144:0x0205, B:146:0x020b, B:152:0x0222, B:154:0x0228, B:156:0x022d, B:160:0x0243, B:162:0x0258, B:163:0x025c, B:165:0x0261, B:178:0x028d, B:181:0x0294, B:183:0x0299, B:184:0x02b2, B:186:0x02b9, B:188:0x02ca, B:190:0x02d1, B:191:0x02e2, B:193:0x02e8, B:194:0x02eb, B:199:0x02f8, B:200:0x02fd, B:167:0x0267, B:168:0x0270, B:170:0x0276, B:177:0x028a, B:148:0x0214, B:150:0x0219, B:122:0x0193, B:125:0x0199, B:127:0x01a3, B:128:0x01ae, B:129:0x01b4), top: B:219:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0121 A[Catch: all -> 0x0104, Exception | OutOfMemoryError -> 0x0162, TryCatch #16 {Exception | OutOfMemoryError -> 0x0162, all -> 0x0104, blocks: (B:72:0x00f9, B:74:0x00ff, B:81:0x010f, B:84:0x0119, B:86:0x0121, B:88:0x0127, B:103:0x0155, B:109:0x016a, B:91:0x0136, B:94:0x013c, B:118:0x0185, B:121:0x018d, B:133:0x01bf, B:136:0x01d1, B:137:0x01e6, B:139:0x01ea, B:142:0x01ff, B:144:0x0205, B:146:0x020b, B:152:0x0222, B:154:0x0228, B:156:0x022d, B:160:0x0243, B:162:0x0258, B:163:0x025c, B:165:0x0261, B:178:0x028d, B:181:0x0294, B:183:0x0299, B:184:0x02b2, B:186:0x02b9, B:188:0x02ca, B:190:0x02d1, B:191:0x02e2, B:193:0x02e8, B:194:0x02eb, B:199:0x02f8, B:200:0x02fd, B:167:0x0267, B:168:0x0270, B:170:0x0276, B:177:0x028a, B:148:0x0214, B:150:0x0219, B:122:0x0193, B:125:0x0199, B:127:0x01a3, B:128:0x01ae, B:129:0x01b4), top: B:219:0x00f9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p0.e.a d(g0.h r20, long r21, int r23, int r24, byte[] r25) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.e.d(g0.h, long, int, int, byte[]):p0.e$a");
    }

    public static Bitmap e(d dVar, int i2, byte[] bArr) {
        byte[] thumbnail;
        int h2;
        try {
            if (!dVar.hasThumbnail() || (thumbnail = dVar.getThumbnail()) == null) {
                return null;
            }
            Bitmap c2 = b.c(thumbnail, i2, bArr);
            if (c2 != null && (h2 = h(dVar)) != 0) {
                return b.f(c2, h2);
            }
            return c2;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:101|102|(6:104|105|106|(5:123|(5:126|(2:128|(1:132))(1:141)|135|(1:137)(1:138)|124)|142|143|(0)(0))|144|145)|147|149|150|(1:152)(1:160)|153|(3:155|156|157)|159|144|145) */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x022e, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x022f, code lost:
        r14 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02e6, code lost:
        if (r3 == null) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x055c, code lost:
        if (m0.d.j(r0) == false) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010e, code lost:
        if (r1 != null) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f1 A[Catch: all -> 0x0231, Exception -> 0x0242, TRY_LEAVE, TryCatch #6 {all -> 0x0231, blocks: (B:89:0x0188, B:92:0x0190, B:94:0x019f, B:96:0x01a5, B:98:0x01ab, B:100:0x01b1, B:103:0x01b9, B:106:0x01c7, B:112:0x01d4, B:114:0x01da, B:116:0x01e2, B:124:0x01f1, B:125:0x01f6), top: B:391:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x037e A[Catch: all -> 0x03a2, Exception | OutOfMemoryError -> 0x047d, TryCatch #2 {all -> 0x03a2, blocks: (B:206:0x032f, B:221:0x035d, B:230:0x037e, B:243:0x03aa, B:246:0x03af, B:250:0x03c3, B:252:0x03ca, B:254:0x03e4, B:256:0x03fe, B:258:0x0401, B:260:0x0406, B:261:0x040a, B:264:0x0413, B:247:0x03b6, B:233:0x038d, B:235:0x0393, B:237:0x039b, B:227:0x036e), top: B:387:0x032f }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0413 A[Catch: all -> 0x03a2, Exception | OutOfMemoryError -> 0x047e, TRY_LEAVE, TryCatch #2 {all -> 0x03a2, blocks: (B:206:0x032f, B:221:0x035d, B:230:0x037e, B:243:0x03aa, B:246:0x03af, B:250:0x03c3, B:252:0x03ca, B:254:0x03e4, B:256:0x03fe, B:258:0x0401, B:260:0x0406, B:261:0x040a, B:264:0x0413, B:247:0x03b6, B:233:0x038d, B:235:0x0393, B:237:0x039b, B:227:0x036e), top: B:387:0x032f }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0519 A[Catch: Exception | OutOfMemoryError -> 0x05d4, TryCatch #0 {Exception | OutOfMemoryError -> 0x05d4, blocks: (B:310:0x04c8, B:312:0x04da, B:316:0x04e6, B:329:0x0519, B:331:0x051f, B:358:0x0597, B:360:0x059e, B:364:0x05ad, B:367:0x05c0, B:368:0x05cd, B:361:0x05a5, B:319:0x04f9, B:320:0x0501, B:322:0x050c, B:325:0x0510, B:333:0x0528, B:336:0x0534, B:339:0x053d, B:341:0x0543, B:345:0x0561, B:347:0x0567, B:349:0x056f, B:355:0x057f), top: B:385:0x04c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p0.e.a f(g0.h r19, long r20, int r22, int r23, int r24, byte[] r25) {
        /*
            Method dump skipped, instructions count: 1518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.e.f(g0.h, long, int, int, int, byte[]):p0.e$a");
    }

    public static Bitmap g(PdfRenderer pdfRenderer, int i2) {
        PdfRenderer.Page openPage;
        try {
            if (pdfRenderer.getPageCount() > 0 && (openPage = pdfRenderer.openPage(0)) != null && openPage.getHeight() != 0 && openPage.getWidth() != 0) {
                float f2 = i2;
                float max = Math.max(f2 / openPage.getHeight(), f2 / openPage.getWidth());
                Matrix matrix = new Matrix();
                matrix.setScale(max, max);
                Bitmap createBitmap = Bitmap.createBitmap((int) (openPage.getWidth() * max), (int) (openPage.getHeight() * max), Bitmap.Config.ARGB_8888);
                openPage.render(createBitmap, null, matrix, 1);
                openPage.close();
                Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap.getWidth(), createBitmap.getHeight(), createBitmap.getConfig());
                createBitmap2.eraseColor(-1);
                new Canvas(createBitmap2).drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                createBitmap.recycle();
                return createBitmap2;
            }
        } catch (Exception | OutOfMemoryError unused) {
        }
        return null;
    }

    public static int h(d dVar) {
        int attributeInt = dVar.getAttributeInt("Orientation", 1);
        if (attributeInt != 3) {
            if (attributeInt != 6) {
                if (attributeInt != 8) {
                    return 0;
                }
                return 270;
            }
            return 90;
        }
        return 180;
    }

    public static ParcelFileDescriptor i(g0.h hVar, long j2) {
        NArc c2;
        try {
            if (hVar.o()) {
                return g0.f.u(hVar).v(268435456);
            }
            if (Build.VERSION.SDK_INT < 26 || !hVar.g() || j2 == 0 || j2 > 524288 || (c2 = e0.a.m().c()) == null) {
                return null;
            }
            String str = hVar.f924d;
            if (str != null) {
                return c2.d(Integer.parseInt(str), null, 524288);
            }
            return c2.d(-1, hVar.f925e, 524288);
        } catch (Exception unused) {
        }
        return null;
    }

    public static InputStream j(g0.h hVar, long j2, boolean z2) {
        NArc c2;
        if (hVar.o()) {
            return g0.f.u(hVar).w();
        }
        if (Build.VERSION.SDK_INT >= 26 && hVar.g() && j2 != 0 && j2 <= 31457280) {
            if (z2) {
                c2 = NArc.l(hVar.f923c);
            } else {
                c2 = e0.a.m().c();
            }
            if (c2 == null) {
                return null;
            }
            d0.f h2 = c2.h(b.d.i0(-1, hVar.f924d), hVar.f925e);
            if (h2 != null && z2) {
                h2.f439f = true;
            }
            return h2;
        }
        return null;
    }
}
