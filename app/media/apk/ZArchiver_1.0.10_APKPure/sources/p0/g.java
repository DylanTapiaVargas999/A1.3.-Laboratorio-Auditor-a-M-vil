package p0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import java.io.InvalidObjectException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import p0.e;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public e f1197a;

    /* renamed from: b  reason: collision with root package name */
    public int f1198b = 10;

    /* renamed from: c  reason: collision with root package name */
    public byte f1199c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final i f1200d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1201e;

    /* renamed from: f  reason: collision with root package name */
    public a f1202f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f1203g;

    /* loaded from: classes.dex */
    public class a extends Thread {

        /* renamed from: b  reason: collision with root package name */
        public final int f1205b;

        /* renamed from: a  reason: collision with root package name */
        public final LinkedList<b> f1204a = new LinkedList<>();

        /* renamed from: c  reason: collision with root package name */
        public int f1206c = 0;

        /* renamed from: d  reason: collision with root package name */
        public byte[] f1207d = null;

        public a(int i2) {
            this.f1205b = i2;
        }

        public final void a(ArrayList<b> arrayList) {
            synchronized (this.f1204a) {
                if (b.d.K(this.f1206c, 1)) {
                    c();
                }
                this.f1206c |= 1;
                this.f1204a.addAll(arrayList);
                if (g.this.f1199c == 3) {
                    Collections.sort(this.f1204a);
                }
                this.f1204a.notifyAll();
            }
        }

        public final void b(b bVar) {
            g gVar;
            synchronized (this.f1204a) {
                if (b.d.K(this.f1206c, 1)) {
                    c();
                }
                this.f1204a.add(bVar);
                while (true) {
                    int size = this.f1204a.size();
                    gVar = g.this;
                    if (size <= gVar.f1198b) {
                        break;
                    }
                    this.f1204a.remove(0);
                }
                if (gVar.f1199c == 3) {
                    Collections.sort(this.f1204a);
                }
                this.f1204a.notifyAll();
            }
        }

        public final void c() {
            synchronized (this.f1204a) {
                this.f1206c &= -2;
                if (g.this.f1199c == 3) {
                    Iterator<b> it = this.f1204a.iterator();
                    while (it.hasNext()) {
                        if (it.next().f1213e == null) {
                            it.remove();
                        }
                    }
                } else {
                    this.f1204a.clear();
                }
            }
        }

        public final void d() {
            synchronized (this.f1204a) {
                this.f1206c &= -2;
                this.f1204a.clear();
                this.f1204a.notifyAll();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            int i2;
            b remove;
            e.a aVar;
            String[] strArr;
            do {
                try {
                    int i3 = 1;
                    if (this.f1204a.size() == 0) {
                        this.f1207d = null;
                        if (b.d.K(this.f1206c, 1)) {
                            this.f1206c &= -2;
                        }
                        g gVar = g.this;
                        if (gVar.f1197a != null) {
                            try {
                                Handler f2 = ZApp.f();
                                f2.removeCallbacks(gVar.f1197a);
                                e eVar = gVar.f1197a;
                                eVar.f1217b = 0;
                                f2.postDelayed(eVar, 300L);
                            } catch (InvalidObjectException unused) {
                            }
                        }
                        synchronized (this.f1204a) {
                            this.f1204a.wait();
                            if (isInterrupted()) {
                                return;
                            }
                        }
                    }
                    if (this.f1204a.size() != 0) {
                        boolean K = b.d.K(this.f1206c, 1);
                        synchronized (this.f1204a) {
                            if (!K && g.this.f1199c == 0) {
                                i2 = this.f1204a.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            remove = this.f1204a.remove(i2);
                        }
                        if (!K || remove.f1213e != null) {
                            i3 = 5;
                        }
                        if (i3 != getPriority()) {
                            setPriority(i3);
                        }
                        if (!K) {
                            g gVar2 = g.this;
                            int size = ((gVar2.f1198b - this.f1204a.size()) * 100) / g.this.f1198b;
                            if (gVar2.f1197a != null) {
                                try {
                                    Handler f3 = ZApp.f();
                                    f3.removeCallbacks(gVar2.f1197a);
                                    e eVar2 = gVar2.f1197a;
                                    eVar2.f1217b = size;
                                    f3.postDelayed(eVar2, 300L);
                                } catch (InvalidObjectException unused2) {
                                }
                            }
                        }
                        g gVar3 = g.this;
                        if (gVar3.f1202f != null) {
                            e.a b2 = gVar3.f1200d.b(Integer.valueOf(remove.f1212d));
                            if (b2 == null) {
                                if (this.f1207d == null) {
                                    this.f1207d = new byte[32768];
                                }
                                g0.h hVar = remove.f1210b;
                                c0.d dVar = remove.f1209a;
                                g0.h hVar2 = new g0.h(dVar.f307a, hVar, dVar.f308b);
                                c0.d dVar2 = remove.f1209a;
                                b2 = p0.e.f(hVar2, dVar2.f310d, dVar2.d(), remove.f1211c, this.f1205b, this.f1207d);
                                if (b2 != null && (strArr = b2.f1185c) != null) {
                                    remove.f1209a.f314h = strArr[0];
                                }
                                if (b2 != null) {
                                    aVar = b2;
                                } else {
                                    aVar = new e.a(null, null, null);
                                }
                                g.this.f1200d.c(Integer.valueOf(remove.f1212d), aVar);
                            }
                            if (b2 != null) {
                                try {
                                    if (remove.f1213e != null && b2.f1183a != null) {
                                        ZApp.f().post(new d(remove, b2));
                                    }
                                } catch (Exception unused3) {
                                }
                            }
                        } else {
                            return;
                        }
                    }
                } catch (Exception e2) {
                    boolean z2 = e2 instanceof InterruptedException;
                    return;
                }
            } while (!isInterrupted());
        }
    }

    /* loaded from: classes.dex */
    public static class b implements Comparable<b> {

        /* renamed from: a  reason: collision with root package name */
        public final c0.d f1209a;

        /* renamed from: b  reason: collision with root package name */
        public final g0.h f1210b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1211c;

        /* renamed from: d  reason: collision with root package name */
        public final int f1212d;

        /* renamed from: e  reason: collision with root package name */
        public c0.g f1213e;

        public b(c0.d dVar, g0.h hVar, int i2, c0.g gVar, int i3) {
            this.f1209a = dVar;
            this.f1210b = hVar;
            this.f1211c = i2;
            this.f1213e = gVar;
            this.f1212d = i3;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            int parseInt;
            b bVar2 = bVar;
            String str = this.f1209a.f308b;
            int i2 = Integer.MAX_VALUE;
            if (str == null) {
                parseInt = Integer.MAX_VALUE;
            } else {
                parseInt = Integer.parseInt(str);
            }
            String str2 = bVar2.f1209a.f308b;
            if (str2 != null) {
                i2 = Integer.parseInt(str2);
            }
            if (parseInt == i2) {
                return 0;
            }
            if (parseInt < i2) {
                return -1;
            }
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void b(int i2);
    }

    /* loaded from: classes.dex */
    public static class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final b f1214a;

        /* renamed from: b  reason: collision with root package name */
        public final e.a f1215b;

        public d(b bVar, e.a aVar) {
            this.f1214a = bVar;
            this.f1215b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e.a aVar = this.f1215b;
            try {
                b bVar = this.f1214a;
                if (bVar.f1213e.a(bVar.f1209a, aVar.f1183a, bVar.f1212d)) {
                    aVar.f1186d = 1;
                }
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<c> f1216a;

        /* renamed from: b  reason: collision with root package name */
        public int f1217b = 0;

        public e(c cVar) {
            this.f1216a = new WeakReference<>(cVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                c cVar = this.f1216a.get();
                if (cVar != null) {
                    cVar.b(this.f1217b);
                }
            } catch (Exception unused) {
            }
        }
    }

    public g(Context context) {
        long maxMemory;
        boolean z2 = false;
        Context c2 = ZApp.c(context);
        if (c2 != null) {
            maxMemory = ((ActivityManager) c2.getSystemService("activity")).getMemoryClass() * 1024 * 1024;
        } else {
            maxMemory = ((Runtime.getRuntime().maxMemory() / 1024) * 1024) / 3;
        }
        int i2 = (int) (maxMemory / 8);
        this.f1200d = new i(i2);
        int i3 = s0.b.f1890k;
        int i4 = ((i2 / i3) / i3) / 4;
        this.f1201e = i4;
        if (Runtime.getRuntime().availableProcessors() >= 2 && i4 > 300) {
            z2 = true;
        }
        this.f1203g = z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
        r1.f1186d = 1;
        r9 = r1.f1185c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        if (r9 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        r8.f314h = r9[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        return r1.f1183a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap a(c0.d r8, g0.h r9, c0.g r10, int r11, boolean r12, boolean r13) {
        /*
            r7 = this;
            r0 = 0
            p0.i r1 = r7.f1200d     // Catch: java.lang.Exception -> L44
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Exception -> L44
            p0.e$a r1 = r1.b(r2)     // Catch: java.lang.Exception -> L44
            byte r2 = r8.f312f     // Catch: java.lang.Exception -> L44
            r3 = 28
            if (r2 != r3) goto L24
            boolean r2 = r9.g()     // Catch: java.lang.Exception -> L44
            if (r2 == 0) goto L24
            d0.h r2 = d0.h.d()     // Catch: java.lang.Exception -> L44
            java.lang.String r3 = r9.f923c     // Catch: java.lang.Exception -> L44
            boolean r2 = r2.e(r3)     // Catch: java.lang.Exception -> L44
            if (r2 != 0) goto L24
            return r0
        L24:
            if (r13 != 0) goto L33
            if (r1 == 0) goto L29
            goto L33
        L29:
            r1 = r7
            r2 = r11
            r3 = r8
            r4 = r10
            r5 = r9
            r6 = r12
            r1.b(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L44
            goto L44
        L33:
            if (r1 == 0) goto L44
            r9 = 1
            r1.f1186d = r9     // Catch: java.lang.Exception -> L44
            java.lang.String[] r9 = r1.f1185c     // Catch: java.lang.Exception -> L44
            if (r9 == 0) goto L41
            r10 = 0
            r9 = r9[r10]     // Catch: java.lang.Exception -> L44
            r8.f314h = r9     // Catch: java.lang.Exception -> L44
        L41:
            android.graphics.Bitmap r8 = r1.f1183a     // Catch: java.lang.Exception -> L44
            return r8
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.g.a(c0.d, g0.h, c0.g, int, boolean, boolean):android.graphics.Bitmap");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r14, c0.d r15, c0.g r16, g0.h r17, boolean r18) {
        /*
            r13 = this;
            r1 = r13
            p0.g$a r0 = r1.f1202f
            if (r0 != 0) goto L6
            return
        L6:
            java.lang.Thread$State r0 = r0.getState()
            java.lang.Thread$State r2 = java.lang.Thread.State.NEW
            if (r0 != r2) goto L13
            p0.g$a r0 = r1.f1202f
            r0.start()
        L13:
            p0.g$a r0 = r1.f1202f
            p0.g r2 = p0.g.this
            byte r2 = r2.f1199c
            r3 = 1
            r4 = 3
            r5 = 0
            if (r2 == r4) goto L22
            r12 = r14
            r6 = r16
            goto L4a
        L22:
            java.util.LinkedList<p0.g$b> r2 = r0.f1204a
            monitor-enter(r2)
            java.util.LinkedList<p0.g$b> r0 = r0.f1204a     // Catch: java.lang.Throwable -> L64
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L64
        L2b:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Throwable -> L64
            if (r4 == 0) goto L46
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Throwable -> L64
            p0.g$b r4 = (p0.g.b) r4     // Catch: java.lang.Throwable -> L64
            int r6 = r4.f1212d     // Catch: java.lang.Throwable -> L64
            r12 = r14
            if (r6 != r12) goto L43
            r6 = r16
            r4.f1213e = r6     // Catch: java.lang.Throwable -> L64
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L64
            r0 = r5
            goto L4b
        L43:
            r6 = r16
            goto L2b
        L46:
            r12 = r14
            r6 = r16
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L64
        L4a:
            r0 = r3
        L4b:
            if (r0 == 0) goto L63
            p0.g$a r0 = r1.f1202f
            p0.g$b r2 = new p0.g$b
            if (r18 == 0) goto L54
            r5 = 4
        L54:
            r10 = r5 | 1
            r7 = r2
            r8 = r15
            r9 = r17
            r11 = r16
            r12 = r14
            r7.<init>(r8, r9, r10, r11, r12)
            r0.b(r2)
        L63:
            return
        L64:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L64
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.g.b(int, c0.d, c0.g, g0.h, boolean):void");
    }

    public final void c(int i2) {
        a aVar = this.f1202f;
        if (aVar != null) {
            aVar.d();
        }
        i iVar = this.f1200d;
        if (i2 != 0) {
            iVar.f1219a.size();
            iVar.f();
            int size = iVar.f1219a.size();
            while (size > i2) {
                synchronized (iVar) {
                    Iterator<Integer> it = iVar.f1219a.keySet().iterator();
                    if (it.hasNext()) {
                        iVar.d(it.next());
                        size = iVar.f1219a.size();
                    } else {
                        return;
                    }
                }
            }
            return;
        }
        iVar.a();
    }

    public final void d(c cVar, int i2) {
        e eVar;
        if (i2 <= 0) {
            i2 = s0.b.f1890k;
        }
        if (this.f1202f == null) {
            a aVar = new a(i2);
            this.f1202f = aVar;
            aVar.setPriority(4);
            this.f1202f.setName("ImageLoader");
        }
        if (cVar == null) {
            eVar = null;
        } else {
            eVar = new e(cVar);
        }
        this.f1197a = eVar;
    }

    public final void e(int i2) {
        a aVar = this.f1202f;
        if (aVar != null) {
            aVar.interrupt();
            this.f1202f = null;
        }
        if (this.f1197a != null) {
            try {
                ZApp.f().removeCallbacks(this.f1197a);
            } catch (InvalidObjectException unused) {
            }
            this.f1197a = null;
        }
        if (i2 >= 0) {
            c(i2);
        }
    }
}
