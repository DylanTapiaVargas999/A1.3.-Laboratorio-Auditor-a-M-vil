package r0;

import d0.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.archiver.C2JBridge;
import ru.zdevs.zarchiver.service.ZArchiverService;
import ru.zdevs.zarchiver.service.a;
/* loaded from: classes.dex */
public abstract class g extends Thread implements a {

    /* renamed from: a  reason: collision with root package name */
    public final ZArchiverService f1259a;

    /* renamed from: b  reason: collision with root package name */
    public byte f1260b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1261c;

    /* renamed from: d  reason: collision with root package name */
    public int f1262d;

    /* renamed from: e  reason: collision with root package name */
    public int f1263e;

    /* renamed from: f  reason: collision with root package name */
    public n0.a f1264f;

    /* renamed from: g  reason: collision with root package name */
    public long f1265g;

    /* renamed from: h  reason: collision with root package name */
    public ArrayList<a.b> f1266h;

    public g(ZArchiverService zArchiverService, byte b2, int i2) {
        super(null, null, "za_task" + ((int) b2), 2097152L);
        this.f1259a = zArchiverService;
        this.f1260b = b2;
        this.f1261c = i2;
        this.f1262d = 0;
        this.f1263e = 0;
        this.f1264f = null;
        b.d.f99e[i2] = b2;
        b.d.f98d[i2] = 0;
        C2JBridge.d(i2);
    }

    public void a(String str) {
    }

    public final boolean b(int i2, int i3, String str, g0.h hVar) {
        String string;
        String string2;
        ZArchiverService zArchiverService = this.f1259a;
        ru.zdevs.zarchiver.service.a aVar = zArchiverService.f1562c;
        byte b2 = this.f1260b;
        aVar.getClass();
        a.C0032a b3 = aVar.b(i2, b2, i3, ru.zdevs.zarchiver.service.a.c(hVar));
        if (b3 == null) {
            return true;
        }
        switch (b.d.f99e[b3.f1570c] & Byte.MAX_VALUE) {
            case 1:
            case 5:
                string = zArchiverService.getString(R.string.MENU_EXTRACT_TO);
                break;
            case 2:
            case 11:
            case 13:
            default:
                string = "-";
                break;
            case 3:
                string = zArchiverService.getString(R.string.MENU_COMPRESS_TO);
                break;
            case 4:
                string = zArchiverService.getString(R.string.MENU_COPY);
                break;
            case 6:
            case 8:
                string = zArchiverService.getString(R.string.MENU_DELETE);
                break;
            case 7:
                string = zArchiverService.getString(R.string.MENU_ADD_FILES);
                break;
            case 9:
                string = zArchiverService.getString(R.string.MENU_RENAME);
                break;
            case 10:
                string = zArchiverService.getString(R.string.MENU_CUT);
                break;
            case 12:
                string = zArchiverService.getString(R.string.MENU_NEW_FOLDER);
                break;
            case 14:
                string = zArchiverService.getString(R.string.MENU_INSTALL);
                break;
        }
        int i4 = b3.f1569b;
        if ((i4 != 2 && i4 != 1) || (i2 != 2 && i2 != 1)) {
            string2 = zArchiverService.getString(R.string.MES_BACKGROUND_FS_LOCKED, string, b3.f1568a);
        } else {
            string2 = zArchiverService.getString(R.string.MES_BACKGROUND_ARCHIVE_LOCKED, string);
        }
        if (str == null) {
            str = b.d.y(hVar.f923c);
        }
        m(str, string2);
        return false;
    }

    public void c(long j2) {
    }

    public final boolean d(g0.h hVar, boolean z2) {
        return e(z2 ? 1 : 2, 0, null, hVar);
    }

    public final boolean e(int i2, int i3, String str, g0.h hVar) {
        if (this.f1259a.f1562c.a(hVar, i2, this.f1261c, i3)) {
            return true;
        }
        return b(i2, i3, str, hVar);
    }

    public final boolean f(String str, List list, int i2) {
        g0.h hVar;
        boolean z2;
        if (list.size() < 100) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!e(i2, 0, str, (g0.h) it.next())) {
                    return false;
                }
            }
        } else {
            g0.h f2 = ((g0.h) list.get(0)).f();
            if (f2 != null) {
                Iterator it2 = list.iterator();
                do {
                    boolean hasNext = it2.hasNext();
                    ZArchiverService zArchiverService = this.f1259a;
                    if (hasNext) {
                        hVar = (g0.h) it2.next();
                        ru.zdevs.zarchiver.service.a aVar = zArchiverService.f1562c;
                        aVar.getClass();
                        if (aVar.b(i2, -1, 0, ru.zdevs.zarchiver.service.a.c(hVar)) != null) {
                            z2 = true;
                            continue;
                        } else {
                            z2 = false;
                            continue;
                        }
                    } else {
                        zArchiverService.f1562c.a(f2, i2, this.f1261c, 0);
                    }
                } while (!z2);
                b(i2, 0, str, hVar);
                return false;
            }
        }
        return true;
    }

    public final boolean g(g0.h hVar, List<String> list, int i2, int i3) {
        g0.h hVar2;
        boolean z2;
        if (list.size() < 100) {
            for (String str : list) {
                if (!e(i2, i3, str, new g0.h(str, hVar))) {
                    return false;
                }
            }
            return true;
        }
        Iterator<String> it = list.iterator();
        do {
            boolean hasNext = it.hasNext();
            ZArchiverService zArchiverService = this.f1259a;
            if (hasNext) {
                hVar2 = new g0.h(it.next(), hVar);
                ru.zdevs.zarchiver.service.a aVar = zArchiverService.f1562c;
                aVar.getClass();
                if (aVar.b(i2, -1, 0, ru.zdevs.zarchiver.service.a.c(hVar2)) != null) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
            } else {
                zArchiverService.f1562c.a(hVar, i2, this.f1261c, i3);
                return true;
            }
        } while (!z2);
        b(i2, i3, null, hVar2);
        return false;
    }

    public final boolean h() {
        if (!C2JBridge.f1460c && !C2JBridge.e()) {
            ZArchiverService zArchiverService = this.f1259a;
            String string = zArchiverService.getString(R.string.ERROR_7Z_LIB);
            int i2 = this.f1261c;
            d0.a.d(i2, 0, string);
            ArrayList<a.b> arrayList = new ArrayList<>(1);
            arrayList.add(d0.a.a(i2));
            zArchiverService.l(this, false, arrayList, null);
            return false;
        }
        C2JBridge.cSetOption(1, ZArchiverService.f1559g);
        C2JBridge.cSetOption(4, ZArchiverService.i(2) ? 1 : 0);
        return true;
    }

    public final int i(g0.f fVar, g0.f fVar2) {
        try {
            return C2JBridge.jAskOverwrite(this.f1261c, fVar2.i(), fVar2.o(), (int) (fVar2.n() / 1000), fVar.i(), fVar.o(), (int) (fVar.n() / 1000));
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // u0.d
    public final boolean isCancelled() {
        return b.d.K(b.d.f98d[this.f1261c], 15);
    }

    public final synchronized n0.a j() {
        if (this.f1264f == null) {
            n0.a c2 = n0.a.c(ZArchiverService.f1558f >> 24);
            this.f1264f = c2;
            c2.f1091a = this.f1261c;
            c2.f1092b = "$C";
        }
        return this.f1264f;
    }

    public final boolean k(int i2) {
        return (this.f1262d & i2) == i2;
    }

    public final boolean l() {
        ArrayList<a.b> arrayList = this.f1266h;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final void m(String str, String str2) {
        ArrayList<a.b> arrayList = this.f1266h;
        if (arrayList == null) {
            this.f1266h = new ArrayList<>(1);
        } else if (arrayList.size() > 100) {
            return;
        }
        a.b bVar = new a.b(str);
        bVar.a(0, str2);
        this.f1266h.add(bVar);
    }

    public final void n() {
        a.b a2 = d0.a.a(this.f1261c);
        if (a2 != null) {
            ArrayList<a.b> arrayList = this.f1266h;
            if (arrayList == null) {
                this.f1266h = new ArrayList<>(1);
            } else if (arrayList.size() > 100) {
                return;
            }
            this.f1266h.add(a2);
        }
    }

    public final void o(String str) {
        String str2;
        String[] h2;
        n0.a aVar = this.f1264f;
        if (aVar != null && (str2 = aVar.f1093c) != null) {
            ArrayList<a.b> arrayList = this.f1266h;
            if (arrayList == null) {
                this.f1266h = new ArrayList<>(1);
            } else if (arrayList.size() > 100) {
                return;
            }
            a.b bVar = new a.b(str);
            for (String str3 : u0.h.h(str2, '\n')) {
                if (!str3.isEmpty()) {
                    bVar.a(0, str3);
                }
            }
            if (!bVar.f404c.isEmpty()) {
                this.f1266h.add(bVar);
            }
        }
    }

    public abstract void p();

    public final void q(int i2) {
        b.d.h0(this.f1259a, this.f1261c, i2);
    }

    public final void r(byte b2) {
        this.f1260b = b2;
        b.d.f99e[this.f1261c] = b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.g.run():void");
    }
}
