package n0;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public abstract class a implements Closeable {

    /* renamed from: c  reason: collision with root package name */
    public String f1093c;

    /* renamed from: d  reason: collision with root package name */
    public Process f1094d;

    /* renamed from: e  reason: collision with root package name */
    public DataOutputStream f1095e;

    /* renamed from: f  reason: collision with root package name */
    public DataInputStream f1096f;

    /* renamed from: g  reason: collision with root package name */
    public DataInputStream f1097g;

    /* renamed from: i  reason: collision with root package name */
    public volatile boolean f1099i;

    /* renamed from: a  reason: collision with root package name */
    public int f1091a = 0;

    /* renamed from: b  reason: collision with root package name */
    public String f1092b = null;

    /* renamed from: h  reason: collision with root package name */
    public int f1098h = 0;

    /* renamed from: j  reason: collision with root package name */
    public int f1100j = 0;

    public static a c(int i2) {
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                return new b();
            }
            return new e();
        }
        return new f();
    }

    public static boolean g(int i2) {
        boolean z2;
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                return true;
            }
            if (e.f1110k == 0) {
                if (ZApp.f1285g) {
                    e.f1110k = (byte) 2;
                } else {
                    PackageInfo packageInfo = null;
                    Context c2 = ZApp.c(null);
                    if (c2 != null) {
                        try {
                            packageInfo = c2.getPackageManager().getPackageInfo("moe.shizuku.privileged.api", 0);
                        } catch (Throwable unused) {
                        }
                    }
                    if (packageInfo != null && packageInfo.versionCode >= 502) {
                        e.f1110k = (byte) 2;
                    } else {
                        e.f1110k = (byte) 1;
                    }
                }
            }
            if (e.f1110k == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
            return true;
        }
        if (f.f1113l == 0) {
            f.f1113l = (byte) 1;
            b bVar = new b();
            if (bVar.f() && bVar.a(5, "su -v")) {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String k2 = bVar.k(true);
                    if (k2 == null) {
                        break;
                    }
                    sb.append(k2);
                    sb.append('\n');
                }
                sb.length();
                if (bVar.f1098h == 0) {
                    f.f1113l = (byte) 2;
                }
            }
            bVar.close();
        }
        if (f.f1113l != 2) {
            return false;
        }
        return true;
    }

    public final synchronized boolean a(int i2, String str) {
        if (!n(str + " ; echo -e \"\\n#@#[$?]#@#\\n\" \r\n")) {
            return false;
        }
        return l(i2, 2);
    }

    public final synchronized boolean b(String str) {
        return a(600, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f1099i = true;
        synchronized (this) {
            notifyAll();
        }
        m0.d.d(this.f1095e);
        this.f1095e = null;
        m0.d.d(this.f1096f);
        this.f1096f = null;
        m0.d.d(this.f1097g);
        this.f1097g = null;
        Process process = this.f1094d;
        if (process != null) {
            try {
                process.destroy();
            } catch (Exception unused) {
            }
            this.f1094d = null;
        }
    }

    public abstract int d();

    public final void e(Process process) {
        this.f1099i = false;
        this.f1094d = process;
        this.f1095e = new DataOutputStream(this.f1094d.getOutputStream());
        this.f1096f = new DataInputStream(this.f1094d.getInputStream());
        this.f1097g = new DataInputStream(this.f1094d.getErrorStream());
    }

    public final boolean f() {
        return (this.f1094d == null || this.f1095e == null || this.f1096f == null) ? false : true;
    }

    public final boolean h() {
        Process process = this.f1094d;
        if (process == null) {
            return true;
        }
        try {
            process.exitValue();
            if (!this.f1099i) {
                try {
                    Thread.sleep(300L);
                } catch (Exception unused) {
                }
                i();
                this.f1099i = true;
            }
            return true;
        } catch (IllegalArgumentException unused2) {
            return false;
        }
    }

    public final void i() {
        String m2;
        try {
            DataInputStream dataInputStream = this.f1097g;
            if (dataInputStream != null && dataInputStream.available() > 0) {
                StringBuilder sb = new StringBuilder();
                while (!this.f1099i && (m2 = m0.d.m(this.f1097g, false)) != null) {
                    sb.append(m2);
                    sb.append('\n');
                }
                if (sb.length() > 2) {
                    this.f1093c = sb.toString();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void j(long j2) {
        synchronized (this) {
            wait(j2);
        }
    }

    public final synchronized String k(boolean z2) {
        String str;
        DataInputStream dataInputStream;
        str = null;
        while (!this.f1099i && (dataInputStream = this.f1096f) != null && (!z2 || str == null)) {
            try {
                if (dataInputStream.available() <= 0) {
                    j(100L);
                } else if (this.f1099i) {
                    break;
                } else {
                    String m2 = m0.d.m(this.f1096f, true);
                    if (m2 != null) {
                        if (m2.startsWith("#@#[") && m2.endsWith("]#@#")) {
                            try {
                                this.f1098h = Integer.parseInt(m2.substring(4, m2.length() - 4));
                            } catch (Exception unused) {
                                this.f1098h = -1;
                            }
                            if (this.f1098h != 0) {
                                i();
                            }
                            this.f1099i = true;
                        } else {
                            str = m2;
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002b, code lost:
        r2 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean l(int r5, int r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            int r5 = r5 * 100
        L3:
            r0 = 10
            r2 = 0
            r3 = 1
            r4.j(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.io.DataInputStream r0 = r4.f1096f     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            int r0 = r0.available()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.io.DataInputStream r1 = r4.f1096f     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r1 == 0) goto L29
            if (r0 >= r6) goto L29
            int r5 = r5 + (-1)
            if (r5 <= 0) goto L29
            boolean r0 = r4.f1099i     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r0 == 0) goto L1f
            goto L29
        L1f:
            boolean r0 = r4.h()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r0 == 0) goto L3
            r4.f1099i = r3     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            monitor-exit(r4)
            return r2
        L29:
            if (r5 <= 0) goto L2c
            r2 = r3
        L2c:
            monitor-exit(r4)
            return r2
        L2e:
            r5 = move-exception
            goto L34
        L30:
            r4.f1099i = r3     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r4)
            return r2
        L34:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.l(int, int):boolean");
    }

    public final void m(String str) {
        if (!this.f1099i && this.f1095e != null) {
            try {
                this.f1095e.write((str + "\r\n").getBytes("UTF-8"));
                this.f1095e.flush();
            } catch (Exception unused) {
            }
        }
    }

    public final synchronized boolean n(String str) {
        this.f1099i = false;
        this.f1098h = -1;
        if (this.f1095e == null) {
            return false;
        }
        try {
            this.f1093c = null;
            DataInputStream dataInputStream = this.f1096f;
            if (dataInputStream != null && dataInputStream.available() > 0) {
                DataInputStream dataInputStream2 = this.f1096f;
                dataInputStream2.skip(dataInputStream2.available());
            }
            DataInputStream dataInputStream3 = this.f1097g;
            if (dataInputStream3 != null && dataInputStream3.available() > 0) {
                DataInputStream dataInputStream4 = this.f1097g;
                dataInputStream4.skip(dataInputStream4.available());
            }
            this.f1095e.write(str.getBytes("UTF-8"));
            this.f1095e.flush();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
