package ru.zdevs.zarchiver.activity;

import a0.f;
import a0.h;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.ListAdapter;
import android.widget.ListView;
import b0.i;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import java.util.ArrayList;
import java.util.Iterator;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import v0.a;
import y0.g;
/* loaded from: classes.dex */
public class OpenAsDlg extends Activity implements a.c {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f1438f = 0;

    /* renamed from: a  reason: collision with root package name */
    public i f1439a;

    /* renamed from: b  reason: collision with root package name */
    public int f1440b;

    /* renamed from: c  reason: collision with root package name */
    public String f1441c;

    /* renamed from: d  reason: collision with root package name */
    public final v0.a f1442d = new v0.a();

    /* renamed from: e  reason: collision with root package name */
    public final b f1443e = new b();

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            OpenAsDlg openAsDlg = OpenAsDlg.this;
            openAsDlg.setResult(0);
            openAsDlg.finishAndRemoveTask();
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {

        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ t0.b f1446a;

            public a(t0.b bVar) {
                this.f1446a = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                SQLiteDatabase sQLiteDatabase;
                t0.b bVar = this.f1446a;
                try {
                    sQLiteDatabase = new t0.a(ZApp.f1281c).getReadableDatabase();
                } catch (SQLiteCantOpenDatabaseException unused) {
                    sQLiteDatabase = null;
                }
                if (sQLiteDatabase != null) {
                    try {
                        if (bVar.f1978e == 1000) {
                            bVar.f1978e = 1;
                        }
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("EXT", bVar.f1974a);
                        contentValues.put("PKG", bVar.f1975b);
                        contentValues.put("CLS", bVar.f1976c);
                        contentValues.put("SCHEME", Integer.valueOf(bVar.f1977d));
                        contentValues.put("TYPE", Integer.valueOf(bVar.f1978e));
                        if (sQLiteDatabase.update("FA", contentValues, "EXT = ? AND TYPE = ?", new String[]{bVar.f1974a, String.valueOf(bVar.f1978e)}) == 0) {
                            sQLiteDatabase.insert("FA", null, contentValues);
                        }
                    } finally {
                        m0.d.d(sQLiteDatabase);
                    }
                }
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Bundle bundleExtra;
            OpenAsDlg openAsDlg = OpenAsDlg.this;
            Intent intent = openAsDlg.f1439a.f180b.get(openAsDlg.f1440b).f181a;
            if (intent != null) {
                Intent intent2 = openAsDlg.getIntent();
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("OpenAsDlg.EXTRA_EXTRA")) != null) {
                    intent.putExtras(bundleExtra);
                }
                if (u0.e.g(openAsDlg, intent) == 0 && view != null && openAsDlg.f1441c != null) {
                    i.a aVar = openAsDlg.f1439a.f180b.get(openAsDlg.f1440b);
                    t0.b bVar = new t0.b(aVar.f182b);
                    Uri data = aVar.f181a.getData();
                    int i2 = 1;
                    if (data != null) {
                        bVar.f1977d = !"file".equals(data.getScheme()) ? 1 : 0;
                    } else {
                        bVar.f1977d = 1;
                    }
                    bVar.f1974a = openAsDlg.f1441c;
                    if (view.getId() == R.id.btn_always) {
                        i2 = 0;
                    }
                    bVar.f1978e = i2;
                    v0.c.f2012d.execute(new a(bVar));
                }
            }
            openAsDlg.setResult(-1);
            openAsDlg.finish();
        }
    }

    /* loaded from: classes.dex */
    public static class c implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList<i.a> f1447a;

        public c(ArrayList<i.a> arrayList) {
            this.f1447a = arrayList;
        }

        @Override // v0.a.b
        public final int a() {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static class d extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final ArrayList<i.a> f1448e;

        public d(ArrayList<i.a> arrayList) {
            this.f1448e = arrayList;
        }

        @Override // v0.c
        public final a.b f() {
            Iterator<i.a> it = this.f1448e.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            return null;
        }

        @Override // v0.c
        public final int j() {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public static class e extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final Parcelable[] f1449e;

        /* renamed from: f  reason: collision with root package name */
        public final String f1450f;

        /* renamed from: g  reason: collision with root package name */
        public final PackageManager f1451g;

        public e(Parcelable[] parcelableArr, String str, PackageManager packageManager) {
            this.f1449e = parcelableArr;
            this.f1450f = str;
            this.f1451g = packageManager;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
        @Override // v0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final v0.a.b f() {
            /*
                Method dump skipped, instructions count: 221
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.activity.OpenAsDlg.e.f():v0.a$b");
        }

        @Override // v0.c
        public final int j() {
            return 0;
        }
    }

    public final void a(boolean z2) {
        if (z2) {
            View findViewById = findViewById(16908290);
            findViewById.animate().translationY(((View) findViewById.getParent()).getBottom() - findViewById.getTop()).setInterpolator(new DecelerateInterpolator(2.0f)).setDuration(500).setListener(new g(new a()));
            return;
        }
        setResult(0);
        finishAndRemoveTask();
    }

    public final void b(boolean z2) {
        float f2;
        View findViewById = findViewById(R.id.btn_always);
        findViewById.setEnabled(z2);
        float f3 = 1.0f;
        if (z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.4f;
        }
        findViewById.setAlpha(f2);
        View findViewById2 = findViewById(R.id.btn_once);
        findViewById2.setEnabled(z2);
        if (!z2) {
            f3 = 0.4f;
        }
        findViewById2.setAlpha(f3);
    }

    @Override // v0.a.c
    public final void g(a.b bVar) {
        if (bVar.a() == 0) {
            c cVar = (c) bVar;
            if (cVar.f1447a != null) {
                ArrayList<i.a> arrayList = cVar.f1447a;
                new d(arrayList).g(this, this.f1442d);
                this.f1439a = new i(this, arrayList);
                setContentView(R.layout.dlg_open_as);
                View findViewById = findViewById(16908290);
                findViewById.getViewTreeObserver().addOnPreDrawListener(new a0.e(findViewById));
                ListView listView = (ListView) findViewById(16908298);
                listView.setAdapter((ListAdapter) this.f1439a);
                listView.setChoiceMode(1);
                listView.setOnItemClickListener(new f(this));
                SlidingUpPanelLayout slidingUpPanelLayout = (SlidingUpPanelLayout) findViewById(R.id.sup_sliding);
                slidingUpPanelLayout.setPanelSlideListener(new a0.g(this));
                slidingUpPanelLayout.setScrollableView(listView);
                findViewById(R.id.outside).setOnTouchListener(new h(this));
                b(false);
                View findViewById2 = findViewById(R.id.btn_always);
                b bVar2 = this.f1443e;
                findViewById2.setOnClickListener(bVar2);
                findViewById(R.id.btn_once).setOnClickListener(bVar2);
                return;
            }
            a(false);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i2;
        y0.e.m(this, false);
        y0.e.i(this, s0.b.f1884e);
        requestWindowFeature(1);
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setStatusBarColor(0);
        if (y0.e.b(this, true, null)) {
            if (y0.c.b(this, R.attr.isLightActionBar)) {
                i2 = R.color.ab_background_material_light;
            } else {
                i2 = R.color.ab_background_material_dark;
            }
            window.setNavigationBarColor(getColor(i2));
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.windowAnimations = 0;
        attributes.gravity = 1 | attributes.gravity;
        attributes.dimAmount = 0.75f;
        window.addFlags(2);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bottomsheet_width);
        if (dimensionPixelSize > 0) {
            attributes.width = dimensionPixelSize;
            window.addFlags(262144);
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            a(false);
        } else {
            Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("android.intent.extra.INITIAL_INTENTS");
            if (parcelableArrayExtra == null) {
                a(false);
            } else {
                String stringExtra = intent.getStringExtra("OpenAsDlg.EXTRA_FILE_NAME");
                this.f1441c = stringExtra;
                if (stringExtra != null) {
                    this.f1441c = b.d.D(stringExtra);
                }
                new e(parcelableArrayExtra, this.f1441c, getPackageManager()).g(this, this.f1442d);
            }
        }
        this.f1440b = -1;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f1442d.d(this);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f1442d.a(this, this);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f1442d.f(1000, 1, -1);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            a(true);
            return false;
        }
        return false;
    }
}
