package ru.zdevs.zarchiver.archiver.content;

import e0.b;
import e0.d;
import g0.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import u0.h;
/* loaded from: classes.dex */
public class ContentNative implements d {

    /* renamed from: j  reason: collision with root package name */
    public static long f1486j;

    /* renamed from: k  reason: collision with root package name */
    public static ArrayList<c0.d> f1487k;

    /* renamed from: l  reason: collision with root package name */
    public static e.b f1488l;

    /* renamed from: a  reason: collision with root package name */
    public String f1489a;

    /* renamed from: b  reason: collision with root package name */
    public long f1490b;

    /* renamed from: c  reason: collision with root package name */
    public long f1491c;

    /* renamed from: d  reason: collision with root package name */
    public int f1492d;

    /* renamed from: e  reason: collision with root package name */
    public int f1493e;

    /* renamed from: f  reason: collision with root package name */
    public String f1494f;

    /* renamed from: g  reason: collision with root package name */
    public String f1495g;

    /* renamed from: h  reason: collision with root package name */
    public String f1496h;

    /* renamed from: i  reason: collision with root package name */
    public int f1497i;

    public ContentNative() {
        clear();
    }

    private static native void cClear();

    private static native void cGetInfo(String str);

    private static native int cGetItemCount(String str);

    private static native void cGetList(String str);

    private static native boolean cIsArchive(String str);

    private static native void cListStart(String str);

    public static void jAdd(String str, int i2, long j2, int i3, int i4) {
        String str2;
        byte b2;
        byte b3;
        long j3;
        long j4;
        ArrayList<c0.d> arrayList = f1487k;
        if (arrayList != null) {
            if (i2 >= 0) {
                str2 = Integer.toString(i2);
            } else {
                str2 = null;
            }
            String str3 = str2;
            if ((i4 & 1) != 0) {
                b2 = 4;
            } else {
                b2 = -1;
            }
            if ((i4 & 2) != 0) {
                b3 = 28;
            } else {
                b3 = 0;
            }
            byte b4 = b3;
            long j5 = i3 * 1000;
            if ((i4 & 4) != 0) {
                j4 = -2;
            } else if (j2 == -1) {
                j4 = f1486j;
            } else {
                j3 = j2;
                arrayList.add(new c0.d(str, str3, b2, b4, j5, j3));
            }
            j3 = j4;
            arrayList.add(new c0.d(str, str3, b2, b4, j5, j3));
        }
    }

    public static void jSetFileInfo(long j2, int i2, int i3, int i4) {
        boolean z2;
        e.b bVar = f1488l;
        if (bVar != null) {
            if (j2 == -1) {
                j2 = f1486j;
            }
            bVar.f905c = j2;
            bVar.f906d = i2;
            bVar.f904b = i3 * 1000;
            boolean z3 = false;
            if ((i4 & 1) == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            bVar.f903a = z2;
            if ((i4 & 4) != 0) {
                z3 = true;
            }
            bVar.f907e = z3;
        }
    }

    @Override // e0.d
    public final void a(long j2, String str) {
        clear();
        this.f1489a = str;
        this.f1490b = j2;
        if (b.d.s(str).startsWith("0")) {
            this.f1493e = 32;
        } else {
            this.f1493e = 0;
        }
        cListStart(this.f1489a);
    }

    @Override // e0.d
    public final float b() {
        if (h.e(this.f1489a)) {
            return -1.0f;
        }
        long j2 = this.f1491c;
        if (j2 == 0) {
            return 1.0f;
        }
        return ((float) this.f1490b) / ((float) j2);
    }

    @Override // e0.d
    public final synchronized void c(String str, long j2, int i2, int i3) {
    }

    @Override // e0.d
    public final void clear() {
        this.f1489a = null;
        this.f1490b = 0L;
        f1487k = null;
        this.f1491c = 0L;
        this.f1492d = 0;
        this.f1494f = null;
        this.f1495g = null;
        this.f1497i = 0;
        cClear();
    }

    @Override // e0.d
    public final int d() {
        return this.f1492d;
    }

    @Override // e0.d
    public final long e() {
        return this.f1491c;
    }

    @Override // e0.d
    public final int f() {
        return this.f1497i;
    }

    @Override // e0.d
    public final int g() {
        return this.f1493e;
    }

    @Override // e0.d
    public final void h() {
    }

    @Override // e0.d
    public final int i(String str) {
        return cGetItemCount(str);
    }

    @Override // e0.d
    public final e.b j(String str, u0.d dVar) {
        f1486j = this.f1490b;
        e.b bVar = new e.b();
        f1488l = bVar;
        cGetInfo(str);
        f1488l = null;
        return bVar;
    }

    @Override // e0.d
    public final e.b k(ArrayList arrayList, u0.d dVar) {
        e.b bVar = new e.b();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (dVar != null && dVar.isCancelled()) {
                return null;
            }
            e.b j2 = j(str, dVar);
            bVar.f905c += j2.f905c;
            bVar.f906d += j2.f906d;
        }
        return bVar;
    }

    @Override // e0.d
    public final String l() {
        return this.f1489a;
    }

    @Override // e0.d
    public final boolean m(String str) {
        String str2 = this.f1489a;
        if (str2 == null || str == null || !str2.endsWith(str) || !cIsArchive(this.f1489a)) {
            return false;
        }
        return true;
    }

    @Override // e0.d
    public final void n(int i2) {
        if (this.f1497i != 13) {
            this.f1497i = i2;
        }
    }

    @Override // e0.d
    public final String o() {
        return this.f1495g;
    }

    @Override // e0.d
    public final boolean p() {
        return !h.e(this.f1494f);
    }

    @Override // e0.d
    public final void q(String str, ArrayList<c0.d> arrayList) {
        f1486j = this.f1490b;
        f1487k = arrayList;
        cGetList(str);
        f1487k = null;
    }

    @Override // e0.d
    public final List<b> r(String str, Pattern pattern, boolean z2, u0.d dVar) {
        return null;
    }

    @Override // e0.d
    public final void s(String str, String str2, int i2, long j2, int i3) {
        this.f1495g = str;
        this.f1496h = str2;
        this.f1492d = i2;
        this.f1491c = j2;
        this.f1493e = (this.f1493e & 32) | i3;
    }

    @Override // e0.d
    public final String t() {
        String str = this.f1494f;
        return str == null ? "" : str;
    }

    @Override // e0.d
    public final String u() {
        return this.f1496h;
    }

    @Override // e0.d
    public final long v() {
        return this.f1490b;
    }

    @Override // e0.d
    public final void w(String str) {
        this.f1494f = str;
    }
}
