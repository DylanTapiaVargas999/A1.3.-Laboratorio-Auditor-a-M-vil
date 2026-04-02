package ru.zdevs.zarchiver;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.SearchView;
import android.widget.TextView;
import f0.i;
import f0.v;
import f0.w;
import f0.y;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import m0.d;
import ru.zdevs.zarchiver.io.SAF;
import ru.zdevs.zarchiver.ui.editor.EditableView;
import v0.a;
import w0.c;
import z.d1;
/* loaded from: classes.dex */
public class ZTextEditor extends Activity implements a.c, EditableView.e {

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f1337h = {R.id.bFontSerif, R.id.bFontSansSerif, R.id.bFontMono, R.id.bFontLight, R.id.bFontCondensed};

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f1338i = {12, 14, 16, 18, 20, 24, 28};

    /* renamed from: j  reason: collision with root package name */
    public static final int[] f1339j = {R.id.bFontSize12, R.id.bFontSize14, R.id.bFontSize16, R.id.bFontSize18, R.id.bFontSize20, R.id.bFontSize24, R.id.bFontSize28};

    /* renamed from: k  reason: collision with root package name */
    public static final String[] f1340k = {"BIG5", "EUC-JP", "EUC-KR", "EUC-TW", "GB18030", "IBM855", "IBM866", "ISO-2022-JP", "ISO-2022-CN", "ISO-2022-KR", "ISO-8859-5", "ISO-8859-7", "ISO-8859-8", "KOI8-R", "MACCYRILLIC", "SHIFT_JIS", "TIS620", "US-ASCII", "UTF-8", "UTF-16BE", "UTF-16LE", "UTF-32BE", "UTF-32LE", "WINDOWS-1250", "WINDOWS-1251", "WINDOWS-1252", "WINDOWS-1253", "WINDOWS-1254", "WINDOWS-1255", "WINDOWS-1256", "WINDOWS-1257", "WINDOWS-1258"};

    /* renamed from: l  reason: collision with root package name */
    public static final String[] f1341l = {"Bash", "C / CPP", "C#", "Config", "CSS", "Go", "Java", "JavaScript", "PHP", "Python", "Ruby", "Rust", "XML"};

    /* renamed from: m  reason: collision with root package name */
    public static final int[] f1342m = {10, 1, 4, 12, 13, 5, 2, 6, 7, 8, 9, 3, 11};

    /* renamed from: a  reason: collision with root package name */
    public EditableView f1343a;

    /* renamed from: b  reason: collision with root package name */
    public y f1344b;

    /* renamed from: c  reason: collision with root package name */
    public SearchView f1345c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1346d;

    /* renamed from: e  reason: collision with root package name */
    public String f1347e;

    /* renamed from: f  reason: collision with root package name */
    public p f1348f;

    /* renamed from: g  reason: collision with root package name */
    public final v0.a f1349g = new v0.a();

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ p f1350a;

        public a(p pVar) {
            this.f1350a = pVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ZTextEditor zTextEditor = ZTextEditor.this;
            zTextEditor.f1348f = this.f1350a;
            zTextEditor.f1343a.k();
            ZTextEditor.b(zTextEditor);
        }
    }

    /* loaded from: classes.dex */
    public class b implements SearchView.OnCloseListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ActionBar f1352a;

        public b(ActionBar actionBar) {
            this.f1352a = actionBar;
        }

        @Override // android.widget.SearchView.OnCloseListener
        public final boolean onClose() {
            ZTextEditor zTextEditor = ZTextEditor.this;
            zTextEditor.f1345c = null;
            ActionBar actionBar = this.f1352a;
            actionBar.setCustomView((View) null);
            actionBar.setDisplayShowCustomEnabled(false);
            zTextEditor.invalidateOptionsMenu();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class c implements SearchView.OnQueryTextListener {
        public c() {
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public final boolean onQueryTextChange(String str) {
            ZTextEditor.this.f1345c.setBackgroundColor(0);
            return false;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public final boolean onQueryTextSubmit(String str) {
            int[] iArr = ZTextEditor.f1337h;
            ZTextEditor.this.i();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class d implements i.b {
        public d() {
        }

        @Override // f0.i.b
        public final void a(f0.i iVar) {
            ZTextEditor.this.f1349g.f(2, 0, -1);
        }
    }

    /* loaded from: classes.dex */
    public class e implements i.c {
        public e() {
        }

        @Override // f0.i.c
        public final boolean b(f0.i iVar) {
            int[] iArr = ZTextEditor.f1337h;
            ZTextEditor.this.d(true);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class f implements i.b {
        public f() {
        }

        @Override // f0.i.b
        public final void a(f0.i iVar) {
            ZTextEditor.this.finish();
        }
    }

    /* loaded from: classes.dex */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int[] iArr = ZTextEditor.f1337h;
            ZTextEditor.this.c();
        }
    }

    /* loaded from: classes.dex */
    public class h implements View.OnClickListener {

        /* loaded from: classes.dex */
        public class a implements PopupMenu.OnMenuItemClickListener {
            public a() {
            }

            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return ZTextEditor.this.onOptionsItemSelected(menuItem);
            }
        }

        public h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ZTextEditor zTextEditor = ZTextEditor.this;
            PopupMenu popupMenu = new PopupMenu(zTextEditor, view);
            Menu menu = popupMenu.getMenu();
            zTextEditor.onCreateOptionsMenu(menu);
            menu.findItem(R.id.bSearch).setVisible(false);
            popupMenu.setOnMenuItemClickListener(new a());
            popupMenu.show();
        }
    }

    /* loaded from: classes.dex */
    public class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f1361a;

        public i(int i2) {
            this.f1361a = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ZTextEditor zTextEditor = ZTextEditor.this;
            zTextEditor.f1343a.setFont(this.f1361a);
            ZTextEditor.b(zTextEditor);
        }
    }

    /* loaded from: classes.dex */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ZTextEditor zTextEditor = ZTextEditor.this;
            zTextEditor.f1343a.setFontSize(s0.b.f1894o);
            ZTextEditor.b(zTextEditor);
        }
    }

    /* loaded from: classes.dex */
    public class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f1364a;

        public k(boolean z2) {
            this.f1364a = z2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ZTextEditor zTextEditor = ZTextEditor.this;
            zTextEditor.f1343a.setWordWrap(this.f1364a);
            ZTextEditor.b(zTextEditor);
        }
    }

    /* loaded from: classes.dex */
    public class l implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f1366a;

        public l(boolean z2) {
            this.f1366a = z2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ZTextEditor zTextEditor = ZTextEditor.this;
            zTextEditor.f1343a.setLineNumber(this.f1366a);
            ZTextEditor.b(zTextEditor);
        }
    }

    /* loaded from: classes.dex */
    public class m implements i.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v f1368a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f1369b;

        public m(v vVar, String str) {
            this.f1368a = vVar;
            this.f1369b = str;
        }

        @Override // f0.i.c
        public final boolean b(f0.i iVar) {
            String str;
            int i2 = this.f1368a.f757j;
            if (i2 < 0) {
                str = null;
            } else {
                str = ZTextEditor.f1340k[i2];
            }
            if (Objects.equals(this.f1369b, str)) {
                return false;
            }
            ZTextEditor zTextEditor = ZTextEditor.this;
            p pVar = zTextEditor.f1348f;
            if (pVar != null) {
                zTextEditor.f(true);
                new q(pVar.f1378c, zTextEditor.f1348f.f1379d, str, zTextEditor.f1343a.getEditable()).g(zTextEditor, zTextEditor.f1349g);
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class n implements i.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v f1371a;

        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f1373a;

            public a(int i2) {
                this.f1373a = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n nVar = n.this;
                ZTextEditor.this.f1343a.setSyntax(this.f1373a);
                ZTextEditor.b(ZTextEditor.this);
            }
        }

        public n(v vVar) {
            this.f1371a = vVar;
        }

        @Override // f0.i.c
        public final boolean b(f0.i iVar) {
            int i2 = this.f1371a.f757j;
            if (i2 < 0) {
                ZApp.i(R.string.FREE_LIMIT_HELP);
                return true;
            }
            int[] iArr = ZTextEditor.f1337h;
            ZTextEditor.this.f(true);
            v0.c.h(new a(i2));
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class o implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final String f1375a;

        public o(String str) {
            this.f1375a = str;
        }

        @Override // v0.a.b
        public final int a() {
            return 2;
        }
    }

    /* loaded from: classes.dex */
    public static class q extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final Uri f1380e;

        /* renamed from: f  reason: collision with root package name */
        public final String f1381f;

        /* renamed from: g  reason: collision with root package name */
        public final String f1382g;

        /* renamed from: h  reason: collision with root package name */
        public final ru.zdevs.zarchiver.ui.editor.b f1383h;

        public q(Uri uri, String str, String str2, ru.zdevs.zarchiver.ui.editor.b bVar) {
            this.f1380e = uri;
            this.f1381f = str;
            this.f1382g = str2;
            this.f1383h = bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
            r4 = r4.f1544a;
         */
        @Override // v0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final v0.a.b f() {
            /*
                r11 = this;
                ru.zdevs.zarchiver.ui.editor.b r0 = r11.f1383h
                android.net.Uri r1 = r11.f1380e
                java.lang.String r2 = "Failed to load file: "
                r3 = 0
                java.lang.String r4 = "file"
                java.lang.String r5 = r1.getScheme()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                java.lang.String r5 = "File size is too large (> 10MB)"
                r6 = 10485760(0xa00000, double:5.180654E-317)
                if (r4 == 0) goto L56
                java.lang.String r4 = r1.getPath()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                java.io.File r8 = new java.io.File     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                r8.<init>(r4)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                long r9 = r8.length()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                int r6 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
                if (r6 > 0) goto L4c
                java.lang.String r5 = r8.getName()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                boolean r6 = r8.canRead()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                if (r6 != 0) goto L45
                boolean r4 = s0.b.i(r4)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                if (r4 != 0) goto L3a
                goto L45
            L3a:
                int r4 = s0.b.f1892m     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                java.lang.String r6 = r8.getAbsolutePath()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                m0.e r3 = m0.e.a(r4, r6)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                goto L79
            L45:
                java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                r4.<init>(r8)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                r3 = r4
                goto L79
            L4c:
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                r0.<init>(r5)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                throw r0     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            L52:
                r0 = move-exception
                goto Lb9
            L54:
                r0 = move-exception
                goto La0
            L56:
                ru.zdevs.zarchiver.io.SAF$a r4 = ru.zdevs.zarchiver.io.SAF.f(r1)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                if (r4 == 0) goto L69
                long r8 = r4.f1547d     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r6 > 0) goto L63
                goto L69
            L63:
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                r0.<init>(r5)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                throw r0     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            L69:
                if (r4 == 0) goto L6e
                java.lang.String r4 = r4.f1544a     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                goto L70
            L6e:
                java.lang.String r4 = ""
            L70:
                r5 = r4
                android.content.ContentResolver r4 = ru.zdevs.zarchiver.ZApp.a()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                java.io.InputStream r3 = r4.openInputStream(r1)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            L79:
                r0.clear()     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                int r4 = s0.b.f1893n     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                r6 = 64
                r4 = r4 & r6
                if (r4 != r6) goto L85
                r4 = 1
                goto L86
            L85:
                r4 = 0
            L86:
                java.lang.String r6 = r11.f1381f
                if (r4 == 0) goto L91
                int r4 = c1.b.b(r5, r6)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                r0.p(r4)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
            L91:
                java.lang.String r4 = r11.f1382g     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                m0.d$a r0 = m0.d.l(r3, r0, r4, r11)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                ru.zdevs.zarchiver.ZTextEditor$p r4 = new ru.zdevs.zarchiver.ZTextEditor$p     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                r4.<init>(r5, r0, r1, r6)     // Catch: java.lang.Throwable -> L52 java.lang.Exception -> L54
                m0.d.d(r3)
                return r4
            La0:
                ru.zdevs.zarchiver.ZTextEditor$o r1 = new ru.zdevs.zarchiver.ZTextEditor$o     // Catch: java.lang.Throwable -> L52
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52
                r4.<init>(r2)     // Catch: java.lang.Throwable -> L52
                java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L52
                r4.append(r0)     // Catch: java.lang.Throwable -> L52
                java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L52
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L52
                m0.d.d(r3)
                return r1
            Lb9:
                m0.d.d(r3)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZTextEditor.q.f():v0.a$b");
        }

        @Override // v0.c
        public final int j() {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public static class r implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f1384a;

        public r(boolean z2) {
            this.f1384a = z2;
        }

        @Override // v0.a.b
        public final int a() {
            return 3;
        }
    }

    /* loaded from: classes.dex */
    public static class s extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final WeakReference<Context> f1385e;

        /* renamed from: f  reason: collision with root package name */
        public final Uri f1386f;

        /* renamed from: g  reason: collision with root package name */
        public final d.a f1387g;

        /* renamed from: h  reason: collision with root package name */
        public final CharSequence f1388h;

        /* renamed from: i  reason: collision with root package name */
        public final boolean f1389i;

        /* renamed from: j  reason: collision with root package name */
        public long f1390j = 0;

        public s(Context context, Uri uri, d.a aVar, ru.zdevs.zarchiver.ui.editor.b bVar, boolean z2) {
            this.f1385e = new WeakReference<>(context);
            this.f1386f = uri;
            this.f1387g = aVar;
            this.f1388h = bVar;
            this.f1389i = z2;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0057 A[Catch: all -> 0x0090, Exception -> 0x0092, Merged into TryCatch #0 {all -> 0x0090, Exception -> 0x0092, blocks: (B:3:0x0005, B:6:0x001d, B:21:0x0057, B:23:0x005f, B:24:0x0063, B:27:0x0077, B:29:0x0082, B:30:0x0085, B:8:0x0027, B:10:0x002f, B:13:0x0039, B:16:0x0045, B:19:0x0050, B:17:0x004a, B:36:0x0093), top: B:42:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0077 A[Catch: all -> 0x0090, Exception -> 0x0092, Merged into TryCatch #0 {all -> 0x0090, Exception -> 0x0092, blocks: (B:3:0x0005, B:6:0x001d, B:21:0x0057, B:23:0x005f, B:24:0x0063, B:27:0x0077, B:29:0x0082, B:30:0x0085, B:8:0x0027, B:10:0x002f, B:13:0x0039, B:16:0x0045, B:19:0x0050, B:17:0x004a, B:36:0x0093), top: B:42:0x0005 }, TRY_ENTER] */
        @Override // v0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final v0.a.b f() {
            /*
                r7 = this;
                android.net.Uri r0 = r7.f1386f
                java.lang.String r1 = "Failed to save file: "
                r2 = 0
                java.lang.String r3 = "ru.zdevs.zarchiver.external"
                java.lang.String r4 = r0.getAuthority()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                java.lang.String r4 = "file"
                java.lang.String r5 = r0.getScheme()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                java.lang.ref.WeakReference<android.content.Context> r5 = r7.f1385e
                if (r4 == 0) goto L27
                java.lang.String r0 = r0.getPath()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                java.io.OutputStream r0 = r7.m(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
            L25:
                r2 = r0
                goto L55
            L27:
                java.lang.Object r4 = r5.get()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                android.content.Context r4 = (android.content.Context) r4     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                if (r4 != 0) goto L37
                ru.zdevs.zarchiver.ZTextEditor$o r0 = new ru.zdevs.zarchiver.ZTextEditor$o     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                java.lang.String r3 = "Context is null"
                r0.<init>(r3)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                return r0
            L37:
                if (r3 != 0) goto L41
                android.content.ContentResolver r6 = ru.zdevs.zarchiver.ZApp.a()     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L90
                java.io.OutputStream r2 = r6.openOutputStream(r0)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L90
            L41:
                if (r2 != 0) goto L55
                if (r3 == 0) goto L4a
                java.lang.String r0 = r0.getPath()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                goto L4e
            L4a:
                java.lang.String r0 = u0.f.f(r4, r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
            L4e:
                if (r0 == 0) goto L55
                java.io.OutputStream r0 = r7.m(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                goto L25
            L55:
                if (r2 != 0) goto L77
                java.lang.Object r0 = r5.get()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                if (r0 != 0) goto L63
                ru.zdevs.zarchiver.ZApp r0 = ru.zdevs.zarchiver.ZApp.e()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
            L63:
                ru.zdevs.zarchiver.ZTextEditor$o r3 = new ru.zdevs.zarchiver.ZTextEditor$o     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                r4 = 2131493079(0x7f0c00d7, float:1.8609628E38)
                java.lang.String r0 = r0.getString(r4)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                r3.<init>(r0)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                m0.d.d(r2)
                return r3
            L77:
                java.lang.CharSequence r0 = r7.f1388h     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                m0.d$a r4 = r7.f1387g     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                long r5 = r7.f1390j     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                m0.d.n(r2, r0, r4, r5)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                if (r3 == 0) goto L85
                r2.close()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
            L85:
                ru.zdevs.zarchiver.ZTextEditor$r r0 = new ru.zdevs.zarchiver.ZTextEditor$r     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                boolean r3 = r7.f1389i     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                r0.<init>(r3)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L92
                m0.d.d(r2)
                return r0
            L90:
                r0 = move-exception
                goto Lac
            L92:
                r0 = move-exception
                ru.zdevs.zarchiver.ZTextEditor$o r3 = new ru.zdevs.zarchiver.ZTextEditor$o     // Catch: java.lang.Throwable -> L90
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L90
                r4.<init>(r1)     // Catch: java.lang.Throwable -> L90
                java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L90
                r4.append(r0)     // Catch: java.lang.Throwable -> L90
                java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L90
                r3.<init>(r0)     // Catch: java.lang.Throwable -> L90
                m0.d.d(r2)
                return r3
            Lac:
                m0.d.d(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZTextEditor.s.f():v0.a$b");
        }

        @Override // v0.c
        public final int j() {
            return 2;
        }

        public final OutputStream m(String str) {
            String localizedMessage;
            n0.d dVar = null;
            try {
                g0.f a2 = ZTextEditor.a(str);
                if (a2.d()) {
                    this.f1390j = a2.o();
                }
                OutputStream x2 = a2.x(-1L);
                localizedMessage = null;
                dVar = x2;
            } catch (Exception e2) {
                localizedMessage = e2.getLocalizedMessage();
            }
            if (dVar == null && s0.b.j()) {
                try {
                    dVar = n0.d.a(s0.b.f1892m, w0.c.j(str));
                } catch (Exception e3) {
                    localizedMessage = e3.getLocalizedMessage();
                }
            }
            if (dVar == null && localizedMessage != null) {
                throw new FileNotFoundException(localizedMessage);
            }
            return dVar;
        }
    }

    /* loaded from: classes.dex */
    public static class t implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final int f1391a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1392b;

        public t(int i2, int i3) {
            this.f1391a = i2;
            this.f1392b = i3;
        }

        @Override // v0.a.b
        public final int a() {
            return 4;
        }
    }

    /* loaded from: classes.dex */
    public static class u extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final CharSequence f1393e;

        /* renamed from: f  reason: collision with root package name */
        public final CharSequence f1394f;

        /* renamed from: g  reason: collision with root package name */
        public final int f1395g;

        public u(CharSequence charSequence, ru.zdevs.zarchiver.ui.editor.b bVar, int i2) {
            this.f1393e = charSequence;
            this.f1394f = bVar;
            this.f1395g = i2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
            if (r3 <= 0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
            return new ru.zdevs.zarchiver.ZTextEditor.t(-1, 0);
         */
        @Override // v0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final v0.a.b f() {
            /*
                r10 = this;
                java.lang.CharSequence r0 = r10.f1393e
                int r1 = r0.length()
                if (r1 != 0) goto La
                r0 = 0
                return r0
            La:
                java.lang.CharSequence r2 = r10.f1394f
                int r3 = r2.length()
                int r4 = r10.f1395g
                r9 = r4
                r4 = r3
                r3 = r9
            L15:
                r5 = r3
            L16:
                r6 = 0
                if (r5 >= r4) goto L3f
            L19:
                if (r6 >= r1) goto L3c
                int r7 = r5 + r6
                char r7 = r2.charAt(r7)
                char r7 = java.lang.Character.toLowerCase(r7)
                char r8 = r0.charAt(r6)
                char r8 = java.lang.Character.toLowerCase(r8)
                if (r7 != r8) goto L3c
                int r7 = r1 + (-1)
                if (r6 != r7) goto L39
                ru.zdevs.zarchiver.ZTextEditor$t r0 = new ru.zdevs.zarchiver.ZTextEditor$t
                r0.<init>(r5, r1)
                return r0
            L39:
                int r6 = r6 + 1
                goto L19
            L3c:
                int r5 = r5 + 1
                goto L16
            L3f:
                if (r3 <= 0) goto L44
                r4 = r3
                r3 = r6
                goto L15
            L44:
                ru.zdevs.zarchiver.ZTextEditor$t r0 = new ru.zdevs.zarchiver.ZTextEditor$t
                r1 = -1
                r0.<init>(r1, r6)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ZTextEditor.u.f():v0.a$b");
        }

        @Override // v0.c
        public final int j() {
            return 3;
        }
    }

    public static g0.f a(String str) {
        g0.h m2;
        String[] a2 = w0.f.a(str);
        if (a2 != null) {
            if (m0.h.b(a2)) {
                return g0.f.u(new g0.h(m0.h.a(str, a2[2])));
            }
            String i2 = SAF.i(a2[2]);
            c.a f2 = w0.c.f(a2[0]);
            if (f2 != null && f2.d(i2) && (m2 = SAF.m(f2.a(), i2, true, false)) != null) {
                return g0.f.u(m2);
            }
        }
        return g0.f.u(new g0.h(str));
    }

    public static void b(ZTextEditor zTextEditor) {
        zTextEditor.getClass();
        zTextEditor.runOnUiThread(new d1(zTextEditor));
    }

    public final void c() {
        if (this.f1346d) {
            w wVar = new w(6, this, getString(R.string.MES_QUESTION_SAVE), null);
            wVar.f669b = new e();
            wVar.f668a = new f();
            wVar.r();
            return;
        }
        finish();
    }

    public final void d(boolean z2) {
        p pVar = this.f1348f;
        if (pVar == null) {
            return;
        }
        Uri uri = pVar.f1378c;
        d.a aVar = pVar.f1377b;
        if (aVar == null) {
            return;
        }
        y yVar = new y(0, this, "", (ru.zdevs.zarchiver.d) null);
        this.f1344b = yVar;
        yVar.f668a = new d();
        yVar.r();
        new s(this, uri, aVar, this.f1343a.getEditable(), z2).g(this, this.f1349g);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SearchView searchView;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (searchView = this.f1345c) != null) {
            searchView.setIconified(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean e() {
        SearchView searchView = this.f1345c;
        if (searchView != null) {
            searchView.requestFocus();
            return true;
        }
        ActionBar actionBar = getActionBar();
        if (actionBar == null) {
            return false;
        }
        SearchView searchView2 = new SearchView(this);
        this.f1345c = searchView2;
        searchView2.setIconifiedByDefault(true);
        this.f1345c.setIconified(false);
        this.f1345c.setOnCloseListener(new b(actionBar));
        this.f1345c.setOnQueryTextListener(new c());
        actionBar.setCustomView(this.f1345c);
        actionBar.setDisplayShowCustomEnabled(true);
        invalidateOptionsMenu();
        return true;
    }

    public final void f(boolean z2) {
        int i2;
        View findViewById = findViewById(R.id.loadProgress);
        if (findViewById != null) {
            if (z2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            findViewById.setVisibility(i2);
        }
        this.f1343a.setWillNotDraw(z2);
        this.f1343a.setEnabled(!z2);
    }

    @Override // v0.a.c
    public final void g(a.b bVar) {
        int a2 = bVar.a();
        if (a2 == 1) {
            p pVar = (p) bVar;
            this.f1347e = pVar.f1376a;
            h(false);
            v0.c.h(new a(pVar));
        } else if (a2 == 2) {
            f(false);
            y yVar = this.f1344b;
            if (yVar != null) {
                yVar.d();
                this.f1344b = null;
            }
            ZApp.j(((o) bVar).f1375a);
            p pVar2 = this.f1348f;
            if (pVar2 == null || pVar2.f1377b == null) {
                finish();
            }
        } else if (a2 == 3) {
            r rVar = (r) bVar;
            y yVar2 = this.f1344b;
            if (yVar2 != null) {
                yVar2.d();
                this.f1344b = null;
            }
            ZApp.i(R.string.MES_FILE_SAVED);
            h(false);
            if (rVar.f1384a) {
                finish();
            }
        } else if (a2 == 4) {
            f(false);
            SearchView searchView = this.f1345c;
            if (searchView == null) {
                return;
            }
            t tVar = (t) bVar;
            int i2 = tVar.f1391a;
            if (i2 >= 0) {
                EditableView editableView = this.f1343a;
                editableView.requestFocus();
                editableView.r(i2, tVar.f1392b + i2, -1);
                return;
            }
            searchView.setBackgroundColor(822018048);
        }
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        return super.getMenuInflater();
    }

    public final void h(boolean z2) {
        this.f1346d = z2;
        String str = this.f1347e;
        if (str != null) {
            if (z2) {
                str = "* " + this.f1347e;
            }
            View findViewById = findViewById(R.id.nTitle);
            if (findViewById != null) {
                ((TextView) findViewById).setText(str);
                return;
            }
            ActionBar actionBar = getActionBar();
            if (actionBar != null) {
                actionBar.setTitle(str);
            }
        }
    }

    public final void i() {
        SearchView searchView = this.f1345c;
        if (searchView == null) {
            return;
        }
        CharSequence query = searchView.getQuery();
        if (query.length() == 0) {
            return;
        }
        ru.zdevs.zarchiver.ui.editor.b editable = this.f1343a.getEditable();
        int selectionEnd = this.f1343a.getSelectionEnd();
        if (selectionEnd == -1) {
            selectionEnd = 0;
        }
        f(true);
        new u(query, editable, selectionEnd).g(this, this.f1349g);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z2;
        boolean z3 = false;
        s0.b.m(this, false, null);
        y0.e.f(this);
        y0.e.i(this, s0.b.f1884e);
        y0.e.i(ZApp.f1281c, s0.b.f1884e);
        y0.e.m(this, false);
        super.onCreate(bundle);
        if (y0.e.c(this)) {
            ActionBar actionBar = getActionBar();
            if (actionBar != null) {
                actionBar.hide();
            }
            setContentView(R.layout.dlg_edit_base_tv);
            findViewById(R.id.bBack).setOnClickListener(new g());
            findViewById(R.id.bMenu).setOnClickListener(new h());
        } else {
            ActionBar actionBar2 = getActionBar();
            if (actionBar2 != null) {
                actionBar2.setDisplayHomeAsUpEnabled(true);
            }
            setContentView(R.layout.dlg_edit_base);
        }
        EditableView editableView = (EditableView) findViewById(R.id.editable);
        this.f1343a = editableView;
        editableView.setFont(s0.b.f1893n & 15);
        this.f1343a.setFontSize(s0.b.f1894o);
        EditableView editableView2 = this.f1343a;
        if ((s0.b.f1893n & 16) == 16) {
            z2 = true;
        } else {
            z2 = false;
        }
        editableView2.setWordWrap(z2);
        EditableView editableView3 = this.f1343a;
        if ((s0.b.f1893n & 32) == 32) {
            z3 = true;
        }
        editableView3.setLineNumber(z3);
        this.f1343a.setOnTextChangeChange(this);
        if (bundle == null || !bundle.getBoolean("txtValid")) {
            onNewIntent(getIntent());
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_texteditor, menu);
        if (this.f1345c != null) {
            menu.findItem(R.id.bSearch).setVisible(false);
            menu.findItem(R.id.bSave).setVisible(false);
            menu.findItem(R.id.bCharset).setVisible(false);
            menu.findItem(R.id.bNext).setVisible(true);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        int i3;
        if (keyEvent != null) {
            i3 = keyEvent.getMetaState();
        } else {
            i3 = 0;
        }
        if (b.d.K(i3, 4096)) {
            if (i2 == 47) {
                d(false);
                return true;
            } else if (i2 == 34 && e()) {
                return true;
            }
        } else if (i2 == 133) {
            i();
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            c();
            return true;
        }
        return super.onKeyUp(i2, keyEvent);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        Uri data;
        if (intent == null) {
            data = null;
        } else {
            data = intent.getData();
        }
        if (data == null) {
            finish();
            return;
        }
        f(true);
        new q(data, intent.getType(), null, this.f1343a.getEditable()).g(this, this.f1349g);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        boolean z2;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        String str;
        Drawable drawable4;
        Drawable drawable5;
        d.a aVar;
        int i2 = 0;
        if (menuItem.getGroupId() == R.id.gFontFamily) {
            int[] iArr = f1337h;
            int itemId = menuItem.getItemId();
            while (true) {
                if (i2 < 5) {
                    if (itemId == iArr[i2]) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0 && i2 != (s0.b.f1893n & 15)) {
                menuItem.setChecked(true);
                EditableView editableView = this.f1343a;
                s0.b.n(this, i2, -1, editableView.f1675r, editableView.f1676s);
                f(true);
                v0.c.h(new i(i2));
            }
            return true;
        } else if (menuItem.getGroupId() == R.id.gFontSize) {
            int[] iArr2 = f1339j;
            int itemId2 = menuItem.getItemId();
            while (true) {
                if (i2 < 7) {
                    if (itemId2 == iArr2[i2]) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                int[] iArr3 = f1338i;
                if (iArr3[i2] != s0.b.f1894o) {
                    menuItem.setChecked(true);
                    int i3 = iArr3[i2];
                    EditableView editableView2 = this.f1343a;
                    s0.b.n(this, -1, i3, editableView2.f1675r, editableView2.f1676s);
                    f(true);
                    v0.c.h(new j());
                }
            }
            return true;
        } else {
            int itemId3 = menuItem.getItemId();
            if (itemId3 != 16908332 && itemId3 != R.id.bExit) {
                if (itemId3 == R.id.bSave) {
                    d(false);
                    return true;
                } else if (itemId3 == R.id.bNext) {
                    i();
                    return true;
                } else if (itemId3 == R.id.bSearch) {
                    return e();
                } else {
                    if (itemId3 == R.id.bWordWrap) {
                        boolean z3 = !menuItem.isChecked();
                        s0.b.n(this, -1, -1, z3, this.f1343a.f1676s);
                        f(true);
                        v0.c.h(new k(z3));
                        return true;
                    } else if (itemId3 == R.id.bLineNumber) {
                        boolean z4 = !menuItem.isChecked();
                        s0.b.n(this, -1, -1, this.f1343a.f1675r, z4);
                        f(true);
                        v0.c.h(new l(z4));
                        return true;
                    } else if (itemId3 == R.id.bCharset) {
                        Drawable g2 = y0.c.g(this, R.drawable.ic_radio_on);
                        Drawable g3 = y0.c.g(this, R.drawable.ic_radion_off);
                        p pVar = this.f1348f;
                        if (pVar != null && (aVar = pVar.f1377b) != null) {
                            str = aVar.f1048b;
                        } else {
                            str = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        String string = getString(R.string.OPT_CORE_N_AUTO);
                        if (str == null) {
                            drawable4 = g2;
                        } else {
                            drawable4 = g3;
                        }
                        arrayList.add(new b0.h(-1, string, drawable4));
                        String[] strArr = f1340k;
                        int i4 = 0;
                        while (i2 < 32) {
                            String str2 = strArr[i2];
                            int i5 = i4 + 1;
                            if (str2.equals(str)) {
                                drawable5 = g2;
                            } else {
                                drawable5 = g3;
                            }
                            arrayList.add(new b0.h(i4, str2, drawable5));
                            i2++;
                            i4 = i5;
                        }
                        v vVar = new v(this, arrayList, getString(R.string.MENU_CHARSET), 9);
                        vVar.f669b = new m(vVar, str);
                        vVar.t();
                        return true;
                    } else if (itemId3 != R.id.bSyntax) {
                        return false;
                    } else {
                        Drawable g4 = y0.c.g(this, R.drawable.ic_radio_on);
                        Drawable g5 = y0.c.g(this, R.drawable.ic_radion_off);
                        if ((s0.b.f1893n & 64) == 64) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            drawable = y0.c.g(this, R.drawable.ic_check_circle);
                        } else {
                            drawable = g5;
                        }
                        int syntax = this.f1343a.getSyntax();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new b0.h(-1, getString(R.string.OPT_CORE_N_AUTO), drawable));
                        String string2 = getString(R.string.BTN_NO);
                        if (syntax <= 0) {
                            drawable2 = g4;
                        } else {
                            drawable2 = g5;
                        }
                        arrayList2.add(new b0.h(0, string2, drawable2));
                        while (i2 < 13) {
                            int i6 = f1342m[i2];
                            String str3 = f1341l[i2];
                            if (i6 == syntax) {
                                drawable3 = g4;
                            } else {
                                drawable3 = g5;
                            }
                            arrayList2.add(new b0.h(i6, str3, drawable3));
                            i2++;
                        }
                        v vVar2 = new v(this, arrayList2, getString(R.string.MENU_CHARSET), 9);
                        vVar2.f669b = new n(vVar2);
                        vVar2.t();
                        return true;
                    }
                }
            }
            SearchView searchView = this.f1345c;
            if (searchView != null && itemId3 == 16908332) {
                searchView.setIconified(true);
            } else {
                c();
            }
            return true;
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f1349g.d(this);
    }

    @Override // android.app.Activity
    public final boolean onPrepareOptionsMenu(Menu menu) {
        try {
            menu.findItem(R.id.bWordWrap).setChecked(this.f1343a.f1675r);
            menu.findItem(R.id.bLineNumber).setChecked(this.f1343a.f1676s);
            menu.findItem(f1337h[s0.b.f1893n & 15]).setChecked(true);
            int[] iArr = f1338i;
            int i2 = s0.b.f1894o;
            int i3 = 0;
            while (true) {
                if (i3 < 7) {
                    if (i2 == iArr[i3]) {
                        break;
                    }
                    i3++;
                } else {
                    i3 = -1;
                    break;
                }
            }
            if (i3 > 0) {
                menu.findItem(f1339j[i3]).setChecked(true);
            }
        } catch (Exception unused) {
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        String str;
        if (bundle == null) {
            return;
        }
        super.onRestoreInstanceState(bundle);
        this.f1346d = bundle.getBoolean("txtChg");
        this.f1347e = bundle.getString("txtName");
        this.f1343a.setSyntax(bundle.getInt("txtSyntax"));
        if (bundle.getParcelable("op2u") != null) {
            this.f1348f = new p(bundle);
            if (!bundle.getBoolean("txtValid")) {
                ZApp.j("File is too big for restore state");
                f(true);
                p pVar = this.f1348f;
                Uri uri = pVar.f1378c;
                d.a aVar = pVar.f1377b;
                if (aVar != null) {
                    str = aVar.f1048b;
                } else {
                    str = null;
                }
                new q(uri, pVar.f1379d, str, this.f1343a.getEditable()).g(this, this.f1349g);
            }
        }
        h(this.f1346d);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f1349g.a(this, this);
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        boolean z2;
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("txtChg", this.f1346d);
        bundle.putString("txtName", this.f1347e);
        if (this.f1343a.f1662e.f1702c < 1047552) {
            z2 = true;
        } else {
            z2 = false;
        }
        bundle.putBoolean("txtValid", z2);
        bundle.putInt("txtSyntax", this.f1343a.getSyntax());
        p pVar = this.f1348f;
        if (pVar != null) {
            bundle.putString("op2n", pVar.f1376a);
            d.a aVar = pVar.f1377b;
            if (aVar != null) {
                bundle.putByteArray("op2b", aVar.f1047a);
                bundle.putString("op2f", aVar.f1048b);
                bundle.putBoolean("op2r", aVar.f1049c);
            }
            bundle.putParcelable("op2u", pVar.f1378c);
            bundle.putString("op2t", pVar.f1379d);
        }
    }

    /* loaded from: classes.dex */
    public static class p implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final String f1376a;

        /* renamed from: b  reason: collision with root package name */
        public final d.a f1377b;

        /* renamed from: c  reason: collision with root package name */
        public final Uri f1378c;

        /* renamed from: d  reason: collision with root package name */
        public final String f1379d;

        public p(String str, d.a aVar, Uri uri, String str2) {
            this.f1376a = str;
            this.f1377b = aVar;
            this.f1378c = uri;
            this.f1379d = str2;
        }

        @Override // v0.a.b
        public final int a() {
            return 1;
        }

        public p(Bundle bundle) {
            this.f1376a = bundle.getString("op2n");
            String string = bundle.getString("op2f");
            if (string != null) {
                this.f1377b = new d.a(bundle.getByteArray("op2b"), string, bundle.getBoolean("op2r"));
            } else {
                this.f1377b = null;
            }
            this.f1378c = (Uri) bundle.getParcelable("op2u");
            this.f1379d = bundle.getString("op2t");
        }
    }
}
