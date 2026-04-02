package d0;

import android.app.AlertDialog;
import android.content.Context;
import f0.i;
import f0.k;
import java.util.List;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZArchiver;
import ru.zdevs.zarchiver.archiver.C2JBridge;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static a f407a;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f408a;

        /* renamed from: b  reason: collision with root package name */
        public int f409b;

        /* renamed from: c  reason: collision with root package name */
        public long f410c;

        /* renamed from: d  reason: collision with root package name */
        public int f411d;
    }

    /* renamed from: d0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0008b extends Exception {
    }

    /* loaded from: classes.dex */
    public static class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final Context f412a;

        /* renamed from: b  reason: collision with root package name */
        public final ru.zdevs.zarchiver.d f413b;

        /* renamed from: c  reason: collision with root package name */
        public final StringBuilder f414c;

        /* renamed from: d  reason: collision with root package name */
        public final e0.d f415d;

        /* loaded from: classes.dex */
        public class a implements i.c {
            public a() {
            }

            @Override // f0.i.c
            public final boolean b(f0.i iVar) {
                String str = ((k) iVar).f681i;
                c.this.f414c.append(str);
                if (c.this.f415d != null) {
                    h.d().g(c.this.f415d.l(), str);
                }
                synchronized (c.this.f414c) {
                    c.this.f414c.notifyAll();
                }
                return true;
            }
        }

        /* renamed from: d0.b$c$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0009b implements i.b {
            public C0009b() {
            }

            @Override // f0.i.b
            public final void a(f0.i iVar) {
                e0.d dVar = c.this.f415d;
                if (dVar != null) {
                    dVar.n(13);
                }
                synchronized (c.this.f414c) {
                    c.this.f414c.notifyAll();
                }
            }
        }

        public c(ru.zdevs.zarchiver.d dVar, ZArchiver zArchiver, StringBuilder sb, e0.d dVar2) {
            this.f413b = dVar;
            this.f412a = zArchiver;
            this.f414c = sb;
            this.f415d = dVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k kVar = new k(this.f413b, this.f412a);
            kVar.f670c = -2;
            kVar.f669b = new a();
            kVar.f668a = new C0009b();
            kVar.f671d |= 65536;
            AlertDialog alertDialog = kVar.f679g;
            if (alertDialog != null) {
                f0.i.q(alertDialog);
            }
        }
    }

    public static int a(int i2, int i3) {
        if (Runtime.getRuntime().maxMemory() / 1024 >= 225280 || (i2 != 16 && i2 != 32)) {
            return 0;
        }
        if (i3 != 5) {
            if (i3 == 7) {
                return 16;
            }
            if (i3 != 9) {
                return 0;
            }
            return 32;
        }
        return 8;
    }

    public static long b(int i2, int i3) {
        float f2;
        float f3;
        long j2;
        long j3 = 1024;
        long a2 = a(i2, i3) * 1024;
        if (a2 == 0) {
            if (i3 != 1) {
                if (i3 != 3) {
                    if (i3 != 7) {
                        if (i3 != 9) {
                            j3 = 16384;
                        } else {
                            j3 = 65536;
                        }
                    } else {
                        j3 = 32768;
                    }
                }
            } else {
                j3 = 64;
            }
        } else {
            j3 = a2;
        }
        long a3 = s0.b.a();
        if (a3 == 0) {
            a3 = Runtime.getRuntime().availableProcessors();
        }
        if (i2 != 16 && i2 != 32) {
            if (i2 == 128) {
                j2 = ((a3 - 1) * 25) + 60;
            } else if (i2 == 64) {
                f2 = (float) j3;
                f3 = 6.1f;
            } else {
                j2 = 16;
            }
            return ((a3 - 1) * 4) + j2 + 4;
        } else if (i3 < 5) {
            f2 = (float) j3;
            f3 = 7.5f;
        } else {
            f2 = (float) j3;
            if (i3 < 9) {
                f3 = 11.5f;
            } else {
                f3 = 10.5f;
            }
        }
        j2 = (int) ((f2 * f3) / 1024.0f);
        return ((a3 - 1) * 4) + j2 + 4;
    }

    public static a c(String str) {
        f407a = null;
        if (!C2JBridge.f1460c && !C2JBridge.e()) {
            throw new C0008b();
        }
        C2JBridge.cSetOption(4, s0.b.f(4) ? 1 : 0);
        C2JBridge.cList(5, str, "");
        a aVar = f407a;
        f407a = null;
        if (aVar != null && b.d.s(str).startsWith("0")) {
            aVar.f411d |= 32;
        }
        return aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
        if (w0.f.b(r17) == 2) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012a A[Catch: all -> 0x013a, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x000e, B:10:0x0013, B:11:0x0014, B:13:0x0018, B:82:0x0126, B:84:0x012a, B:90:0x0132, B:92:0x0136, B:93:0x0139), top: B:99:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void d(g0.h r17) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.b.d(g0.h):void");
    }

    public static String e(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append('\\');
            sb.append(str);
        }
        return sb.toString();
    }

    public static int f(boolean z2) {
        int i2;
        if (z2) {
            i2 = 32;
        } else {
            i2 = s0.b.f1885f & 4080;
        }
        long maxMemory = (Runtime.getRuntime().maxMemory() / 1024) - 10240;
        if (maxMemory >= b(i2, 9) * 1024) {
            return 9;
        }
        if (maxMemory >= b(i2, 7) * 1024) {
            return 7;
        }
        return 5;
    }

    public static String g(e0.d dVar) {
        ZArchiver z2;
        StringBuilder sb = new StringBuilder();
        try {
            ZArchiver z3 = ZArchiver.z();
            if (z3 == null) {
                return "";
            }
            if (dVar != null) {
                h.d().a();
            }
            ZApp.f().post(new c(z3.f1292h, z3, sb, dVar));
            synchronized (sb) {
                try {
                    sb.wait();
                } catch (InterruptedException unused) {
                }
            }
            try {
                z2 = ZArchiver.z();
            } catch (Exception unused2) {
            }
            if (z2 == null) {
                return "";
            }
            f0.i b2 = z2.f1292h.b(-2, 2, -1);
            if (b2 != null) {
                b2.e();
            }
            return sb.toString();
        } catch (Exception unused3) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean h(g0.h r9, long r10) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.b.h(g0.h, long):boolean");
    }
}
