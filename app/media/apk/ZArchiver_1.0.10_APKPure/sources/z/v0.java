package z;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import v0.a;
import w0.c;
/* loaded from: classes.dex */
public final class v0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public int f2278e;

    /* renamed from: f  reason: collision with root package name */
    public final ru.zdevs.zarchiver.b[] f2279f;

    public v0(int i2, ru.zdevs.zarchiver.b[] bVarArr) {
        this.f2278e = i2;
        this.f2279f = bVarArr;
    }

    @Override // v0.c
    public final a.b f() {
        ArrayList arrayList;
        l lVar = null;
        if (b.d.K(this.f2278e, 1)) {
            ru.zdevs.zarchiver.b[] bVarArr = this.f2279f;
            if (bVarArr != null) {
                arrayList = new ArrayList(1);
            } else {
                arrayList = null;
            }
            if (w0.c.p(arrayList)) {
                this.f2278e |= 2;
            }
            if (k0.c.i()) {
                this.f2278e |= 2;
            }
            if (arrayList != null && arrayList.size() > 0) {
                for (int i2 = 0; i2 < bVarArr.length; i2++) {
                    ru.zdevs.zarchiver.b bVar = bVarArr[i2];
                    if (bVar != null) {
                        String r2 = bVar.f1500c.r();
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else if (r2.startsWith(((c.a) it.next()).f2054b)) {
                                w wVar = new w(i2, true);
                                wVar.f2281b = new g0.h(s0.b.f1881b[i2]);
                                v0.a aVar = this.f2013a;
                                if (aVar != null) {
                                    aVar.b(wVar, false);
                                }
                            }
                        }
                    }
                }
            }
        } else if (b.d.K(this.f2278e, 8) && k0.c.i()) {
            this.f2278e |= 2;
        }
        if (b.d.K(this.f2278e, 2)) {
            ReentrantReadWriteLock reentrantReadWriteLock = s0.a.f1874b;
            try {
                reentrantReadWriteLock.writeLock().lock();
                s0.a.f1873a.clear();
                s0.a.b();
                reentrantReadWriteLock.writeLock().unlock();
                lVar = new l(13);
            } catch (Throwable th) {
                reentrantReadWriteLock.writeLock().unlock();
                throw th;
            }
        }
        if (b.d.L(this.f2278e, 6)) {
            s0.a.k();
        }
        return lVar;
    }

    @Override // v0.c
    public final int j() {
        return 11;
    }
}
