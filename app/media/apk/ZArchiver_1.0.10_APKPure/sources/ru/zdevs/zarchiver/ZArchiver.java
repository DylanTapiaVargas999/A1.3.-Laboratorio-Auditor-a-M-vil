package ru.zdevs.zarchiver;

import android.app.ActionBar;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.provider.DocumentsContract;
import android.support.constraint.ConstraintLayout;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import c0.h;
import d0.a;
import e1.a;
import f0.i;
import f0.m;
import f0.o;
import f0.s;
import f0.w;
import f0.y;
import g0.e;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n0.e;
import p0.g;
import ru.zdevs.zarchiver.a;
import ru.zdevs.zarchiver.activity.AboutDlg;
import ru.zdevs.zarchiver.activity.SettingsDlg;
import ru.zdevs.zarchiver.archiver.C2JBridge;
import ru.zdevs.zarchiver.service.c;
import ru.zdevs.zarchiver.ui.FilePanelView;
import ru.zdevs.zarchiver.ui.ctrl.fab.FloatingActionMenu;
import ru.zdevs.zarchiver.ui.text.ExSearchView;
import s0.b;
import v0.a;
import w0.c;
import z.a0;
import z.b0;
import z.c0;
import z.d0;
import z.g0;
import z.i0;
import z.j;
import z.m0;
import z.n;
import z.o0;
import z.p;
import z.p0;
import z.q;
import z.r;
import z.r0;
import z.s0;
import z.t;
import z.u;
import z.v;
import z.v0;
import z.x;
import z.z;
/* loaded from: classes.dex */
public class ZArchiver extends a0.c implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, h.a, g.c, FilePanelView.g, FilePanelView.f, FilePanelView.h, C2JBridge.a, View.OnDragListener {

    /* renamed from: r  reason: collision with root package name */
    public static WeakReference<ZArchiver> f1289r;

    /* renamed from: f  reason: collision with root package name */
    public ru.zdevs.zarchiver.service.c f1290f;

    /* renamed from: g  reason: collision with root package name */
    public Handler f1291g;

    /* renamed from: i  reason: collision with root package name */
    public int f1293i;

    /* renamed from: j  reason: collision with root package name */
    public View f1294j;

    /* renamed from: k  reason: collision with root package name */
    public FilePanelView f1295k;

    /* renamed from: l  reason: collision with root package name */
    public ExSearchView f1296l;

    /* renamed from: m  reason: collision with root package name */
    public FloatingActionMenu f1297m;

    /* renamed from: h  reason: collision with root package name */
    public final ru.zdevs.zarchiver.d f1292h = new ru.zdevs.zarchiver.d();

    /* renamed from: n  reason: collision with root package name */
    public boolean f1298n = false;

    /* renamed from: o  reason: collision with root package name */
    public boolean f1299o = false;

    /* renamed from: p  reason: collision with root package name */
    public long f1300p = 0;

    /* renamed from: q  reason: collision with root package name */
    public final a f1301q = new a();

    /* loaded from: classes.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ZArchiver zArchiver = ZArchiver.this;
            zArchiver.f1291g = null;
            zArchiver.f1290f = c.a.asInterface(iBinder);
            try {
                zArchiver.f1290f.GUIStatus(true);
            } catch (Exception unused) {
            }
            try {
                zArchiver.f1292h.f1530c.o(zArchiver, zArchiver.f1290f);
                zArchiver.f1292h.f1530c.i();
            } catch (Exception unused2) {
            }
            try {
                zArchiver.f1290f.SetSettings(s0.b.b(), s0.b.f1886g, s0.b.f1884e);
            } catch (Exception unused3) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            ZArchiver zArchiver = ZArchiver.this;
            zArchiver.f1290f = null;
            zArchiver.f1292h.f1530c.o(zArchiver, null);
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ y f1303a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f1304b;

        public b(y yVar, int i2) {
            this.f1303a = yVar;
            this.f1304b = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i2;
            y yVar = this.f1303a;
            ProgressBar progressBar = yVar.f782h;
            if (progressBar != null && (i2 = this.f1304b) > 0) {
                progressBar.setIndeterminate(false);
                yVar.f782h.setProgress(i2);
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            p0.a.a(ZArchiver.this);
        }
    }

    /* loaded from: classes.dex */
    public class d implements i.b {
        @Override // f0.i.b
        public final void a(f0.i iVar) {
            if (C2JBridge.f1460c) {
                C2JBridge.cSetStatus(0, 15);
            }
        }
    }

    /* loaded from: classes.dex */
    public class e implements i.b {
        @Override // f0.i.b
        public final void a(f0.i iVar) {
            if (C2JBridge.f1460c) {
                C2JBridge.cSetStatus(0, 15);
            }
        }
    }

    /* loaded from: classes.dex */
    public class f implements a.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ru.zdevs.zarchiver.b f1306a;

        public f(ru.zdevs.zarchiver.b bVar) {
            this.f1306a = bVar;
        }

        @Override // e1.a.e
        public final void a(int i2, int i3, boolean z2) {
            ru.zdevs.zarchiver.b bVar = this.f1306a;
            bVar.f1504g = i2;
            bVar.f1506i = z2;
            bVar.f1505h = i3;
            ZArchiver.this.T(bVar.f1499b, false, false, true);
        }
    }

    /* loaded from: classes.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ZArchiver zArchiver = ZArchiver.this;
            if (zArchiver.f1293i != 0) {
                zArchiver.J();
            }
        }
    }

    /* loaded from: classes.dex */
    public final class h implements ActionMode.Callback {
        public h() {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            int itemId = menuItem.getItemId();
            ZArchiver zArchiver = ZArchiver.this;
            if (itemId == R.id.bCreateArchive) {
                zArchiver.f1292h.f1530c.m(zArchiver, true);
                actionMode.finish();
                return true;
            } else if (menuItem.getItemId() == R.id.bMenuViewMode) {
                zArchiver.onOptionsItemSelected(menuItem);
                return true;
            } else {
                return zArchiver.D(menuItem.getItemId());
            }
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            int i2;
            int i3;
            ZArchiver zArchiver = ZArchiver.this;
            char c2 = zArchiver.f1292h.f1528a;
            MenuInflater menuInflater = zArchiver.getMenuInflater();
            menuInflater.inflate(R.menu.toolbar_action_select, menu);
            if (c2 == '\"') {
                i2 = R.menu.menu_tool;
            } else {
                i2 = R.menu.toolbar_default;
            }
            menuInflater.inflate(i2, menu);
            menuInflater.inflate(R.menu.menu_main, menu);
            y0.e.n(menu, new int[]{R.id.bOk}, false);
            if (c2 == '\"') {
                int[] iArr = new int[5];
                iArr[0] = R.id.bOk;
                iArr[1] = R.id.bMenuAdd;
                iArr[2] = R.id.bMenuNew;
                iArr[3] = R.id.bArchiveCommentAdd;
                if (zArchiver.f1297m == null) {
                    i3 = 0;
                } else {
                    i3 = R.id.bCreateArchive;
                }
                iArr[4] = i3;
                y0.e.n(menu, iArr, false);
            } else {
                y0.e.n(menu, new int[]{R.id.bMultiSelect, R.id.bCreateArchive}, false);
                menu.findItem(R.id.bMenuSelect).setShowAsActionFlags(2);
            }
            y0.e.n(menu, new int[]{R.id.bMenuViewMode}, true);
            if (u0.b.e(zArchiver)) {
                zArchiver.l(-1, menu);
            }
            zArchiver.S(actionMode);
            zArchiver.f1295k.setPageChangeEnable(false);
            if (c2 == 2 && !zArchiver.f1292h.f1529b) {
                ZApp.i(R.string.MES_SELECT_HELP);
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            ZArchiver zArchiver = ZArchiver.this;
            zArchiver.f1292h.f1530c.m(zArchiver, false);
            zArchiver.f3b = null;
            zArchiver.f1295k.setPageChangeEnable(true);
            zArchiver.J();
            zArchiver.invalidateOptionsMenu();
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            y0.e.k(menu);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public final class i implements ActionMode.Callback {
        public i() {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            int itemId = menuItem.getItemId();
            ZArchiver zArchiver = ZArchiver.this;
            if (itemId != R.id.bSelectPath && menuItem.getItemId() != R.id.bPast) {
                if (menuItem.getItemId() == R.id.bMenuViewMode) {
                    zArchiver.onOptionsItemSelected(menuItem);
                    return true;
                }
                return zArchiver.D(menuItem.getItemId());
            }
            if (zArchiver.f1292h.f1530c.m(zArchiver, true)) {
                actionMode.finish();
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            ZArchiver zArchiver = ZArchiver.this;
            ActionBar actionBar = zArchiver.getActionBar();
            if (actionBar != null) {
                actionBar.setCustomView((View) null);
            }
            actionMode.setCustomView(zArchiver.f1294j);
            if (zArchiver.f1296l != null && !u0.b.g(zArchiver)) {
                zArchiver.f1296l.setVisibility(8);
            }
            MenuInflater menuInflater = zArchiver.getMenuInflater();
            menuInflater.inflate(R.menu.toolbar_action, menu);
            menuInflater.inflate(R.menu.menu_tool, menu);
            menuInflater.inflate(R.menu.menu_main, menu);
            char c2 = zArchiver.f1292h.f1528a;
            int i2 = R.id.bSelectPath;
            int i3 = R.id.bPast;
            if (c2 != '\t' && c2 != 17) {
                if (c2 == 'A') {
                    int[] iArr = new int[5];
                    iArr[0] = R.id.bNewArchive;
                    iArr[1] = R.id.bMenuAdd;
                    iArr[2] = R.id.bSelectPath;
                    iArr[3] = R.id.bArchiveCommentAdd;
                    if (zArchiver.f1297m == null) {
                        i3 = 0;
                    }
                    iArr[4] = i3;
                    y0.e.n(menu, iArr, false);
                } else {
                    MenuItem findItem = menu.findItem(R.id.bNewArchive);
                    if (findItem != null) {
                        findItem.setEnabled(false);
                    }
                }
            } else {
                int[] iArr2 = new int[5];
                iArr2[0] = R.id.bNewArchive;
                iArr2[1] = R.id.bMenuAdd;
                iArr2[2] = R.id.bPast;
                iArr2[3] = R.id.bArchiveCommentAdd;
                if (zArchiver.f1297m == null) {
                    i2 = 0;
                }
                iArr2[4] = i2;
                y0.e.n(menu, iArr2, false);
            }
            y0.e.n(menu, new int[]{R.id.bMenuViewMode}, true);
            ru.zdevs.zarchiver.b c3 = zArchiver.f1292h.c();
            if (!s0.b.l(128)) {
                boolean g2 = c3.g(7);
                int i4 = c3.f1499b;
                if (g2 && (m0.d.k(c3.f1500c.f923c) || c3.g(32))) {
                    zArchiver.L(i4, 128, new g0.h(s0.b.f1881b[i4]));
                } else if (!c3.g(67) && c3.g(4)) {
                    zArchiver.L(i4, 128, new g0.h(b.d.A(zArchiver.f1292h.d().f923c)));
                }
            }
            c0.h listAdapter = zArchiver.f1295k.getListAdapter();
            if (listAdapter != null) {
                listAdapter.h();
                listAdapter.m(false);
            }
            if (c3.i()) {
                zArchiver.L(c3.f1499b, 0, c3.f1500c);
            }
            ZApp.i(R.string.MES_SELECT_DESTINATION);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            ZApp.g();
            ZArchiver zArchiver = ZArchiver.this;
            ActionBar actionBar = zArchiver.getActionBar();
            actionMode.setCustomView(null);
            if (actionBar != null) {
                actionBar.setCustomView(zArchiver.f1294j);
            }
            if (zArchiver.f1296l != null && !u0.b.g(zArchiver)) {
                zArchiver.f1296l.setVisibility(0);
            }
            for (int i2 = 0; i2 < 2; i2++) {
                c0.h b2 = zArchiver.f1295k.b(i2);
                if (b2 != null) {
                    b2.m(true);
                }
            }
            zArchiver.f1292h.f1530c.m(zArchiver, false);
            zArchiver.f3b = null;
            zArchiver.J();
            zArchiver.invalidateOptionsMenu();
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            boolean z2;
            if (s0.b.i(null)) {
                ZArchiver zArchiver = ZArchiver.this;
                ru.zdevs.zarchiver.d dVar = zArchiver.f1292h;
                if (w0.f.c(dVar.f1533f[dVar.f1532e].f1500c.r()) == 2) {
                    byte e2 = zArchiver.f1292h.e();
                    MenuItem findItem = menu.findItem(R.id.bRemountRO);
                    boolean z3 = false;
                    if (e2 == 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    findItem.setVisible(z2);
                    MenuItem findItem2 = menu.findItem(R.id.bRemountRW);
                    if (e2 == 4) {
                        z3 = true;
                    }
                    findItem2.setVisible(z3);
                }
            }
            y0.e.k(menu);
            return true;
        }
    }

    public static void u(ZArchiver zArchiver, AdapterView adapterView, int i2) {
        zArchiver.getClass();
        if (adapterView != null) {
            zArchiver.L(zArchiver.f1292h.f1532e, 128, new g0.h(((b0.e) adapterView.getItemAtPosition(i2)).f167c));
        }
    }

    public static boolean v(ZArchiver zArchiver, AdapterView adapterView, int i2) {
        zArchiver.getClass();
        if (adapterView == null || !s0.a.i(i2)) {
            return false;
        }
        g0.g gVar = new g0.g(zArchiver);
        if (s0.a.h(i2)) {
            gVar.a(71);
        }
        gVar.a(72);
        if (s0.a.g(i2)) {
            gVar.a(73);
        }
        gVar.f918d = ((b0.d) adapterView.getAdapter()).f159d.get(i2).f166b;
        String num = Integer.toString(i2);
        gVar.f919e = 0;
        gVar.f920f = num;
        gVar.d(zArchiver.f1292h, 0, new Point(1, adapterView.getHeight() / 2));
        return true;
    }

    public static ZArchiver z() {
        WeakReference<ZArchiver> weakReference = f1289r;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0090, code lost:
        if (r9 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009c, code lost:
        if (r9.f1518a.compareTo(r6.d()) != 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a4, code lost:
        if (r9.f1521d != r7.i()) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a6, code lost:
        r9 = r7.d();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(boolean r14) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZArchiver.A(boolean):void");
    }

    public final void B(boolean z2) {
        if (z2 && this.f1299o) {
            finishAndRemoveTask();
        }
        this.f1299o = false;
    }

    public final void C(int i2) {
        boolean z2;
        boolean z3;
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        ru.zdevs.zarchiver.b c2 = dVar.c();
        ru.zdevs.zarchiver.b[] bVarArr = dVar.f1533f;
        if (i2 < bVarArr.length && bVarArr[i2] != null) {
            dVar.f1532e = i2;
        }
        ru.zdevs.zarchiver.b c3 = dVar.c();
        byte f2 = c2.f();
        byte f3 = c3.f();
        boolean z4 = true;
        int i3 = c3.f1499b;
        if (f2 == f3 && c2.c() == c3.c()) {
            c0.h b2 = this.f1295k.b(c2.f1499b);
            if (b2 != null && b2.f328h.f289a > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0.h b3 = this.f1295k.b(i3);
            if (b3 != null && b3.f328h.f289a > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2 == z3) {
                z4 = false;
            }
        }
        V(c3, z4);
        ListView listView = (ListView) findViewById(R.id.lvFavorite);
        if (listView != null) {
            ((b0.d) listView.getAdapter()).a(i3);
        }
        this.f1298n = false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x0258 -> B:407:0x0259). Please submit an issue!!! */
    public final boolean D(int i2) {
        ExSearchView exSearchView;
        String str;
        z.a aVar;
        z.a aVar2;
        Object[] objArr;
        int i3;
        List<g0.h> list;
        v0.a aVar3 = this.f4c;
        if (i2 == R.id.bExit) {
            new b0().g(this, aVar3);
            return true;
        } else if (i2 == R.id.bOk) {
            j();
            return true;
        } else if (i2 == R.id.bSettings) {
            g1.h.d(this, new Intent(this, SettingsDlg.class));
            return true;
        } else if (i2 == R.id.bAbout) {
            g1.h.d(this, new Intent(this, AboutDlg.class));
            return true;
        } else {
            c0.h listAdapter = this.f1295k.getListAdapter();
            boolean z2 = false;
            r3 = 0;
            char c2 = 0;
            int i4 = 0;
            int i5 = 0;
            boolean z3 = false;
            if (listAdapter == null) {
                return false;
            }
            ru.zdevs.zarchiver.d dVar = this.f1292h;
            String str2 = null;
            if (i2 != R.id.bCopy && i2 != R.id.bCut) {
                int i6 = 2;
                if (i2 == R.id.bPast) {
                    if (dVar.f1530c.f1399e != null) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (objArr != null) {
                        boolean f2 = dVar.f(4);
                        ru.zdevs.zarchiver.a aVar4 = dVar.f1530c;
                        if (f2) {
                            if (!b.d.N(1, dVar.d().f923c)) {
                                ZApp.i(R.string.MES_DONT_SUPPORT_EDIT);
                                return false;
                            }
                        } else if (aVar4.l(this, 1)) {
                            return false;
                        }
                        if (dVar.f(4)) {
                            z.a aVar5 = aVar4.f1399e;
                            if (aVar5 != null) {
                                aVar4.f1398d = aVar5;
                                aVar4.f1399e = null;
                            }
                            z.a aVar6 = aVar4.f1398d;
                            if (aVar6 != null) {
                                g0.h d2 = aVar4.f1396b.d();
                                ru.zdevs.zarchiver.service.c cVar = aVar4.f1401g.f1522a.get();
                                if (cVar != null && d2.g() && !ru.zdevs.zarchiver.c.c(d2) && aVar6.g().o()) {
                                    g0.h q2 = b.d.q(d2);
                                    String e2 = q2.e();
                                    String a02 = b.d.a0(d2.f925e);
                                    StringBuilder sb = new StringBuilder();
                                    if (!u0.h.e(a02)) {
                                        sb.append("\\-spp");
                                        sb.append(a02);
                                        sb.append('/');
                                    }
                                    b.d.e(sb, e2, q2, true);
                                    boolean f3 = ru.zdevs.zarchiver.c.f(d2, true);
                                    if (aVar6.f2159c) {
                                        f3 |= true;
                                    }
                                    boolean z4 = f3;
                                    try {
                                        g0.h hVar = aVar6.f2158b;
                                        if (hVar != null) {
                                            ArrayList arrayList = new ArrayList(1);
                                            arrayList.add(hVar);
                                            list = arrayList;
                                        } else {
                                            ArrayList<c0.d> arrayList2 = aVar6.f2157a;
                                            int size = arrayList2.size();
                                            ArrayList arrayList3 = new ArrayList(size);
                                            for (int i7 = 0; i7 < size; i7++) {
                                                g0.h hVar2 = ((c0.f) arrayList2.get(i7)).f320k;
                                                if (!arrayList3.contains(hVar2)) {
                                                    arrayList3.add(hVar2);
                                                }
                                            }
                                            list = arrayList3;
                                        }
                                        if (list.size() == 1) {
                                            cVar.ArchiveAddFiles(e2, q2, sb.toString(), d0.b.e(aVar6.j()), list.get(0), z4 ? 1 : 0);
                                        } else {
                                            int size2 = list.size();
                                            ArrayList arrayList4 = new ArrayList(size2);
                                            for (int i8 = 0; i8 < size2; i8++) {
                                                arrayList4.add(d0.b.e(aVar6.k(list.get(i8))));
                                            }
                                            cVar.ArchiveAddFilesMulti(e2, q2, sb.toString(), arrayList4, list, z4 ? 1 : 0);
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                        } else if (!dVar.f(83)) {
                            return false;
                        } else {
                            if (aVar4.f1399e.g().g()) {
                                z.a aVar7 = aVar4.f1399e;
                                if (aVar7 != null) {
                                    aVar4.f1398d = aVar7;
                                    aVar4.f1399e = null;
                                }
                                aVar4.e(dVar.d(), dVar.f(2));
                            } else {
                                z.a aVar8 = aVar4.f1399e;
                                boolean z5 = aVar8.f2159c;
                                if (aVar8 != null) {
                                    aVar4.f1398d = aVar8;
                                    aVar4.f1399e = null;
                                }
                                g0.h d3 = dVar.d();
                                boolean f4 = dVar.f(2);
                                z.a aVar9 = aVar4.f1398d;
                                if (aVar9 != null) {
                                    ru.zdevs.zarchiver.service.c cVar2 = aVar4.f1401g.f1522a.get();
                                    if (cVar2 == null) {
                                        c2 = 1;
                                    } else {
                                        g0.h g2 = aVar9.g();
                                        if (!g2.o() && !g2.k() && !g2.i()) {
                                            c2 = 3;
                                        } else {
                                            boolean j2 = s0.b.j();
                                            if (j2 && !f4 && ru.zdevs.zarchiver.c.f(d3, true)) {
                                                f4 = true;
                                            }
                                            int h2 = aVar9.h();
                                            try {
                                                if (h2 == 1) {
                                                    if (j2 && !f4 && ru.zdevs.zarchiver.c.f(g2, false)) {
                                                        f4 = true;
                                                    }
                                                    List<String> j3 = aVar9.j();
                                                    if (f4) {
                                                        i3 = 1;
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                    cVar2.Copy(g2, d3, j3, z5, i3);
                                                } else {
                                                    if (z5) {
                                                        ArrayList<c0.d> arrayList5 = aVar9.f2157a;
                                                        if (!arrayList5.isEmpty() && (arrayList5.get(0) instanceof c0.f)) {
                                                            Collections.sort(arrayList5, new g1.e(0));
                                                        }
                                                    }
                                                    ArrayList arrayList6 = new ArrayList();
                                                    for (int i9 = 0; i9 < h2; i9++) {
                                                        g0.h a2 = aVar9.a(i9);
                                                        arrayList6.add(a2);
                                                        if (j2 && !f4 && ru.zdevs.zarchiver.c.f(a2, false)) {
                                                            f4 = true;
                                                        }
                                                    }
                                                    cVar2.CopyList(arrayList6, d3, z5, f4 ? 1 : 0);
                                                }
                                            } catch (Exception unused2) {
                                                c2 = 2;
                                            }
                                        }
                                    }
                                    if (c2 == 0 && z5) {
                                        if (aVar4.f1398d.d(e0.a.m().l())) {
                                            e0.a.m().a();
                                        }
                                        if (aVar4.f1398d.d(d0.h.d().f445a)) {
                                            d0.h.d().a();
                                        }
                                    }
                                }
                            }
                        }
                        if (!s0.b.l(64)) {
                            invalidateOptionsMenu();
                        }
                    }
                } else if (i2 == R.id.bDelete) {
                    y(false);
                    boolean f5 = dVar.f(4);
                    ru.zdevs.zarchiver.a aVar10 = dVar.f1530c;
                    if (f5) {
                        aVar10.n(this, null, 56);
                    } else {
                        aVar10.n(this, null, 23);
                    }
                } else if (i2 == R.id.bCompress) {
                    y(true);
                    dVar.f1530c.n(this, null, 8);
                } else if (i2 == R.id.bExtract) {
                    if (listAdapter.f328h.f289a <= 0) {
                        listAdapter.g();
                    }
                    y(true);
                    dVar.f1530c.n(this, null, 5);
                } else {
                    String str3 = "";
                    if (i2 == R.id.bTest) {
                        if (listAdapter.f328h.f289a <= 0) {
                            g0.h hVar3 = new g0.h(dVar.d().f923c);
                            ru.zdevs.zarchiver.service.c cVar3 = dVar.f1530c.f1401g.f1522a.get();
                            if (cVar3 != null) {
                                String e3 = hVar3.e();
                                if (b.d.O(e3, false) && s0.b.a() > 0) {
                                    str3 = "\\-mmt=" + s0.b.a();
                                }
                                if (d0.h.d().e(e3)) {
                                    str3 = str3 + "\\-p" + d0.h.d().c(true);
                                }
                                try {
                                    cVar3.ArchiveTest(e3, hVar3, str3);
                                } catch (Exception unused3) {
                                }
                            }
                        } else {
                            y(true);
                            dVar.f1530c.n(this, null, 11);
                        }
                    } else if (i2 == R.id.bNewFolder) {
                        boolean f6 = dVar.f(4);
                        ru.zdevs.zarchiver.a aVar11 = dVar.f1530c;
                        if (f6) {
                            if (!b.d.N(1, dVar.d().f923c)) {
                                ZApp.i(R.string.MES_DONT_SUPPORT_EDIT);
                                return false;
                            }
                        } else if (dVar.e() == 2) {
                            if (!x(dVar.f1532e, dVar.d().f923c)) {
                                return false;
                            }
                            f0.b bVar = new f0.b(dVar, this, dVar.d().f923c);
                            bVar.p(1);
                            bVar.f669b = aVar11;
                            AlertDialog alertDialog = bVar.f625g;
                            if (alertDialog != null && f0.i.q(alertDialog)) {
                                bVar.f630l.a(bVar, null);
                            }
                            return true;
                        } else if (aVar11.l(this, 7)) {
                            return false;
                        }
                        m mVar = new m(dVar, this, R.string.NF_TTL_NEW_FOLDER, R.string.NF_ENTER_FOLDER_NAME);
                        mVar.p(1);
                        mVar.f669b = aVar11;
                        AlertDialog alertDialog2 = mVar.f683g;
                        if (alertDialog2 != null) {
                            f0.i.q(alertDialog2);
                        }
                        if (dVar.f1528a == '\t' && (aVar2 = aVar11.f1398d) != null && aVar2.h() == 1) {
                            str = b.d.Z(aVar11.f1398d.b(0));
                        } else if (dVar.f1528a == 17 && (aVar = aVar11.f1398d) != null) {
                            str = b.d.Z(b.d.y(aVar.g().f923c));
                        } else {
                            str = "New Folder";
                        }
                        if (!dVar.f(68)) {
                            g0.f u2 = g0.f.u(dVar.d());
                            if (u2.f(str)) {
                                String str4 = str;
                                for (int i10 = 1; i10 < 1000; i10++) {
                                    str4 = str + " " + i10;
                                    if (!u2.f(str4)) {
                                        break;
                                    }
                                }
                                str = str4;
                            }
                        }
                        mVar.s(str);
                    } else if (i2 == R.id.bNewArchive) {
                        if (dVar.f(19)) {
                            if ((dVar.f(1) && dVar.e() != 1) || dVar.f(2)) {
                                if (s0.b.i(null)) {
                                    if (!w0.f.e(dVar.d().f923c)) {
                                        i4 = 16;
                                    }
                                    i5 = i4 | 4;
                                } else {
                                    ZApp.i(R.string.MES_PATH_READ_ONLY);
                                    return false;
                                }
                            }
                            f0.h hVar4 = new f0.h(i5, this, "archiveNew", dVar);
                            hVar4.p(11);
                            hVar4.f669b = dVar.f1530c;
                            AlertDialog alertDialog3 = hVar4.f651g;
                            if (alertDialog3 != null) {
                                f0.i.q(alertDialog3);
                            }
                        }
                    } else if (i2 == R.id.bNewFile) {
                        boolean f7 = dVar.f(4);
                        ru.zdevs.zarchiver.a aVar12 = dVar.f1530c;
                        if (f7) {
                            if (!b.d.N(1, dVar.d().f923c)) {
                                ZApp.i(R.string.MES_DONT_SUPPORT_EDIT);
                                return false;
                            }
                        } else if (aVar12.l(this, 9)) {
                            return false;
                        }
                        m mVar2 = new m(dVar, this, R.string.NF_TTL_NEW_FILE, R.string.NF_ENTER_FILE_NAME);
                        mVar2.p(24);
                        mVar2.f669b = aVar12;
                        AlertDialog alertDialog4 = mVar2.f683g;
                        if (alertDialog4 != null) {
                            f0.i.q(alertDialog4);
                        }
                        String str5 = "text.txt";
                        if (!dVar.f(68)) {
                            g0.f u3 = g0.f.u(dVar.d());
                            if (u3.f("text.txt")) {
                                for (int i11 = 1; i11 < 1000; i11++) {
                                    str5 = "text " + i11 + ".txt";
                                    if (!u3.f(str5)) {
                                        break;
                                    }
                                }
                            }
                        }
                        mVar2.s(str5);
                    } else if (i2 == R.id.bAddFile) {
                        dVar.f1530c.n(this, null, 81);
                    } else if (i2 == R.id.bAddFolder) {
                        dVar.f1530c.n(this, null, 82);
                    } else if (i2 == R.id.bSelectAll) {
                        char c3 = dVar.f1528a;
                        if (c3 != 0 && ((char) (c3 & 3)) != 2) {
                            return false;
                        }
                        listAdapter.g();
                        S(this.f3b);
                    } else if (i2 == R.id.bSelectClear) {
                        char c4 = dVar.f1528a;
                        if (c4 != 0 && ((char) (c4 & 3)) != 2) {
                            return false;
                        }
                        listAdapter.h();
                        S(this.f3b);
                    } else if (i2 == R.id.bSelectInvert) {
                        char c5 = dVar.f1528a;
                        if (c5 != 0 && ((char) (c5 & 3)) != 2) {
                            return false;
                        }
                        listAdapter.i();
                        S(this.f3b);
                    } else if (i2 == R.id.bMultiSelect) {
                        if (dVar.f1528a != 0 || this.f3b != null) {
                            return false;
                        }
                        F((char) 2);
                    } else if (i2 != R.id.bArchiveCommentAdd && i2 != R.id.bArchiveComment) {
                        if (i2 == R.id.bSearch) {
                            if (dVar.f1528a == 0 && !dVar.c().i() && (exSearchView = this.f1296l) != null && exSearchView.isIconified()) {
                                this.f1296l.setVisibility(0);
                                this.f1296l.setIconified(false);
                            }
                        } else if (i2 != R.id.bRemountRW && i2 != R.id.bRemountRO) {
                            if (i2 != R.id.bInfo) {
                                return false;
                            }
                            new o(dVar, (Context) this, dVar.d(), (String) null, true).u();
                        } else if (!dVar.f(3)) {
                            return false;
                        } else {
                            aVar3.f(100, 0, -1);
                            String str6 = dVar.d().f923c;
                            if (i2 == R.id.bRemountRW) {
                                z3 = true;
                            }
                            new p0(str6, z3).g(this, aVar3);
                        }
                    } else {
                        String l2 = e0.a.m().l();
                        if (l2 == null) {
                            return false;
                        }
                        boolean N = b.d.N(2, l2);
                        e0.a m2 = e0.a.m();
                        ReentrantReadWriteLock reentrantReadWriteLock = m2.f534a;
                        try {
                            reentrantReadWriteLock.readLock().lock();
                            e0.d dVar2 = m2.f535b;
                            if (dVar2 != null) {
                                str2 = dVar2.t();
                            }
                            String str7 = str2;
                            if (str7 == null && !N) {
                                return false;
                            }
                            ru.zdevs.zarchiver.d dVar3 = this.f1292h;
                            String y2 = b.d.y(l2);
                            if (!N) {
                                i6 = 1;
                            }
                            m mVar3 = new m(dVar3, this, y2, (int) R.string.CMT_ARCHIVE_COOMENT, i6);
                            mVar3.p(16);
                            AlertDialog alertDialog5 = mVar3.f683g;
                            if (alertDialog5 != null) {
                                f0.i.q(alertDialog5);
                            }
                            if (str7 != null) {
                                str3 = str7;
                            }
                            mVar3.s(str3);
                            if (N) {
                                mVar3.f669b = dVar.f1530c;
                            }
                        } finally {
                            reentrantReadWriteLock.readLock().unlock();
                        }
                    }
                }
            } else {
                y(true);
                ru.zdevs.zarchiver.a aVar13 = dVar.f1530c;
                if (i2 == R.id.bCut) {
                    z2 = true;
                }
                z.a aVar14 = aVar13.f1398d;
                if (aVar14 != null) {
                    aVar13.f1399e = aVar14;
                    aVar14.f2159c = z2;
                    aVar13.f1398d = null;
                }
                if (s0.b.l(64)) {
                    F('A');
                } else {
                    invalidateOptionsMenu();
                    ZApp.i(R.string.MES_COPIED);
                }
            }
            return true;
        }
    }

    public final boolean E() {
        boolean z2 = false;
        if (this.f3b != null) {
            return false;
        }
        FilePanelView filePanelView = this.f1295k;
        c0.h b2 = filePanelView.b(filePanelView.f1596a);
        if (b2 != null && b2.f328h.f289a > 0) {
            z2 = true;
        }
        if (z2) {
            return true;
        }
        return this.f1295k.g(1);
    }

    public final void F(char c2) {
        int i2 = c2 & 1;
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        if (i2 == 1) {
            dVar.c().m(c2, this.f1295k.getListPosition());
        }
        j();
        dVar.g(c2);
        char c3 = dVar.f1528a;
        if (c3 != 2) {
            if (c3 != '\t' && c3 != 17) {
                if (c3 != '\"') {
                    if (c3 != 'A') {
                        this.f3b = null;
                    }
                } else {
                    startActionMode(new h());
                    m(true);
                }
            }
            startActionMode(new i());
            m(true);
        } else {
            startActionMode(new h());
            m(false);
        }
        J();
    }

    public final void G(int i2) {
        boolean z2;
        setContentView(i2);
        FilePanelView filePanelView = (FilePanelView) findViewById(R.id.fp);
        this.f1295k = filePanelView;
        filePanelView.setOnListRefreshListener(this);
        this.f1295k.setOnPageChangedListener(this);
        ImageView imageView = new ImageView(this);
        imageView.setImageDrawable(y0.c.h(this, R.drawable.ic_refresh));
        this.f1295k.setCircleView(imageView);
        if (i2 == R.layout.dlg_main_list_tv) {
            z2 = true;
        } else {
            z2 = false;
        }
        ActionBar actionBar = getActionBar();
        if (actionBar != null && !z2) {
            actionBar.setDisplayShowCustomEnabled(true);
            actionBar.setCustomView(R.layout.ctm_navigate);
            View customView = actionBar.getCustomView();
            this.f1294j = customView;
            ExSearchView exSearchView = (ExSearchView) customView.findViewById(R.id.svSearch);
            this.f1296l = exSearchView;
            if (exSearchView != null) {
                exSearchView.getContext().setTheme(s0.b.c());
            }
        } else {
            this.f1294j = null;
            this.f1296l = null;
        }
        if (z2) {
            this.f1294j = findViewById(R.id.rlTitle);
            q(actionBar);
        }
        if (findViewById(R.id.tvStorage) == null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) LayoutInflater.from(this).inflate(R.layout.extend_info, (ViewGroup) this.f1295k, false);
            constraintLayout.setBackgroundColor(y0.c.c(this, 16842801));
            constraintLayout.setElevation(25.0f);
            this.f1295k.setExtendView(constraintLayout);
            this.f1295k.setOnExtendShowListener(this);
            ProgressBar progressBar = (ProgressBar) findViewById(R.id.pbFree);
            if (progressBar != null) {
                y0.e.l(this, progressBar, -3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H() {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZArchiver.H():void");
    }

    public final boolean I(int i2, int i3, int i4) {
        if (this.f1297m.c()) {
            FloatingActionMenu floatingActionMenu = this.f1297m;
            floatingActionMenu.f(floatingActionMenu.f1641j);
        }
        if (this.f1297m.getTag() != null && ((Integer) this.f1297m.getTag()).intValue() == i2) {
            FloatingActionMenu floatingActionMenu2 = this.f1297m;
            if (floatingActionMenu2.f1636e == i4 + 2) {
                floatingActionMenu2.setMenuState(false);
                return false;
            }
        }
        FloatingActionMenu floatingActionMenu3 = this.f1297m;
        if (floatingActionMenu3.f1636e > 1) {
            floatingActionMenu3.e(false, false);
            ArrayList arrayList = new ArrayList();
            int childCount = floatingActionMenu3.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = floatingActionMenu3.getChildAt(i5);
                if (childAt != floatingActionMenu3.f1634c && childAt != floatingActionMenu3.f1642k && (childAt instanceof a1.a)) {
                    arrayList.add((a1.a) childAt);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a1.a aVar = (a1.a) it.next();
                aVar.setOnClickListener(null);
                floatingActionMenu3.removeView(aVar);
                floatingActionMenu3.f1636e--;
            }
        }
        this.f1297m.setTag(Integer.valueOf(i2));
        this.f1297m.setMenuButtonImageResource(i3);
        if (this.f1297m.c()) {
            FloatingActionMenu floatingActionMenu4 = this.f1297m;
            floatingActionMenu4.f(floatingActionMenu4.f1641j);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZArchiver.J():void");
    }

    public final void K(int i2, int i3) {
        a1.a aVar = new a1.a(this, false);
        aVar.setTag(Integer.valueOf(i2));
        Resources.Theme newTheme = aVar.getResources().newTheme();
        newTheme.applyStyle(2131558401, true);
        aVar.f27f = y0.c.i(aVar.getResources(), newTheme, i3);
        aVar.f22a = 1;
        aVar.g();
        FloatingActionMenu floatingActionMenu = this.f1297m;
        floatingActionMenu.addView(aVar, floatingActionMenu.f1636e - 2);
        aVar.setOnClickListener(floatingActionMenu);
        floatingActionMenu.f1636e++;
    }

    public final void L(int i2, int i3, g0.h hVar) {
        M(i2, hVar, null, -1, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M(int r17, g0.h r18, java.lang.String r19, int r20, int r21) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r10 = r18
            r2 = r21
            java.util.Objects.toString(r18)
            v0.a r11 = r0.f4c
            r3 = 10
            r4 = 1
            r11.f(r3, r4, r1)
            ru.zdevs.zarchiver.d r3 = r0.f1292h
            ru.zdevs.zarchiver.b[] r5 = r3.f1533f
            r5 = r5[r1]
            g0.h r6 = r5.f1500c
            boolean r12 = r6.equals(r10)
            if (r12 != 0) goto L2f
            char r6 = r3.f1528a
            r6 = r6 & 3
            char r6 = (char) r6
            ru.zdevs.zarchiver.ui.FilePanelView r7 = r0.f1295k
            int r7 = r7.getListPosition()
            r5.m(r6, r7)
        L2f:
            int r6 = r3.f1532e
            r13 = 0
            if (r1 != r6) goto L69
            boolean r1 = r18.j()
            if (r1 != 0) goto L58
            r1 = -2
            r6 = -1
            f0.i r6 = r3.b(r1, r4, r6)
            f0.y r6 = (f0.y) r6
            if (r6 != 0) goto L4c
            f0.y r6 = new f0.y
            r7 = 2131493101(0x7f0c00ed, float:1.8609673E38)
            r6.<init>(r3, r0, r7, r4)
        L4c:
            r6.f670c = r1
            ru.zdevs.zarchiver.ZArchiver$d r1 = new ru.zdevs.zarchiver.ZArchiver$d
            r1.<init>()
            r6.f668a = r1
            r6.r()
        L58:
            r0.O(r10)
            ru.zdevs.zarchiver.ui.FilePanelView r1 = r0.f1295k
            android.support.constraint.ConstraintLayout r1 = r1.f1599d
            if (r1 == 0) goto L63
            r1 = r4
            goto L64
        L63:
            r1 = r13
        L64:
            if (r1 != 0) goto L69
            r0.U(r13)
        L69:
            r1 = 16
            boolean r1 = b.d.K(r2, r1)
            r14 = 0
            if (r1 == 0) goto L8e
            ru.zdevs.zarchiver.ui.FilePanelView r1 = r0.f1295k
            int r3 = r1.f1596a
            c0.h r1 = r1.b(r3)
            if (r1 == 0) goto L83
            c0.b r1 = r1.f328h
            int r1 = r1.f289a
            if (r1 <= 0) goto L83
            goto L84
        L83:
            r4 = r13
        L84:
            if (r4 == 0) goto L8b
            c0.b r1 = r5.f1514q
            r9 = r1
            r1 = r2
            goto L90
        L8b:
            r1 = r2 & (-17)
            goto L8f
        L8e:
            r1 = r2
        L8f:
            r9 = r14
        L90:
            boolean r2 = r5.f1506i
            if (r2 == 0) goto L96
            r1 = r1 | 32
        L96:
            ru.zdevs.zarchiver.ui.FilePanelView r2 = r0.f1295k
            boolean r2 = r2.f1606k
            if (r2 == 0) goto L9e
            r1 = r1 | 64
        L9e:
            r7 = r1
            z.h0 r15 = new z.h0
            ru.zdevs.zarchiver.ui.FilePanelView r1 = r0.f1295k
            android.graphics.Point r8 = r1.getListSize()
            r1 = r15
            r2 = r5
            r3 = r18
            r4 = r12
            r5 = r19
            r6 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r15.g(r14, r11)
            boolean r1 = r18.g()
            if (r1 != 0) goto Lc4
            android.view.ActionMode r1 = r0.f3b
            if (r1 != 0) goto Lc4
            if (r12 != 0) goto Lc4
            r0.f1299o = r13
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZArchiver.M(int, g0.h, java.lang.String, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x01c5, code lost:
        if (r1 != false) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean N(android.content.Intent r14, boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZArchiver.N(android.content.Intent, boolean, boolean):boolean");
    }

    public final void O(g0.h hVar) {
        String t2;
        if (!hVar.j() && !hVar.m()) {
            if (hVar.g()) {
                if (hVar.f925e.length() > 1) {
                    t2 = hVar.f923c + hVar.f925e;
                } else {
                    t2 = hVar.f923c;
                }
                if (t2.contains("Android/")) {
                    String g2 = m0.d.g();
                    if (t2.startsWith(g2)) {
                        t2 = t2.replace(g2, "~");
                    }
                }
            } else if (hVar.k()) {
                String str = hVar.f923c;
                String str2 = hVar.f925e;
                Iterator<b0.e> it = s0.a.d(false).iterator();
                while (true) {
                    if (it.hasNext()) {
                        b0.e next = it.next();
                        if (next.f167c.k() && str2.equals(next.f167c.f925e)) {
                            if ("/".equals(str)) {
                                t2 = "/" + next.f166b;
                            } else {
                                t2 = "/" + next.f166b + str;
                            }
                        }
                    } else {
                        t2 = str;
                        break;
                    }
                }
            } else {
                t2 = "";
            }
        } else {
            t2 = hVar.t();
        }
        a0.c.r(this.f1294j, t2);
    }

    public final void P(int i2, String str, String[] strArr, boolean z2) {
        v0.a aVar = this.f4c;
        aVar.f(2, 0, -1);
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        ru.zdevs.zarchiver.b bVar = dVar.f1533f[i2];
        synchronized (bVar.f1498a) {
            bVar.f1512o = str;
            bVar.f1513p = strArr;
            bVar.f1511n = 0;
            bVar.f1515r = new c0.i(0);
            bVar.f1503f |= 1;
        }
        this.f1295k.k(bVar, dVar.f1534g, 0, 0);
        if (i2 == dVar.f1532e) {
            if (this.f3b == null) {
                invalidateOptionsMenu();
            }
            J();
            if (!z2) {
                s(-1);
            }
        }
        if (!z2) {
            aVar.f(13, 0, bVar.f1499b);
            new r0(bVar, str, strArr).g(this, aVar);
        }
    }

    public final void Q(int i2, boolean z2, boolean z3) {
        this.f4c.f(13, 0, i2);
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        ru.zdevs.zarchiver.b bVar = dVar.f1533f[i2];
        synchronized (bVar.f1498a) {
            if (!z2) {
                bVar.f1512o = null;
                bVar.f1513p = null;
                bVar.f1511n = 0;
                bVar.f1515r = null;
            }
            bVar.f1503f &= -2;
        }
        ExSearchView exSearchView = this.f1296l;
        if (exSearchView != null) {
            exSearchView.b();
        }
        if (b.d.L(bVar.f1503f, 2)) {
            L(bVar.f1499b, 0, bVar.f1500c);
        } else if (z3) {
            this.f1295k.k(bVar, dVar.f1534g, 0, 0);
            if (this.f3b == null) {
                invalidateOptionsMenu();
            }
            J();
            s(0);
            t();
        }
    }

    public final void R(int i2) {
        v0.c[] cVarArr;
        v0.a aVar = this.f4c;
        boolean z2 = true;
        int[] iArr = {11};
        synchronized (aVar.f2008d) {
            cVarArr = (v0.c[]) aVar.f2008d.toArray(new v0.c[0]);
        }
        int length = cVarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                v0.c cVar = cVarArr[i3];
                if (cVar != null && cVar.j() == iArr[0]) {
                    break;
                }
                i3++;
            } else {
                z2 = false;
                break;
            }
        }
        if (z2) {
            return;
        }
        new v0(i2, this.f1292h.f1533f).g(null, this.f4c);
    }

    public final void S(ActionMode actionMode) {
        c0.h listAdapter;
        if (actionMode != null && (listAdapter = this.f1295k.getListAdapter()) != null) {
            actionMode.setTitle(listAdapter.f328h.f289a + " / " + listAdapter.f328h.c());
            actionMode.setSubtitle(u0.h.b(listAdapter.f328h.f290b, 1, null));
        }
    }

    public final void T(int i2, boolean z2, boolean z3, boolean z4) {
        int i3;
        int i4;
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        if (i2 < 0) {
            i2 = dVar.f1532e;
        }
        int i5 = i2;
        if (z3) {
            i3 = this.f1295k.c(i5);
        } else {
            i3 = -1;
        }
        int i6 = i3;
        ru.zdevs.zarchiver.b bVar = dVar.f1533f[i5];
        if (bVar.i()) {
            if (bVar.f1515r == null) {
                return;
            }
            v0.a aVar = this.f4c;
            aVar.f(10, 1, i5);
            if (z2) {
                y yVar = new y(dVar, this, (int) R.string.MES_GET_FILE_LIST_PROCESS, 1);
                yVar.f670c = -2;
                yVar.f668a = new e();
                yVar.r();
            }
            new s0(bVar, z2, z4).g(null, aVar);
            return;
        }
        g0.h hVar = bVar.f1500c;
        if (z2) {
            i4 = 0;
        } else {
            i4 = 16;
        }
        M(i5, hVar, null, i6, i4 | 1);
    }

    public final void U(boolean z2) {
        String str;
        int i2;
        int i3;
        String str2;
        int i4;
        String str3;
        float b2;
        ru.zdevs.zarchiver.b c2 = this.f1292h.c();
        long j2 = c2.f1507j;
        if (j2 != -2 && z2) {
            if (j2 == -1) {
                str = getString(R.string.FINFO_SIZE) + " ---";
            } else {
                str = u0.h.b(j2, 1, getString(R.string.FINFO_SIZE));
            }
        } else {
            str = getString(R.string.FINFO_SIZE) + " ...";
        }
        String str4 = str;
        boolean g2 = c2.g(4);
        Object obj = null;
        v0.a aVar = this.f4c;
        int i5 = c2.f1499b;
        if (g2) {
            StringBuilder sb = new StringBuilder();
            float f2 = -1.0f;
            if (z2) {
                try {
                    e0.a m2 = e0.a.m();
                    ReentrantReadWriteLock reentrantReadWriteLock = m2.f534a;
                    reentrantReadWriteLock.readLock().lock();
                    e0.d dVar = m2.f535b;
                    if (dVar == null) {
                        b2 = 1.0f;
                    } else {
                        b2 = dVar.b();
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    f2 = b2 * 100.0f;
                } catch (Exception unused) {
                }
                sb.append(getString(R.string.FINFO_COMPRESSION_RATIO));
                if (f2 > 100.0f) {
                    f2 = 100.0f;
                }
                if (f2 < 0.0f) {
                    sb.append(" ---");
                    f2 = 0.0f;
                } else {
                    sb.append(" ");
                    StringBuilder sb2 = new StringBuilder();
                    u0.h.a(sb2, (int) (100.0f * f2), true);
                    sb2.append("%");
                    sb.append(sb2.toString());
                }
            }
            if (c2.f1500c.f925e.equals("/")) {
                str3 = getString(R.string.FINFO_TYPE_FOLDER) + ": /";
            } else {
                str3 = getString(R.string.FINFO_TYPE_FOLDER) + ": " + c2.f1500c.e();
            }
            i2 = 0;
            o(getString(R.string.FINFO_ARCHIVE) + " " + b.d.y(c2.f1500c.f923c), sb.toString(), str3, str4, (int) f2, 100L);
            i4 = 1;
        } else {
            i2 = 0;
            if (z2 && c2.f1509l == -1) {
                aVar.f(4, 0, i5);
                new d0(c2.f1500c, i5).g(this, aVar);
            }
            if (z2 && c2.f1509l != -1) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(getString(R.string.FINFO_FREE_SPACE));
                sb3.append(" ");
                i3 = 1;
                sb3.append(u0.h.b(c2.f1508k, 1, null));
                sb3.append("/\n");
                sb3.append(u0.h.b(c2.f1509l, 1, null));
                str2 = sb3.toString();
            } else {
                i3 = 1;
                str2 = getString(R.string.FINFO_FREE_SPACE) + " ...";
            }
            String str5 = str2;
            i4 = i3;
            o(getString(R.string.FINFO_TYPE) + ' ' + getString(R.string.FINFO_TYPE_FOLDER), str5, getString(R.string.FINFO_TYPE_FOLDER) + ": " + c2.f1500c.e(), str4, 0L, 0L);
        }
        if (!z2) {
            return;
        }
        FilePanelView filePanelView = this.f1295k;
        if (filePanelView.f1599d == null) {
            i4 = i2;
        }
        if (i4 != 0) {
            if (c2.f1507j != -2) {
                obj = c2.f1498a;
            }
            filePanelView.setTag(obj);
        } else if (c2.f1507j == -2) {
            aVar.f(3, i2, i5);
            new g0(c2.f1500c, i5).g(this, aVar);
        }
    }

    public final void V(ru.zdevs.zarchiver.b bVar, boolean z2) {
        c0.h listAdapter;
        byte b2;
        O(bVar.f1500c);
        U(true);
        t();
        if (z2) {
            J();
            invalidateOptionsMenu();
            if (bVar.f1500c.o()) {
                b2 = bVar.f();
            } else {
                b2 = 1;
            }
            n(b2);
        }
        this.f1295k.setMessage(bVar.e());
        if (((char) (this.f1292h.f1528a & 3)) == 1 && (listAdapter = this.f1295k.getListAdapter()) != null) {
            listAdapter.h();
            listAdapter.m(false);
        }
        if (bVar.i()) {
            this.f1296l.e(bVar.f1512o, bVar.f1513p);
        } else {
            this.f1296l.b();
        }
    }

    @Override // ru.zdevs.zarchiver.archiver.C2JBridge.a
    public final void a(int i2, String str) {
    }

    @Override // p0.g.c
    public final void b(int i2) {
        boolean z2;
        c0.h listAdapter;
        if (i2 == 0) {
            t();
            p0.g gVar = this.f1292h.f1534g;
            if (gVar != null && gVar.f1203g) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && (listAdapter = this.f1295k.getListAdapter()) != null) {
                listAdapter.n(this.f1295k.getListPosition(), this.f1295k.getListMaxVisibleItemCount());
                return;
            }
            return;
        }
        s((i2 * 10000) / 100);
    }

    @Override // c0.h.a
    public final void c(int i2, int i3, boolean z2) {
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        if (i2 != dVar.f1532e) {
            return;
        }
        boolean z3 = true;
        if ((z2 && i3 == 1) || (!z2 && i3 == 0)) {
            J();
            invalidateOptionsMenu();
        }
        ActionMode actionMode = this.f3b;
        if ((actionMode == null || ((char) (dVar.f1528a & 3)) != 2) ? false : false) {
            S(actionMode);
        }
    }

    @Override // ru.zdevs.zarchiver.archiver.C2JBridge.a
    public final void d(int i2, int i3) {
        y yVar;
        if (i2 == 0 && i3 > 0 && (yVar = (y) this.f1292h.b(-2, 1, -1)) != null) {
            runOnUiThread(new b(yVar, i3));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (((char) (this.f1292h.f1528a & 3)) == 1 && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            A(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // ru.zdevs.zarchiver.archiver.C2JBridge.a
    public final void e(int i2, int i3, String str) {
        String e2 = d0.a.e(i3, str);
        if (e2 != null) {
            str = e2;
        }
        if (str != null) {
            ZApp.j(str);
        }
    }

    @Override // ru.zdevs.zarchiver.ui.FilePanelView.f
    public final void f() {
        if (this.f1295k.getTag() != null) {
            return;
        }
        ru.zdevs.zarchiver.b c2 = this.f1292h.c();
        g0.h hVar = c2.f1500c;
        this.f1295k.setTag(hVar);
        TextView textView = (TextView) findViewById(R.id.tvFolderSize);
        if (textView == null) {
            return;
        }
        textView.setText(getString(R.string.FINFO_SIZE) + " ...");
        v0.a aVar = this.f4c;
        int i2 = c2.f1499b;
        aVar.f(3, 0, i2);
        new g0(hVar, i2).g(this, aVar);
    }

    @Override // android.app.Activity
    public final void finish() {
        ZApp.g();
        super.finish();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // v0.a.c
    public final void g(a.b bVar) {
        String str;
        g0.h d2;
        TextView textView;
        String str2;
        boolean z2;
        int i2;
        int i3;
        int a2 = bVar.a();
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        int i4 = 0;
        try {
            switch (a2) {
                case 0:
                    i();
                    return;
                case 1:
                    for (File file : ((q) bVar).f2240a) {
                        w wVar = new w(1, this, getString(R.string.MOD_UPDATE_FILE).replace("%1", file.getName()), dVar);
                        wVar.p(15);
                        ru.zdevs.zarchiver.a aVar = dVar.f1530c;
                        wVar.f669b = aVar;
                        wVar.f668a = aVar;
                        wVar.n(0, file.getAbsolutePath());
                        wVar.r();
                    }
                    return;
                case 2:
                    r rVar = (r) bVar;
                    int i5 = rVar.f2250d;
                    String str3 = rVar.f2247a;
                    if (i5 == 0) {
                        String replace = getString(R.string.MES_REMOUNT_SUCESSFUL).replace("%1", str3);
                        if (rVar.f2249c) {
                            str = "RW";
                        } else {
                            str = "RO";
                        }
                        ZApp.j(replace.replace("%2", str));
                        ru.zdevs.zarchiver.b[] bVarArr = dVar.f1533f;
                        ru.zdevs.zarchiver.b bVar2 = bVarArr[0];
                        if (bVar2 != null) {
                            bVar2.f1501d = (byte) 0;
                        }
                        ru.zdevs.zarchiver.b bVar3 = bVarArr[1];
                        if (bVar3 != null) {
                            bVar3.f1501d = (byte) 0;
                        }
                        if (((char) (dVar.f1528a & 3)) == 0) {
                            J();
                            return;
                        }
                        return;
                    } else if (i5 == -2) {
                        ZApp.j(rVar.f2248b + " device has the SHARED_BLOCKS function, remounting to RW is not possible");
                        return;
                    } else {
                        String str4 = rVar.f2251e;
                        if (str4 == null) {
                            ZApp.j(getString(R.string.MES_ERROR_ON_REMOUNT).replace("%1", str3));
                            return;
                        } else {
                            ZApp.j(str4);
                            return;
                        }
                    }
                case 3:
                    T(((z) bVar).f2291a, false, true, false);
                    return;
                case 4:
                    x xVar = (x) bVar;
                    String str5 = xVar.f2286a;
                    if (str5 != null) {
                        ZApp.j(str5);
                        return;
                    } else {
                        ZApp.i(xVar.f2287b);
                        return;
                    }
                case 5:
                    p pVar = (p) bVar;
                    if (((char) (dVar.f1528a & 3)) == 1) {
                        d2 = pVar.f2237a;
                    } else {
                        d2 = dVar.d();
                    }
                    M(dVar.f1532e, d2, null, this.f1295k.getListPosition(), 16);
                    return;
                case 6:
                    z.m mVar = (z.m) bVar;
                    int i6 = mVar.f2215a;
                    e.a aVar2 = mVar.f2216b;
                    ru.zdevs.zarchiver.b bVar4 = dVar.f1533f[i6];
                    bVar4.f1508k = aVar2.f900a;
                    bVar4.f1509l = aVar2.f901b;
                    long j2 = aVar2.f901b;
                    p(getString(R.string.FINFO_FREE_SPACE) + " " + u0.h.b(aVar2.f900a, 1, null) + "/\n" + u0.h.b(aVar2.f901b, 1, null), j2 - aVar2.f900a, j2);
                    return;
                case 7:
                    z.o oVar = (z.o) bVar;
                    int i7 = oVar.f2233a;
                    long j3 = oVar.f2234b;
                    dVar.f1533f[i7].f1507j = j3;
                    if (dVar.f1532e == i7 && (textView = (TextView) findViewById(R.id.tvFolderSize)) != null) {
                        if (j3 != -1) {
                            str2 = u0.h.b(j3, 1, getString(R.string.FINFO_SIZE));
                        } else {
                            str2 = getString(R.string.FINFO_SIZE) + " ---";
                        }
                        textView.setText(str2);
                        return;
                    }
                    return;
                case 8:
                    n nVar = (n) bVar;
                    y yVar = (y) dVar.b(-2, 1, -1);
                    if (yVar != null) {
                        yVar.d();
                    }
                    View view = this.f1295k.f1600e;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    if (nVar.f2225h != null) {
                        g0.h hVar = nVar.f2219b;
                        boolean g2 = hVar.g();
                        int i8 = nVar.f2218a;
                        if (g2 && (i2 = nVar.f2223f) == R.string.MES_CANCEL_PROCES) {
                            ZApp.i(i2);
                            if (i8 == dVar.f1532e) {
                                O(dVar.d());
                                return;
                            }
                            return;
                        }
                        ru.zdevs.zarchiver.b bVar5 = dVar.f1533f[i8];
                        boolean g3 = bVar5.g(4);
                        if (bVar5.f1514q.f289a > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean i9 = bVar5.i();
                        int i10 = bVar5.f1499b;
                        if (i9 && i10 == dVar.f1532e) {
                            Q(i8, s0.b.l(8192), false);
                        }
                        if (b.d.L(nVar.f2220c, 768)) {
                            new c0(hVar, nVar.f2225h, nVar.f2220c, i10).g(this, this.f4c);
                        }
                        c0.b bVar6 = nVar.f2225h;
                        c0.a aVar3 = nVar.f2226i;
                        synchronized (bVar5.f1498a) {
                            bVar5.f1514q = bVar6;
                            bVar5.f1516s = aVar3;
                            bVar5.f1503f &= -3;
                        }
                        bVar5.l(hVar, nVar.f2227j, nVar.f2223f);
                        this.f1295k.k(bVar5, dVar.f1534g, nVar.f2221d, nVar.f2220c);
                        if (i10 == dVar.f1532e) {
                            if (hVar.o()) {
                                n(bVar5.f());
                            } else {
                                n((byte) 1);
                            }
                            U(true);
                            J();
                            if (g3 != dVar.f(4)) {
                                boolean z3 = !g3;
                                if (this.f3b == null) {
                                    invalidateOptionsMenu();
                                }
                                if (!z3) {
                                    v0.c.h(new j());
                                    if (this.f3b == null) {
                                        d0.h.d().a();
                                    }
                                }
                            }
                            if (z2 && nVar.f2225h.f289a == 0) {
                                c(i10, 0, false);
                            }
                            if (b.d.K(nVar.f2220c, 8)) {
                                AbsListView absListView = this.f1295k.f1603h[i8];
                                int i11 = nVar.f2221d;
                                onItemClick(absListView, null, i11, i11);
                            }
                        }
                        c.a aVar4 = nVar.f2224g;
                        if (aVar4 != null) {
                            s.r(dVar, this, 0, i10, aVar4, 0, null);
                            return;
                        } else if (!nVar.f2222e && nVar.f2223f == R.string.MES_ACCESS_DENIED && Build.VERSION.SDK_INT >= 30 && !s0.b.f(67108864)) {
                            x(i10, hVar.f923c);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                case 9:
                    y yVar2 = (y) dVar.b(-2, 1, -1);
                    if (yVar2 != null) {
                        yVar2.d();
                    }
                    View view2 = this.f1295k.f1600e;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    v vVar = (v) bVar;
                    FilePanelView filePanelView = this.f1295k;
                    p0.g gVar = dVar.f1534g;
                    ru.zdevs.zarchiver.b bVar7 = vVar.f2276a;
                    filePanelView.k(bVar7, gVar, filePanelView.c(bVar7.f1499b), 0);
                    if (vVar.f2277b) {
                        c(vVar.f2276a.f1499b, 0, false);
                        return;
                    }
                    return;
                case 10:
                    z.s sVar = (z.s) bVar;
                    ru.zdevs.zarchiver.b bVar8 = dVar.f1533f[sVar.f2257a];
                    if (!bVar8.i()) {
                        M(sVar.f2257a, bVar8.f1500c, sVar.f2258b, -1, 1);
                        return;
                    }
                    c0.h listAdapter = this.f1295k.getListAdapter();
                    if (listAdapter != null) {
                        listAdapter.notifyDataSetChanged();
                        return;
                    }
                    return;
                case 11:
                case 14:
                case 15:
                case 16:
                default:
                    return;
                case 12:
                    z.w wVar2 = (z.w) bVar;
                    if (wVar2.f2281b == null) {
                        ZApp.j("Failed to determine path");
                        return;
                    }
                    ru.zdevs.zarchiver.b bVar9 = dVar.f1533f[wVar2.f2280a];
                    this.f1299o = wVar2.f2284e;
                    boolean z4 = wVar2.f2282c;
                    if (!z4) {
                        bVar9.m((char) (dVar.f1528a & 3), this.f1295k.getListPosition());
                        bVar9.l(wVar2.f2281b, (byte) 0, 0);
                    }
                    int i12 = wVar2.f2280a;
                    g0.h hVar2 = wVar2.f2281b;
                    String str6 = wVar2.f2283d;
                    if (str6 != null) {
                        i4 = 8;
                    }
                    M(i12, hVar2, str6, -1, i4);
                    if (z4) {
                        bVar9.f1517t.clear();
                        return;
                    }
                    return;
                case 13:
                    ListView listView = (ListView) findViewById(R.id.lvFavorite);
                    if (listView != null) {
                        listView.setAdapter((ListAdapter) new b0.d(this, false, false));
                        return;
                    }
                    return;
                case 17:
                    u uVar = (u) bVar;
                    if (dVar.f1532e == uVar.f2271a) {
                        int i13 = uVar.f2272b;
                        if (i13 == 100) {
                            t();
                            this.f1295k.setMessage(dVar.f1533f[uVar.f2271a].e());
                            return;
                        }
                        s((i13 * 10000) / 100);
                        return;
                    }
                    return;
                case 18:
                    t tVar = (t) bVar;
                    c0.h b2 = this.f1295k.b(tVar.f2263a);
                    if (b2 != null && b2.c() == R.layout.item_file_search) {
                        b2.f328h.a(tVar.f2264b);
                        b2.notifyDataSetChanged();
                        return;
                    }
                    return;
                case 19:
                    a0 a0Var = (a0) bVar;
                    y yVar3 = (y) dVar.b(-1, 1, 23);
                    if (yVar3 != null) {
                        yVar3.d();
                    }
                    if (a0Var.f2162c == null && (i3 = a0Var.f2161b) != 2) {
                        if (i3 == 0) {
                            ZApp.i(R.string.MES_INSTALL_APP_DONE);
                            return;
                        }
                        return;
                    }
                    a.b bVar10 = new a.b(a0Var.f2160a.e());
                    ArrayList<a.C0005a> arrayList = bVar10.f404c;
                    String str7 = a0Var.f2162c;
                    if (str7 != null) {
                        arrayList.add(new a.C0005a(0, str7));
                        arrayList.add(new a.C0005a(0, getString(R.string.MES_INSTALL_APP_FAILED)));
                    } else {
                        arrayList.add(new a.C0005a(0, "Root is required to XAPK expansions"));
                        arrayList.add(new a.C0005a(0, "App is not fully installed"));
                    }
                    AlertDialog alertDialog = new f0.n(dVar, this, new a.b[]{bVar10}).f686g;
                    if (alertDialog != null) {
                        f0.i.q(alertDialog);
                        return;
                    }
                    return;
                case 20:
                    z.a aVar5 = new z.a(((z.y) bVar).f2289a, 0);
                    if (aVar5.h() != 0) {
                        dVar.f1530c.f1399e = aVar5;
                        F('A');
                        return;
                    }
                    return;
            }
        } catch (Exception unused) {
        }
    }

    @Override // ru.zdevs.zarchiver.ui.FilePanelView.g
    public final void h(int i2) {
        p0.g gVar = this.f1292h.f1534g;
        if (gVar != null) {
            gVar.c(0);
        }
        T(i2, true, false, true);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        String str;
        String str2;
        ru.zdevs.zarchiver.b bVar;
        g1.j jVar;
        y yVar;
        String str3 = null;
        boolean z2 = false;
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        if (i2 != 105 && i2 != 106) {
            if (i2 != 108 && i2 != 109 && i2 != 110) {
                if (i2 == 1203) {
                    if (i3 == -1) {
                        ru.zdevs.zarchiver.a.d(this, (g0.h) intent.getParcelableExtra("apk_path"), (g0.h) intent.getParcelableExtra("dir_path"), intent.getStringArrayExtra("name_list"));
                    }
                } else if (i2 == 111) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        System.exit(0);
                        recreate();
                    }
                } else if (i2 == 112) {
                    if (i3 != -1 && (yVar = (y) dVar.b(-1, 1, 23)) != null) {
                        yVar.d();
                    }
                } else if (i2 == 107) {
                    w();
                } else if (i2 == 113) {
                    if (w0.g.c(this) == 0) {
                        x(dVar.f1532e, dVar.d().f923c);
                    } else {
                        ZApp.i(R.string.FSD_ACCESS_FILES_DENIED);
                    }
                }
            } else if (i3 == -1 && (jVar = dVar.f1530c.f1400f) != null && jVar.type() == 2) {
                new ru.zdevs.zarchiver.e(getContentResolver(), (a.b) dVar.f1530c.f1400f, i2, dVar.f1532e).g(null, this.f4c);
            } else {
                ZApp.i(R.string.MES_END_WITH_ERROR);
            }
        } else if (i3 == -1 && intent != null && intent.getData() != null) {
            Uri data = intent.getData();
            if (i2 == 106 && (bVar = dVar.f1533f[1]) != null) {
                str = bVar.f1500c.f923c;
            } else {
                str = dVar.f1533f[0].f1500c.f923c;
            }
            c.a e2 = w0.c.e(str);
            if (e2 != null) {
                Uri c2 = e2.c(e2.b(str), true);
                if (c2 != null && c2.toString().startsWith(data.toString())) {
                    z2 = true;
                }
            } else if (Build.VERSION.SDK_INT >= 33 && str.startsWith("/SAF") && data.toString().contains("ru.zdevs.zarchiver")) {
                z2 = true;
            }
            if (!z2) {
                int indexOf = str.indexOf("/Android/");
                if (indexOf > 0) {
                    str3 = str.substring(indexOf + 1);
                } else if (e2 != null && b.d.K(e2.f2058f, 2) && (str2 = e2.f2053a) != null) {
                    str3 = str2;
                }
                if (str3 == null) {
                    str3 = "SD";
                }
                ZApp.j(getResources().getString(R.string.FSD_INCORRECT_PATH).replace("%1", str3));
            } else {
                getApplicationContext().getContentResolver().takePersistableUriPermission(data, 3);
                w0.c.a(data);
            }
            if (z2) {
                M(dVar.f1532e, dVar.d(), null, this.f1295k.getListPosition(), 16);
            }
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        boolean z2;
        c0.h hVar;
        int i2;
        int i3;
        c0.h hVar2;
        boolean z3;
        boolean z4;
        ExSearchView exSearchView;
        boolean z5;
        ExSearchView exSearchView2;
        int i4;
        super.onConfigurationChanged(configuration);
        int k2 = k(configuration);
        boolean z6 = false;
        if (k2 != this.f1293i) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f1293i = k2;
        if (z2) {
            v0.a aVar = this.f4c;
            aVar.d(this);
            FilePanelView filePanelView = this.f1295k;
            if (filePanelView != null) {
                i2 = filePanelView.c(0);
                i3 = this.f1295k.c(1);
                hVar = this.f1295k.b(0);
                hVar2 = this.f1295k.b(1);
            } else {
                hVar = null;
                i2 = 0;
                i3 = 0;
                hVar2 = null;
            }
            if (configuration.orientation == 1 && !u0.b.b(configuration)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (y0.e.b(this, false, configuration)) {
                Window window = getWindow();
                if (z3) {
                    i4 = 134217728;
                } else {
                    i4 = 0;
                }
                window.setFlags(i4, 134217728);
            }
            y0.e.d(this);
            G(this.f1293i);
            H();
            invalidateOptionsMenu();
            ru.zdevs.zarchiver.d dVar = this.f1292h;
            O(dVar.d());
            U(true);
            ru.zdevs.zarchiver.b c2 = dVar.c();
            if (hVar != null) {
                FilePanelView filePanelView2 = this.f1295k;
                if (c2.f1499b == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                filePanelView2.h(0, hVar, z5, false);
                this.f1295k.j(0, i2);
                if (c2.f1499b == 0 && hVar.c() == R.layout.item_file_search && (exSearchView2 = this.f1296l) != null) {
                    exSearchView2.e(c2.f1512o, c2.f1513p);
                }
            }
            if (hVar2 != null) {
                FilePanelView filePanelView3 = this.f1295k;
                if (c2.f1499b == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                filePanelView3.h(1, hVar2, z4, false);
                this.f1295k.j(1, i3);
                if (c2.f1499b == 1 && hVar2.c() == R.layout.item_file_search && (exSearchView = this.f1296l) != null) {
                    exSearchView.e(c2.f1512o, c2.f1513p);
                }
            }
            this.f1295k.setMessage(c2.e());
            Iterator<f0.i> it = dVar.f1531d.iterator();
            while (it.hasNext()) {
                it.next().m(this, configuration);
            }
            aVar.a(this, this);
        }
        FloatingActionMenu floatingActionMenu = this.f1297m;
        if (floatingActionMenu != null) {
            floatingActionMenu.postDelayed(new g(), 150L);
        }
        if ((configuration.screenLayout & 15) >= 3 && !y0.e.a(this)) {
            z6 = true;
        }
        g0.g.f913g = z6;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z2;
        boolean z3;
        boolean z4;
        ru.zdevs.zarchiver.b bVar;
        int i2;
        f1289r = new WeakReference<>(this);
        y0.e.f(this);
        s0.b.m(this, false, null);
        Intent intent = getIntent();
        Configuration configuration = getResources().getConfiguration();
        y0.e.i(this, s0.b.f1884e);
        y0.e.i(ZApp.f1281c, s0.b.f1884e);
        if (configuration.orientation == 1 && !u0.b.b(configuration)) {
            z2 = true;
        } else {
            z2 = false;
        }
        y0.e.m(this, z2);
        if ((configuration.screenLayout & 15) >= 3 && !y0.e.a(this)) {
            z3 = true;
        } else {
            z3 = false;
        }
        g0.g.f913g = z3;
        super.onCreate(bundle);
        int k2 = k(configuration);
        this.f1293i = k2;
        G(k2);
        ru.zdevs.zarchiver.b[] bVarArr = this.f1292h.f1533f;
        bVarArr[0].l(new g0.h(s0.b.f1881b[0]), (byte) 0, 0);
        bVarArr[0].n();
        if (s0.b.l(128)) {
            ru.zdevs.zarchiver.b bVar2 = new ru.zdevs.zarchiver.b(1);
            bVarArr[1] = bVar2;
            bVar2.n();
        }
        C2JBridge.c(this);
        u0.h.d(this);
        int d2 = s0.b.d();
        if (this.f1292h.c().f1504g == R.layout.item_file_grid) {
            z4 = true;
        } else {
            z4 = false;
        }
        y0.b.f(this, d2, z4);
        w0.c.c(this);
        H();
        ZApp.b(this);
        this.f1300p = 0L;
        new i0().g(null, this.f4c);
        if (intent == null) {
            this.f1299o = false;
        } else if (!N(intent, !intent.getBooleanExtra("isZA", false), true)) {
            if (bundle != null) {
                ru.zdevs.zarchiver.d dVar = this.f1292h;
                dVar.getClass();
                dVar.f1528a = (char) bundle.getInt("action");
                ru.zdevs.zarchiver.a aVar = dVar.f1530c;
                aVar.f1399e = (z.a) bundle.getParcelable("c_file");
                aVar.f1398d = (z.a) bundle.getParcelable("a_file");
                if (bundle.getInt("d_type") == 1) {
                    aVar.f1400f = (g1.j) bundle.getParcelable("d_data");
                }
                dVar.f1532e = bundle.getInt("page");
                ru.zdevs.zarchiver.b[] bVarArr2 = dVar.f1533f;
                bVarArr2[0].k(bundle, "p1");
                ru.zdevs.zarchiver.b bVar3 = bVarArr2[1];
                if (bVar3 != null) {
                    bVar3.k(bundle, "p2");
                } else if (dVar.f1532e >= 1) {
                    dVar.f1532e = 0;
                }
                ru.zdevs.zarchiver.b[] bVarArr3 = this.f1292h.f1533f;
                for (int i3 = 0; i3 < bVarArr3.length && (bVar = bVarArr3[i3]) != null; i3++) {
                    if (bVar.i()) {
                        ru.zdevs.zarchiver.b bVar4 = bVarArr3[i3];
                        P(i3, bVar4.f1512o, bVar4.f1513p, false);
                    } else {
                        int i4 = bundle.getInt("p" + (i3 + 1) + "pos", -1);
                        g0.h hVar = bVarArr3[i3].f1500c;
                        if (i3 == this.f1292h.f1532e) {
                            i2 = 1024;
                        } else {
                            i2 = 0;
                        }
                        M(i3, hVar, null, i4, i2);
                    }
                }
                char c2 = this.f1292h.f1528a;
                if (((char) (c2 & 3)) != 0) {
                    F(c2);
                }
            } else {
                if (s0.b.h(16)) {
                    s0.b.o(this, 16);
                    new w(4, this, getString(R.string.MES_FEATURES), this.f1292h).r();
                }
                L(0, 0, this.f1292h.f1533f[0].f1500c);
                if (s0.b.l(128)) {
                    L(1, 0, this.f1292h.f1533f[1].f1500c);
                }
            }
        } else if (s0.b.l(128)) {
            L(1, 0, this.f1292h.f1533f[1].f1500c);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ZArchiver.iMES");
        g1.h.c(this, this.f1292h.f1530c.f1402h, intentFilter);
        ru.zdevs.zarchiver.a aVar2 = this.f1292h.f1530c;
        if (aVar2.f2059a == null) {
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    w0.e.a(this, aVar2);
                } else {
                    aVar2.f2059a = new w0.b(new Handler(), aVar2);
                    try {
                        getContentResolver().registerContentObserver(DocumentsContract.buildRootsUri("com.android.externalstorage.documents"), false, (ContentObserver) aVar2.f2059a);
                    } catch (SecurityException unused) {
                        aVar2.f2059a = null;
                    }
                }
            } catch (Exception unused2) {
                aVar2.f2059a = null;
            }
        }
        w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c6, code lost:
        if (r3 != false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016e  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onCreateOptionsMenu(android.view.Menu r18) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZArchiver.onCreateOptionsMenu(android.view.Menu):boolean");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        try {
            unregisterReceiver(dVar.f1530c.f1402h);
            w0.c.r(this, dVar.f1530c);
        } catch (Exception unused) {
        }
        s0.a.f1873a.clear();
        s0.a.f1875c = null;
        s0.a.f1876d = false;
        ZApp.g();
        super.onDestroy();
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        try {
            int action = dragEvent.getAction();
            if (action != 1) {
                if (action == 3) {
                    ClipData clipData = dragEvent.getClipData();
                    if (clipData.getItemCount() >= 1) {
                        requestDragAndDropPermissions(dragEvent);
                        new m0(this.f1292h.f1532e, clipData).g(this, this.f4c);
                        return true;
                    }
                }
            } else {
                ClipDescription clipDescription = dragEvent.getClipDescription();
                if (clipDescription == null) {
                    return false;
                }
                for (int i2 = 0; i2 < clipDescription.getMimeTypeCount(); i2++) {
                    String mimeType = clipDescription.getMimeType(i2);
                    if (mimeType.startsWith("text/") || mimeType.startsWith("image/") || mimeType.startsWith("video/") || mimeType.startsWith("application/") || mimeType.equals("vnd.android.document/directory") || mimeType.equals("text/uri-list")) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e3, code lost:
        if (r4.g(19) != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0104, code lost:
        if (r18.f1292h.f1528a != 'A') goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x010a, code lost:
        if (r4.g(19) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x010c, code lost:
        r1 = true;
     */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onItemClick(android.widget.AdapterView<?> r19, android.view.View r20, int r21, long r22) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZArchiver.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        int[] iArr;
        ActionMode actionMode;
        this.f1298n = false;
        c0.h listAdapter = this.f1295k.getListAdapter();
        if (listAdapter == null) {
            return false;
        }
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        char c2 = dVar.f1528a;
        if (c2 != 0 && c2 != 2) {
            return false;
        }
        c0.d item = listAdapter.getItem(i2);
        if (item.g()) {
            if (listAdapter.f328h.f289a > 0) {
                listAdapter.h();
            } else {
                listAdapter.g();
            }
            return true;
        }
        c0.b bVar = listAdapter.f328h;
        int i3 = bVar.f289a;
        int i4 = listAdapter.f327g;
        if (i3 > 0 && !item.f313g) {
            boolean f2 = bVar.f(i2);
            h.a aVar = listAdapter.f334n;
            if (aVar != null && f2) {
                aVar.c(i4, listAdapter.f328h.f289a, true);
            }
            listAdapter.notifyDataSetChanged();
            return true;
        }
        if (dVar.f1528a == 2 && (actionMode = this.f3b) != null) {
            actionMode.setTag(dVar);
            this.f3b.finish();
        }
        if (dVar.b(-1, 10, -1) != null) {
            return true;
        }
        if (listAdapter.f328h.f289a > 0) {
            iArr = listAdapter.d();
        } else {
            iArr = new int[]{i2};
        }
        ru.zdevs.zarchiver.d dVar2 = this.f1292h;
        g0.g.c(this, dVar2, dVar2.f1533f[i4], 3, iArr, this.f1295k.getClickPoint());
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i4;
        if (keyEvent != null) {
            i3 = keyEvent.getMetaState();
        } else {
            i3 = 0;
        }
        boolean K = b.d.K(i3, 4096);
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        if (K) {
            if (i2 != 29) {
                if (i2 != 31) {
                    if (i2 != 33) {
                        if (i2 != 50) {
                            if (i2 != 52) {
                                if (i2 == 61) {
                                    FilePanelView filePanelView = this.f1295k;
                                    if (!b.d.K(filePanelView.f1621z, 16)) {
                                        return false;
                                    }
                                    int i5 = filePanelView.f1596a;
                                    if (i5 == 0) {
                                        i4 = 1;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (filePanelView.f1603h[i4] == null) {
                                        return false;
                                    }
                                    if (i5 != i4) {
                                        filePanelView.f1596a = i4;
                                        filePanelView.a();
                                        FilePanelView.h hVar = filePanelView.f1620y;
                                        if (hVar != null) {
                                            ((ZArchiver) hVar).C(filePanelView.f1596a);
                                        }
                                    }
                                    return true;
                                }
                            } else if (!E() || !D(R.id.bCut)) {
                                return false;
                            } else {
                                return true;
                            }
                        } else if (!D(R.id.bPast)) {
                            return false;
                        } else {
                            dVar.g((char) 0);
                            j();
                            return true;
                        }
                    } else if (!E() || !D(R.id.bExtract)) {
                        return false;
                    } else {
                        return true;
                    }
                } else if (!E() || !D(R.id.bCopy)) {
                    return false;
                } else {
                    return true;
                }
            } else if (!E() || !D(R.id.bCompress)) {
                return false;
            } else {
                return true;
            }
        } else if (i2 != 67) {
            if (i2 != 69) {
                if (i2 != 76 && i2 != 154) {
                    if (i2 != 174) {
                        if (i2 != 92) {
                            if (i2 != 93) {
                                if (i2 != 111) {
                                    if (i2 != 112) {
                                        if (i2 != 122) {
                                            if (i2 != 123) {
                                                if (i2 != 156) {
                                                    if (i2 != 157) {
                                                        switch (i2) {
                                                            case 82:
                                                                char c2 = dVar.f1528a;
                                                                ru.zdevs.zarchiver.a aVar = dVar.f1530c;
                                                                if (c2 == 0) {
                                                                    c0.h listAdapter = this.f1295k.getListAdapter();
                                                                    if (listAdapter != null && listAdapter.f328h.f289a > 0) {
                                                                        z3 = true;
                                                                    } else {
                                                                        z3 = false;
                                                                    }
                                                                    if (z3) {
                                                                        int[] d2 = listAdapter.d();
                                                                        int length = d2.length;
                                                                        int i6 = 0;
                                                                        while (true) {
                                                                            if (i6 < length) {
                                                                                c0.d item = listAdapter.getItem(d2[i6]);
                                                                                byte d3 = item.d();
                                                                                byte b2 = item.f312f;
                                                                                if (b.d.H(d3) || (d3 == 23 && b2 == 30)) {
                                                                                    z7 = true;
                                                                                } else {
                                                                                    z7 = false;
                                                                                }
                                                                                if (!z7) {
                                                                                    z2 = false;
                                                                                } else {
                                                                                    i6++;
                                                                                }
                                                                            } else {
                                                                                z2 = true;
                                                                            }
                                                                        }
                                                                        ru.zdevs.zarchiver.b bVar = dVar.f1533f[listAdapter.f327g];
                                                                        aVar.getClass();
                                                                        try {
                                                                            z.a a2 = bVar.a(d2);
                                                                            aVar.f1398d = a2;
                                                                            a2.h();
                                                                        } catch (Exception unused) {
                                                                        }
                                                                    } else {
                                                                        z2 = false;
                                                                    }
                                                                } else {
                                                                    z2 = false;
                                                                    z3 = false;
                                                                }
                                                                ru.zdevs.zarchiver.b c3 = dVar.c();
                                                                boolean g2 = c3.g(4);
                                                                if (g2 && b.d.N(1, c3.f1500c.f923c)) {
                                                                    z4 = true;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (aVar.f1399e != null) {
                                                                    z5 = true;
                                                                } else {
                                                                    z5 = false;
                                                                }
                                                                if (z5 && !c3.i()) {
                                                                    z6 = true;
                                                                } else {
                                                                    z6 = false;
                                                                }
                                                                g0.g gVar = new g0.g(this);
                                                                char c4 = dVar.f1528a;
                                                                if (c4 == 0) {
                                                                    if (z3 && !g2 && !z2 && !c3.i()) {
                                                                        gVar.a(8);
                                                                    }
                                                                    if (z2 || (g2 && z3)) {
                                                                        gVar.a(5);
                                                                    }
                                                                    if (!z3 && z6 && (!g2 || z4)) {
                                                                        gVar.a(26);
                                                                    }
                                                                    if (z3) {
                                                                        gVar.a(24);
                                                                        if (g2) {
                                                                            if (z4) {
                                                                                gVar.a(56);
                                                                            }
                                                                        } else {
                                                                            gVar.a(25);
                                                                            gVar.a(23);
                                                                        }
                                                                    }
                                                                    gVar.a(14);
                                                                    if (z3) {
                                                                        gVar.a(16);
                                                                        gVar.a(15);
                                                                    } else {
                                                                        gVar.a(91);
                                                                    }
                                                                } else {
                                                                    if (c4 != '\t' && c4 != 17) {
                                                                        if (c4 == 'A') {
                                                                            gVar.a(93);
                                                                        } else if (c4 == '\"') {
                                                                            gVar.a(94);
                                                                        }
                                                                    } else {
                                                                        gVar.a(92);
                                                                    }
                                                                    if (((char) (dVar.f1528a & 3)) == 2) {
                                                                        gVar.a(14);
                                                                        gVar.a(16);
                                                                        gVar.a(15);
                                                                    }
                                                                    if (dVar.f1528a == 2) {
                                                                        gVar.a(95);
                                                                    } else {
                                                                        gVar.a(96);
                                                                    }
                                                                }
                                                                gVar.a(90);
                                                                gVar.a(97);
                                                                gVar.f918d = getString(R.string.app_name);
                                                                gVar.d(dVar, 0, null);
                                                                return true;
                                                            case 83:
                                                                FloatingActionMenu floatingActionMenu = this.f1297m;
                                                                if (floatingActionMenu != null) {
                                                                    if (floatingActionMenu.f1636e <= 2) {
                                                                        floatingActionMenu.getOnMenuButtonClick().onClick(this.f1297m);
                                                                    } else if (floatingActionMenu.d()) {
                                                                        this.f1297m.e(false, false);
                                                                        this.f1295k.requestFocus();
                                                                    } else {
                                                                        this.f1297m.setMenuState(true);
                                                                        this.f1297m.requestFocus();
                                                                    }
                                                                }
                                                                return true;
                                                        }
                                                    }
                                                    return this.f1295k.g(1);
                                                }
                                            } else {
                                                this.f1295k.d(3);
                                                return true;
                                            }
                                        } else {
                                            this.f1295k.d(2);
                                            return true;
                                        }
                                    } else if (E() && D(R.id.bDelete)) {
                                        return true;
                                    } else {
                                        return false;
                                    }
                                } else if (this.f3b != null) {
                                    dVar.g((char) 0);
                                    j();
                                    return true;
                                }
                            } else {
                                this.f1295k.d(1);
                                return true;
                            }
                        } else {
                            this.f1295k.d(0);
                            return true;
                        }
                    } else {
                        return this.f1295k.g(2);
                    }
                } else {
                    return D(R.id.bSelectInvert);
                }
            }
            return this.f1295k.g(0);
        } else {
            A(true);
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        ExSearchView exSearchView;
        if (keyEvent.getKeyCode() == 4) {
            A(true);
            return true;
        }
        if (i2 == 84) {
            ru.zdevs.zarchiver.d dVar = this.f1292h;
            if (dVar.f1528a == 0 && !dVar.c().i() && (exSearchView = this.f1296l) != null && exSearchView.isIconified()) {
                this.f1296l.setVisibility(0);
                this.f1296l.setIconified(false);
            }
        }
        return super.onKeyUp(i2, keyEvent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        Log.e("ZArchiver", "Low memory image cash release!");
        p0.g gVar = this.f1292h.f1534g;
        if (gVar != null) {
            gVar.c(0);
        }
    }

    @Override // a0.c, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuOpened(int i2, Menu menu) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        if (i2 == 8) {
            y0.e.k(menu);
            if ((menu instanceof SubMenu) && ((SubMenu) menu).getItem().getItemId() == R.id.bMenuTool) {
                ru.zdevs.zarchiver.d dVar = this.f1292h;
                ru.zdevs.zarchiver.b c2 = dVar.c();
                boolean g2 = c2.g(4);
                boolean z12 = false;
                if (g2 && !b.d.N(1, c2.f1500c.f923c)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean z13 = !c2.i();
                c0.h listAdapter = this.f1295k.getListAdapter();
                if (listAdapter != null && listAdapter.f328h.f289a > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    for (int i3 : listAdapter.d()) {
                        if (!b.d.H(listAdapter.getItem(i3).d())) {
                            z4 = false;
                            break;
                        }
                    }
                }
                z4 = z3;
                byte f2 = c2.f();
                if (f2 == 2 && listAdapter != null && listAdapter.f328h.f289a >= 2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                menu.findItem(R.id.bCopy).setEnabled(z3);
                MenuItem findItem = menu.findItem(R.id.bCut);
                if (z3 && !g2 && f2 != 2) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                findItem.setEnabled(z6);
                MenuItem findItem2 = menu.findItem(R.id.bPast);
                if (dVar.f1530c.f1399e != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7 && z2 && z13 && f2 != 2) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                findItem2.setEnabled(z8);
                MenuItem findItem3 = menu.findItem(R.id.bExtract);
                if (!g2 && (!z3 || !z4)) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                findItem3.setEnabled(z9);
                MenuItem findItem4 = menu.findItem(R.id.bTest);
                if (!g2 && (!z3 || !z4)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                findItem4.setEnabled(z10);
                MenuItem findItem5 = menu.findItem(R.id.bCompress);
                if (z3 && !g2 && z13) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                findItem5.setEnabled(z11);
                MenuItem findItem6 = menu.findItem(R.id.bDelete);
                if (z3 && z2 && z5) {
                    z12 = true;
                }
                findItem6.setEnabled(z12);
            }
        }
        return super.onMenuOpened(i2, menu);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        g0.h hVar;
        boolean z2;
        y yVar;
        String e2;
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        if ("ru.zdevs.zarchiver.APP_INSTALL_RESULT".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                return;
            }
            int i2 = extras.getInt("android.content.pm.extra.STATUS", -1);
            String string = extras.getString("android.content.pm.extra.STATUS_MESSAGE");
            Uri data = intent.getData();
            if (data == null) {
                hVar = null;
            } else {
                hVar = new g0.h(data);
            }
            if (hVar != null && hVar.f923c.toLowerCase().endsWith(".xapk")) {
                z2 = true;
            } else {
                z2 = false;
            }
            ru.zdevs.zarchiver.d dVar = this.f1292h;
            if (z2 && i2 == 0) {
                new o0(dVar.f1530c.f1401g, hVar).g(null, this.f4c);
            } else if (i2 != -1 && (yVar = (y) dVar.b(-1, 1, 23)) != null) {
                yVar.d();
            }
            switch (i2) {
                case -1:
                    Intent intent2 = (Intent) extras.get("android.intent.extra.INTENT");
                    if (intent2 != null) {
                        ComponentName resolveActivity = intent2.resolveActivity(getPackageManager());
                        if (resolveActivity != null && (resolveActivity.getPackageName().startsWith("ru.zdevs") || resolveActivity.getClassName().startsWith("ru.zdevs"))) {
                            ZApp.j("Incorrect confirm pending");
                            return;
                        } else if (b.d.L(intent2.getFlags(), 3)) {
                            ZApp.j("Incorrect confirm pending");
                            return;
                        } else {
                            v0.c.h(new g1.g(this, intent2, 112, null));
                            return;
                        }
                    }
                    return;
                case 0:
                    ZApp.i(R.string.MES_INSTALL_APP_DONE);
                    return;
                case 1:
                case 2:
                case 4:
                case 5:
                case 6:
                case 7:
                    if (hVar == null) {
                        e2 = "";
                    } else {
                        e2 = hVar.e();
                    }
                    a.b bVar = new a.b(e2);
                    a.C0005a c0005a = new a.C0005a(0, string);
                    ArrayList<a.C0005a> arrayList = bVar.f404c;
                    arrayList.add(c0005a);
                    arrayList.add(new a.C0005a(0, getString(R.string.MES_INSTALL_APP_FAILED)));
                    AlertDialog alertDialog = new f0.n(dVar, this, new a.b[]{bVar}).f686g;
                    if (alertDialog != null) {
                        f0.i.q(alertDialog);
                    }
                    v0.c.h(new c());
                    return;
                case 3:
                    return;
                default:
                    ZApp.j(string);
                    return;
            }
        }
        N(intent, false, false);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            A(false);
            return true;
        } else if (menuItem.getItemId() == R.id.bMenuViewMode) {
            ru.zdevs.zarchiver.b c2 = this.f1292h.c();
            e1.a aVar = new e1.a(this, c2.f1504g, c2.f1506i, c2.f1505h);
            aVar.a(getWindow(), findViewById(R.id.bMenuViewMode));
            aVar.f565g = new f(c2);
            return true;
        } else if (!D(menuItem.getItemId())) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            return true;
        }
    }

    @Override // a0.c, android.app.Activity
    public final void onPause() {
        super.onPause();
        Handler handler = this.f1291g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f1291g = null;
        }
        this.f4c.f(100, 1, -1);
        C2JBridge.f1459b = null;
        this.f1300p = System.currentTimeMillis();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (iArr.length > 0 && iArr[0] == 0) {
            Iterator it = w0.c.k().iterator();
            while (it.hasNext()) {
                ((c.a) it.next()).f2058f &= -24577;
            }
            ru.zdevs.zarchiver.d dVar = this.f1292h;
            ru.zdevs.zarchiver.b[] bVarArr = dVar.f1533f;
            ru.zdevs.zarchiver.b bVar = bVarArr[0];
            if (bVar != null) {
                bVar.f1501d = (byte) 0;
            }
            ru.zdevs.zarchiver.b bVar2 = bVarArr[1];
            if (bVar2 != null) {
                bVar2.f1501d = (byte) 0;
            }
            M(dVar.f1532e, dVar.d(), null, this.f1295k.getListPosition(), 0);
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        int i2;
        ru.zdevs.zarchiver.b bVar;
        super.onRestart();
        boolean z2 = true;
        if (s0.b.h(1)) {
            b.a aVar = new b.a();
            s0.b.m(this, false, aVar);
            if (aVar.f1897a) {
                f1289r = null;
                recreate();
                return;
            }
            u0.h.d(this);
            y0.b.f2132c.clear();
            if (aVar.f1901e) {
                e0.a aVar2 = e0.a.f533e;
                if (aVar2 != null) {
                    aVar2.a();
                }
                e0.a.f533e = null;
                aVar.f1898b = true;
            }
            if (aVar.f1898b) {
                if (s0.b.l(128)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    if (aVar.f1899c && (bVar = this.f1292h.f1533f[i3]) != null) {
                        bVar.n();
                    }
                    this.f1295k.h(i3, null, false, false);
                }
                this.f1300p = 0L;
            }
            if (aVar.f1900d) {
                R(10);
                z2 = false;
            }
        }
        if (z2) {
            R(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    @Override // a0.c, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZArchiver.onResume():void");
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        z.a aVar;
        super.onSaveInstanceState(bundle);
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        bundle.putInt("action", dVar.f1528a);
        ru.zdevs.zarchiver.a aVar2 = dVar.f1530c;
        z.a aVar3 = aVar2.f1399e;
        z.a aVar4 = null;
        if (aVar3 != null && aVar3.h() >= 10) {
            aVar = null;
        } else {
            aVar = aVar2.f1399e;
        }
        bundle.putParcelable("c_file", aVar);
        z.a aVar5 = aVar2.f1398d;
        if (aVar5 == null || aVar5.h() < 10) {
            aVar4 = aVar2.f1398d;
        }
        bundle.putParcelable("a_file", aVar4);
        g1.j jVar = aVar2.f1400f;
        if (jVar != null) {
            bundle.putInt("d_type", jVar.type());
            bundle.putParcelable("d_data", aVar2.f1400f);
        } else {
            bundle.putInt("d_type", 0);
        }
        bundle.putInt("page", dVar.f1532e);
        ru.zdevs.zarchiver.b[] bVarArr = dVar.f1533f;
        bVarArr[0].j(bundle, "p1");
        ru.zdevs.zarchiver.b bVar = bVarArr[1];
        if (bVar != null) {
            bVar.j(bundle, "p2");
        }
        bundle.putInt("p1pos", this.f1295k.c(0));
        if (s0.b.l(128)) {
            bundle.putInt("p2pos", this.f1295k.c(1));
        }
    }

    @Override // a0.c, android.app.Activity
    public final void onStart() {
        boolean z2;
        ru.zdevs.zarchiver.b bVar;
        super.onStart();
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        dVar.f1530c.o(this, this.f1290f);
        if ((s0.b.f1889j & 4128768) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (dVar.f1534g == null) {
                dVar.f1534g = new p0.g(this);
            }
            int i2 = s0.b.f1890k;
            ru.zdevs.zarchiver.b[] bVarArr = dVar.f1533f;
            ru.zdevs.zarchiver.b bVar2 = bVarArr[0];
            if ((bVar2 != null && bVar2.f1504g == R.layout.item_file_grid) || ((bVar = bVarArr[1]) != null && bVar.f1504g == R.layout.item_file_grid)) {
                i2 = (int) (i2 * 1.6f);
            }
            dVar.f1534g.d(this, i2);
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        ru.zdevs.zarchiver.service.c cVar = this.f1290f;
        if (cVar != null) {
            try {
                cVar.GUIStatus(false);
            } catch (Exception unused) {
            }
            this.f1290f = null;
        }
        try {
            unbindService(this.f1301q);
        } catch (Exception unused2) {
        }
        this.f1292h.a(-1, -1, true);
        ru.zdevs.zarchiver.d dVar = this.f1292h;
        int listMaxVisibleItemCount = this.f1295k.getListMaxVisibleItemCount() * 2;
        p0.g gVar = dVar.f1534g;
        if (gVar != null) {
            gVar.e(listMaxVisibleItemCount);
        }
        this.f4c.f(1000, 1, -1);
        e0.a.m().o();
        e.a aVar = n0.e.f1111l;
        if (aVar != null) {
            try {
                synchronized (aVar) {
                    aVar.notifyAll();
                }
            } catch (Exception unused3) {
            }
        }
        this.f1292h.f1530c.o(null, null);
    }

    public final void w() {
        ZApp zApp;
        if (!g1.h.a(this)) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && (i2 >= 33 || !y0.e.c(this))) {
                s.r(this.f1292h, this, 0, 0, null, 4, null);
                return;
            } else {
                requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
                return;
            }
        }
        boolean z2 = true;
        if (Build.VERSION.SDK_INT >= 33 && (zApp = ZApp.f1281c) != null && zApp.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == -1) {
            z2 = false;
        }
        if (!z2) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 0);
        }
    }

    public final boolean x(int i2, String str) {
        int i3;
        c.a f2 = w0.f.f(str);
        if (f2 != null) {
            String str2 = null;
            if (str != null) {
                int length = str.length();
                String str3 = f2.f2054b;
                if (length > str3.length()) {
                    String a02 = b.d.a0(str.substring(str3.length()));
                    if (a02.startsWith("Android/data") || a02.startsWith("Android/obb")) {
                        String[] h2 = u0.h.h(a02, '/');
                        if (Build.VERSION.SDK_INT >= 33) {
                            if (h2.length >= 3) {
                                str2 = h2[0] + '/' + h2[1] + '/' + h2[2];
                            }
                        } else if (h2.length >= 2) {
                            str2 = h2[0] + '/' + h2[1];
                        }
                    }
                }
            }
            String str4 = str2;
            if (str4 != null) {
                ru.zdevs.zarchiver.d dVar = this.f1292h;
                if (Build.VERSION.SDK_INT >= 33) {
                    i3 = 3;
                } else {
                    i3 = 2;
                }
                s.r(dVar, this, 0, i2, f2, i3, str4);
                return false;
            } else if (str.endsWith("/Android/obb") && Build.VERSION.SDK_INT >= 33) {
                s.r(this.f1292h, this, 0, i2, f2, 1, "/Android/obb");
                return false;
            }
        }
        return true;
    }

    public final void y(boolean z2) {
        c0.h listAdapter = this.f1295k.getListAdapter();
        if (listAdapter != null && listAdapter.f328h.f289a > 0) {
            ru.zdevs.zarchiver.d dVar = this.f1292h;
            ru.zdevs.zarchiver.a aVar = dVar.f1530c;
            ru.zdevs.zarchiver.b bVar = dVar.f1533f[listAdapter.f327g];
            int[] d2 = listAdapter.d();
            aVar.getClass();
            try {
                z.a a2 = bVar.a(d2);
                aVar.f1398d = a2;
                a2.h();
            } catch (Exception unused) {
            }
            if (z2) {
                listAdapter.h();
                J();
            }
        }
    }
}
