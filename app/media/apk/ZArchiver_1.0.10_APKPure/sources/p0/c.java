package p0;

import android.util.Xml;
import java.util.zip.ZipInputStream;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: classes.dex */
public final class c {

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f1178a;

        /* renamed from: b  reason: collision with root package name */
        public String f1179b;

        /* renamed from: c  reason: collision with root package name */
        public String f1180c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r4 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
        r4 = new p0.c.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        c(r0, r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p0.c.a a(java.io.InputStream r4) {
        /*
            java.util.zip.ZipInputStream r0 = new java.util.zip.ZipInputStream
            r0.<init>(r4)
            r4 = 0
        L6:
            java.util.zip.ZipEntry r1 = r0.getNextEntry()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            if (r1 == 0) goto L4d
            java.lang.String r2 = "meta.xml"
            java.lang.String r3 = r1.getName()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            if (r2 == 0) goto L24
            if (r4 != 0) goto L20
            p0.c$a r1 = new p0.c$a     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            r1.<init>()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            r4 = r1
        L20:
            c(r0, r4)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            goto L4d
        L24:
            java.lang.String r2 = "docProps/app.xml"
            java.lang.String r3 = r1.getName()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            if (r2 != 0) goto L3c
            java.lang.String r2 = "docProps/core.xml"
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            if (r1 == 0) goto L6
        L3c:
            if (r4 != 0) goto L44
            p0.c$a r1 = new p0.c$a     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            r1.<init>()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            r4 = r1
        L44:
            b(r0, r4)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4d
            goto L6
        L48:
            r4 = move-exception
            m0.d.d(r0)
            throw r4
        L4d:
            m0.d.d(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.c.a(java.io.InputStream):p0.c$a");
    }

    public static void b(ZipInputStream zipInputStream, a aVar) {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        newPullParser.setInput(zipInputStream, null);
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (newPullParser.getEventType() == 3) {
                if (newPullParser.getName().equalsIgnoreCase("coreProperties")) {
                    return;
                }
            } else if (newPullParser.getEventType() == 2) {
                String name = newPullParser.getName();
                if (("creator".equalsIgnoreCase(name) && aVar.f1178a == null) || "lastModifiedBy".equalsIgnoreCase(name)) {
                    z3 = false;
                    z4 = false;
                    z2 = true;
                } else if ("Pages".equalsIgnoreCase(name)) {
                    z2 = false;
                    z4 = false;
                    z3 = true;
                } else {
                    z2 = false;
                    z3 = false;
                    if ("title".equalsIgnoreCase(name)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            } else if (newPullParser.getEventType() == 4) {
                if (z2) {
                    aVar.f1178a = newPullParser.getText();
                } else if (z3) {
                    aVar.f1180c = newPullParser.getText();
                } else if (z4) {
                    aVar.f1179b = newPullParser.getText();
                }
            }
        }
    }

    public static void c(ZipInputStream zipInputStream, a aVar) {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        newPullParser.setInput(zipInputStream, null);
        boolean z2 = false;
        boolean z3 = false;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (newPullParser.getEventType() == 3) {
                if (newPullParser.getName().equalsIgnoreCase("meta")) {
                    return;
                }
            } else if (newPullParser.getEventType() == 2) {
                String name = newPullParser.getName();
                if (("initial-creator".equalsIgnoreCase(name) && aVar.f1178a == null) || "creator".equalsIgnoreCase(name)) {
                    z3 = false;
                    z2 = true;
                } else if ("title".equalsIgnoreCase(name)) {
                    z2 = false;
                    z3 = true;
                } else {
                    if ("document-statistic".equalsIgnoreCase(name)) {
                        int attributeCount = newPullParser.getAttributeCount();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= attributeCount) {
                                break;
                            } else if ("page-count".equals(newPullParser.getAttributeName(i2))) {
                                aVar.f1180c = newPullParser.getAttributeValue(i2);
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    z2 = false;
                    z3 = false;
                }
            } else if (newPullParser.getEventType() == 4) {
                if (z2) {
                    aVar.f1178a = newPullParser.getText();
                } else if (z3) {
                    aVar.f1179b = newPullParser.getText();
                }
            }
        }
    }
}
