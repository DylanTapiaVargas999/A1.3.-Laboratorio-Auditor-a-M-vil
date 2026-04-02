package ru.zdevs.zarchiver;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import c0.i;
import g0.h;
import java.util.ArrayList;
import java.util.Objects;
import p0.g;
import ru.zdevs.zarchiver.io.SAF;
import w0.f;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1498a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final int f1499b;

    /* renamed from: c  reason: collision with root package name */
    public h f1500c;

    /* renamed from: d  reason: collision with root package name */
    public byte f1501d;

    /* renamed from: e  reason: collision with root package name */
    public int f1502e;

    /* renamed from: f  reason: collision with root package name */
    public int f1503f;

    /* renamed from: g  reason: collision with root package name */
    public int f1504g;

    /* renamed from: h  reason: collision with root package name */
    public int f1505h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1506i;

    /* renamed from: j  reason: collision with root package name */
    public long f1507j;

    /* renamed from: k  reason: collision with root package name */
    public long f1508k;

    /* renamed from: l  reason: collision with root package name */
    public long f1509l;

    /* renamed from: m  reason: collision with root package name */
    public int f1510m;

    /* renamed from: n  reason: collision with root package name */
    public int f1511n;

    /* renamed from: o  reason: collision with root package name */
    public String f1512o;

    /* renamed from: p  reason: collision with root package name */
    public String[] f1513p;

    /* renamed from: q  reason: collision with root package name */
    public c0.b f1514q;

    /* renamed from: r  reason: collision with root package name */
    public i f1515r;

    /* renamed from: s  reason: collision with root package name */
    public c0.a f1516s;

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList<a> f1517t;

    /* loaded from: classes.dex */
    public static class a implements Comparable<a> {

        /* renamed from: a  reason: collision with root package name */
        public final h f1518a;

        /* renamed from: b  reason: collision with root package name */
        public final char f1519b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1520c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f1521d;

        public a(h hVar, char c2, int i2, boolean z2) {
            this.f1518a = hVar;
            this.f1519b = c2;
            this.f1520c = i2;
            this.f1521d = z2;
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            if (aVar2 == null) {
                return 1;
            }
            boolean z2 = aVar2.f1521d;
            boolean z3 = this.f1521d;
            if (z3 != z2) {
                if (z3) {
                    return 1;
                }
                return -1;
            }
            return this.f1518a.compareTo(aVar2.f1518a);
        }

        public final String toString() {
            return "Path: " + this.f1518a + " Pos: " + this.f1520c + " Action: " + String.format("0x%x", Integer.valueOf(this.f1519b));
        }
    }

    public b(int i2) {
        this.f1499b = i2;
        String str = s0.b.f1881b[i2];
        if (str == null) {
            this.f1500c = new h("/sdcard");
        } else {
            this.f1500c = new h(str);
        }
        this.f1501d = (byte) 0;
        this.f1502e = 0;
        n();
        this.f1507j = -2L;
        this.f1509l = -1L;
        this.f1508k = -1L;
        this.f1511n = 0;
        this.f1510m = 0;
        this.f1514q = new c0.b(0);
        this.f1516s = null;
        this.f1503f = 0;
        this.f1512o = null;
        this.f1513p = null;
        this.f1515r = null;
        this.f1517t = new ArrayList<>();
    }

    public final z.a a(int[] iArr) {
        h hVar;
        synchronized (this.f1498a) {
            if (i()) {
                return new z.a(iArr, this.f1515r);
            }
            if (Build.VERSION.SDK_INT >= 33 && this.f1500c.j() && f() == 2) {
                String[] a2 = f.a(this.f1500c.f923c);
                if (a2 != null && a2[1].equals(a2[2])) {
                    hVar = SAF.m(a2[0], a2[1], true, true);
                } else {
                    hVar = this.f1500c;
                }
            } else {
                hVar = this.f1500c;
            }
            return new z.a(this.f1514q, hVar, iArr);
        }
    }

    public final c0.h b(Context context, c0.h hVar) {
        boolean z2;
        c0.c cVar;
        c0.e eVar;
        byte b2 = 0;
        boolean z3 = true;
        if (i()) {
            if (hVar != null && hVar.c() == R.layout.item_file_search) {
                b2 = 1;
            }
            if (b2 != 0) {
                eVar = (c0.e) hVar;
            } else {
                eVar = new c0.e(context, this);
            }
            eVar.l(this.f1515r, this.f1500c, true);
            return eVar;
        }
        if (hVar != null && hVar.c() == this.f1504g) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            cVar = new c0.c(context, this, hVar);
        } else {
            cVar = (c0.c) hVar;
        }
        c0.b bVar = this.f1514q;
        h hVar2 = this.f1500c;
        c0.a aVar = this.f1516s;
        if (cVar.f293o == R.layout.item_file_grid) {
            z3 = false;
        }
        cVar.l(bVar, hVar2, z3);
        if (cVar.f333m != null && !cVar.f296r.equals(hVar2)) {
            g gVar = cVar.f333m;
            if (hVar2.g()) {
                b2 = 3;
            }
            gVar.f1199c = b2;
        }
        cVar.f296r = hVar2;
        cVar.f297s = aVar;
        return cVar;
    }

    public final int c() {
        if (this.f1502e == 0) {
            h hVar = this.f1500c;
            if (hVar == null) {
                this.f1502e = 32768;
            } else {
                if (hVar.l()) {
                    this.f1502e = 2;
                    if (f.e(this.f1500c.f923c)) {
                        this.f1502e |= 128;
                    }
                } else if (this.f1500c.j()) {
                    this.f1502e = 1;
                } else if (this.f1500c.g()) {
                    this.f1502e = 4;
                } else if (this.f1500c.m()) {
                    this.f1502e = 16;
                } else if (this.f1500c.k()) {
                    this.f1502e = 64;
                } else {
                    this.f1502e = 32768;
                }
                if (this.f1500c.i()) {
                    this.f1502e |= 32;
                }
            }
        }
        return this.f1502e;
    }

    public final a d() {
        ArrayList<a> arrayList = this.f1517t;
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.remove(arrayList.size() - 1);
    }

    public final int e() {
        return i() ? this.f1511n : this.f1510m;
    }

    public final byte f() {
        if (this.f1501d == 0) {
            this.f1501d = f.d(this.f1500c, false);
        }
        return this.f1501d;
    }

    public final boolean g(int i2) {
        return b.d.L(c(), i2);
    }

    public final boolean h() {
        if (s0.b.l(8192)) {
            return this.f1517t.isEmpty();
        }
        if (g(32772)) {
            return false;
        }
        String str = this.f1500c.f923c;
        if (((!str.isEmpty() && !str.equals("/")) || !g(1)) && !str.equals(s0.b.f1881b[this.f1499b]) && w0.c.g(str) == null) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        return b.d.K(this.f1503f, 1) && this.f1515r != null;
    }

    public final void j(Bundle bundle, String str) {
        bundle.putParcelable(str.concat("path"), this.f1500c);
        bundle.putInt(str.concat("flag"), this.f1503f);
        bundle.putString(str.concat("find"), this.f1512o);
    }

    public final void k(Bundle bundle, String str) {
        h hVar = (h) bundle.getParcelable(str.concat("path"));
        if (hVar == null) {
            return;
        }
        this.f1503f = bundle.getInt(str.concat("flag"));
        this.f1500c = hVar;
        this.f1512o = bundle.getString(str.concat("find"));
    }

    public final void l(h hVar, byte b2, int i2) {
        this.f1500c = hVar;
        this.f1501d = b2;
        this.f1502e = 0;
        this.f1510m = i2;
        this.f1507j = -2L;
        this.f1509l = -1L;
        this.f1508k = -1L;
    }

    public final void m(char c2, int i2) {
        a aVar;
        boolean l2 = s0.b.l(8192);
        ArrayList<a> arrayList = this.f1517t;
        if (!l2 && arrayList.isEmpty()) {
            return;
        }
        h hVar = this.f1500c;
        boolean i3 = i();
        a aVar2 = new a(hVar, c2, i2, i3);
        int i4 = -1;
        if (arrayList.isEmpty()) {
            aVar = null;
        } else {
            aVar = arrayList.get(arrayList.size() - 1);
        }
        int i5 = 1;
        if (aVar != null) {
            if (i3 != aVar.f1521d) {
                if (i3) {
                    i4 = 1;
                }
                i5 = i4;
            } else {
                i5 = hVar.compareTo(aVar.f1518a);
            }
        }
        if (i5 != 0) {
            arrayList.add(aVar2);
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                Objects.toString(arrayList.get(i6).f1518a);
            }
        }
    }

    public final void n() {
        int i2;
        int i3 = s0.b.f1889j;
        int i4 = i3 & 3840;
        if (i4 != 512) {
            if (i4 != 768) {
                i2 = R.layout.item_file_detail;
            } else {
                i2 = R.layout.item_file_grid;
            }
        } else {
            i2 = R.layout.item_file_compact;
        }
        this.f1504g = i2;
        this.f1505h = i3 & 248;
        this.f1506i = s0.b.g(4);
    }
}
