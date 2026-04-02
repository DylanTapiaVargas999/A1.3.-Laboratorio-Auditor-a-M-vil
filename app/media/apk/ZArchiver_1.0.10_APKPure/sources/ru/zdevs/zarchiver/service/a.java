package ru.zdevs.zarchiver.service;

import b.d;
import g0.h;
import java.util.Iterator;
import java.util.LinkedList;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList<C0032a> f1567a = new LinkedList<>();

    /* renamed from: ru.zdevs.zarchiver.service.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0032a {

        /* renamed from: a  reason: collision with root package name */
        public final String f1568a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1569b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1570c;

        public C0032a(int i2, int i3, String str) {
            this.f1568a = str;
            this.f1569b = i2;
            this.f1570c = i3;
        }
    }

    public static String c(h hVar) {
        StringBuilder sb = new StringBuilder();
        if (!u0.h.e(hVar.f922b)) {
            sb.append(hVar.f922b);
            sb.append('/');
        }
        sb.append(hVar.f923c);
        return sb.toString();
    }

    public final synchronized boolean a(h hVar, int i2, int i3, int i4) {
        String c2 = c(hVar);
        if (b(i2, i3, i4, c2) != null) {
            return false;
        }
        return this.f1567a.add(new C0032a(i2, i3, c2));
    }

    public final synchronized C0032a b(int i2, int i3, int i4, String str) {
        Iterator<C0032a> it = this.f1567a.iterator();
        while (it.hasNext()) {
            C0032a next = it.next();
            if (!d.K(i4, 1) || next.f1570c != i3) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4 && d.M(str, next.f1568a)) {
                                return next;
                            }
                        } else if (next.f1569b != 4 && d.M(next.f1568a, str)) {
                            return next;
                        }
                    }
                } else if (next.f1569b == 2 && d.n(str, next.f1568a)) {
                    return next;
                }
                if (next.f1569b == 1 && d.n(str, next.f1568a)) {
                    return next;
                }
                if (next.f1569b != 4) {
                    continue;
                } else {
                    return next;
                }
            }
        }
        return null;
    }
}
