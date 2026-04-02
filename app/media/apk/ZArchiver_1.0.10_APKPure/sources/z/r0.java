package z;

import g0.e;
import ru.zdevs.zarchiver.R;
import v0.a;
/* loaded from: classes.dex */
public final class r0 extends v0.c implements e.c {

    /* renamed from: e  reason: collision with root package name */
    public final ru.zdevs.zarchiver.b f2252e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2253f;

    /* renamed from: g  reason: collision with root package name */
    public final String[] f2254g;

    /* renamed from: h  reason: collision with root package name */
    public final u f2255h;

    /* renamed from: i  reason: collision with root package name */
    public int f2256i = 0;

    public r0(ru.zdevs.zarchiver.b bVar, String str, String[] strArr) {
        this.f2252e = bVar;
        this.f2253f = str;
        this.f2254g = strArr;
        this.f2255h = new u(bVar.f1499b);
    }

    @Override // g0.e.c
    public final void b(int i2) {
        u uVar = this.f2255h;
        uVar.f2272b = i2;
        v0.a aVar = this.f2013a;
        if (aVar != null) {
            aVar.b(uVar, true);
        }
    }

    @Override // g0.e.c
    public final void d(e.b bVar, g0.h hVar, String str, String str2) {
        byte b2;
        ru.zdevs.zarchiver.b bVar2 = this.f2252e;
        if (bVar2.f1515r == null) {
            return;
        }
        if (bVar.f903a) {
            b2 = -1;
        } else {
            b2 = 4;
        }
        t tVar = new t(bVar2.f1499b, new c0.f(hVar, str, str2, b2, bVar.f905c, bVar.f904b));
        v0.a aVar = this.f2013a;
        if (aVar != null) {
            aVar.b(tVar, false);
        }
        this.f2256i++;
    }

    @Override // v0.c
    public final a.b f() {
        int i2;
        String[] strArr = this.f2254g;
        ru.zdevs.zarchiver.b bVar = this.f2252e;
        System.currentTimeMillis();
        try {
            g0.h hVar = bVar.f1500c;
            String str = this.f2253f;
            int[] a2 = g0.e.a(strArr);
            if (strArr != null) {
                for (String str2 : strArr) {
                    if ("[SF]".equals(str2)) {
                        i2 = 1;
                        break;
                    }
                }
            }
            i2 = 0;
            g0.e.h(hVar, str, a2, i2, this, this);
        } catch (Exception unused) {
        }
        if (!isCancelled()) {
            if (this.f2256i <= 0) {
                bVar.f1511n = R.string.MES_FILE_NOT_FOUND;
            } else {
                bVar.f1511n = 0;
            }
        }
        u uVar = this.f2255h;
        uVar.f2272b = 100;
        return uVar;
    }

    @Override // v0.c
    public final int i() {
        return this.f2252e.f1499b;
    }

    @Override // v0.c
    public final int j() {
        return 13;
    }
}
