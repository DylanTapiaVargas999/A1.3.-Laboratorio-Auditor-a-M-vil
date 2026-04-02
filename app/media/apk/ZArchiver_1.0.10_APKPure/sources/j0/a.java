package j0;

import c0.i;
import g0.e;
import g0.f;
import g0.h;
import k0.c;
import u0.d;
/* loaded from: classes.dex */
public final class a implements g0.b {

    /* renamed from: a  reason: collision with root package name */
    public int f970a = 0;

    @Override // g0.b
    public final int a(String str, h hVar) {
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[Catch: Exception -> 0x00cf, TRY_ENTER, TryCatch #0 {Exception -> 0x00cf, blocks: (B:11:0x003b, B:15:0x0045, B:22:0x006c, B:23:0x0074, B:25:0x007a, B:27:0x0080, B:29:0x0086, B:32:0x008f, B:36:0x0099, B:37:0x00b1, B:41:0x00be, B:43:0x00c4, B:38:0x00b5, B:40:0x00bb), top: B:48:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5 A[Catch: Exception -> 0x00cf, TryCatch #0 {Exception -> 0x00cf, blocks: (B:11:0x003b, B:15:0x0045, B:22:0x006c, B:23:0x0074, B:25:0x007a, B:27:0x0080, B:29:0x0086, B:32:0x008f, B:36:0x0099, B:37:0x00b1, B:41:0x00be, B:43:0x00c4, B:38:0x00b5, B:40:0x00bb), top: B:48:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4 A[Catch: Exception -> 0x00cf, TRY_LEAVE, TryCatch #0 {Exception -> 0x00cf, blocks: (B:11:0x003b, B:15:0x0045, B:22:0x006c, B:23:0x0074, B:25:0x007a, B:27:0x0080, B:29:0x0086, B:32:0x008f, B:36:0x0099, B:37:0x00b1, B:41:0x00be, B:43:0x00c4, B:38:0x00b5, B:40:0x00bb), top: B:48:0x003b }] */
    @Override // g0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(g0.h r22, c0.b r23, int r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            boolean r4 = r22.k()
            r5 = 0
            if (r4 != 0) goto L10
            return r5
        L10:
            r0.f970a = r5
            r23.clear()
            java.lang.String r4 = r1.f923c
            int r4 = r4.length()
            r6 = 3
            r7 = 4
            r8 = 1
            if (r4 <= r8) goto L30
            boolean r4 = b.d.K(r3, r7)
            if (r4 == 0) goto L30
            c0.d r4 = new c0.d
            java.lang.String r9 = ".."
            r4.<init>(r9, r6)
            r2.add(r5, r4)
        L30:
            int r4 = r23.size()
            r9 = 32
            boolean r9 = b.d.K(r3, r9)
            r9 = r9 ^ r8
            boolean r3 = b.d.K(r3, r8)     // Catch: java.lang.Exception -> Lcf
            r10 = 2
            if (r3 == 0) goto L44
            r3 = r10
            goto L45
        L44:
            r3 = r5
        L45:
            r3 = r3 | r8
            android.content.ContentProviderClient r17 = k0.c.e(r22)     // Catch: java.lang.Exception -> Lcf
            if (r17 != 0) goto L4d
            goto L69
        L4d:
            android.net.Uri r12 = k0.c.g(r22)     // Catch: java.lang.Exception -> L69
            java.lang.String[] r13 = k0.c.f985a     // Catch: java.lang.Exception -> L69
            java.lang.String r14 = "get=list"
            java.lang.String[] r15 = new java.lang.String[r8]     // Catch: java.lang.Exception -> L69
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Exception -> L69
            r15[r5] = r3     // Catch: java.lang.Exception -> L69
            r16 = 0
            r11 = r17
            android.database.Cursor r3 = r11.query(r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L69
            k0.c.b(r17)     // Catch: java.lang.Exception -> L69
            goto L6a
        L69:
            r3 = 0
        L6a:
            if (r3 == 0) goto Lb5
            int r11 = r3.getCount()     // Catch: java.lang.Exception -> Lcf
            int r11 = r11 + r8
            r2.ensureCapacity(r11)     // Catch: java.lang.Exception -> Lcf
        L74:
            boolean r11 = r3.moveToNext()     // Catch: java.lang.Exception -> Lcf
            if (r11 == 0) goto Lb1
            java.lang.String r13 = r3.getString(r5)     // Catch: java.lang.Exception -> Lcf
            if (r9 == 0) goto L8f
            boolean r11 = r13.isEmpty()     // Catch: java.lang.Exception -> Lcf
            if (r11 != 0) goto L8f
            char r11 = r13.charAt(r5)     // Catch: java.lang.Exception -> Lcf
            r12 = 46
            if (r11 != r12) goto L8f
            goto L74
        L8f:
            int r11 = r3.getInt(r6)     // Catch: java.lang.Exception -> Lcf
            if (r11 != r8) goto L97
            r15 = r7
            goto L99
        L97:
            r11 = -1
            r15 = r11
        L99:
            c0.d r11 = new c0.d     // Catch: java.lang.Exception -> Lcf
            java.lang.String r14 = r3.getString(r8)     // Catch: java.lang.Exception -> Lcf
            r16 = 0
            long r17 = r3.getLong(r7)     // Catch: java.lang.Exception -> Lcf
            long r19 = r3.getLong(r10)     // Catch: java.lang.Exception -> Lcf
            r12 = r11
            r12.<init>(r13, r14, r15, r16, r17, r19)     // Catch: java.lang.Exception -> Lcf
            r2.add(r11)     // Catch: java.lang.Exception -> Lcf
            goto L74
        Lb1:
            r3.close()     // Catch: java.lang.Exception -> Lcf
            goto Lbe
        Lb5:
            java.lang.String r3 = k0.c.f(r22)     // Catch: java.lang.Exception -> Lcf
            if (r3 == 0) goto Lbe
            ru.zdevs.zarchiver.ZApp.j(r3)     // Catch: java.lang.Exception -> Lcf
        Lbe:
            int r2 = r23.size()     // Catch: java.lang.Exception -> Lcf
            if (r2 > r4) goto Lc9
            r2 = 2131493094(0x7f0c00e6, float:1.8609658E38)
            r0.f970a = r2     // Catch: java.lang.Exception -> Lcf
        Lc9:
            java.lang.String r2 = "plugin"
            r1.q(r2)
            return r8
        Lcf:
            r1 = 2131493079(0x7f0c00d7, float:1.8609628E38)
            r0.f970a = r1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.a.b(g0.h, c0.b, int):boolean");
    }

    @Override // g0.b
    public final i c(i iVar) {
        return null;
    }

    @Override // g0.b
    public final int d() {
        return this.f970a;
    }

    @Override // g0.b
    public final e.b e(h hVar, d dVar) {
        if (!hVar.k()) {
            return null;
        }
        try {
            f u2 = f.u(hVar);
            if (!u2.d()) {
                return null;
            }
            e.b bVar = new e.b();
            bVar.f903a = u2.l();
            bVar.f904b = u2.n();
            bVar.f905c = u2.o();
            return bVar;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // g0.b
    public final int f(h hVar) {
        int i2;
        int d2 = c.d(hVar);
        if (b.d.K(d2, 512)) {
            i2 = 33;
        } else {
            i2 = 32;
        }
        if (b.d.K(d2, 256)) {
            return i2 | 2;
        }
        return i2;
    }

    @Override // g0.b
    public final e.b g(h[] hVarArr, String[] strArr, d dVar) {
        if (!hVarArr[0].k()) {
            return null;
        }
        e.b bVar = new e.b();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            f u2 = f.u(new h(strArr[i2], hVarArr[i2]));
            bVar.f905c = u2.o() + bVar.f905c;
        }
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[RETURN] */
    @Override // g0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g0.e.a h(g0.h r10) {
        /*
            r9 = this;
            boolean r0 = r10.k()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            android.content.ContentProviderClient r0 = k0.c.e(r10)
            if (r0 != 0) goto Lf
            goto L59
        Lf:
            android.os.Bundle r2 = new android.os.Bundle     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            r2.<init>()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            java.lang.String r3 = "_account"
            java.lang.String r4 = r10.f925e     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            r2.putString(r3, r4)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            java.lang.String r3 = "_uri"
            android.net.Uri r10 = k0.c.g(r10)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            r2.putParcelable(r3, r10)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            java.lang.String r10 = "disk"
            android.os.Bundle r10 = r0.call(r10, r1, r2)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            if (r10 == 0) goto L56
            java.lang.String r2 = "_ret"
            int r2 = r10.getInt(r2)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            if (r2 == 0) goto L35
            goto L56
        L35:
            k0.c$a r2 = new k0.c$a     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            java.lang.String r3 = "_used"
            long r5 = r10.getLong(r3)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            java.lang.String r3 = "_free"
            long r7 = r10.getLong(r3)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            java.lang.String r3 = "_fs_type"
            java.lang.String r4 = r10.getString(r3)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            r3 = r2
            r3.<init>(r4, r5, r7)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L56
            k0.c.b(r0)
            goto L5a
        L51:
            r10 = move-exception
            k0.c.b(r0)
            throw r10
        L56:
            k0.c.b(r0)
        L59:
            r2 = r1
        L5a:
            if (r2 == 0) goto L71
            g0.e$a r10 = new g0.e$a
            long r5 = r2.f990a
            long r0 = r2.f991b
            long r7 = r0 + r5
            java.lang.String r0 = r2.f992c
            if (r0 == 0) goto L69
            goto L6b
        L69:
            java.lang.String r0 = "Remote"
        L6b:
            r4 = r0
            r3 = r10
            r3.<init>(r4, r5, r7)
            return r10
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.a.h(g0.h):g0.e$a");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: Exception -> 0x009c, TRY_ENTER, TryCatch #0 {Exception -> 0x009c, blocks: (B:5:0x0008, B:13:0x0029, B:14:0x002e, B:17:0x0036, B:20:0x003d, B:23:0x0048, B:27:0x0057, B:29:0x0076, B:30:0x007a, B:32:0x0082, B:33:0x008a, B:34:0x008e, B:35:0x0092, B:37:0x0098), top: B:40:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092 A[Catch: Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:5:0x0008, B:13:0x0029, B:14:0x002e, B:17:0x0036, B:20:0x003d, B:23:0x0048, B:27:0x0057, B:29:0x0076, B:30:0x007a, B:32:0x0082, B:33:0x008a, B:34:0x008e, B:35:0x0092, B:37:0x0098), top: B:40:0x0008 }] */
    @Override // g0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(g0.h r9, java.lang.String r10, int[] r11, int r12, g0.e.c r13, u0.d r14) {
        /*
            r8 = this;
            boolean r12 = r9.k()
            r0 = 0
            if (r12 != 0) goto L8
            return r0
        L8:
            android.content.ContentProviderClient r12 = k0.c.e(r9)     // Catch: java.lang.Exception -> L9c
            r7 = 1
            if (r12 != 0) goto L10
            goto L26
        L10:
            android.net.Uri r2 = k0.c.g(r9)     // Catch: java.lang.Exception -> L26
            java.lang.String[] r3 = k0.c.f986b     // Catch: java.lang.Exception -> L26
            java.lang.String r4 = "get=search"
            java.lang.String[] r5 = new java.lang.String[r7]     // Catch: java.lang.Exception -> L26
            r5[r0] = r10     // Catch: java.lang.Exception -> L26
            r6 = 0
            r1 = r12
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L26
            k0.c.b(r12)     // Catch: java.lang.Exception -> L26
            goto L27
        L26:
            r10 = 0
        L27:
            if (r10 == 0) goto L92
            g0.h r12 = new g0.h     // Catch: java.lang.Exception -> L9c
            r12.<init>(r9)     // Catch: java.lang.Exception -> L9c
        L2e:
            boolean r1 = r10.moveToNext()     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto L8e
            if (r14 == 0) goto L3d
            boolean r1 = r14.isCancelled()     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto L3d
            return r0
        L3d:
            java.lang.String r1 = r10.getString(r0)     // Catch: java.lang.Exception -> L9c
            boolean r2 = g0.e.g(r1, r11)     // Catch: java.lang.Exception -> L9c
            if (r2 != 0) goto L48
            goto L2e
        L48:
            g0.e$b r2 = new g0.e$b     // Catch: java.lang.Exception -> L9c
            r2.<init>()     // Catch: java.lang.Exception -> L9c
            r3 = 3
            int r3 = r10.getInt(r3)     // Catch: java.lang.Exception -> L9c
            if (r3 != 0) goto L56
            r3 = r7
            goto L57
        L56:
            r3 = r0
        L57:
            r2.f903a = r3     // Catch: java.lang.Exception -> L9c
            r3 = 4
            long r3 = r10.getLong(r3)     // Catch: java.lang.Exception -> L9c
            r2.f904b = r3     // Catch: java.lang.Exception -> L9c
            r3 = 2
            long r3 = r10.getLong(r3)     // Catch: java.lang.Exception -> L9c
            r2.f905c = r3     // Catch: java.lang.Exception -> L9c
            java.lang.String r3 = r10.getString(r7)     // Catch: java.lang.Exception -> L9c
            r4 = 5
            java.lang.String r4 = r10.getString(r4)     // Catch: java.lang.Exception -> L9c
            boolean r5 = u0.h.e(r4)     // Catch: java.lang.Exception -> L9c
            if (r5 == 0) goto L7a
            r13.d(r2, r9, r1, r3)     // Catch: java.lang.Exception -> L9c
            goto L2e
        L7a:
            java.lang.String r5 = r12.f923c     // Catch: java.lang.Exception -> L9c
            boolean r5 = r5.equals(r4)     // Catch: java.lang.Exception -> L9c
            if (r5 != 0) goto L8a
            g0.h r12 = new g0.h     // Catch: java.lang.Exception -> L9c
            r12.<init>(r9)     // Catch: java.lang.Exception -> L9c
            r12.p(r4)     // Catch: java.lang.Exception -> L9c
        L8a:
            r13.d(r2, r12, r1, r3)     // Catch: java.lang.Exception -> L9c
            goto L2e
        L8e:
            r10.close()     // Catch: java.lang.Exception -> L9c
            goto L9b
        L92:
            java.lang.String r9 = k0.c.f(r9)     // Catch: java.lang.Exception -> L9c
            if (r9 == 0) goto L9b
            ru.zdevs.zarchiver.ZApp.j(r9)     // Catch: java.lang.Exception -> L9c
        L9b:
            return r7
        L9c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.a.i(g0.h, java.lang.String, int[], int, g0.e$c, u0.d):boolean");
    }

    @Override // g0.b
    public final boolean j(h hVar) {
        return hVar.k();
    }

    @Override // g0.b
    public final e.b k(h hVar, String[] strArr, d dVar) {
        if (!hVar.k()) {
            return null;
        }
        e.b bVar = new e.b();
        for (String str : strArr) {
            bVar.f905c = f.u(new h(str, hVar)).o() + bVar.f905c;
        }
        return bVar;
    }
}
