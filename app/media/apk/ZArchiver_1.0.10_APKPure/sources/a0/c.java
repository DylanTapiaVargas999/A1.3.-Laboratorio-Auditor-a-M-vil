package a0;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.ProgressBar;
import android.widget.TextView;
import ru.zdevs.zarchiver.R;
import v0.a;
/* loaded from: classes.dex */
public abstract class c extends Activity implements a.c {

    /* renamed from: a  reason: collision with root package name */
    public ProgressBar f2a;

    /* renamed from: b  reason: collision with root package name */
    public ActionMode f3b;

    /* renamed from: d  reason: collision with root package name */
    public Drawable f5d;

    /* renamed from: c  reason: collision with root package name */
    public final v0.a f4c = new v0.a();

    /* renamed from: e  reason: collision with root package name */
    public byte f6e = 1;

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c cVar = c.this;
            if (cVar.f3b instanceof y0.a) {
                cVar.j();
            } else {
                cVar.onKeyUp(4, null);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {

        /* loaded from: classes.dex */
        public class a implements PopupMenu.OnMenuItemClickListener {
            public a() {
            }

            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return c.this.onOptionsItemSelected(menuItem);
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PopupMenu popupMenu;
            c cVar = c.this;
            ActionMode actionMode = cVar.f3b;
            if (actionMode instanceof y0.a) {
                popupMenu = ((y0.a) actionMode).f2128c;
            } else {
                PopupMenu popupMenu2 = new PopupMenu(cVar, view);
                cVar.onCreateOptionsMenu(popupMenu2.getMenu());
                popupMenu = popupMenu2;
            }
            popupMenu.setOnMenuItemClickListener(new a());
            popupMenu.show();
        }
    }

    public static void r(View view, String str) {
        if (view == null) {
            return;
        }
        int lastIndexOf = str.lastIndexOf(47);
        String str2 = "/";
        if (lastIndexOf >= 0 && str.length() > 1) {
            String substring = str.substring(lastIndexOf + 1);
            if (lastIndexOf > 0) {
                str2 = str.substring(0, lastIndexOf);
            }
            str = substring;
        }
        TextView textView = (TextView) view.findViewById(R.id.nSubtitle);
        if (textView != null) {
            try {
                textView.setText(str2);
            } catch (ArrayIndexOutOfBoundsException unused) {
                textView.setEllipsize(null);
                textView.setGravity(8388613);
                textView.setText(str2);
            }
        }
        TextView textView2 = (TextView) view.findViewById(R.id.nTitle);
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // android.app.Activity
    public final void finishAndRemoveTask() {
        super.finishAndRemoveTask();
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        return super.getMenuInflater();
    }

    public final void i() {
        if (Build.VERSION.SDK_INT < 24) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    public final void j() {
        ActionMode actionMode = this.f3b;
        if (actionMode != null) {
            actionMode.finish();
            this.f3b = null;
        }
    }

    public final int k(Configuration configuration) {
        if (y0.e.c(this)) {
            return R.layout.dlg_main_list_tv;
        }
        int i2 = configuration.screenLayout & 15;
        if (configuration.orientation == 2 && !y0.e.a(this)) {
            if (!s0.b.l(2)) {
                return R.layout.dlg_main_list;
            }
            if (i2 >= 3) {
                return R.layout.dlg_main_list_land_large;
            }
            return R.layout.dlg_main_list_land;
        } else if (i2 < 3) {
            return R.layout.dlg_main_list;
        } else {
            return R.layout.dlg_main_list_large;
        }
    }

    public final void l(int i2, Menu menu) {
        int i3;
        try {
            int identifier = Resources.getSystem().getIdentifier("max_action_buttons", "integer", "android");
            if (identifier != 0) {
                i3 = getResources().getInteger(identifier);
            } else {
                Configuration configuration = getResources().getConfiguration();
                int i4 = configuration.screenWidthDp;
                int i5 = configuration.screenHeightDp;
                if (configuration.smallestScreenWidthDp <= 600 && ((i4 <= 960 || i5 <= 720) && (i4 <= 720 || i5 <= 960))) {
                    if (i4 < 500 && (i4 <= 480 || i5 <= 640)) {
                        if (i4 >= 360) {
                            i3 = 3;
                        } else {
                            i3 = 2;
                        }
                    }
                    i3 = 4;
                }
                i3 = 5;
            }
            int i6 = i2 + 1;
            int size = menu.size();
            if (i3 > 1 && size >= i3) {
                for (int i7 = 0; i7 < size; i7++) {
                    MenuItem item = menu.getItem(i7);
                    if (item.isVisible() && item.getTitle() == null) {
                        i6++;
                    }
                }
                for (int i8 = 0; i8 < size; i8++) {
                    MenuItem item2 = menu.getItem(i8);
                    if (item2.isVisible() && item2.getTitle() != null && (i6 = i6 + 1) > i3) {
                        item2.setShowAsActionFlags(0);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void m(boolean z2) {
        Drawable drawable;
        int i2;
        if (z2) {
            drawable = y0.c.f(this, R.attr.menuIconCancel);
            i2 = 17039360;
        } else {
            drawable = this.f5d;
            i2 = 17039370;
        }
        if (y0.e.c(this)) {
            ImageView imageView = (ImageView) findViewById(R.id.bBack);
            if (this.f5d == null) {
                this.f5d = imageView.getDrawable();
            }
            imageView.setImageDrawable(drawable);
            return;
        }
        Drawable e2 = y0.e.e(this, drawable, i2);
        if (this.f5d == null) {
            this.f5d = e2;
        }
    }

    public final void n(byte b2) {
        int i2;
        int c2;
        boolean z2;
        byte b3 = this.f6e;
        if (b3 == b2) {
            return;
        }
        if (b2 == 2 || b3 == 2 || s0.b.i(null)) {
            invalidateOptionsMenu();
        }
        this.f6e = b2;
        if (b2 != 1 && b2 != 2) {
            i2 = R.attr.actionBarBackgroundInRoot;
        } else {
            i2 = R.attr.colorPrimary;
        }
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            if (i2 == R.attr.colorPrimary && s0.b.k(1024)) {
                c2 = getResources().getColor(R.color.ab_background_material_dark_amoled);
            } else {
                c2 = y0.c.c(this, i2);
            }
            if ((s0.b.f1887h & 255) > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                getWindow().setStatusBarColor(c2);
            }
            if (i2 == R.attr.colorPrimary && !z2 && !s0.b.k(1024)) {
                TypedArray obtainStyledAttributes = obtainStyledAttributes(new int[]{16843470});
                int resourceId = obtainStyledAttributes.getResourceId(0, 0);
                if (resourceId == 0) {
                    if (y0.c.b(this, R.attr.isLightActionBar)) {
                        resourceId = 16974247;
                    } else {
                        resourceId = 16974195;
                    }
                }
                obtainStyledAttributes.recycle();
                TypedArray obtainStyledAttributes2 = obtainStyledAttributes(resourceId, new int[]{16842964, 16843659});
                actionBar.setBackgroundDrawable(obtainStyledAttributes2.getDrawable(0));
                actionBar.setSplitBackgroundDrawable(obtainStyledAttributes2.getDrawable(1));
                obtainStyledAttributes2.recycle();
                return;
            }
            ColorDrawable colorDrawable = new ColorDrawable(c2);
            actionBar.setBackgroundDrawable(colorDrawable);
            actionBar.setSplitBackgroundDrawable(colorDrawable);
        }
    }

    public final void o(String str, String str2, String str3, String str4, long j2, long j3) {
        TextView textView = (TextView) findViewById(R.id.tvStorage);
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = (TextView) findViewById(R.id.tvStorageSpace);
        if (textView2 != null) {
            textView2.setText(str2);
        }
        TextView textView3 = (TextView) findViewById(R.id.tvFolder);
        if (textView3 != null) {
            textView3.setText(str3);
        }
        TextView textView4 = (TextView) findViewById(R.id.tvFolderSize);
        if (textView4 != null) {
            textView4.setText(str4);
        }
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.pbFree);
        if (progressBar != null) {
            if (j2 >= 0 && j3 >= 0) {
                if (j3 > 2147483647L) {
                    progressBar.setMax((int) (j3 >> 10));
                    progressBar.setProgress((int) (j2 >> 10));
                    return;
                }
                progressBar.setMax((int) j3);
                progressBar.setProgress((int) j2);
                return;
            }
            progressBar.setMax(0);
            progressBar.setProgress(0);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i2, Menu menu) {
        if (i2 == 8) {
            y0.e.k(menu);
        }
        return super.onMenuOpened(i2, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f4c.d(this);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f4c.a(this, this);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        t();
    }

    public final void p(String str, long j2, long j3) {
        TextView textView = (TextView) findViewById(R.id.tvStorageSpace);
        if (textView != null) {
            textView.setText(str);
        }
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.pbFree);
        if (progressBar != null) {
            if (j2 >= 0 && j3 >= 0) {
                if (j3 > 2147483647L) {
                    progressBar.setMax((int) (j3 >> 10));
                    progressBar.setProgress((int) (j2 >> 10));
                    return;
                }
                progressBar.setMax((int) j3);
                progressBar.setProgress((int) j2);
                return;
            }
            progressBar.setMax(0);
            progressBar.setProgress(0);
        }
    }

    public final void q(ActionBar actionBar) {
        if (actionBar != null) {
            actionBar.hide();
        }
        findViewById(R.id.bBack).setOnClickListener(new a());
        findViewById(R.id.bMenu).setOnClickListener(new b());
    }

    @Override // android.app.Activity
    public final void recreate() {
        if (Build.VERSION.SDK_INT < 26) {
            Intent intent = getIntent();
            overridePendingTransition(0, 0);
            intent.addFlags(65536);
            System.exit(0);
            startActivity(intent);
            return;
        }
        super.recreate();
    }

    public final void s(int i2) {
        int i3;
        if (this.f2a == null) {
            int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i3 = getResources().getDimensionPixelSize(identifier);
            } else {
                i3 = 0;
            }
            int i4 = -1;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, 20);
            ProgressBar progressBar = new ProgressBar(this, null, 16842872);
            this.f2a = progressBar;
            progressBar.setLayoutParams(layoutParams);
            this.f2a.setMax(10000);
            ProgressBar progressBar2 = this.f2a;
            if (y0.c.b(this, R.attr.isLightActionBar)) {
                i4 = -16777216;
            }
            y0.e.l(this, progressBar2, i4);
            ((ViewGroup) getWindow().getDecorView()).addView(this.f2a);
            this.f2a.setY(i3);
        }
        if (i2 < 0) {
            this.f2a.setIndeterminate(true);
        } else {
            this.f2a.setProgress(i2);
        }
        this.f2a.setVisibility(0);
    }

    @Override // android.app.Activity
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        ActionMode actionMode = this.f3b;
        if (actionMode != null) {
            actionMode.finish();
        }
        if (y0.e.c(this)) {
            this.f3b = new y0.a(this, callback);
        } else {
            this.f3b = super.startActionMode(callback);
        }
        return this.f3b;
    }

    public final void t() {
        ProgressBar progressBar = this.f2a;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }
}
