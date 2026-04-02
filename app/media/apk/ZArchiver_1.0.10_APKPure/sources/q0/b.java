package q0;

import android.os.CancellationSignal;
import android.os.FileUtils;
import android.system.Os;
import android.text.TextUtils;
import g0.f;
import g0.h;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import r0.g;
/* loaded from: classes.dex */
public final class b {

    /* loaded from: classes.dex */
    public class a implements FileUtils.ProgressListener {

        /* renamed from: a  reason: collision with root package name */
        public long f1228a = 0;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ r0.a f1229b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ CancellationSignal f1230c;

        public a(r0.a aVar, CancellationSignal cancellationSignal) {
            this.f1229b = aVar;
            this.f1230c = cancellationSignal;
        }

        @Override // android.os.FileUtils.ProgressListener
        public final void onProgress(long j2) {
            if (((g) this.f1229b).isCancelled()) {
                this.f1230c.cancel();
            }
            this.f1229b.c(j2 - this.f1228a);
            this.f1228a = j2;
        }
    }

    /* renamed from: q0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class ExecutorC0024b implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(r0.a r16, g0.f r17, g0.h r18, int r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.b.a(r0.a, g0.f, g0.h, int, int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(r0.a r12, g0.f r13, g0.f r14, boolean r15) {
        /*
            r0 = 0
            r1 = 0
            r3 = 0
            long r4 = r13.o()     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8d
            java.io.OutputStream r4 = r14.x(r4)     // Catch: java.lang.Throwable -> L8a java.lang.Exception -> L8d
            if (r4 == 0) goto L80
            java.io.InputStream r3 = r13.w()     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
            long r5 = r13.o()     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
            int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r7 >= 0) goto L1f
            int r5 = r3.available()     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
            long r5 = (long) r5     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
        L1f:
            r8 = r5
            if (r15 == 0) goto L2d
            long r5 = r14.o()     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
            int r15 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r15 >= 0) goto L2d
            r15 = 1
            r11 = r15
            goto L2e
        L2d:
            r11 = r0
        L2e:
            int r15 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
            r5 = 29
            if (r15 >= r5) goto L5a
            r6 = r12
            r7 = r3
            r10 = r4
            boolean r15 = c(r6, r7, r8, r10, r11)     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
            r0.g r12 = (r0.g) r12
            boolean r12 = r12.isCancelled()
            m0.d.d(r3)
            if (r12 != 0) goto L51
            long r5 = r13.n()
            int r13 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r13 <= 0) goto L51
            r14.z(r5, r4)
        L51:
            m0.d.d(r4)
            if (r12 == 0) goto L59
            f(r14)
        L59:
            return r15
        L5a:
            r6 = r12
            r7 = r3
            r10 = r4
            boolean r15 = d(r6, r7, r8, r10, r11)     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
            r0.g r12 = (r0.g) r12
            boolean r12 = r12.isCancelled()
            m0.d.d(r3)
            if (r12 != 0) goto L77
            long r5 = r13.n()
            int r13 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r13 <= 0) goto L77
            r14.z(r5, r4)
        L77:
            m0.d.d(r4)
            if (r12 == 0) goto L7f
            f(r14)
        L7f:
            return r15
        L80:
            java.lang.Exception r15 = new java.lang.Exception     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
            java.lang.String r5 = "Failed to open"
            r15.<init>(r5)     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
            throw r15     // Catch: java.lang.Exception -> L88 java.lang.Throwable -> Lb5
        L88:
            r15 = move-exception
            goto L8f
        L8a:
            r15 = move-exception
            r4 = r3
            goto Lb6
        L8d:
            r15 = move-exception
            r4 = r3
        L8f:
            java.lang.String r5 = r13.i()     // Catch: java.lang.Throwable -> Lb5
            k(r12, r5, r15)     // Catch: java.lang.Throwable -> Lb5
            r0.g r12 = (r0.g) r12
            boolean r12 = r12.isCancelled()
            m0.d.d(r3)
            if (r12 != 0) goto Lac
            long r5 = r13.n()
            int r13 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r13 <= 0) goto Lac
            r14.z(r5, r4)
        Lac:
            m0.d.d(r4)
            if (r12 == 0) goto Lb4
            f(r14)
        Lb4:
            return r0
        Lb5:
            r15 = move-exception
        Lb6:
            r0.g r12 = (r0.g) r12
            boolean r12 = r12.isCancelled()
            m0.d.d(r3)
            if (r12 != 0) goto Lcc
            long r5 = r13.n()
            int r13 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r13 <= 0) goto Lcc
            r14.z(r5, r4)
        Lcc:
            m0.d.d(r4)
            if (r12 == 0) goto Ld4
            f(r14)
        Ld4:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.b.b(r0.a, g0.f, g0.f, boolean):boolean");
    }

    public static boolean c(r0.a aVar, InputStream inputStream, long j2, OutputStream outputStream, boolean z2) {
        long j3 = j2 / 100;
        if (j3 < 262144) {
            j3 = 262144;
        }
        byte[] bArr = new byte[8192];
        long j4 = 0;
        long j5 = 0;
        while (true) {
            int read = inputStream.read(bArr, 0, 8192);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
                j4 += read;
                if (j4 >= j3) {
                    aVar.c(j4);
                    j5 += j4;
                    if (((g) aVar).isCancelled()) {
                        return false;
                    }
                    j4 = 0;
                }
            } else {
                aVar.c(j4);
                long j6 = j5 + j4;
                outputStream.flush();
                if (((g) aVar).isCancelled() || j6 < j2) {
                    return false;
                }
                if (z2 && (outputStream instanceof FileOutputStream)) {
                    try {
                        Os.ftruncate(((FileOutputStream) outputStream).getFD(), j2);
                        return true;
                    } catch (Exception unused) {
                        return true;
                    }
                }
                return true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039 A[Catch: Exception -> 0x0074, TRY_ENTER, TryCatch #1 {Exception -> 0x0074, blocks: (B:3:0x0001, B:7:0x0013, B:9:0x0017, B:10:0x0027, B:12:0x0031, B:16:0x0039, B:17:0x0041, B:22:0x0065, B:24:0x0069), top: B:50:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean d(r0.a r5, java.io.InputStream r6, long r7, java.io.OutputStream r9, boolean r10) {
        /*
            r0 = 0
            r1 = r5
            r0.g r1 = (r0.g) r1     // Catch: java.lang.Exception -> L74
            int r1 = r1.f1263e     // Catch: java.lang.Exception -> L74
            r2 = 1
            boolean r1 = b.d.K(r1, r2)     // Catch: java.lang.Exception -> L74
            if (r1 != 0) goto L41
            r3 = 4096(0x1000, double:2.0237E-320)
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 <= 0) goto L41
            boolean r1 = r9 instanceof java.io.FileOutputStream     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L41
            r1 = r5
            r0.g r1 = (r0.g) r1     // Catch: java.lang.Exception -> L74
            ru.zdevs.zarchiver.service.ZArchiverService r1 = r1.f1259a     // Catch: java.lang.Exception -> L74
            java.lang.Class<android.os.storage.StorageManager> r3 = android.os.storage.StorageManager.class
            java.lang.Object r1 = r1.getSystemService(r3)     // Catch: java.lang.Exception -> L74
            android.os.storage.StorageManager r1 = (android.os.storage.StorageManager) r1     // Catch: java.lang.Exception -> L74
            r3 = r9
            java.io.FileOutputStream r3 = (java.io.FileOutputStream) r3     // Catch: java.lang.Exception -> L74
            java.io.FileDescriptor r3 = r3.getFD()     // Catch: java.io.IOException -> L36 java.lang.Exception -> L74
            boolean r4 = r1.isAllocationSupported(r3)     // Catch: java.io.IOException -> L36 java.lang.Exception -> L74
            if (r4 == 0) goto L36
            r1.allocateBytes(r3, r7)     // Catch: java.io.IOException -> L36 java.lang.Exception -> L74
            r1 = r2
            goto L37
        L36:
            r1 = r0
        L37:
            if (r1 != 0) goto L41
            r1 = r5
            r0.g r1 = (r0.g) r1     // Catch: java.lang.Exception -> L74
            int r3 = r1.f1263e     // Catch: java.lang.Exception -> L74
            r3 = r3 | r2
            r1.f1263e = r3     // Catch: java.lang.Exception -> L74
        L41:
            android.os.CancellationSignal r1 = new android.os.CancellationSignal     // Catch: java.lang.Exception -> L74
            r1.<init>()     // Catch: java.lang.Exception -> L74
            q0.b$b r3 = new q0.b$b     // Catch: java.lang.Exception -> L74
            r3.<init>()     // Catch: java.lang.Exception -> L74
            q0.b$a r4 = new q0.b$a     // Catch: java.lang.Exception -> L74
            r4.<init>(r5, r1)     // Catch: java.lang.Exception -> L74
            long r3 = android.os.FileUtils.copy(r6, r9, r1, r3, r4)     // Catch: java.lang.Exception -> L74
            r9.flush()     // Catch: java.lang.Exception -> L74
            r0.g r5 = (r0.g) r5     // Catch: java.lang.Exception -> L74
            boolean r5 = r5.isCancelled()     // Catch: java.lang.Exception -> L74
            if (r5 != 0) goto L73
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r5 < 0) goto L73
            if (r10 == 0) goto L72
            boolean r5 = r9 instanceof java.io.FileOutputStream     // Catch: java.lang.Exception -> L74
            if (r5 == 0) goto L72
            java.io.FileOutputStream r9 = (java.io.FileOutputStream) r9     // Catch: java.lang.Exception -> L74
            java.io.FileDescriptor r5 = r9.getFD()     // Catch: java.lang.Exception -> L72
            android.system.Os.ftruncate(r5, r7)     // Catch: java.lang.Exception -> L72
        L72:
            return r2
        L73:
            return r0
        L74:
            r5 = move-exception
            boolean r7 = r5 instanceof java.io.IOException
            if (r7 == 0) goto L9d
            boolean r7 = r9 instanceof k0.e
            if (r7 == 0) goto L86
            k0.e r9 = (k0.e) r9
            g0.h r6 = r9.f1009c
            java.lang.String r6 = k0.c.f(r6)
            goto L94
        L86:
            boolean r7 = r6 instanceof k0.d
            if (r7 == 0) goto L93
            k0.d r6 = (k0.d) r6
            g0.h r6 = r6.f1004c
            java.lang.String r6 = k0.c.f(r6)
            goto L94
        L93:
            r6 = 0
        L94:
            if (r6 != 0) goto L97
            goto L9d
        L97:
            java.io.IOException r5 = new java.io.IOException
            r5.<init>(r6)
            throw r5
        L9d:
            boolean r6 = r5 instanceof android.os.OperationCanceledException
            if (r6 == 0) goto La2
            return r0
        La2:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.b.d(r0.a, java.io.InputStream, long, java.io.OutputStream, boolean):boolean");
    }

    public static void e(r0.a aVar, f fVar, int i2) {
        if (fVar == null) {
            return;
        }
        if (fVar.k()) {
            for (f fVar2 : fVar.p()) {
                e(aVar, fVar2, i2);
            }
        }
        aVar.a(fVar.g().substring(i2));
        try {
            fVar.c();
        } catch (Exception e2) {
            k(aVar, fVar.i(), e2);
        }
    }

    public static boolean f(f fVar) {
        try {
            return fVar.c();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void g(r0.a aVar, f fVar, h[] hVarArr) {
        f[] p2;
        boolean z2;
        if (fVar == null) {
            return;
        }
        if (fVar.k()) {
            for (f fVar2 : fVar.p()) {
                if (hVarArr != null && !fVar2.k()) {
                    int length = hVarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (fVar2.f912a.equals(hVarArr[i2])) {
                                z2 = false;
                                break;
                            }
                            i2++;
                        } else {
                            z2 = true;
                            break;
                        }
                    }
                    if (!z2) {
                    }
                }
                g(aVar, fVar2, hVarArr);
            }
        }
        try {
            fVar.c();
        } catch (Exception e2) {
            k(aVar, fVar.i(), e2);
        }
    }

    public static String h(String str, boolean z2, String str2, f fVar) {
        String str3;
        String concat;
        String sb;
        int lastIndexOf;
        if (z2 || (lastIndexOf = str.lastIndexOf(46)) < 0 || lastIndexOf + 1 >= str.length()) {
            str3 = "";
        } else {
            String substring = str.substring(0, lastIndexOf);
            str3 = str.substring(lastIndexOf);
            str = substring;
        }
        int i2 = 1;
        do {
            if (i2 == 1 && str2 != null) {
                sb = str + "(" + str2 + ")" + str3;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("(");
                if (str2 == null) {
                    concat = "";
                } else {
                    concat = str2.concat(" ");
                }
                sb2.append(concat);
                sb2.append(i2);
                sb2.append(")");
                sb2.append(str3);
                sb = sb2.toString();
            }
            i2++;
        } while (fVar.f(sb));
        return sb;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00cc, code lost:
        if (r16.t(r1) == false) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int i(r0.a r15, g0.f r16, g0.f r17, int r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.b.i(r0.a, g0.f, g0.f, int, int, int):int");
    }

    public static int j(r0.a aVar, h hVar, h hVar2, int i2, int i3) {
        if (hVar2 == null) {
            return -1;
        }
        return i(aVar, f.u(hVar), f.u(hVar2), i2, i3, 0);
    }

    public static void k(r0.a aVar, String str, Exception exc) {
        String localizedMessage = exc.getLocalizedMessage();
        if (TextUtils.isEmpty(localizedMessage)) {
            localizedMessage = exc.getMessage();
        }
        if (TextUtils.isEmpty(localizedMessage)) {
            localizedMessage = exc.getClass().getName();
        }
        ((g) aVar).m(str, localizedMessage);
    }
}
