package p0;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Xml;
import e.d;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZArchiver;
import ru.zdevs.zarchiver.activity.InstallApkDlg;
import ru.zdevs.zarchiver.archiver.NArc;
import ru.zdevs.zarchiver.io.SAF;
import w0.c;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: p0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0023a extends Exception {
        public C0023a(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends Exception {

        /* renamed from: a  reason: collision with root package name */
        public final Intent f1177a;

        public b(Intent intent) {
            this.f1177a = intent;
        }
    }

    public static void a(Context context) {
        try {
            PackageInstaller packageInstaller = context.getPackageManager().getPackageInstaller();
            for (PackageInstaller.SessionInfo sessionInfo : packageInstaller.getMySessions()) {
                packageInstaller.abandonSession(sessionInfo.getSessionId());
            }
        } catch (Exception unused) {
        }
    }

    public static Bitmap b(Drawable drawable, Drawable drawable2, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            AdaptiveIconDrawable adaptiveIconDrawable = new AdaptiveIconDrawable(drawable, drawable2);
            Bitmap createBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            adaptiveIconDrawable.setBounds(0, 0, i2, i2);
            adaptiveIconDrawable.draw(canvas);
            return createBitmap;
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(createBitmap2);
        float f2 = i2 / 2;
        canvas2.scale(1.6f, 1.6f, f2, f2);
        if (drawable != null) {
            drawable.setBounds(0, 0, i2, i2);
            drawable.draw(canvas2);
        }
        drawable2.setBounds(0, 0, i2, i2);
        drawable2.draw(canvas2);
        return createBitmap2;
    }

    public static Drawable c(k.a aVar, String str, byte[] bArr) {
        if (bArr != null) {
            try {
                if (str.endsWith(".xml")) {
                    return k(aVar, bArr);
                }
            } catch (Exception unused) {
                return null;
            }
        }
        if (bArr != null && str.startsWith("res/")) {
            return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        }
        return new ColorDrawable(((int) Long.parseLong(str, 16)) | (-16777216));
    }

    public static Bitmap d(k.a aVar, int i2) {
        boolean z2;
        byte[] a2;
        byte[] a3;
        byte[] a4;
        Drawable c2;
        try {
            l.a aVar2 = aVar.f975d;
            if (aVar2 != null && aVar2.f1010a != null) {
                z2 = true;
            } else {
                z2 = false;
            }
        } catch (Exception unused) {
        }
        if (!z2) {
            return null;
        }
        List<l.b> list = aVar.f976e;
        if (list.isEmpty()) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            for (l.b bVar : list) {
                String str = bVar.f1022a;
                if (str.endsWith(".xml") && (a3 = aVar.a(str)) != null) {
                    n.a aVar3 = new n.a();
                    n.b bVar2 = new n.b(ByteBuffer.wrap(a3), aVar.f974c);
                    Locale locale = Locale.US;
                    if (locale != null) {
                        bVar2.f1077f = locale;
                    }
                    bVar2.f1075d = aVar3;
                    bVar2.a();
                    String str2 = aVar3.f1070c;
                    String str3 = aVar3.f1071d;
                    if (str2 == null && str3 == null) {
                        e.d k2 = k(aVar, a3);
                        if (k2 != null) {
                            return b(null, k2, i2);
                        }
                    } else if (str2 != null && (a4 = aVar.a(str2)) != null && (c2 = c(aVar, str2, a4)) != null) {
                        return b(c(aVar, str3, aVar.a(str3)), c2, i2);
                    }
                }
            }
        }
        for (l.b bVar3 : list) {
            String str4 = bVar3.f1022a;
            if (!str4.endsWith(".xml") && (a2 = aVar.a(str4)) != null) {
                return BitmapFactory.decodeByteArray(a2, 0, a2.length);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable, k.a] */
    public static Bitmap e(int i2, String str) {
        ZipFile zipFile;
        ZipFile zipFile2;
        ?? r2;
        ZipEntry entry;
        ZipFile zipFile3 = null;
        try {
            zipFile2 = new ZipFile(new File(str), 1);
            try {
                entry = zipFile2.getEntry("icon.png");
            } catch (Exception unused) {
                r2 = 0;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception unused2) {
            zipFile2 = null;
            r2 = 0;
        } catch (Throwable th2) {
            th = th2;
            zipFile = null;
        }
        if (entry != null) {
            Bitmap decodeStream = BitmapFactory.decodeStream(zipFile2.getInputStream(entry));
            m0.d.f(zipFile2);
            return decodeStream;
        }
        Enumeration<? extends ZipEntry> entries = zipFile2.entries();
        while (entries.hasMoreElements()) {
            ZipEntry nextElement = entries.nextElement();
            String name = nextElement.getName();
            if (!name.startsWith("split_") && name.endsWith(".apk")) {
                r2 = new k.a(zipFile2.getInputStream(nextElement), 1);
                try {
                    Bitmap d2 = d(r2, i2);
                    m0.d.f(zipFile2);
                    m0.d.d(r2);
                    return d2;
                } catch (Exception unused3) {
                    m0.d.f(zipFile2);
                    m0.d.d(r2);
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    zipFile3 = r2;
                    zipFile = zipFile3;
                    zipFile3 = zipFile2;
                    m0.d.f(zipFile3);
                    m0.d.d(zipFile);
                    throw th;
                }
            }
        }
        m0.d.f(zipFile2);
        return null;
    }

    public static Bitmap f(String str) {
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        try {
            zipFile = new ZipFile(new File(str), 1);
            try {
                ZipEntry entry = zipFile.getEntry("icon.png");
                if (entry == null) {
                    m0.d.f(zipFile);
                    return null;
                }
                Bitmap decodeStream = BitmapFactory.decodeStream(zipFile.getInputStream(entry));
                m0.d.f(zipFile);
                return decodeStream;
            } catch (Exception unused) {
                m0.d.f(zipFile);
                return null;
            } catch (Throwable th) {
                th = th;
                zipFile2 = zipFile;
                m0.d.f(zipFile2);
                throw th;
            }
        } catch (Exception unused2) {
            zipFile = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean g(g0.h hVar) {
        if (Build.VERSION.SDK_INT >= 26 && !g1.h.b()) {
            Intent intent = new Intent(ZApp.f1281c, InstallApkDlg.class);
            intent.putExtra("apk_path", hVar);
            throw new b(intent);
        }
        return h(hVar, new g0.h[]{hVar});
    }

    public static boolean h(g0.h hVar, g0.h[] hVarArr) {
        int i2;
        PackageInstaller packageInstaller;
        ZApp e2;
        long j2;
        byte[] bArr;
        PackageInstaller.Session session = null;
        try {
            e2 = ZApp.e();
            packageInstaller = e2.getPackageManager().getPackageInstaller();
            try {
                PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 26) {
                    sessionParams.setInstallReason(4);
                }
                if (i3 >= 33) {
                    sessionParams.setPackageSource(3);
                }
                sessionParams.setInstallLocation(0);
                j2 = 0;
                long j3 = 0;
                for (g0.h hVar2 : hVarArr) {
                    long o2 = g0.f.u(hVar2).o();
                    if (o2 > 0) {
                        j3 += o2;
                    }
                }
                sessionParams.setSize(j3);
                bArr = new byte[65536];
                i2 = packageInstaller.createSession(sessionParams);
            } catch (Throwable unused) {
                i2 = 0;
            }
        } catch (Throwable unused2) {
            i2 = 0;
            packageInstaller = null;
        }
        try {
            session = packageInstaller.openSession(i2);
            ZApp d2 = ZApp.d();
            if (d2 != null) {
                d2.h();
            }
            int length = hVarArr.length;
            int i4 = 0;
            while (i4 < length) {
                g0.h hVar3 = hVarArr[i4];
                g0.f u2 = g0.f.u(hVar3);
                long o3 = u2.o();
                if (o3 <= j2) {
                    o3 = -1;
                }
                long j4 = o3;
                InputStream w2 = u2.w();
                int i5 = length;
                int i6 = i4;
                OutputStream openWrite = session.openWrite(hVar3.e(), 0L, j4);
                while (true) {
                    int read = w2.read(bArr);
                    if (read >= 0) {
                        openWrite.write(bArr, 0, read);
                    }
                }
                session.fsync(openWrite);
                w2.close();
                openWrite.close();
                i4 = i6 + 1;
                length = i5;
                j2 = 0;
            }
            session.commit(PendingIntent.getActivity(e2, 0, new Intent("ru.zdevs.zarchiver.APP_INSTALL_RESULT", hVar.s(), e2, ZArchiver.class), 167772160).getIntentSender());
            session.close();
            return true;
        } catch (Throwable unused3) {
            if (session != null) {
                try {
                    try {
                        session.abandon();
                    } catch (Exception unused4) {
                    }
                } finally {
                    if (session != null) {
                        session.close();
                    }
                }
            }
            if (packageInstaller != null && i2 != 0) {
                try {
                    packageInstaller.abandonSession(i2);
                } catch (Exception unused5) {
                }
            }
            return false;
        }
    }

    public static boolean i(g0.h hVar, String[] strArr) {
        if (hVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26 && !g1.h.b()) {
            Intent intent = new Intent(ZApp.f1281c, InstallApkDlg.class);
            intent.putExtra("dir_path", hVar);
            intent.putExtra("name_list", strArr);
            throw new b(intent);
        }
        String str = strArr[0];
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str2 : strArr) {
            if (str.length() < str2.length()) {
                str = str2;
            }
            arrayList.add(new g0.h(str2, hVar));
        }
        return h(new g0.h(str, hVar), (g0.h[]) arrayList.toArray(new g0.h[0]));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0127 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013f A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean j(g0.h r24, java.lang.Class<?> r25) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.j(g0.h, java.lang.Class):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e.d k(k.a aVar, byte[] bArr) {
        k.c cVar;
        int i2;
        int i3;
        int i4;
        e.d dVar = null;
        try {
            Class<?> cls = Class.forName("android.content.res.XmlBlock");
            int i5 = 1;
            int i6 = 0;
            Constructor<?> constructor = cls.getConstructor(byte[].class);
            Method declaredMethod = cls.getDeclaredMethod("newParser", new Class[0]);
            constructor.setAccessible(true);
            declaredMethod.setAccessible(true);
            XmlPullParser xmlPullParser = (XmlPullParser) declaredMethod.invoke(constructor.newInstance(bArr), new Object[0]);
            if (xmlPullParser == null) {
                return null;
            }
            AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
            while (xmlPullParser.next() == 0) {
                dVar = null;
            }
            p.g gVar = aVar.f974c;
            if (gVar == null) {
                cVar = dVar;
            } else {
                cVar = new k.c(gVar);
            }
            try {
                e.d dVar2 = new e.d();
                d.f fVar = dVar2.f480a;
                fVar.f528b = new d.e();
                e.c a2 = cVar.a(asAttributeSet, e.a.f470a, e.a.f471b);
                d.e eVar = dVar2.f480a.f528b;
                k.d dVar3 = (k.d) a2;
                eVar.f522j = dVar3.c(eVar.f522j, 4);
                float c2 = dVar3.c(eVar.f523k, 5);
                eVar.f523k = c2;
                if (eVar.f522j > 0.0f) {
                    if (c2 > 0.0f) {
                        int i7 = 2;
                        eVar.f520h = dVar3.b(eVar.f520h, 2);
                        float b2 = dVar3.b(eVar.f521i, 1);
                        eVar.f521i = b2;
                        if (eVar.f520h > 0.0f) {
                            if (b2 > 0.0f) {
                                int i8 = 3;
                                eVar.f524l = (int) (dVar3.c(eVar.f524l / 255.0f, 3) * 255.0f);
                                String e2 = dVar3.e(0);
                                if (e2 != null) {
                                    eVar.f525m = e2;
                                    eVar.f526n.put(e2, eVar);
                                }
                                fVar.f527a = dVar2.getChangingConfigurations();
                                fVar.f531e = true;
                                d.f fVar2 = dVar2.f480a;
                                d.e eVar2 = fVar2.f528b;
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(eVar2.f519g);
                                int eventType = xmlPullParser.getEventType();
                                int depth = xmlPullParser.getDepth() + 1;
                                boolean z2 = true;
                                while (eventType != i5 && (xmlPullParser.getDepth() >= depth || eventType != i8)) {
                                    if (eventType == i7) {
                                        String name = xmlPullParser.getName();
                                        d.c cVar2 = (d.c) arrayDeque.peek();
                                        if (cVar2 != null) {
                                            boolean equals = "path".equals(name);
                                            ArrayList<Object> arrayList = cVar2.f498b;
                                            ArrayMap arrayMap = eVar2.f526n;
                                            if (equals) {
                                                d.b bVar = new d.b();
                                                k.d dVar4 = (k.d) cVar.a(asAttributeSet, e.a.f474e, e.a.f475f);
                                                String e3 = dVar4.e(i7);
                                                if (e3 != null) {
                                                    bVar.f509a = d.a.a(e3);
                                                    String e4 = dVar4.e(i6);
                                                    if (e4 != null) {
                                                        bVar.f510b = e4;
                                                    }
                                                    bVar.f487f = dVar4.a(1, bVar.f487f);
                                                    bVar.f490i = dVar4.c(bVar.f490i, 12);
                                                    int d2 = dVar4.d(8, -1);
                                                    Paint.Cap cap = bVar.f494m;
                                                    if (d2 != 0) {
                                                        if (d2 != 1) {
                                                            if (d2 == i7) {
                                                                cap = Paint.Cap.SQUARE;
                                                            }
                                                        } else {
                                                            cap = Paint.Cap.ROUND;
                                                        }
                                                    } else {
                                                        cap = Paint.Cap.BUTT;
                                                    }
                                                    bVar.f494m = cap;
                                                    int d3 = dVar4.d(9, -1);
                                                    Paint.Join join = bVar.f495n;
                                                    if (d3 != 0) {
                                                        if (d3 != 1) {
                                                            if (d3 == i7) {
                                                                join = Paint.Join.BEVEL;
                                                            }
                                                        } else {
                                                            join = Paint.Join.ROUND;
                                                        }
                                                    } else {
                                                        join = Paint.Join.MITER;
                                                    }
                                                    bVar.f495n = join;
                                                    bVar.f496o = dVar4.c(bVar.f496o, 10);
                                                    bVar.f485d = dVar4.a(3, bVar.f485d);
                                                    bVar.f488g = dVar4.c(bVar.f488g, 11);
                                                    bVar.f486e = dVar4.c(bVar.f486e, 4);
                                                    bVar.f492k = dVar4.c(bVar.f492k, 6);
                                                    bVar.f493l = dVar4.c(bVar.f493l, 7);
                                                    bVar.f491j = dVar4.c(bVar.f491j, 5);
                                                    bVar.f489h = dVar4.d(13, bVar.f489h);
                                                }
                                                arrayList.add(bVar);
                                                String str = bVar.f510b;
                                                if (str != null) {
                                                    arrayMap.put(str, bVar);
                                                }
                                                fVar2.f527a |= bVar.f511c;
                                                i3 = 1;
                                                i2 = 3;
                                                z2 = false;
                                            } else {
                                                if ("clip-path".equals(name)) {
                                                    d.a aVar2 = new d.a();
                                                    k.d dVar5 = (k.d) cVar.a(asAttributeSet, e.a.f476g, e.a.f477h);
                                                    String e5 = dVar5.e(0);
                                                    if (e5 != null) {
                                                        aVar2.f510b = e5;
                                                    }
                                                    String e6 = dVar5.e(1);
                                                    if (e6 != null) {
                                                        aVar2.f509a = d.a.a(e6);
                                                    }
                                                    arrayList.add(aVar2);
                                                    String str2 = aVar2.f510b;
                                                    if (str2 != null) {
                                                        arrayMap.put(str2, aVar2);
                                                    }
                                                    fVar2.f527a |= aVar2.f511c;
                                                } else if ("group".equals(name)) {
                                                    d.c cVar3 = new d.c();
                                                    k.d dVar6 = (k.d) cVar.a(asAttributeSet, e.a.f472c, e.a.f473d);
                                                    cVar3.f499c = dVar6.c(cVar3.f499c, 5);
                                                    i4 = 1;
                                                    cVar3.f500d = dVar6.c(cVar3.f500d, 1);
                                                    cVar3.f501e = dVar6.c(cVar3.f501e, i7);
                                                    cVar3.f502f = dVar6.c(cVar3.f502f, 3);
                                                    cVar3.f503g = dVar6.c(cVar3.f503g, 4);
                                                    cVar3.f504h = dVar6.c(cVar3.f504h, 6);
                                                    cVar3.f505i = dVar6.c(cVar3.f505i, 7);
                                                    String e7 = dVar6.e(0);
                                                    if (e7 != null) {
                                                        cVar3.f508l = e7;
                                                    }
                                                    Matrix matrix = cVar3.f506j;
                                                    matrix.reset();
                                                    matrix.postTranslate(-cVar3.f500d, -cVar3.f501e);
                                                    matrix.postScale(cVar3.f502f, cVar3.f503g);
                                                    matrix.postRotate(cVar3.f499c, 0.0f, 0.0f);
                                                    matrix.postTranslate(cVar3.f504h + cVar3.f500d, cVar3.f505i + cVar3.f501e);
                                                    arrayList.add(cVar3);
                                                    arrayDeque.push(cVar3);
                                                    String str3 = cVar3.f508l;
                                                    if (str3 != null) {
                                                        arrayMap.put(str3, cVar3);
                                                    }
                                                    fVar2.f527a |= cVar3.f507k;
                                                    i3 = i4;
                                                    i2 = 3;
                                                }
                                                i4 = 1;
                                                i3 = i4;
                                                i2 = 3;
                                            }
                                        }
                                    } else {
                                        int i9 = i5;
                                        i2 = i8;
                                        i3 = i9;
                                        if (eventType == i2 && "group".equals(xmlPullParser.getName())) {
                                            arrayDeque.pop();
                                        }
                                    }
                                    eventType = xmlPullParser.next();
                                    i6 = 0;
                                    i7 = 2;
                                    int i10 = i2;
                                    i5 = i3;
                                    i8 = i10;
                                }
                                if (!z2) {
                                    return dVar2;
                                }
                                throw new XmlPullParserException("no path defined");
                            }
                            throw new XmlPullParserException("<vector> tag requires height > 0");
                        }
                        throw new XmlPullParserException("<vector> tag requires width > 0");
                    }
                    throw new XmlPullParserException("<vector> tag requires viewportHeight > 0");
                }
                throw new XmlPullParserException("<vector> tag requires viewportWidth > 0");
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return dVar;
        }
    }

    public static int l(ru.zdevs.zarchiver.c cVar, g0.h hVar) {
        NArc nArc;
        d0.f fVar;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        g0.h n2;
        try {
            nArc = NArc.k(hVar.r(), "zip", null);
            try {
                if (nArc != null) {
                    fVar = nArc.h(-1, "manifest.json");
                    try {
                        if (fVar != null) {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fVar));
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                sb.append(readLine);
                                sb.append('\n');
                            }
                            str = sb.toString();
                            try {
                                nArc.b(fVar);
                            } catch (Exception unused) {
                            }
                            if (str != null) {
                                g0.h hVar2 = new g0.h(w0.c.i().f2054b);
                                int a2 = s0.b.a();
                                if (a2 > 0) {
                                    str2 = "\\-y\\-mmt=" + a2;
                                } else {
                                    str2 = "\\-y";
                                }
                                try {
                                    JSONArray jSONArray = (JSONArray) new JSONObject(new JSONTokener(str)).opt("expansions");
                                    if (jSONArray != null) {
                                        int length = jSONArray.length();
                                        arrayList = new ArrayList(length);
                                        arrayList2 = new ArrayList(length);
                                        arrayList3 = new ArrayList(length);
                                        arrayList4 = new ArrayList(length);
                                        for (int i2 = 0; i2 < length; i2++) {
                                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                                            if ("EXTERNAL_STORAGE".equalsIgnoreCase(jSONObject.getString("install_location"))) {
                                                String string = jSONObject.getString("file");
                                                String string2 = jSONObject.getString("install_path");
                                                if (string.length() >= 2 && string2.length() >= 2) {
                                                    arrayList.add(b.d.y(string));
                                                    arrayList2.add("\\" + string);
                                                    arrayList3.add(new g0.h(b.d.A(string2), hVar2));
                                                    if (string.indexOf(47) > 0) {
                                                        arrayList4.add(str2 + "\\-z" + b.d.A(string));
                                                    } else {
                                                        arrayList4.add(str2);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        arrayList = null;
                                        arrayList2 = null;
                                        arrayList3 = null;
                                        arrayList4 = null;
                                    }
                                    if (arrayList2 != null && arrayList2.size() != 0) {
                                        if (cVar == null) {
                                            return 3;
                                        }
                                        Iterator it = arrayList3.iterator();
                                        int i3 = 0;
                                        while (it.hasNext()) {
                                            g0.h hVar3 = (g0.h) it.next();
                                            String str3 = hVar3.f923c;
                                            c.a f2 = w0.f.f(str3);
                                            if (f2 != null) {
                                                if (s0.b.f(67108864)) {
                                                    i3 |= 1;
                                                } else if (Build.VERSION.SDK_INT < 33 || !str3.contains("/Android/obb/")) {
                                                    String b2 = f2.b(str3);
                                                    String i4 = SAF.i(b2);
                                                    if (i4 == null || !f2.d(i4) || (n2 = SAF.n(f2, b2)) == null) {
                                                        return 2;
                                                    }
                                                    hVar3.p(n2.f923c);
                                                    hVar3.q(n2.f921a);
                                                }
                                            }
                                            g0.f.u(hVar3).s(null);
                                        }
                                        int i5 = i3 | 64;
                                        ru.zdevs.zarchiver.service.c cVar2 = cVar.f1522a.get();
                                        if (cVar2 != null) {
                                            try {
                                                if (arrayList.size() == 1) {
                                                    cVar2.ArchiveExtract((String) arrayList.get(0), hVar, (String) arrayList4.get(0), (String) arrayList2.get(0), (g0.h) arrayList3.get(0), i5);
                                                } else {
                                                    ArrayList arrayList5 = new ArrayList();
                                                    int size = arrayList.size();
                                                    for (int i6 = 0; i6 < size; i6++) {
                                                        arrayList5.add(hVar);
                                                    }
                                                    cVar2.ArchiveExtractMulti(arrayList, arrayList5, arrayList4, arrayList2, arrayList3, i5);
                                                }
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        return 1;
                                    }
                                    return 0;
                                } catch (JSONException e2) {
                                    throw new C0023a("manifest.json: " + e2.getMessage());
                                }
                            }
                            throw new C0023a("Bad manifest.json");
                        }
                        throw new C0023a("manifest.json not found");
                    } catch (Throwable th) {
                        th = th;
                        if (nArc != null) {
                            try {
                                nArc.b(fVar);
                            } catch (Exception unused3) {
                                str = null;
                            }
                        }
                        throw th;
                    }
                } else {
                    throw new C0023a("XAPK file not found");
                }
            } catch (Throwable th2) {
                th = th2;
                fVar = null;
            }
        } catch (Throwable th3) {
            th = th3;
            nArc = null;
            fVar = null;
        }
    }
}
