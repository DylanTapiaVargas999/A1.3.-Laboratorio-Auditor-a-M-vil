package ru.zdevs.zarchiver;

import android.app.ActionBar;
import android.content.ClipData;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.constraint.ConstraintLayout;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import c0.f;
import c0.h;
import c0.i;
import e1.a;
import g0.e;
import java.util.ArrayList;
import p0.g;
import ru.zdevs.zarchiver.activity.AboutDlg;
import ru.zdevs.zarchiver.activity.SettingsDlg;
import ru.zdevs.zarchiver.ui.FilePanelView;
import ru.zdevs.zarchiver.ui.ctrl.fab.FloatingActionMenu;
import ru.zdevs.zarchiver.ui.text.ExSearchView;
import v0.a;
import z.c0;
import z.d0;
import z.g0;
import z.h0;
import z.m;
import z.n;
import z.o;
import z.r0;
import z.t;
import z.u;
import z.v0;
import z.x;
/* loaded from: classes.dex */
public class ZSelectFile extends a0.c implements AdapterView.OnItemClickListener, h.a, g.c, FilePanelView.g, FilePanelView.f {

    /* renamed from: n  reason: collision with root package name */
    public static final /* synthetic */ int f1326n = 0;

    /* renamed from: f  reason: collision with root package name */
    public ru.zdevs.zarchiver.b f1327f;

    /* renamed from: g  reason: collision with root package name */
    public g f1328g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1329h;

    /* renamed from: i  reason: collision with root package name */
    public int f1330i;

    /* renamed from: j  reason: collision with root package name */
    public FilePanelView f1331j;

    /* renamed from: k  reason: collision with root package name */
    public View f1332k = null;

    /* renamed from: l  reason: collision with root package name */
    public ExSearchView f1333l;

    /* renamed from: m  reason: collision with root package name */
    public FloatingActionMenu f1334m;

    /* loaded from: classes.dex */
    public class a implements a.e {
        public a() {
        }

        @Override // e1.a.e
        public final void a(int i2, int i3, boolean z2) {
            ZSelectFile zSelectFile = ZSelectFile.this;
            ru.zdevs.zarchiver.b bVar = zSelectFile.f1327f;
            bVar.f1504g = i2;
            bVar.f1506i = z2;
            bVar.f1505h = i3;
            zSelectFile.y(null, null, false);
        }
    }

    /* loaded from: classes.dex */
    public final class b implements ActionMode.Callback {
        public b() {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            ZSelectFile.this.onOptionsItemSelected(menuItem);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            ZSelectFile zSelectFile = ZSelectFile.this;
            ActionBar actionBar = zSelectFile.getActionBar();
            if (actionBar != null) {
                actionBar.setCustomView((View) null);
            }
            actionMode.setCustomView(zSelectFile.f1332k);
            MenuInflater menuInflater = zSelectFile.getMenuInflater();
            menuInflater.inflate(R.menu.toolbar_default, menu);
            menuInflater.inflate(R.menu.menu_main, menu);
            y0.e.n(menu, new int[]{R.id.bArchiveComment, R.id.bMenuTool, R.id.bMultiSelect, R.id.bSettings, R.id.bAbout}, false);
            if (u0.b.g(zSelectFile)) {
                menu.findItem(R.id.bSearch).setVisible(true);
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            ZSelectFile zSelectFile = ZSelectFile.this;
            zSelectFile.setResult(0, null);
            zSelectFile.i();
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            y0.e.k(menu);
            return true;
        }
    }

    public static void u(ZSelectFile zSelectFile, String str, String[] strArr, boolean z2) {
        ru.zdevs.zarchiver.b bVar = zSelectFile.f1327f;
        synchronized (bVar.f1498a) {
            bVar.f1512o = str;
            bVar.f1513p = strArr;
            bVar.f1511n = 0;
            bVar.f1515r = new i(0);
            bVar.f1503f |= 1;
        }
        zSelectFile.f1331j.k(zSelectFile.f1327f, zSelectFile.f1328g, 0, 0);
        if (!z2) {
            v0.a aVar = zSelectFile.f4c;
            aVar.f(13, 0, 0);
            new r0(zSelectFile.f1327f, str, strArr).g(zSelectFile, aVar);
        }
    }

    public final void A(boolean z2, boolean z3) {
        this.f4c.f(13, 0, 0);
        ru.zdevs.zarchiver.b bVar = this.f1327f;
        synchronized (bVar.f1498a) {
            if (!z2) {
                bVar.f1512o = null;
                bVar.f1513p = null;
                bVar.f1511n = 0;
                bVar.f1515r = null;
            }
            bVar.f1503f &= -2;
        }
        ExSearchView exSearchView = this.f1333l;
        if (exSearchView != null) {
            exSearchView.b();
        }
        if (z3) {
            this.f1331j.k(this.f1327f, this.f1328g, 0, 0);
        }
    }

    public final void B(boolean z2) {
        String str;
        String str2;
        long j2 = this.f1327f.f1507j;
        boolean z3 = true;
        if (j2 != -2 && z2) {
            if (j2 == -1) {
                str = getString(R.string.FINFO_SIZE) + " ---";
            } else {
                str = u0.h.b(j2, 1, getString(R.string.FINFO_SIZE));
            }
        } else {
            str = getString(R.string.FINFO_SIZE) + " ...";
        }
        String str3 = str;
        v0.a aVar = this.f4c;
        if (z2 && this.f1327f.f1509l == -1) {
            aVar.f(4, 0, 0);
            new d0(this.f1327f.f1500c, 0).g(this, aVar);
        }
        Object obj = null;
        if (z2 && this.f1327f.f1509l != -1) {
            str2 = getString(R.string.FINFO_FREE_SPACE) + " " + u0.h.b(this.f1327f.f1508k, 1, null) + "/\n" + u0.h.b(this.f1327f.f1509l, 1, null);
        } else {
            str2 = getString(R.string.FINFO_FREE_SPACE) + " ...";
        }
        String str4 = getString(R.string.FINFO_TYPE) + ' ' + getString(R.string.FINFO_TYPE_FOLDER);
        o(str4, str2, getString(R.string.FINFO_TYPE_FOLDER) + ": " + this.f1327f.f1500c.e(), str3, 0L, 0L);
        if (!z2) {
            return;
        }
        FilePanelView filePanelView = this.f1331j;
        if (filePanelView.f1599d == null) {
            z3 = false;
        }
        if (z3) {
            ru.zdevs.zarchiver.b bVar = this.f1327f;
            if (bVar.f1507j != -2) {
                obj = bVar.f1498a;
            }
            filePanelView.setTag(obj);
        } else if (this.f1327f.f1507j == -2) {
            aVar.f(3, 0, 0);
            new g0(this.f1327f.f1500c, 0).g(this, aVar);
        }
    }

    @Override // p0.g.c
    public final void b(int i2) {
        g gVar;
        h listAdapter;
        if (i2 == 0 && (gVar = this.f1328g) != null && gVar.f1203g && (listAdapter = this.f1331j.getListAdapter()) != null) {
            listAdapter.n(this.f1331j.getListPosition(), this.f1331j.getListMaxVisibleItemCount());
        }
    }

    @Override // c0.h.a
    public final void c(int i2, int i3, boolean z2) {
        int i4;
        FloatingActionMenu floatingActionMenu = this.f1334m;
        if (floatingActionMenu != null) {
            if (i3 == 1 || i3 == 0) {
                if (i3 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                floatingActionMenu.setVisibility(i4);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean h2;
        String str;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            if (this.f1327f.i()) {
                h2 = false;
            } else {
                h2 = this.f1327f.h();
            }
            if (h2) {
                setResult(0, null);
                i();
            } else {
                if (!this.f1327f.i()) {
                    g0.h hVar = this.f1327f.f1500c;
                    str = hVar.e();
                    hVar.c();
                } else {
                    str = null;
                }
                y(str, null, false);
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // ru.zdevs.zarchiver.ui.FilePanelView.f
    public final void f() {
        if (this.f1331j.getTag() != null) {
            return;
        }
        g0.h hVar = this.f1327f.f1500c;
        this.f1331j.setTag(hVar);
        TextView textView = (TextView) findViewById(R.id.tvFolderSize);
        if (textView == null) {
            return;
        }
        textView.setText(getString(R.string.FINFO_SIZE) + " ...");
        v0.a aVar = this.f4c;
        aVar.f(3, 0, 0);
        new g0(hVar, 0).g(this, aVar);
    }

    @Override // v0.a.c
    public final void g(a.b bVar) {
        String str;
        int a2 = bVar.a();
        if (a2 != 4) {
            if (a2 != 13) {
                try {
                    if (a2 != 6) {
                        if (a2 != 7) {
                            if (a2 != 8) {
                                if (a2 != 17) {
                                    if (a2 == 18) {
                                        t tVar = (t) bVar;
                                        h b2 = this.f1331j.b(tVar.f2263a);
                                        if (b2 != null && b2.c() == R.layout.item_file_search) {
                                            b2.f328h.a(tVar.f2264b);
                                            b2.notifyDataSetChanged();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                int i2 = ((u) bVar).f2272b;
                                if (i2 == 100) {
                                    t();
                                    return;
                                } else {
                                    s((i2 * 10000) / 100);
                                    return;
                                }
                            }
                            n nVar = (n) bVar;
                            View view = this.f1331j.f1600e;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            if (nVar.f2225h != null) {
                                if (this.f1327f.i()) {
                                    A(false, false);
                                }
                                synchronized (this.f1327f.f1498a) {
                                    this.f1327f.f1514q = nVar.f2225h;
                                }
                                if (b.d.L(nVar.f2220c, 768)) {
                                    new c0(nVar.f2219b, nVar.f2225h, nVar.f2220c, this.f1327f.f1499b).g(this, this.f4c);
                                }
                                this.f1327f.l(nVar.f2219b, nVar.f2227j, nVar.f2223f);
                                this.f1331j.k(this.f1327f, this.f1328g, nVar.f2221d, nVar.f2220c);
                                B(true);
                                return;
                            }
                            return;
                        }
                        o oVar = (o) bVar;
                        this.f1327f.f1507j = oVar.f2234b;
                        TextView textView = (TextView) findViewById(R.id.tvFolderSize);
                        if (textView != null) {
                            long j2 = oVar.f2234b;
                            if (j2 != -1) {
                                str = u0.h.b(j2, 1, getString(R.string.FINFO_SIZE));
                            } else {
                                str = getString(R.string.FINFO_SIZE) + " ---";
                            }
                            textView.setText(str);
                            return;
                        }
                        return;
                    }
                    m mVar = (m) bVar;
                    ru.zdevs.zarchiver.b bVar2 = this.f1327f;
                    e.a aVar = mVar.f2216b;
                    bVar2.f1508k = aVar.f900a;
                    bVar2.f1509l = aVar.f901b;
                    String str2 = getString(R.string.FINFO_FREE_SPACE) + " " + u0.h.b(mVar.f2216b.f900a, 1, null) + "/\n" + u0.h.b(mVar.f2216b.f901b, 1, null);
                    e.a aVar2 = mVar.f2216b;
                    long j3 = aVar2.f901b;
                    p(str2, j3 - aVar2.f900a, j3);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            ListView listView = (ListView) findViewById(R.id.lvFavorite);
            if (listView != null) {
                listView.setAdapter((ListAdapter) new b0.d(this, true, false));
                return;
            }
            return;
        }
        x xVar = (x) bVar;
        String str3 = xVar.f2286a;
        if (str3 != null) {
            ZApp.j(str3);
        } else {
            ZApp.i(xVar.f2287b);
        }
    }

    @Override // ru.zdevs.zarchiver.ui.FilePanelView.g
    public final void h(int i2) {
        g gVar = this.f1328g;
        if (gVar != null) {
            gVar.c(0);
        }
        if (!this.f1327f.i()) {
            y(null, null, true);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int k2 = k(configuration);
        if (k2 == this.f1330i) {
            return;
        }
        this.f1330i = k2;
        v0.a aVar = this.f4c;
        aVar.d(this);
        int c2 = this.f1331j.c(0);
        h b2 = this.f1331j.b(0);
        y0.e.d(this);
        w(this.f1330i);
        x();
        invalidateOptionsMenu();
        a0.c.r(this.f1332k, this.f1327f.f1500c.f923c);
        B(true);
        this.f1331j.h(0, b2, false, false);
        if (c2 > 0) {
            this.f1331j.j(0, c2);
        }
        this.f1331j.setMessage(this.f1327f.e());
        aVar.a(this, this);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z2;
        int i2;
        s0.b.m(this, false, null);
        Configuration configuration = getResources().getConfiguration();
        y0.e.f(this);
        boolean z3 = true;
        if (configuration.orientation == 1 && !u0.b.b(configuration)) {
            z2 = true;
        } else {
            z2 = false;
        }
        y0.e.m(this, z2);
        y0.e.i(this, s0.b.f1884e);
        super.onCreate(bundle);
        int k2 = k(getResources().getConfiguration());
        this.f1330i = k2;
        w(k2);
        ru.zdevs.zarchiver.b bVar = new ru.zdevs.zarchiver.b(0);
        this.f1327f = bVar;
        int i3 = s0.b.f1889j;
        int i4 = i3 & 3840;
        if (i4 != 512) {
            if (i4 != 768) {
                i2 = R.layout.item_file_detail;
            } else {
                i2 = R.layout.item_file_grid;
            }
        } else {
            i2 = R.layout.item_file_compact;
        }
        bVar.f1504g = i2;
        bVar.f1505h = i3 & 248;
        bVar.f1506i = s0.b.g(4);
        u0.h.d(this);
        int d2 = s0.b.d();
        if (this.f1327f.f1504g != R.layout.item_file_grid) {
            z3 = false;
        }
        y0.b.f(this, d2, z3);
        Intent intent = getIntent();
        if (intent != null && intent.getAction() != null && (intent.getAction().equals("android.intent.action.GET_CONTENT") || intent.getAction().equals("android.intent.action.OPEN_DOCUMENT"))) {
            this.f1329h = intent.getBooleanExtra("android.intent.extra.ALLOW_MULTIPLE", false);
            x();
            y(null, null, false);
            startActionMode(new b());
            y0.e.e(this, y0.c.f(this, R.attr.menuIconCancel), 17039360);
            return;
        }
        setResult(0, null);
        i();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        g0.h hVar;
        f fVar;
        synchronized (this.f1327f.f1498a) {
            if (this.f1327f.i()) {
                if (i2 >= 0 && i2 < this.f1327f.f1515r.size()) {
                    f fVar2 = this.f1327f.f1515r.get(i2);
                    hVar = fVar2.f320k;
                    fVar = fVar2;
                } else {
                    return;
                }
            } else if (i2 >= 0 && i2 < this.f1327f.f1514q.size()) {
                c0.d dVar = this.f1327f.f1514q.get(i2);
                hVar = new g0.h(this.f1327f.f1500c);
                fVar = dVar;
            } else {
                return;
            }
            boolean z2 = true;
            if (fVar.f()) {
                if (fVar.g()) {
                    String str = fVar.f308b;
                    if (hVar.c()) {
                        hVar.f924d = str;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        return;
                    }
                } else {
                    String str2 = fVar.f307a;
                    String str3 = fVar.f308b;
                    hVar.a(str2);
                    hVar.f924d = str3;
                }
                y(null, hVar, false);
                return;
            }
            z(new int[]{i2});
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 == 82) {
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        String str;
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            if (!this.f1327f.i()) {
                g0.h hVar = this.f1327f.f1500c;
                str = hVar.e();
                hVar.c();
            } else {
                str = null;
            }
            y(str, null, false);
            return true;
        } else if (itemId == R.id.bMenuViewMode) {
            ru.zdevs.zarchiver.b bVar = this.f1327f;
            e1.a aVar = new e1.a(this, bVar.f1504g, bVar.f1506i, bVar.f1505h);
            aVar.a(getWindow(), findViewById(R.id.bMenuViewMode));
            aVar.f565g = new a();
            return true;
        } else if (itemId == R.id.bSettings) {
            g1.h.d(this, new Intent(this, SettingsDlg.class));
            return true;
        } else if (itemId == R.id.bAbout) {
            g1.h.d(this, new Intent(this, AboutDlg.class));
            return true;
        } else if (itemId == R.id.bExit) {
            setResult(0, null);
            i();
            return true;
        } else {
            return super.onOptionsItemSelected(menuItem);
        }
    }

    @Override // a0.c, android.app.Activity
    public final void onStart() {
        boolean z2;
        super.onStart();
        new v0(4, null).g(this, this.f4c);
        if ((s0.b.f1889j & 4128768) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (this.f1328g == null) {
                this.f1328g = new g(this);
            }
            this.f1328g.d(this, s0.b.f1890k);
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        g gVar = this.f1328g;
        if (gVar != null) {
            gVar.e(this.f1331j.getListMaxVisibleItemCount() * 2);
        }
        this.f4c.f(1000, 1, -1);
    }

    public final Uri v(int i2) {
        g0.h hVar;
        f fVar;
        synchronized (this.f1327f.f1498a) {
            if (this.f1327f.i()) {
                if (i2 < 0 || i2 >= this.f1327f.f1515r.size()) {
                    return null;
                }
                f fVar2 = this.f1327f.f1515r.get(i2);
                hVar = new g0.h(fVar2.f320k);
                fVar = fVar2;
            } else if (i2 < 0 || i2 >= this.f1327f.f1514q.size()) {
                return null;
            } else {
                c0.d dVar = this.f1327f.f1514q.get(i2);
                hVar = new g0.h(this.f1327f.f1500c);
                fVar = dVar;
            }
            String str = fVar.f307a;
            String str2 = fVar.f308b;
            hVar.a(str);
            hVar.f924d = str2;
            return u0.e.b(this, hVar, 0L, null);
        }
    }

    public final void w(int i2) {
        boolean z2;
        setContentView(i2);
        FilePanelView filePanelView = (FilePanelView) findViewById(R.id.fp);
        this.f1331j = filePanelView;
        filePanelView.setOnListRefreshListener(this);
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.ic_refresh);
        this.f1331j.setCircleView(imageView);
        if (i2 == R.layout.dlg_main_list_tv) {
            z2 = true;
        } else {
            z2 = false;
        }
        ActionBar actionBar = getActionBar();
        if (actionBar != null && !z2) {
            actionBar.setCustomView(R.layout.ctm_navigate);
            View customView = actionBar.getCustomView();
            this.f1332k = customView;
            ExSearchView exSearchView = (ExSearchView) customView.findViewById(R.id.svSearch);
            this.f1333l = exSearchView;
            if (exSearchView != null) {
                exSearchView.getContext().setTheme(s0.b.c());
            }
        } else {
            this.f1332k = null;
            this.f1333l = null;
        }
        if (z2) {
            this.f1332k = findViewById(R.id.rlTitle);
            q(actionBar);
        }
        if (findViewById(R.id.tvStorage) == null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) LayoutInflater.from(this).inflate(R.layout.extend_info, (ViewGroup) this.f1331j, false);
            constraintLayout.setBackgroundColor(y0.c.c(this, 16842801));
            constraintLayout.setElevation(25.0f);
            this.f1331j.setExtendView(constraintLayout);
            this.f1331j.setOnExtendShowListener(this);
        }
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.pbFree);
        if (progressBar != null) {
            y0.e.l(this, progressBar, -3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x() {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZSelectFile.x():void");
    }

    public final void y(String str, g0.h hVar, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        Point point;
        boolean z4;
        v0.a aVar = this.f4c;
        aVar.f(10, 1, 0);
        if (this.f1327f.i()) {
            A(true, false);
        }
        if (hVar != null) {
            this.f1327f.l(hVar, (byte) 0, 0);
        }
        a0.c.r(this.f1332k, this.f1327f.f1500c.f923c);
        if (this.f1331j.f1599d != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            B(false);
        }
        if (z2) {
            i2 = this.f1331j.getListPosition();
        } else {
            i2 = -1;
        }
        int i4 = i2;
        if (this.f1327f.f1506i) {
            i3 = 32;
        } else {
            i3 = 0;
        }
        if (str != null) {
            point = this.f1331j.getListSize();
        } else {
            point = null;
        }
        ru.zdevs.zarchiver.b bVar = this.f1327f;
        g0.h hVar2 = bVar.f1500c;
        if (hVar == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        new h0(bVar, hVar2, z4, str, i4, i3, point, null).g(null, aVar);
    }

    public final void z(int[] iArr) {
        boolean z2;
        Intent intent = new Intent();
        if (iArr.length == 1) {
            Uri v2 = v(iArr[0]);
            if (v2 == null) {
                return;
            }
            z2 = !"file".equals(v2.getScheme());
            intent.setData(v2);
            intent.setClipData(ClipData.newRawUri(null, v2));
        } else if (iArr.length > 1) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(iArr.length);
            boolean z3 = false;
            for (int i2 : iArr) {
                Uri v3 = v(i2);
                if (v3 != null) {
                    arrayList.add(v3);
                    if (!"file".equals(v3.getScheme())) {
                        z3 = true;
                    }
                }
            }
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
            ClipData clipData = new ClipData(null, new String[]{"*/*"}, new ClipData.Item((Uri) arrayList.get(0)));
            int size = arrayList.size();
            for (int i3 = 1; i3 < size; i3++) {
                clipData.addItem(new ClipData.Item((Uri) arrayList.get(i3)));
            }
            intent.setClipData(clipData);
            z2 = z3;
        } else {
            return;
        }
        if (z2) {
            intent.addFlags(3);
            intent.addFlags(64);
        } else if (Build.VERSION.SDK_INT >= 24) {
            u0.e.f();
        }
        setResult(-1, intent);
        i();
    }
}
