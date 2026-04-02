package r0;

import android.content.Intent;
import d0.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ru.zdevs.zarchiver.archiver.C2JBridge;
import ru.zdevs.zarchiver.service.ZArchiverService;
/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f1237i;

    /* renamed from: j  reason: collision with root package name */
    public g0.h f1238j;

    /* renamed from: k  reason: collision with root package name */
    public String f1239k;

    /* renamed from: l  reason: collision with root package name */
    public Object f1240l;

    /* renamed from: m  reason: collision with root package name */
    public Object f1241m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ZArchiverService zArchiverService, int i2, int i3) {
        super(zArchiverService, (byte) 7, i2);
        this.f1237i = i3;
        if (i3 != 1) {
        } else {
            super(zArchiverService, (byte) 9, i2);
        }
    }

    @Override // r0.g
    public final void p() {
        g0.h[] hVarArr;
        g0.h hVar;
        q0.c cVar;
        int i2;
        g0.h hVar2;
        boolean z2;
        g0.h hVar3;
        boolean z3;
        boolean z4;
        String[] h2;
        g0.h hVar4;
        String str;
        boolean cAddFiles;
        String[] h3;
        String str2;
        int i3;
        String str3;
        String b2;
        boolean z5;
        boolean z6 = false;
        int i4 = 3;
        switch (this.f1237i) {
            case 0:
                if (k(4)) {
                    i4 = 4;
                }
                if (d(this.f1238j, true)) {
                    int size = ((List) this.f1240l).size();
                    int i5 = 0;
                    while (true) {
                        char c2 = '\\';
                        if (i5 < size) {
                            if (g((g0.h) ((List) this.f1241m).get(i5), Arrays.asList(u0.h.h((String) ((List) this.f1240l).get(i5), '\\')), i4, 1)) {
                                i5++;
                            } else {
                                return;
                            }
                        } else {
                            if (!k(1)) {
                                hVar = new g0.h(this.f1238j.f923c);
                                cVar = q0.c.c(hVar, true);
                                if (cVar != null) {
                                    byte[] bArr = b.d.f99e;
                                    int i6 = this.f1261c;
                                    bArr[i6] = (byte) (bArr[i6] | Byte.MIN_VALUE);
                                    if (!cVar.b(this)) {
                                        m(this.f1238j.e(), "Failed to write to archive");
                                        return;
                                    }
                                }
                                if (k(4)) {
                                    String r2 = this.f1238j.r();
                                    int size2 = ((List) this.f1240l).size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        String d2 = b.d.d(((g0.h) ((List) this.f1241m).get(i7)).r());
                                        for (String str4 : u0.h.h((String) ((List) this.f1240l).get(i7), c2)) {
                                            StringBuilder sb = new StringBuilder();
                                            if (str4.startsWith("/")) {
                                                str2 = "";
                                            } else {
                                                str2 = d2;
                                            }
                                            sb.append(str2);
                                            sb.append(str4);
                                            sb.append("/");
                                            if (r2.startsWith(sb.toString())) {
                                                hVarArr = new g0.h[]{this.f1238j};
                                            }
                                        }
                                        i7++;
                                        c2 = '\\';
                                    }
                                }
                                hVarArr = null;
                            } else {
                                hVarArr = null;
                                hVar = null;
                                cVar = null;
                            }
                            int size3 = ((List) this.f1240l).size();
                            int i8 = 0;
                            boolean z7 = false;
                            boolean z8 = true;
                            while (true) {
                                if (i8 < size3) {
                                    String str5 = (String) ((List) this.f1240l).get(i8);
                                    g0.h hVar5 = (g0.h) ((List) this.f1241m).get(i8);
                                    d0.a.b(this.f1261c, false, this.f1238j.f923c);
                                    if (isCancelled()) {
                                        cAddFiles = false;
                                    } else if (k(1)) {
                                        cAddFiles = q0.a.a(j(), this.f1238j.f923c, this.f1239k, str5, hVar5.f923c);
                                    } else if (h()) {
                                        if (cVar != null) {
                                            str = cVar.f1232b;
                                        } else {
                                            str = this.f1238j.f923c;
                                        }
                                        cAddFiles = C2JBridge.cAddFiles(this.f1261c, str, this.f1239k, str5, hVar5.f923c);
                                    } else {
                                        z8 = false;
                                    }
                                    n();
                                    if (!isCancelled()) {
                                        if (z8 && cAddFiles) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (!z7 && !cAddFiles) {
                                            z7 = false;
                                        } else {
                                            z7 = true;
                                        }
                                        i8++;
                                    }
                                }
                            }
                            if (cVar != null) {
                                cVar.a(this);
                            }
                            if (!k(1) && k(4) && z8 && !l()) {
                                g0.f u2 = g0.f.u(hVar);
                                if (u2.d() && u2.o() > 200) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    String[] h4 = u0.h.h((String) ((List) this.f1240l).get(0), '\\');
                                    if (h4.length != 0) {
                                        if (h4[0].startsWith("/")) {
                                            hVar3 = new g0.h(h4[0]);
                                        } else {
                                            hVar3 = new g0.h(h4[0], (g0.h) ((List) this.f1241m).get(0));
                                        }
                                        if (hVar3.j() && w0.f.b(hVar3) == 1) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (hVarArr != null && hVarArr.length != 0) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        int size4 = ((List) this.f1240l).size();
                                        for (int i9 = 0; i9 < size4; i9++) {
                                            g0.h hVar6 = (g0.h) ((List) this.f1241m).get(i9);
                                            for (String str6 : u0.h.h((String) ((List) this.f1240l).get(i9), '\\')) {
                                                if (isCancelled()) {
                                                    break;
                                                }
                                                if (str6.startsWith("/")) {
                                                    hVar4 = new g0.h(str6);
                                                } else {
                                                    hVar4 = new g0.h(str6, hVar6);
                                                }
                                                g0.f u3 = g0.f.u(hVar4);
                                                if (u3.d()) {
                                                    q0.b.g(this, u3, hVarArr);
                                                    if (z3) {
                                                        p0.f.c(hVar4.f923c, u3.k(), z4);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (z8) {
                                i2 = 1179648;
                            } else {
                                i2 = 1114112;
                            }
                            q(i2);
                            this.f1259a.l(this, z8, this.f1266h, null);
                            if (k(256) && z8 && (hVar2 = (g0.h) ((List) this.f1241m).get(0)) != null && hVar2.j()) {
                                String str7 = (String) ((List) this.f1240l).get(0);
                                if (!str7.isEmpty()) {
                                    if (str7.charAt(0) == '\\') {
                                        str7 = str7.substring(1);
                                    }
                                    if (!str7.contains("\\")) {
                                        ZArchiverService zArchiverService = this.f1259a;
                                        int i10 = this.f1261c;
                                        String str8 = hVar2.r() + '/' + str7;
                                        synchronized (zArchiverService) {
                                            if (zArchiverService.f1560a) {
                                                Intent h5 = ZArchiverService.h(i10, 0);
                                                h5.putExtra("iAction", 20);
                                                h5.putExtra("sFilePath", str8);
                                                zArchiverService.sendBroadcast(h5);
                                            }
                                        }
                                    }
                                }
                            }
                            if (z7) {
                                this.f1259a.m(this.f1261c, 1, null);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            default:
                if (d(this.f1238j, true)) {
                    String str9 = this.f1238j.f923c;
                    int i11 = this.f1261c;
                    d0.a.b(i11, false, str9);
                    if (!isCancelled()) {
                        if (k(1)) {
                            n0.a j2 = j();
                            String str10 = this.f1238j.f923c;
                            String str11 = (String) this.f1241m;
                            String str12 = this.f1239k;
                            String str13 = (String) this.f1240l;
                            ArrayList<n0.a> arrayList = q0.a.f1227a;
                            if (j2.f()) {
                                q0.a.b(j2);
                                String g2 = q0.a.g(j2, u0.c.b(str10), true);
                                if (j2.b(b.d.r() + " rn '" + b2.replace("'", "'\\''") + "' " + q0.a.e(str11) + " -- '" + str12.replace("'", "'\\''") + "' '" + str13.replace("'", "'\\''") + "'") && b.d.S(j2) == 2) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (g2 != null) {
                                    q0.a.g(j2, g2, false);
                                }
                                q0.a.d(j2);
                                z6 = z5;
                            }
                        } else if (h()) {
                            q0.c c3 = q0.c.c(new g0.h(this.f1238j.f923c), true);
                            if (c3 != null) {
                                byte[] bArr2 = b.d.f99e;
                                bArr2[i11] = (byte) (bArr2[i11] | Byte.MIN_VALUE);
                                if (!c3.b(this)) {
                                    d0.a.d(i11, 0, "Failed to write to archive");
                                    c3 = null;
                                }
                            }
                            if (c3 != null) {
                                str3 = c3.f1232b;
                            } else {
                                str3 = this.f1238j.f923c;
                            }
                            z6 = C2JBridge.cRename(i11, str3, (String) this.f1241m, this.f1239k, (String) this.f1240l);
                            if (c3 != null) {
                                c3.a(this);
                            }
                        }
                    }
                    n();
                    if (z6) {
                        i3 = 1179648;
                    } else {
                        i3 = 1114112;
                    }
                    q(i3);
                    ArrayList<a.b> arrayList2 = this.f1266h;
                    ZArchiverService zArchiverService2 = this.f1259a;
                    zArchiverService2.l(this, z6, arrayList2, null);
                    if (z6) {
                        zArchiverService2.m(i11, 3, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void s(g0.h hVar) {
        switch (this.f1237i) {
            case 0:
                this.f1238j = hVar;
                return;
            default:
                this.f1238j = hVar;
                return;
        }
    }

    public final void t(int i2, String str) {
        switch (this.f1237i) {
            case 0:
                this.f1239k = str;
                this.f1262d = i2;
                return;
            default:
                this.f1241m = str;
                this.f1262d = i2;
                return;
        }
    }
}
