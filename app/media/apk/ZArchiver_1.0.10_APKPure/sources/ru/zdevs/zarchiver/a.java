package ru.zdevs.zarchiver;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.storage.StorageVolume;
import android.widget.CheckBox;
import c0.f;
import f0.a0;
import f0.b0;
import f0.i;
import f0.s;
import f0.w;
import f0.y;
import g0.h;
import g1.j;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import ru.zdevs.zarchiver.c;
import ru.zdevs.zarchiver.io.SAF;
import w0.c;
import z.j0;
import z.l0;
/* loaded from: classes.dex */
public final class a extends c.b implements i.c, i.b {

    /* renamed from: b  reason: collision with root package name */
    public final d f1396b;

    /* renamed from: f  reason: collision with root package name */
    public j f1400f;

    /* renamed from: c  reason: collision with root package name */
    public ZArchiver f1397c = null;

    /* renamed from: d  reason: collision with root package name */
    public z.a f1398d = null;

    /* renamed from: e  reason: collision with root package name */
    public z.a f1399e = null;

    /* renamed from: g  reason: collision with root package name */
    public final ru.zdevs.zarchiver.c f1401g = new ru.zdevs.zarchiver.c();

    /* renamed from: h  reason: collision with root package name */
    public final C0026a f1402h = new C0026a();

    /* renamed from: ru.zdevs.zarchiver.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0026a extends BroadcastReceiver {
        public C0026a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:74:0x015e A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0160 A[Catch: all -> 0x0337, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0009, B:9:0x0011, B:14:0x0033, B:16:0x0037, B:79:0x018b, B:82:0x0195, B:83:0x0198, B:85:0x019b, B:86:0x01a4, B:88:0x01b3, B:89:0x01b8, B:90:0x01d1, B:92:0x01dd, B:94:0x01f0, B:95:0x01f7, B:98:0x0201, B:99:0x0204, B:101:0x0207, B:102:0x0210, B:104:0x021f, B:105:0x0224, B:108:0x022e, B:109:0x023e, B:112:0x024e, B:114:0x0258, B:115:0x025f, B:117:0x0271, B:119:0x0295, B:121:0x0299, B:118:0x0279, B:122:0x029e, B:124:0x02a6, B:125:0x02b1, B:127:0x02c0, B:18:0x003c, B:24:0x0058, B:27:0x0064, B:29:0x006c, B:31:0x0072, B:33:0x0078, B:34:0x007e, B:35:0x0085, B:36:0x0088, B:37:0x0092, B:40:0x00a2, B:42:0x00b9, B:43:0x00be, B:45:0x00ca, B:46:0x00db, B:48:0x00e7, B:50:0x00f1, B:51:0x00f8, B:52:0x0107, B:62:0x0121, B:72:0x0147, B:75:0x0160, B:78:0x0168, B:128:0x02c5, B:131:0x02cb, B:133:0x02d7, B:135:0x02e1, B:137:0x02e9, B:138:0x02ee, B:139:0x02f4, B:142:0x02ff, B:145:0x030e, B:148:0x0326, B:150:0x032c), top: B:158:0x0001 }] */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized void onReceive(android.content.Context r10, android.content.Intent r11) {
            /*
                Method dump skipped, instructions count: 884
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.a.C0026a.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /* loaded from: classes.dex */
    public static class c extends AsyncTask<Void, Void, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<ZArchiver> f1407a;

        /* renamed from: b  reason: collision with root package name */
        public final Intent f1408b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f1409c;

        /* renamed from: ru.zdevs.zarchiver.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0028a implements i.b {
            public C0028a() {
            }

            @Override // f0.i.b
            public final void a(i iVar) {
                ZArchiver zArchiver = c.this.f1407a.get();
                if (zArchiver != null) {
                    zArchiver.finish();
                }
            }
        }

        public c(ZArchiver zArchiver, Intent intent, boolean z2) {
            this.f1407a = new WeakReference<>(zArchiver);
            this.f1408b = intent;
            this.f1409c = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
            if (r2.canRead() != false) goto L14;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String a(android.net.Uri r4) {
            /*
                r0 = 0
                java.lang.String r1 = u0.f.f(r0, r4)
                if (r1 == 0) goto L20
                byte r2 = w0.f.c(r1)
                r3 = 1
                if (r2 == r3) goto L20
                java.io.File r2 = new java.io.File
                r2.<init>(r1)
                boolean r3 = r2.exists()
                if (r3 == 0) goto L21
                boolean r2 = r2.canRead()
                if (r2 != 0) goto L20
                goto L21
            L20:
                r0 = r1
            L21:
                if (r0 != 0) goto L27
                java.lang.String r0 = ru.zdevs.zarchiver.io.ZAIO.a(r4)
            L27:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.a.c.a(android.net.Uri):java.lang.String");
        }

        @Override // android.os.AsyncTask
        public final Boolean doInBackground(Void[] voidArr) {
            ArrayList arrayList;
            String a2;
            Intent intent = this.f1408b;
            if ("android.intent.action.SEND".equals(intent.getAction())) {
                arrayList = new ArrayList();
                Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM");
                if ((parcelableExtra instanceof Uri) && (a2 = a((Uri) parcelableExtra)) != null) {
                    arrayList.add(a2);
                }
            } else if ("android.intent.action.SEND_MULTIPLE".equals(intent.getAction())) {
                arrayList = new ArrayList();
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
                if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0 && (parcelableArrayListExtra.get(0) instanceof Uri)) {
                    Iterator it = parcelableArrayListExtra.iterator();
                    while (it.hasNext()) {
                        String a3 = a((Uri) ((Parcelable) it.next()));
                        if (a3 != null) {
                            arrayList.add(a3);
                        }
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && arrayList.size() > 0) {
                ZArchiver zArchiver = this.f1407a.get();
                if (zArchiver == null) {
                    return Boolean.FALSE;
                }
                try {
                    zArchiver.f1292h.f1530c.f1398d = new z.a(arrayList);
                    return Boolean.TRUE;
                } catch (Exception unused) {
                    return Boolean.FALSE;
                }
            }
            return Boolean.FALSE;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Boolean bool) {
            z.a aVar;
            Boolean bool2 = bool;
            ZArchiver zArchiver = this.f1407a.get();
            if (zArchiver != null) {
                try {
                    i b2 = zArchiver.f1292h.b(-1, 1, 18);
                    if (b2 != null) {
                        b2.d();
                    }
                } catch (Exception unused) {
                }
                if (bool2.booleanValue() && (aVar = zArchiver.f1292h.f1530c.f1398d) != null) {
                    try {
                        h g2 = aVar.g();
                        if (g2.j() && !g2.i()) {
                            ru.zdevs.zarchiver.b c2 = zArchiver.f1292h.c();
                            c2.l(g2, (byte) 0, 0);
                            zArchiver.L(c2.f1499b, 128, g2);
                        }
                    } catch (Exception unused2) {
                    }
                    zArchiver.f1292h.f1530c.n(zArchiver, null, 8);
                    return;
                }
                ZApp.i(R.string.ERROR_DATA_ERROR);
                if (this.f1409c) {
                    zArchiver.finish();
                }
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            ZArchiver zArchiver = this.f1407a.get();
            if (zArchiver == null) {
                return;
            }
            y yVar = new y(zArchiver.f1292h, zArchiver, (int) R.string.MES_WHITE_START_SERVICE, 0);
            yVar.p(18);
            yVar.f668a = new C0028a();
            yVar.r();
        }
    }

    public a(d dVar) {
        this.f1396b = dVar;
    }

    public static void d(ZArchiver zArchiver, h hVar, h hVar2, String[] strArr) {
        String str;
        boolean z2;
        if (hVar != null) {
            if (b.d.E(hVar.f923c) == 6) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setDataAndType(SAF.h(zArchiver, hVar, false), "application/vnd.android.package-archive");
                intent.setFlags(268435457);
                if (u0.e.g(zArchiver, intent) == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            str = hVar.e();
        } else if (hVar2 == null) {
            return;
        } else {
            if (strArr != null) {
                str = strArr[0];
            } else {
                str = "";
            }
        }
        y yVar = new y(0, zArchiver, str, zArchiver.f1292h);
        yVar.p(23);
        yVar.r();
        new j0(yVar, hVar, hVar2, strArr).g(null, zArchiver.f4c);
    }

    public static void j(ZArchiver zArchiver, h hVar, long j2, boolean z2, int i2, int i3, byte b2) {
        new l0(hVar, j2, z2, i2, i3, b2).g(null, zArchiver.f4c);
    }

    @Override // f0.i.b
    public final void a(i iVar) {
        boolean isChecked;
        ZArchiver zArchiver;
        int k2 = iVar.k();
        ru.zdevs.zarchiver.c cVar = this.f1401g;
        try {
            if (k2 != 1) {
                int i2 = 2;
                if (k2 != 2) {
                    if (k2 != 4) {
                        if (k2 != 12) {
                            if (k2 != 9) {
                                if (k2 == 10 && (zArchiver = this.f1397c) != null) {
                                    zArchiver.B(false);
                                    return;
                                }
                                return;
                            }
                            f0.c cVar2 = (f0.c) iVar;
                            if (cVar2.f642l) {
                                i2 = 8;
                            } else {
                                AlertDialog alertDialog = cVar2.f637g;
                                if (alertDialog == null) {
                                    isChecked = cVar2.f641k;
                                } else {
                                    CheckBox checkBox = (CheckBox) alertDialog.findViewById(R.id.cb_to_all);
                                    if (checkBox == null) {
                                        isChecked = cVar2.f641k;
                                    } else {
                                        isChecked = checkBox.isChecked();
                                    }
                                }
                                if (isChecked) {
                                    i2 = 18;
                                }
                            }
                            int i3 = cVar2.f670c;
                            ru.zdevs.zarchiver.service.c cVar3 = cVar.f1522a.get();
                            if (cVar3 != null) {
                                cVar3.SetOverwrite(i3, i2);
                                cVar3.HideNotification(i3);
                            }
                        }
                        int i4 = iVar.f670c;
                        ru.zdevs.zarchiver.service.c cVar4 = cVar.f1522a.get();
                        if (cVar4 != null) {
                            try {
                                cVar4.SetStatusTask(i4, 15);
                            } catch (Exception unused) {
                            }
                        }
                        int i5 = iVar.f670c;
                        ru.zdevs.zarchiver.service.c cVar5 = cVar.f1522a.get();
                        if (cVar5 != null) {
                            cVar5.SetPassword(i5, "");
                            cVar5.HideNotification(i5);
                        } else {
                            return;
                        }
                    }
                    w wVar = (w) iVar;
                    switch (wVar.j()) {
                        case 13:
                            f("zip", false);
                            return;
                        case 14:
                            f("7z", false);
                            return;
                        case 15:
                            String i6 = wVar.i(0);
                            if (i6 != null) {
                                File file = new File(i6.concat(".hash"));
                                if (!file.delete()) {
                                    file.getAbsolutePath();
                                }
                                File file2 = new File(i6);
                                if (!file2.delete()) {
                                    file2.getAbsolutePath();
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
            }
            if (s0.b.l(256)) {
                ZArchiver zArchiver2 = this.f1397c;
                if (zArchiver2 != null) {
                    w wVar2 = new w(1, this.f1397c, zArchiver2.getString(R.string.MES_CONFIRM_CANCEL), this.f1396b);
                    wVar2.p(9);
                    wVar2.f670c = iVar.f670c;
                    wVar2.f669b = this;
                    wVar2.f668a = this;
                    AlertDialog alertDialog2 = wVar2.f764g;
                    if (alertDialog2 != null) {
                        i.q(alertDialog2);
                        wVar2.f764g.setCancelable(false);
                        return;
                    }
                    return;
                }
                return;
            }
            ZArchiver zArchiver3 = this.f1397c;
            if (zArchiver3 != null) {
                zArchiver3.B(false);
            }
            int i7 = iVar.f670c;
            ru.zdevs.zarchiver.service.c cVar6 = cVar.f1522a.get();
            if (cVar6 != null) {
                cVar6.SetStatusTask(i7, 15);
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:521:0x09b7, code lost:
        if (r2 != 24) goto L556;
     */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x069d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0715  */
    @Override // f0.i.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(f0.i r31) {
        /*
            Method dump skipped, instructions count: 3040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.a.b(f0.i):boolean");
    }

    @Override // w0.c.b
    public final void c(StorageVolume storageVolume, boolean z2) {
        boolean z3;
        ZArchiver zArchiver;
        boolean z4 = false;
        int i2 = 1;
        if (storageVolume == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (storageVolume != null && Build.VERSION.SDK_INT >= 24) {
            if (z2) {
                c.a q2 = w0.c.q(storageVolume);
                if (q2 != null) {
                    w0.a.c(1);
                    if (this.f1397c != null) {
                        d dVar = this.f1396b;
                        String r2 = dVar.d().r();
                        String str = q2.f2054b;
                        if (r2.startsWith(str)) {
                            ru.zdevs.zarchiver.b[] bVarArr = dVar.f1533f;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bVarArr.length) {
                                    break;
                                }
                                ru.zdevs.zarchiver.b bVar = bVarArr[i3];
                                if (bVar != null && bVar.f1500c.r().startsWith(str)) {
                                    z.w wVar = new z.w(i3, true);
                                    wVar.f2281b = new h(s0.b.f1881b[i3]);
                                    this.f1397c.f4c.b(wVar, false);
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                }
            } else {
                w0.c.b(storageVolume);
            }
            z3 = true;
            if (!z3 && (zArchiver = this.f1397c) != null) {
                if (!z4) {
                    i2 = 2;
                }
                zArchiver.R(i2);
                return;
            }
        }
        z4 = true;
        if (!z3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01c2 A[Catch: Exception -> 0x0205, TryCatch #1 {Exception -> 0x0205, blocks: (B:77:0x01bb, B:79:0x01c2, B:80:0x01e0, B:82:0x01ec, B:83:0x01f2, B:85:0x01f9, B:86:0x01ff), top: B:91:0x01bb }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e0 A[Catch: Exception -> 0x0205, TryCatch #1 {Exception -> 0x0205, blocks: (B:77:0x01bb, B:79:0x01c2, B:80:0x01e0, B:82:0x01ec, B:83:0x01f2, B:85:0x01f9, B:86:0x01ff), top: B:91:0x01bb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(g0.h r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.a.e(g0.h, boolean):void");
    }

    public final void f(String str, boolean z2) {
        z.a aVar;
        h g2;
        String str2;
        if (this.f1397c != null && (aVar = this.f1398d) != null) {
            if (!aVar.g().o()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (this.f1398d.h() == 1) {
                str2 = this.f1398d.b(0) + "." + str;
            } else {
                str2 = g2.e() + "." + str;
            }
            String str3 = str2;
            if (str.equals("zip")) {
                sb.append("\\-mx=");
                sb.append((s0.b.f1885f & 983040) >> 16);
            } else if (str.equals("7z")) {
                sb.append("\\-mx=");
                sb.append((s0.b.f1885f & 61440) >> 12);
                b.d.f(sb, (s0.b.f1885f & 61440) >> 12, s0.b.f(2));
            }
            h(str, sb.toString(), str3, z2, (byte) 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
        if (r21.f1527e == 2) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d7 A[Catch: Exception -> 0x020c, TryCatch #0 {Exception -> 0x020c, blocks: (B:90:0x01d3, B:92:0x01d7, B:94:0x01db, B:96:0x01e2, B:98:0x01f2, B:100:0x0209), top: B:103:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01db A[Catch: Exception -> 0x020c, TryCatch #0 {Exception -> 0x020c, blocks: (B:90:0x01d3, B:92:0x01d7, B:94:0x01db, B:96:0x01e2, B:98:0x01f2, B:100:0x0209), top: B:103:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f2 A[Catch: Exception -> 0x020c, TryCatch #0 {Exception -> 0x020c, blocks: (B:90:0x01d3, B:92:0x01d7, B:94:0x01db, B:96:0x01e2, B:98:0x01f2, B:100:0x0209), top: B:103:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(ru.zdevs.zarchiver.c.a r21) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.a.g(ru.zdevs.zarchiver.c$a):void");
    }

    public final void h(String str, String str2, String str3, boolean z2, byte b2) {
        h hVar;
        h hVar2;
        h g2;
        if (this.f1398d == null) {
            return;
        }
        if (str3.startsWith("/")) {
            hVar2 = new h(str3);
        } else {
            String str4 = s0.b.f1880a;
            if (str4 == null) {
                boolean z3 = this.f1398d.f2157a.get(0) instanceof f;
                d dVar = this.f1396b;
                if (z3) {
                    g2 = dVar.d();
                } else {
                    g2 = this.f1398d.g();
                    if (g2.n()) {
                        g2 = dVar.d().f();
                    }
                }
                if (g2 == null) {
                    return;
                }
                hVar = new h(str3, g2);
            } else {
                hVar = new h(b.d.i(str4, str3));
            }
            hVar2 = hVar;
            if (k(this.f1397c, hVar2)) {
                return;
            }
        }
        g(new c.a(hVar2, str, str2, z2, b2));
    }

    public final void i() {
        ArrayList arrayList;
        synchronized (this.f1396b.f1531d) {
            arrayList = new ArrayList(this.f1396b.f1531d);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            try {
                int i2 = iVar.f670c;
                if (i2 >= 0) {
                    ru.zdevs.zarchiver.service.c cVar = this.f1401g.f1522a.get();
                    if (cVar != null) {
                        if ((cVar.GetStatusTask(i2) & 1048576) != 1048576) {
                            if (iVar.k() == 2) {
                                a0 a0Var = (a0) iVar;
                                ru.zdevs.zarchiver.service.c cVar2 = this.f1401g.f1522a.get();
                                if (cVar2 != null) {
                                    String GetProgText = cVar2.GetProgText(i2);
                                    if (a0Var.f620g != null) {
                                        a0Var.f623j.setText(GetProgText);
                                    }
                                    ru.zdevs.zarchiver.service.c cVar3 = this.f1401g.f1522a.get();
                                    if (cVar3 != null) {
                                        a0Var.r(cVar3.GetProgPercent(i2), -1);
                                    } else {
                                        throw new RemoteException();
                                    }
                                } else {
                                    throw new RemoteException();
                                }
                            } else {
                                continue;
                            }
                        } else {
                            iVar.d();
                        }
                    } else {
                        throw new RemoteException();
                    }
                }
            } catch (DeadObjectException unused) {
                iVar.d();
            } catch (Exception unused2) {
            }
        }
    }

    public final boolean k(Context context, h hVar) {
        c.a e2;
        c.a f2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 33 && hVar.m()) {
            String[] g2 = SAF.g(hVar.f923c);
            if (g2 != null && g2[1] != null && !"primary".equals(g2[0]) && g2[1].startsWith("Android/") && (f2 = w0.c.f(g2[0])) != null && !f2.d("Android/data/ru.zdevs.zarchiver")) {
                context.getExternalCacheDirs();
                d dVar = this.f1396b;
                s.r(dVar, context, 0, dVar.f1532e, f2, 3, "Android/data/ru.zdevs.zarchiver");
                return true;
            }
        } else if (i2 >= 30 && i2 <= 32 && hVar.j()) {
            String str = hVar.f923c;
            if ((str.endsWith("/Android/data") || str.endsWith("/Android/obb")) && (e2 = w0.c.e(str)) != null) {
                String b2 = e2.b(str);
                if (!e2.d(b2)) {
                    d dVar2 = this.f1396b;
                    s.r(dVar2, context, 0, dVar2.f1532e, e2, 2, b2);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean l(Context context, int i2) {
        d dVar = this.f1396b;
        byte e2 = dVar.e();
        if (e2 == 2) {
            ZApp.i(R.string.MES_PATH_HAS_RESTRICTION);
            return true;
        } else if (e2 != 1) {
            if (dVar.f(3)) {
                if (s0.b.i(dVar.d().f923c)) {
                    if (e2 == 3) {
                        h d2 = dVar.d();
                        a aVar = dVar.f1530c;
                        aVar.getClass();
                        if (s0.b.h(64) && d2.j() && s0.b.h(32)) {
                            String str = d2.f923c;
                            if (!str.startsWith("/storage/usb") && !str.startsWith("/storage/sdcard") && !str.startsWith("/storage/ExtSd") && !str.startsWith("/sdcard") && !str.startsWith("/mnt/sdcard") && !str.startsWith("/mnt/media_rw") && !w0.f.e(str)) {
                                b0 b0Var = new b0(aVar.f1396b, context);
                                if (i2 != 0) {
                                    b0Var.n(1, "" + i2);
                                }
                                b0Var.f669b = aVar;
                                AlertDialog alertDialog = b0Var.f635g;
                                if (alertDialog == null) {
                                    return true;
                                }
                                i.q(alertDialog);
                                return true;
                            }
                        }
                        return false;
                    }
                    ZApp.i(R.string.MES_NEED_REMOUNT);
                    return true;
                }
                ZApp.i(R.string.MES_PATH_READ_ONLY);
                return true;
            } else if (dVar.f(64)) {
                if (!b.d.K(g0.e.c(dVar.d()), 2) && (i2 == 1 || i2 == 4 || i2 == 7 || i2 == 6 || i2 == 9)) {
                    return false;
                }
                ZApp.i(R.string.MES_PATH_READ_ONLY);
                return true;
            } else {
                return !dVar.f(16);
            }
        } else {
            return k(context, dVar.d());
        }
    }

    public final boolean m(Context context, boolean z2) {
        boolean z3;
        c0.h listAdapter;
        z.a aVar;
        d dVar = this.f1396b;
        char c2 = dVar.f1528a;
        if (c2 == 0) {
            return true;
        }
        if (z2) {
            if (c2 != '\t') {
                if (c2 != 17) {
                    if (c2 != '\"') {
                        if (c2 == 'A') {
                            if (dVar.f(4)) {
                                if (!b.d.N(1, dVar.d().f923c) || ((aVar = this.f1399e) != null && !aVar.g().o())) {
                                    ZApp.i(R.string.MES_DONT_SUPPORT_EDIT);
                                    return false;
                                }
                            } else if (l(context, 1)) {
                                return false;
                            }
                            if (context instanceof ZArchiver) {
                                ((ZArchiver) context).D(R.id.bPast);
                            }
                        }
                    } else if ((context instanceof ZArchiver) && (listAdapter = ((ZArchiver) context).f1295k.getListAdapter()) != null && listAdapter.c() != R.layout.item_file_search) {
                        try {
                            z.a a2 = dVar.f1533f[listAdapter.f327g].a(listAdapter.d());
                            this.f1398d = a2;
                            a2.h();
                        } catch (Exception unused) {
                        }
                        j jVar = this.f1400f;
                        if (jVar != null && jVar.type() == 1) {
                            g((c.a) this.f1400f);
                        }
                    }
                } else if (l(context, 8)) {
                    return false;
                } else {
                    e(dVar.d(), dVar.f(2));
                }
            } else if (this.f1398d == null || l(context, 2)) {
                return false;
            } else {
                z.a aVar2 = this.f1398d;
                h d2 = dVar.d();
                if (this.f1398d.h() > 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f1401g.b(aVar2, d2, z3, dVar.f(2));
            }
        }
        dVar.g((char) 0);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:296:0x05c8, code lost:
        if (d0.h.d().f(r2) != false) goto L362;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(ru.zdevs.zarchiver.ZArchiver r19, f0.v r20, int r21) {
        /*
            Method dump skipped, instructions count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.a.n(ru.zdevs.zarchiver.ZArchiver, f0.v, int):void");
    }

    public final void o(ZArchiver zArchiver, ru.zdevs.zarchiver.service.c cVar) {
        this.f1397c = zArchiver;
        ru.zdevs.zarchiver.c cVar2 = this.f1401g;
        cVar2.getClass();
        cVar2.f1522a = new WeakReference<>(cVar);
    }

    /* loaded from: classes.dex */
    public static class b implements j {
        public static final Parcelable.Creator<b> CREATOR = new C0027a();

        /* renamed from: a  reason: collision with root package name */
        public final String f1404a;

        /* renamed from: b  reason: collision with root package name */
        public final String f1405b;

        /* renamed from: c  reason: collision with root package name */
        public final Uri f1406c;

        /* renamed from: ru.zdevs.zarchiver.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0027a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i2) {
                return new b[i2];
            }
        }

        public b(String str, String str2, Uri uri) {
            this.f1404a = str;
            this.f1405b = str2;
            this.f1406c = uri;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // g1.j
        public final int type() {
            return 2;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.f1404a);
            parcel.writeString(this.f1405b);
            parcel.writeString(this.f1406c.toString());
        }

        public b(Parcel parcel) {
            this.f1404a = parcel.readString();
            this.f1405b = parcel.readString();
            String readString = parcel.readString();
            if (readString != null) {
                this.f1406c = Uri.parse(readString);
            } else {
                this.f1406c = null;
            }
        }
    }
}
