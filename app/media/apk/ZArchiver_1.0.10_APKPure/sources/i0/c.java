package i0;

import c0.i;
import g0.e;
import g0.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import o0.d;
/* loaded from: classes.dex */
public final class c implements g0.b {

    /* renamed from: a  reason: collision with root package name */
    public int f958a = 0;

    /* renamed from: b  reason: collision with root package name */
    public n0.a f959b = null;

    public static e.b l(n0.a aVar, File file) {
        if (aVar != null && file != null) {
            ArrayList arrayList = new ArrayList();
            if (o0.d.d(aVar, arrayList, file.getAbsolutePath(), 5, true) && !arrayList.isEmpty()) {
                e.b bVar = new e.b();
                d.a aVar2 = (d.a) arrayList.get(0);
                String str = aVar2.f1127a;
                if (str != null && str.endsWith(file.getName())) {
                    bVar.f903a = !aVar2.f1133g;
                    bVar.f904b = aVar2.f1129c;
                    bVar.f905c = aVar2.f1128b;
                    bVar.f907e = aVar2.f1134h;
                    bVar.f908f = aVar2.f1135i;
                    bVar.f909g = aVar2.f1132f;
                    bVar.f910h = aVar2.f1131e;
                    bVar.f911i = aVar2.f1130d;
                }
                return bVar;
            }
            return null;
        }
        return null;
    }

    @Override // g0.b
    public final int a(String str, h hVar) {
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bf  */
    @Override // g0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(g0.h r26, c0.b r27, int r28) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.c.b(g0.h, c0.b, int):boolean");
    }

    @Override // g0.b
    public final i c(i iVar) {
        byte b2;
        long j2;
        int size = iVar.size();
        String[] strArr = new String[size];
        Iterator<c0.d> it = iVar.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            c0.f fVar = (c0.f) it.next();
            strArr[i2] = fVar.f320k.f923c + '/' + fVar.f307a;
            i2++;
        }
        ArrayList arrayList = new ArrayList(size);
        m();
        o0.d.e(this.f959b, arrayList, "", strArr, 6, false);
        n0.a aVar = this.f959b;
        if (aVar != null) {
            aVar.close();
            this.f959b = null;
        }
        i iVar2 = new i(iVar.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            d.a aVar2 = (d.a) it2.next();
            h hVar = new h("root", b.d.A(aVar2.f1127a));
            String y2 = b.d.y(aVar2.f1127a);
            if (aVar2.f1133g) {
                b2 = 4;
            } else {
                b2 = -1;
            }
            byte b3 = b2;
            if (aVar2.f1134h) {
                j2 = -2;
            } else {
                j2 = aVar2.f1128b;
            }
            iVar2.i(new c0.f(hVar, y2, null, b3, j2, aVar2.f1129c));
        }
        return iVar2;
    }

    @Override // g0.b
    public final int d() {
        return this.f958a;
    }

    @Override // g0.b
    public final e.b e(h hVar, u0.d dVar) {
        e.b bVar;
        if (!hVar.j()) {
            return null;
        }
        m();
        File file = hVar.toFile();
        if (file != null) {
            bVar = l(this.f959b, file);
        } else {
            bVar = null;
        }
        if (bVar != null && !bVar.f903a) {
            String absolutePath = file.getAbsolutePath();
            if (!"/".equals(absolutePath)) {
                n0.a aVar = this.f959b;
                aVar.f1092b = "$C";
                o0.c.c(aVar, absolutePath, bVar);
            }
        }
        n0.a aVar2 = this.f959b;
        if (aVar2 != null) {
            aVar2.close();
            this.f959b = null;
        }
        return bVar;
    }

    @Override // g0.b
    public final int f(h hVar) {
        return 0;
    }

    @Override // g0.b
    public final e.b g(h[] hVarArr, String[] strArr, u0.d dVar) {
        return null;
    }

    @Override // g0.b
    public final e.a h(h hVar) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x015c  */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    @Override // g0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(g0.h r18, java.lang.String r19, int[] r20, int r21, g0.e.c r22, u0.d r23) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.c.i(g0.h, java.lang.String, int[], int, g0.e$c, u0.d):boolean");
    }

    @Override // g0.b
    public final boolean j(h hVar) {
        return false;
    }

    @Override // g0.b
    public final e.b k(h hVar, String[] strArr, u0.d dVar) {
        e.b bVar;
        ArrayList arrayList;
        if (!hVar.j()) {
            return null;
        }
        m();
        try {
            arrayList = new ArrayList();
        } catch (Exception unused) {
            bVar = null;
        }
        if (o0.d.e(this.f959b, arrayList, hVar.r(), strArr, 5, true) && !arrayList.isEmpty()) {
            bVar = new e.b();
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    d.a aVar = (d.a) it.next();
                    if (dVar != null && dVar.isCancelled()) {
                        this.f959b.m("$C");
                        return null;
                    } else if (aVar.f1133g) {
                        e.b bVar2 = new e.b();
                        if (o0.c.c(this.f959b, b.d.i(hVar.r(), aVar.f1127a), bVar2)) {
                            bVar.f905c += bVar2.f905c;
                            bVar.f906d += bVar2.f906d;
                        }
                    } else {
                        bVar.f905c += aVar.f1128b;
                        bVar.f906d++;
                    }
                }
            } catch (Exception unused2) {
            }
            n0.a aVar2 = this.f959b;
            if (aVar2 != null) {
                aVar2.close();
                this.f959b = null;
            }
            return bVar;
        }
        return null;
    }

    public final void m() {
        if (!n0.a.g(s0.b.f1892m)) {
            return;
        }
        n0.a c2 = n0.a.c(s0.b.f1892m);
        this.f959b = c2;
        if (!c2.f()) {
            this.f959b = null;
        }
    }
}
