package h0;

import b.d;
import c0.i;
import d0.b;
import g0.e;
import g0.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Pattern;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class a implements g0.b {

    /* renamed from: a  reason: collision with root package name */
    public int f947a = 0;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[Catch: Exception -> 0x00ad, TryCatch #0 {Exception -> 0x00ad, blocks: (B:4:0x0004, B:7:0x000b, B:8:0x001b, B:10:0x0021, B:14:0x0034, B:16:0x0040, B:18:0x0048, B:22:0x0056, B:26:0x007c, B:28:0x0082, B:30:0x00a7, B:13:0x0032, B:11:0x0027), top: B:34:0x0004, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void l(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.util.regex.Pattern r17, int[] r18, g0.e.c r19, u0.d r20) {
        /*
            r0 = r16
            if (r20 == 0) goto Lb
            boolean r1 = r20.isCancelled()     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto Lb
            return
        Lb:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lad
            r1.<init>()     // Catch: java.lang.Exception -> Lad
            e0.a r2 = e0.a.m()     // Catch: java.lang.Exception -> Lad
            r2.f(r0, r1)     // Catch: java.lang.Exception -> Lad
            java.util.Iterator r8 = r1.iterator()     // Catch: java.lang.Exception -> Lad
        L1b:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto Lad
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Exception -> Lad
            c0.d r1 = (c0.d) r1     // Catch: java.lang.Exception -> Lad
            java.lang.String r2 = r1.f307a     // Catch: java.lang.Exception -> L32
            java.util.Locale r3 = java.util.Locale.getDefault()     // Catch: java.lang.Exception -> L32
            java.lang.String r2 = r2.toLowerCase(r3)     // Catch: java.lang.Exception -> L32
            goto L34
        L32:
            java.lang.String r2 = r1.f307a     // Catch: java.lang.Exception -> Lad
        L34:
            r9 = r17
            java.util.regex.Matcher r3 = r9.matcher(r2)     // Catch: java.lang.Exception -> Lad
            boolean r3 = r3.matches()     // Catch: java.lang.Exception -> Lad
            if (r3 == 0) goto L76
            r10 = r18
            boolean r2 = g0.e.g(r2, r10)     // Catch: java.lang.Exception -> Lad
            if (r2 == 0) goto L73
            g0.e$b r2 = new g0.e$b     // Catch: java.lang.Exception -> Lad
            r2.<init>()     // Catch: java.lang.Exception -> Lad
            boolean r3 = r1.f()     // Catch: java.lang.Exception -> Lad
            if (r3 != 0) goto L55
            r3 = 1
            goto L56
        L55:
            r3 = 0
        L56:
            r2.f903a = r3     // Catch: java.lang.Exception -> Lad
            long r3 = r1.b()     // Catch: java.lang.Exception -> Lad
            r2.f904b = r3     // Catch: java.lang.Exception -> Lad
            long r3 = r1.f310d     // Catch: java.lang.Exception -> Lad
            r2.f905c = r3     // Catch: java.lang.Exception -> Lad
            g0.h r3 = new g0.h     // Catch: java.lang.Exception -> Lad
            r11 = r14
            r12 = r15
            r3.<init>(r14, r15, r0)     // Catch: java.lang.Exception -> Lad
            java.lang.String r4 = r1.f307a     // Catch: java.lang.Exception -> Lad
            java.lang.String r5 = r1.f308b     // Catch: java.lang.Exception -> Lad
            r13 = r19
            r13.d(r2, r3, r4, r5)     // Catch: java.lang.Exception -> Lad
            goto L7c
        L73:
            r11 = r14
            r12 = r15
            goto L7a
        L76:
            r11 = r14
            r12 = r15
            r10 = r18
        L7a:
            r13 = r19
        L7c:
            boolean r2 = r1.f()     // Catch: java.lang.Exception -> Lad
            if (r2 == 0) goto La5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lad
            r2.<init>()     // Catch: java.lang.Exception -> Lad
            r2.append(r0)     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = r1.f307a     // Catch: java.lang.Exception -> Lad
            r2.append(r1)     // Catch: java.lang.Exception -> Lad
            r1 = 47
            r2.append(r1)     // Catch: java.lang.Exception -> Lad
            java.lang.String r3 = r2.toString()     // Catch: java.lang.Exception -> Lad
            r1 = r14
            r2 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            l(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> Lad
        La5:
            if (r20 == 0) goto L1b
            boolean r1 = r20.isCancelled()     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto L1b
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.a.l(java.lang.String, java.lang.String, java.lang.String, java.util.regex.Pattern, int[], g0.e$c, u0.d):void");
    }

    @Override // g0.b
    public final int a(String str, h hVar) {
        int i2;
        e0.a m2 = e0.a.m();
        String i3 = d.i(hVar.f925e, str);
        ReentrantReadWriteLock reentrantReadWriteLock = m2.f534a;
        try {
            reentrantReadWriteLock.readLock().lock();
            e0.d dVar = m2.f535b;
            if (dVar == null) {
                i2 = -1;
            } else {
                i2 = dVar.i(i3);
            }
            return i2;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // g0.b
    public final boolean b(h hVar, c0.b bVar, int i2) {
        this.f947a = 0;
        if (!hVar.g()) {
            return false;
        }
        String str = hVar.f923c;
        String str2 = hVar.f925e;
        bVar.clear();
        if (d.K(i2, 4) && (!hVar.i() || str2.length() > 1)) {
            bVar.add(0, new c0.d("..", (byte) 3));
        }
        int size = bVar.size();
        try {
            e0.a m2 = e0.a.m();
            if (!m2.n(str) || d.K(i2, 1) || (m2.k() != 0 && m2.k() != 3)) {
                try {
                    d0.b.d(hVar);
                } catch (b.C0008b | UnsatisfiedLinkError unused) {
                    this.f947a = R.string.ERROR_7Z_LIB;
                }
            }
            if (m2.k() != 13) {
                m2.f(str2, bVar);
                if (bVar.size() <= size) {
                    int k2 = e0.a.m().k();
                    if (k2 == 2) {
                        this.f947a = R.string.ERROR_WRONG_PASSWORD;
                    } else if (k2 == 3) {
                        this.f947a = R.string.MES_CORRUP_ARCHICHE;
                    } else if (k2 == 13) {
                        this.f947a = R.string.MES_CANCEL_PROCES;
                    } else if (k2 == 200) {
                        this.f947a = R.string.MES_ACCESS_DENIED;
                    } else {
                        this.f947a = R.string.MES_EMPTY_FOLDER;
                    }
                }
            } else {
                this.f947a = R.string.MES_CANCEL_PROCES;
            }
        } catch (Exception unused2) {
        }
        return true;
    }

    @Override // g0.b
    public final i c(i iVar) {
        return null;
    }

    @Override // g0.b
    public final int d() {
        return this.f947a;
    }

    @Override // g0.b
    public final e.b e(h hVar, u0.d dVar) {
        if (!hVar.g()) {
            return null;
        }
        try {
            return e0.a.m().e(hVar.f925e, dVar);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // g0.b
    public final int f(h hVar) {
        return 16;
    }

    @Override // g0.b
    public final e.b g(h[] hVarArr, String[] strArr, u0.d dVar) {
        if (!hVarArr[0].g()) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (hVarArr[i2] != null && strArr[i2] != null) {
                    arrayList.add(hVarArr[i2].f925e + "/" + strArr[i2]);
                }
            }
            return e0.a.m().g(arrayList, dVar);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // g0.b
    public final e.a h(h hVar) {
        String string;
        if (!hVar.g()) {
            return null;
        }
        long d2 = e0.a.m().d();
        if (ZApp.f1281c == null) {
            string = "";
        } else {
            string = ZApp.f1281c.getResources().getString(R.string.FINFO_FS_TYPE_ARCHIVE);
        }
        return new e.a(string, 0L, d2);
    }

    @Override // g0.b
    public final boolean i(h hVar, String str, int[] iArr, int i2, e.c cVar, u0.d dVar) {
        boolean z2;
        List<e0.b> r2;
        String str2;
        boolean z3;
        String sb;
        int[] iArr2 = iArr;
        if (!hVar.g()) {
            return false;
        }
        String str3 = hVar.f923c;
        String str4 = hVar.f925e;
        if (!str4.isEmpty() && !str4.endsWith("/")) {
            str4 = str4.concat("/");
        }
        String str5 = hVar.f921a;
        try {
            if (!e0.a.m().n(str3)) {
                return false;
            }
        } catch (Exception unused) {
        }
        Pattern compile = Pattern.compile(u0.h.c(str, false)[0]);
        try {
            cVar.b(10);
            e0.a m2 = e0.a.m();
            if (!d.K(i2, 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ReentrantReadWriteLock reentrantReadWriteLock = m2.f534a;
            reentrantReadWriteLock.readLock().lock();
            e0.d dVar2 = m2.f535b;
            if (dVar2 == null) {
                r2 = null;
            } else {
                r2 = dVar2.r(str4, compile, z2, dVar);
            }
            reentrantReadWriteLock.readLock().unlock();
            char c2 = '/';
            if (r2 != null) {
                cVar.b(66);
                for (e0.b bVar : r2) {
                    String str6 = bVar.f538a;
                    if (e.g(str6, iArr2)) {
                        e0.b bVar2 = bVar.f543f;
                        if (bVar2 == null) {
                            sb = "";
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(c2);
                            sb2.append(bVar2.f538a);
                            for (e0.b bVar3 = bVar2.f543f; bVar3 != null; bVar3 = bVar3.f543f) {
                                sb2.insert(0, bVar3.f538a).insert(0, c2);
                            }
                            sb = sb2.toString();
                        }
                        e.b bVar4 = new e.b();
                        bVar4.f903a = !bVar.b();
                        bVar4.f904b = bVar.f540c * 1000;
                        bVar4.f905c = bVar.f539b;
                        cVar.d(bVar4, new h(str5, str3, sb), str6, null);
                        iArr2 = iArr;
                        c2 = '/';
                    }
                }
                cVar.b(100);
            } else {
                ArrayList<c0.d> arrayList = new ArrayList<>();
                e0.a.m().f(str4, arrayList);
                if (str4.startsWith("/")) {
                    str4 = str4.substring(1);
                }
                String str7 = str4;
                int size = arrayList.size();
                Iterator<c0.d> it = arrayList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    c0.d next = it.next();
                    try {
                        str2 = next.f307a.toLowerCase(Locale.getDefault());
                    } catch (Exception unused2) {
                        str2 = next.f307a;
                    }
                    if (compile.matcher(str2).matches() && e.g(str2, iArr)) {
                        e.b bVar5 = new e.b();
                        if (!next.f()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        bVar5.f903a = z3;
                        bVar5.f904b = next.b();
                        bVar5.f905c = next.f310d;
                        cVar.d(bVar5, new h(str5, str3, str7), next.f307a, next.f308b);
                    }
                    if (next.f() && !d.K(i2, 1)) {
                        l(str5, str3, str7 + next.f307a + '/', compile, iArr, cVar, dVar);
                    }
                    if (dVar != null && dVar.isCancelled()) {
                        break;
                    }
                    i3++;
                    cVar.b((i3 * 100) / size);
                }
            }
        } catch (Exception unused3) {
        }
        return true;
    }

    @Override // g0.b
    public final boolean j(h hVar) {
        return hVar.g();
    }

    @Override // g0.b
    public final e.b k(h hVar, String[] strArr, u0.d dVar) {
        if (!hVar.g()) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String str = hVar.f925e;
            for (String str2 : strArr) {
                if (str2 != null) {
                    arrayList.add(str + "/" + str2);
                }
            }
            return e0.a.m().g(arrayList, dVar);
        } catch (Exception unused) {
            return null;
        }
    }
}
