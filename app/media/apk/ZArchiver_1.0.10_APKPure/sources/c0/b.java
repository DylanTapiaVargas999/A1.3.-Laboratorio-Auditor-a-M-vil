package c0;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class b extends ArrayList<d> {

    /* renamed from: a  reason: collision with root package name */
    public int f289a;

    /* renamed from: b  reason: collision with root package name */
    public long f290b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f291c;

    public b(int i2) {
        super(i2);
        this.f289a = 0;
        this.f290b = 0L;
        this.f291c = null;
    }

    public final synchronized void a(f fVar) {
        this.f291c = null;
        super.add(fVar);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* renamed from: b */
    public synchronized d get(int i2) {
        return (d) super.get(i2);
    }

    public final synchronized int c() {
        int size;
        size = super.size();
        if (size > 0) {
            if (((d) super.get(0)).g()) {
                size--;
            }
        }
        return size;
    }

    public final int[] d() {
        int[] iArr;
        int[] iArr2 = this.f291c;
        if (iArr2 != null) {
            return iArr2;
        }
        synchronized (this) {
            int i2 = this.f289a;
            this.f291c = new int[i2];
            if (i2 > 0) {
                int size = size();
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    if (((d) super.get(i4)).f313g) {
                        this.f291c[i3] = i4;
                        i3++;
                    }
                }
            }
            iArr = this.f291c;
        }
        return iArr;
    }

    public final synchronized boolean e(String str) {
        Iterator<d> it = iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().f307a)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean f(int i2) {
        int i3 = 0;
        if (i2 < size() && this.f289a != 0) {
            int i4 = -1;
            while (true) {
                if (i3 < size()) {
                    if (((d) super.get(i3)).f313g) {
                        if (i3 < i2) {
                            i4 = i3;
                        } else if (i3 > i2) {
                            break;
                        }
                    }
                    i3++;
                } else {
                    i3 = -1;
                    break;
                }
            }
            if (i4 == -1) {
                i4 = i2;
            }
            if (i3 != -1) {
                i2 = i3;
            }
            while (i4 <= i2) {
                d dVar = (d) super.get(i4);
                if (!dVar.f313g && dVar.h()) {
                    dVar.f313g = true;
                    this.f289a++;
                    long j2 = dVar.f310d;
                    if (j2 > 0) {
                        this.f290b += j2;
                    }
                }
                i4++;
            }
            this.f291c = null;
            return true;
        }
        return false;
    }

    public final synchronized void g(int i2) {
        d dVar = (d) super.get(i2);
        if (dVar.h() && !dVar.f313g) {
            dVar.f313g = true;
            this.f289a++;
            long j2 = dVar.f310d;
            if (j2 > 0) {
                this.f290b += j2;
            }
            this.f291c = null;
        }
    }

    public final synchronized boolean h(int i2, int i3) {
        boolean z2;
        if (i2 >= super.size()) {
            return false;
        }
        d dVar = (d) super.get(i2);
        if (!dVar.h()) {
            return false;
        }
        if (i3 == 2) {
            z2 = !dVar.f313g;
        } else {
            if (i3 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (dVar.f313g == z2) {
                return false;
            }
        }
        if (z2) {
            this.f289a++;
            long j2 = dVar.f310d;
            if (j2 > 0) {
                this.f290b += j2;
            }
        } else {
            this.f289a--;
            long j3 = dVar.f310d;
            if (j3 > 0) {
                this.f290b -= j3;
            }
        }
        dVar.f313g = z2;
        this.f291c = null;
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final synchronized int size() {
        return super.size();
    }

    public b(b bVar) {
        super(bVar);
        this.f289a = bVar.f289a;
        this.f290b = bVar.f290b;
        this.f291c = null;
    }
}
