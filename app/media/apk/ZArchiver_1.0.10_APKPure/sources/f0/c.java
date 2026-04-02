package f0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Configuration;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ScrollView;
import android.widget.TextView;
import f0.i;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class c extends i implements View.OnClickListener {

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f636n = {R.id.btn_cancel, R.id.btn_rename, R.id.btn_replace, R.id.btn_skip};

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f637g;

    /* renamed from: h  reason: collision with root package name */
    public int f638h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f639i;

    /* renamed from: j  reason: collision with root package name */
    public ScrollView f640j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f641k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f642l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f643m;

    public c(ru.zdevs.zarchiver.d dVar, ZArchiver zArchiver, d0.c cVar) {
        int i2;
        boolean z2;
        this.f673f = dVar;
        this.f641k = false;
        this.f642l = false;
        this.f643m = false;
        AlertDialog.Builder builder = new AlertDialog.Builder(zArchiver);
        builder.setTitle(zArchiver.getString(R.string.OVERW_TTL_ASK_OVERWRITE));
        Configuration configuration = zArchiver.getResources().getConfiguration();
        int i3 = configuration.orientation;
        if (i3 != 2 && (configuration.screenLayout & 15) <= 3) {
            i2 = R.layout.dlg_ask_overwrite;
        } else {
            i2 = R.layout.dlg_ask_overwrite_land;
        }
        this.f638h = i2;
        if (i3 == 2 && (configuration.screenLayout & 15) < 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f639i = z2;
        View inflate = LayoutInflater.from(zArchiver).inflate(this.f638h, (ViewGroup) null, false);
        ScrollView scrollView = new ScrollView(zArchiver);
        this.f640j = scrollView;
        scrollView.addView(inflate);
        builder.setView(this.f640j);
        ((TextView) inflate.findViewById(R.id.text)).setText(zArchiver.getString(R.string.OVERW_TEXT).replace("%1", cVar.f421d));
        ((TextView) inflate.findViewById(R.id.tv_src)).setText(r(zArchiver, cVar.f419b, cVar.f420c));
        ((TextView) inflate.findViewById(R.id.tv_dest)).setText(r(zArchiver, cVar.f422e, cVar.f423f));
        ((CheckBox) inflate.findViewById(R.id.cb_to_all)).setChecked(this.f641k);
        int[] iArr = f636n;
        for (int i4 = 0; i4 < 4; i4++) {
            inflate.findViewById(iArr[i4]).setOnClickListener(this);
        }
        builder.setCancelable(false);
        AlertDialog create = builder.create();
        this.f637g = create;
        create.setCanceledOnTouchOutside(false);
        a();
    }

    public static String r(ZArchiver zArchiver, long j2, int i2) {
        return u0.h.b(j2, 0, zArchiver.getString(R.string.FINFO_SIZE)) + '\n' + zArchiver.getString(R.string.FINFO_LAST_MOD) + ' ' + DateFormat.getDateFormat(zArchiver).format(Long.valueOf(i2 * 1000)) + ' ' + DateFormat.getTimeFormat(zArchiver).format(Integer.valueOf(i2));
    }

    @Override // f0.i
    public final void d() {
        AlertDialog alertDialog = this.f637g;
        if (alertDialog != null) {
            this.f641k = ((CheckBox) alertDialog.findViewById(R.id.cb_to_all)).isChecked();
        }
        AlertDialog alertDialog2 = this.f637g;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
            this.f637g = null;
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 9;
    }

    @Override // f0.i
    public final void m(Context context, Configuration configuration) {
        int i2;
        boolean z2;
        if (this.f637g != null && this.f640j != null) {
            int i3 = configuration.orientation;
            if (i3 != 2 && (configuration.screenLayout & 15) <= 3) {
                i2 = R.layout.dlg_ask_overwrite;
            } else {
                i2 = R.layout.dlg_ask_overwrite_land;
            }
            if (this.f638h == i2) {
                return;
            }
            this.f638h = i2;
            if (i3 == 2 && (configuration.screenLayout & 15) < 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f639i = z2;
            View inflate = LayoutInflater.from(context).inflate(this.f638h, (ViewGroup) null, false);
            i.l(this.f640j, inflate);
            i.o(this.f637g, this.f639i);
            int[] iArr = f636n;
            for (int i4 = 0; i4 < 4; i4++) {
                inflate.findViewById(iArr[i4]).setOnClickListener(this);
            }
            this.f640j.removeAllViews();
            this.f640j.addView(inflate);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog alertDialog = this.f637g;
        if (alertDialog != null) {
            this.f641k = ((CheckBox) alertDialog.findViewById(R.id.cb_to_all)).isChecked();
        }
        int id = view.getId();
        if (id == R.id.btn_skip) {
            i.b bVar = this.f668a;
            if (bVar != null) {
                bVar.a(this);
            }
        } else if (id == R.id.btn_replace) {
            i.c cVar = this.f669b;
            if (cVar != null) {
                cVar.b(this);
            }
        } else if (id == R.id.btn_rename) {
            this.f643m = true;
            i.c cVar2 = this.f669b;
            if (cVar2 != null) {
                cVar2.b(this);
            }
        } else if (id == R.id.btn_cancel) {
            this.f642l = true;
            i.b bVar2 = this.f668a;
            if (bVar2 != null) {
                bVar2.a(this);
            }
        }
        d();
    }
}
