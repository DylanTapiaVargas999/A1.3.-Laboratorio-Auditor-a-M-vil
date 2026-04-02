package ru.zdevs.zarchiver;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import f0.i;
import f0.o;
import f0.w;
import g.d;
import g0.f;
import g0.h;
import v0.a;
/* loaded from: classes.dex */
public class ZImageViewer extends Activity implements a.c, View.OnClickListener, d.g {

    /* renamed from: a  reason: collision with root package name */
    public ru.zdevs.zarchiver.ui.layout.b f1311a;

    /* renamed from: b  reason: collision with root package name */
    public e f1312b;

    /* renamed from: c  reason: collision with root package name */
    public final v0.a f1313c = new v0.a();

    /* renamed from: d  reason: collision with root package name */
    public int f1314d;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ZImageViewer zImageViewer = ZImageViewer.this;
            if (zImageViewer.getActionBar().isShowing()) {
                zImageViewer.a(false);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements i.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f1316a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f1317b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f1318c;

        public b(h hVar, String str, int i2) {
            this.f1316a = hVar;
            this.f1317b = str;
            this.f1318c = i2;
        }

        @Override // f0.i.c
        public final boolean b(i iVar) {
            int i2 = this.f1318c;
            ZImageViewer zImageViewer = ZImageViewer.this;
            try {
                if (f.u(new h(this.f1317b, this.f1316a)).c()) {
                    zImageViewer.f1312b.f1323b.remove(i2);
                    zImageViewer.f1311a.setAdapter(zImageViewer.f1312b);
                    ru.zdevs.zarchiver.ui.layout.b bVar = zImageViewer.f1311a;
                    if (i2 != 0) {
                        i2--;
                    }
                    bVar.setCurrentItem(i2);
                    return true;
                }
                ZApp.i(R.string.MES_END_WITH_ERROR);
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final Intent f1320e;

        public c(Intent intent) {
            this.f1320e = intent;
        }

        /* JADX WARN: Removed duplicated region for block: B:124:0x0230  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x0233  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x012c  */
        @Override // v0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final v0.a.b f() {
            /*
                Method dump skipped, instructions count: 608
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZImageViewer.c.f():v0.a$b");
        }
    }

    /* loaded from: classes.dex */
    public static class d implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final g0.c f1321a;

        public d(g0.c cVar) {
            this.f1321a = cVar;
        }

        @Override // v0.a.b
        public final int a() {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public class e extends f.a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f1322a;

        /* renamed from: b  reason: collision with root package name */
        public final g0.c f1323b;

        /* renamed from: c  reason: collision with root package name */
        public int f1324c = -1;

        public e(Context context, g0.c cVar) {
            this.f1322a = context;
            this.f1323b = cVar;
        }

        @Override // f.a
        public final void a(ViewGroup viewGroup, FrameLayout frameLayout) {
            View childAt = frameLayout.getChildAt(0);
            if (childAt instanceof g.d) {
                g.d dVar = (g.d) childAt;
                dVar.t(true);
                dVar.f820i0 = null;
                dVar.f822j0 = null;
            }
            viewGroup.removeView(frameLayout);
        }

        @Override // f.a
        public final int b() {
            return this.f1323b.getCount();
        }

        public final String d() {
            int i2 = this.f1324c;
            if (i2 >= 0) {
                g0.c cVar = this.f1323b;
                if (i2 < cVar.getCount()) {
                    return cVar.getName(this.f1324c);
                }
                return "";
            }
            return "";
        }

        public final g.a e(int i2) {
            boolean z2;
            g0.c cVar = this.f1323b;
            g.a d2 = cVar.d(i2);
            String lowerCase = cVar.getName(i2).toLowerCase();
            boolean z3 = true;
            if (!lowerCase.endsWith(".gif") && !lowerCase.endsWith(".ico")) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                long j2 = d2.f794e;
                if (j2 != 0 && j2 <= 20480) {
                    z3 = false;
                }
                z2 = z3;
            }
            d2.f795f = z2;
            return d2;
        }
    }

    public final void a(boolean z2) {
        View decorView = getWindow().getDecorView();
        if (!z2 && getActionBar().isShowing()) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | this.f1314d);
            getActionBar().hide();
            return;
        }
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~this.f1314d));
        getActionBar().show();
    }

    public final void b(g.d dVar, Exception exc) {
        FrameLayout frameLayout = (FrameLayout) dVar.getTag();
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            TextView textView = new TextView(frameLayout.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            textView.setLayoutParams(layoutParams);
            textView.setText(exc.getMessage());
            frameLayout.addView(textView);
            return;
        }
        ZApp.j("Failed to load image: " + exc.getMessage());
    }

    @Override // android.app.Activity
    public final void finish() {
        this.f1311a.setAdapter(null);
        super.finish();
    }

    @Override // v0.a.c
    public final void g(a.b bVar) {
        int i2;
        d dVar = (d) bVar;
        g0.c cVar = dVar.f1321a;
        if (cVar == null) {
            ZApp.i(R.string.ERROR_UNSUPORTED_METOD);
            finish();
            return;
        }
        this.f1312b = new e(this, cVar);
        ru.zdevs.zarchiver.ui.layout.b bVar2 = this.f1311a;
        g0.c cVar2 = dVar.f1321a;
        if (cVar2.c()) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        bVar2.setOffscreenPageLimit(i2);
        this.f1311a.setAdapter(this.f1312b);
        this.f1311a.setCurrentItem(cVar2.a());
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        return super.getMenuInflater();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a(false);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        s0.b.m(this, false, null);
        boolean k2 = s0.b.k(1536);
        Window window = getWindow();
        if (!k2) {
            window.requestFeature(9);
            window.getDecorView().setSystemUiVisibility(1792);
        }
        int i2 = Build.VERSION.SDK_INT;
        this.f1314d = 2054;
        window.addFlags(134217728);
        if (i2 >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = 1;
        }
        y0.e.f(this);
        y0.e.i(this, s0.b.f1884e);
        y0.e.i(ZApp.f1281c, s0.b.f1884e);
        if (k2) {
            y0.e.m(this, false);
        } else {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
            window.setStatusBarColor(1073741824);
        }
        super.onCreate(bundle);
        ru.zdevs.zarchiver.ui.layout.b bVar = new ru.zdevs.zarchiver.ui.layout.b(this);
        this.f1311a = bVar;
        bVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.f1311a);
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            if (!k2) {
                actionBar.setBackgroundDrawable(new ColorDrawable(1073741824));
            }
            if (!y0.e.c(this)) {
                actionBar.setDisplayHomeAsUpEnabled(true);
            }
        }
        new c(getIntent()).g(this, this.f1313c);
        try {
            ZApp.f().postDelayed(new a(), 2000L);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_imageviewer, menu);
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 == 66 || i2 == 20 || i2 == 19) {
            a(true);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuOpened(int i2, Menu menu) {
        e eVar;
        boolean z2;
        if (i2 == 8) {
            y0.e.k(menu);
            if (menu != null && (eVar = this.f1312b) != null && eVar.b() > 0) {
                e eVar2 = this.f1312b;
                g0.c cVar = eVar2.f1323b;
                String d2 = eVar2.d();
                h e2 = cVar.e();
                MenuItem findItem = menu.findItem(R.id.bInfo);
                boolean z3 = false;
                if (e2 != null && !d2.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                findItem.setVisible(z2);
                MenuItem findItem2 = menu.findItem(R.id.bDelete);
                if (cVar.c() && e2 != null && !d2.isEmpty() && !m0.d.k(e2.f923c)) {
                    z3 = true;
                }
                findItem2.setVisible(z3);
                menu.findItem(R.id.bShare).setVisible(true);
            }
        }
        return super.onMenuOpened(i2, menu);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        String str;
        int itemId = menuItem.getItemId();
        if (itemId != 16908332 && itemId != R.id.bExit) {
            Uri uri = null;
            if (itemId == R.id.bShare) {
                e eVar = this.f1312b;
                if (eVar != null) {
                    str = eVar.d();
                    e eVar2 = this.f1312b;
                    int i2 = eVar2.f1324c;
                    if (i2 >= 0) {
                        g0.c cVar = eVar2.f1323b;
                        if (i2 < cVar.getCount()) {
                            uri = cVar.b(this, eVar2.f1324c);
                        }
                    }
                } else {
                    str = "";
                }
                u0.e.e(this, uri, str);
                return true;
            } else if (itemId == R.id.bInfo) {
                h e2 = this.f1312b.f1323b.e();
                String d2 = this.f1312b.d();
                if (e2 == null || d2.isEmpty()) {
                    return false;
                }
                new o((ru.zdevs.zarchiver.d) null, (Context) this, e2, d2, false).u();
                return true;
            } else {
                if (itemId == R.id.bDelete) {
                    e eVar3 = this.f1312b;
                    if (eVar3 == null) {
                        return true;
                    }
                    int i3 = eVar3.f1324c;
                    h e3 = eVar3.f1323b.e();
                    String d3 = this.f1312b.d();
                    if (e3 != null && !d3.isEmpty()) {
                        w wVar = new w(1, this, getString(R.string.MES_QUESTION_REMOVE).replace("%1", this.f1312b.d()), null);
                        wVar.f669b = new b(e3, d3, i3);
                        wVar.r();
                        return true;
                    }
                }
                return false;
            }
        }
        finish();
        return true;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f1313c.d(this);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f1313c.a(this, this);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        ZApp.b(this);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f1313c.f(1000, 1, -1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (!z2) {
            getActionBar().show();
        }
    }
}
