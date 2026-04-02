package ru.zdevs.zarchiver;

import f0.i;
import g0.h;
import java.util.ArrayList;
import java.util.Iterator;
import p0.g;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    public boolean f1529b;

    /* renamed from: f  reason: collision with root package name */
    public final b[] f1533f;

    /* renamed from: g  reason: collision with root package name */
    public g f1534g;

    /* renamed from: a  reason: collision with root package name */
    public char f1528a = 0;

    /* renamed from: c  reason: collision with root package name */
    public final a f1530c = new a(this);

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList<i> f1531d = new ArrayList<>(2);

    /* renamed from: e  reason: collision with root package name */
    public int f1532e = 0;

    public d() {
        b[] bVarArr = new b[2];
        this.f1533f = bVarArr;
        bVarArr[0] = new b(0);
        this.f1534g = null;
    }

    public final void a(int i2, int i3, boolean z2) {
        int i4;
        i[] iVarArr;
        if (this.f1531d.isEmpty()) {
            return;
        }
        synchronized (this.f1531d) {
            iVarArr = (i[]) this.f1531d.toArray(new i[0]);
        }
        for (i iVar : iVarArr) {
            if ((i2 == -1 || iVar.f670c == i2) && ((i3 == -1 || iVar.k() == i3) && (!z2 || b.d.K(iVar.f671d, 65536)))) {
                try {
                    iVar.d();
                } catch (Exception unused) {
                }
            }
        }
    }

    public final i b(int i2, int i3, int i4) {
        synchronized (this.f1531d) {
            Iterator<i> it = this.f1531d.iterator();
            while (it.hasNext()) {
                i next = it.next();
                if (i2 == -1 || next.f670c == i2) {
                    if (i3 == -1 || next.k() == i3) {
                        if (i4 == -1 || next.j() == i4) {
                            return next;
                        }
                    }
                }
            }
            return null;
        }
    }

    public final b c() {
        return this.f1533f[this.f1532e];
    }

    public final h d() {
        return this.f1533f[this.f1532e].f1500c;
    }

    public final byte e() {
        return this.f1533f[this.f1532e].f();
    }

    public final boolean f(int i2) {
        return this.f1533f[this.f1532e].g(i2);
    }

    public final void g(char c2) {
        this.f1528a = c2;
        this.f1529b = false;
    }
}
