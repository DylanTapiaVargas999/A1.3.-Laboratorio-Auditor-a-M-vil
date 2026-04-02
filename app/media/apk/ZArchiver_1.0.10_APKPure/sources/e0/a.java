package e0;

import d0.h;
import g0.e;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ru.zdevs.zarchiver.archiver.NArc;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    public static a f533e;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantReadWriteLock f534a = new ReentrantReadWriteLock();

    /* renamed from: b  reason: collision with root package name */
    public d f535b = null;

    /* renamed from: c  reason: collision with root package name */
    public NArc f536c = null;

    /* renamed from: d  reason: collision with root package name */
    public final Object f537d = new Object();

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        r0.f535b = new ru.zdevs.zarchiver.archiver.content.ContentNative();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e0.d j(boolean r4) {
        /*
            e0.a r0 = m()
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r0.f534a
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r2 = r1.writeLock()     // Catch: java.lang.Throwable -> L38
            r2.lock()     // Catch: java.lang.Throwable -> L38
            e0.d r2 = r0.f535b     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L1a
            boolean r3 = r2 instanceof ru.zdevs.zarchiver.archiver.content.ContentNative     // Catch: java.lang.Throwable -> L38
            if (r4 == r3) goto L16
            goto L1a
        L16:
            r2.clear()     // Catch: java.lang.Throwable -> L38
            goto L2b
        L1a:
            if (r4 == 0) goto L24
            ru.zdevs.zarchiver.archiver.content.ContentNative r4 = new ru.zdevs.zarchiver.archiver.content.ContentNative     // Catch: java.lang.Throwable -> L38
            r4.<init>()     // Catch: java.lang.Throwable -> L38
            r0.f535b = r4     // Catch: java.lang.Throwable -> L38
            goto L2b
        L24:
            e0.c r4 = new e0.c     // Catch: java.lang.Throwable -> L38
            r4.<init>()     // Catch: java.lang.Throwable -> L38
            r0.f535b = r4     // Catch: java.lang.Throwable -> L38
        L2b:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r4 = r1.writeLock()
            r4.unlock()
            r0.o()
            e0.d r4 = r0.f535b
            return r4
        L38:
            r4 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r1.writeLock()
            r0.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.a.j(boolean):e0.d");
    }

    public static a m() {
        if (f533e == null) {
            f533e = new a();
        }
        return f533e;
    }

    public final void a() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.writeLock().lock();
            d dVar = this.f535b;
            if (dVar != null) {
                dVar.clear();
            }
            reentrantReadWriteLock.writeLock().unlock();
            o();
        } catch (Throwable th) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th;
        }
    }

    public final void b(String str) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.writeLock().lock();
            d dVar = this.f535b;
            if (dVar != null && dVar.m(str) && this.f535b.f() == 2) {
                this.f535b.clear();
            }
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    public final NArc c() {
        String l2;
        try {
            this.f534a.readLock().lock();
            String str = null;
            if (this.f535b == null) {
                return null;
            }
            this.f534a.readLock().unlock();
            synchronized (this.f537d) {
                NArc nArc = this.f536c;
                if (nArc != null) {
                    return nArc;
                }
                try {
                    l2 = l();
                } catch (NArc.NArcException unused) {
                }
                if (l2 == null) {
                    return null;
                }
                if (h.d().e(l2)) {
                    str = h.d().c(false);
                }
                this.f536c = NArc.k(l2, i(), str);
                return this.f536c;
            }
        } finally {
            this.f534a.readLock().unlock();
        }
    }

    public final long d() {
        long e2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            d dVar = this.f535b;
            if (dVar == null) {
                e2 = -1;
            } else {
                e2 = dVar.e();
            }
            return e2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final e.b e(String str, u0.d dVar) {
        e.b j2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            d dVar2 = this.f535b;
            if (dVar2 == null) {
                j2 = null;
            } else {
                j2 = dVar2.j(str, dVar);
            }
            return j2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final void f(String str, ArrayList<c0.d> arrayList) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            d dVar = this.f535b;
            if (dVar != null) {
                dVar.q(str, arrayList);
            }
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final e.b g(ArrayList arrayList, u0.d dVar) {
        e.b k2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            d dVar2 = this.f535b;
            if (dVar2 == null) {
                k2 = null;
            } else {
                k2 = dVar2.k(arrayList, dVar);
            }
            return k2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final int h() {
        int g2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            d dVar = this.f535b;
            if (dVar == null) {
                g2 = 0;
            } else {
                g2 = dVar.g();
            }
            return g2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final String i() {
        String i2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            d dVar = this.f535b;
            if (dVar == null) {
                reentrantReadWriteLock.readLock().unlock();
                return null;
            }
            String o2 = dVar.o();
            if (o2 != null) {
                int indexOf = o2.indexOf(47);
                if (indexOf > 0) {
                    i2 = u0.h.i(o2.substring(0, indexOf - 1).trim());
                } else {
                    i2 = u0.h.i(o2);
                }
                String str = i2;
                int indexOf2 = str.indexOf(32);
                if (indexOf2 > 0) {
                    if (str.startsWith("rar")) {
                        if (!str.endsWith(" 5")) {
                            return "rar";
                        }
                        return "rar5";
                    }
                    return str.substring(0, indexOf2 - 1).trim();
                }
                return str;
            }
            return o2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final int k() {
        int f2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            d dVar = this.f535b;
            if (dVar == null) {
                f2 = 0;
            } else {
                f2 = dVar.f();
            }
            return f2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final String l() {
        String l2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            d dVar = this.f535b;
            if (dVar == null) {
                l2 = null;
            } else {
                l2 = dVar.l();
            }
            return l2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final boolean n(String str) {
        boolean z2;
        ReentrantReadWriteLock reentrantReadWriteLock = this.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            d dVar = this.f535b;
            if (dVar != null) {
                if (dVar.m(str)) {
                    z2 = true;
                    return z2;
                }
            }
            z2 = false;
            return z2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final void o() {
        NArc nArc = this.f536c;
        if (nArc != null) {
            nArc.a();
            synchronized (this.f537d) {
                NArc nArc2 = this.f536c;
                if (nArc2 == null) {
                    return;
                }
                nArc2.a();
                this.f536c.close();
                this.f536c = null;
            }
        }
    }
}
