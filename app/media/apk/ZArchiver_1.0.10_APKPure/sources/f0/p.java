package f0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ListPopupWindow;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import c0.h;
import e1.a;
import f0.i;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ui.FSSelect;
import ru.zdevs.zarchiver.ui.text.EditPassword;
/* loaded from: classes.dex */
public final class p extends i implements FSSelect.c, h.a, FSSelect.b, DialogInterface.OnCancelListener, DialogInterface.OnClickListener, View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f727g;

    /* renamed from: h  reason: collision with root package name */
    public int f728h;

    /* renamed from: i  reason: collision with root package name */
    public FrameLayout f729i;

    /* renamed from: j  reason: collision with root package name */
    public ListPopupWindow f730j;

    /* renamed from: k  reason: collision with root package name */
    public final int f731k;

    /* renamed from: l  reason: collision with root package name */
    public final String f732l;

    /* renamed from: m  reason: collision with root package name */
    public String f733m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f734n;

    /* renamed from: o  reason: collision with root package name */
    public final int f735o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f736p;

    /* loaded from: classes.dex */
    public class a implements a.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ru.zdevs.zarchiver.b f737a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ FSSelect f738b;

        public a(ru.zdevs.zarchiver.b bVar, FSSelect fSSelect) {
            this.f737a = bVar;
            this.f738b = fSSelect;
        }

        @Override // e1.a.e
        public final void a(int i2, int i3, boolean z2) {
            ru.zdevs.zarchiver.b bVar = this.f737a;
            bVar.f1504g = i2;
            bVar.f1506i = z2;
            bVar.f1505h = i3;
            FSSelect fSSelect = this.f738b;
            fSSelect.setPath(fSSelect.getPath());
        }
    }

    /* loaded from: classes.dex */
    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            p pVar;
            FrameLayout frameLayout;
            if (adapterView != null && (frameLayout = (pVar = p.this).f729i) != null) {
                FSSelect fSSelect = (FSSelect) frameLayout.findViewById(R.id.fss_file_list);
                b0.e eVar = (b0.e) adapterView.getItemAtPosition(i2);
                if (fSSelect != null && eVar != null) {
                    fSSelect.setPath(new g0.h(eVar.f167c));
                    pVar.w();
                }
                ListPopupWindow listPopupWindow = pVar.f730j;
                if (listPopupWindow != null) {
                    listPopupWindow.dismiss();
                    pVar.f730j = null;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements PopupWindow.OnDismissListener {
        public c() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            p.this.f730j = null;
        }
    }

    public p(ru.zdevs.zarchiver.d dVar, Context context, int i2, int i3, boolean z2, int i4) {
        this.f673f = dVar;
        this.f731k = i3;
        this.f732l = context.getString(R.string.ADD_SELECTED_FILES);
        this.f734n = z2;
        this.f735o = i4;
        s(context, i2, false, z2);
        a();
    }

    @Override // c0.h.a
    public final void c(int i2, int i3, boolean z2) {
        if (this.f727g != null) {
            ((TextView) this.f729i.findViewById(R.id.tv_info)).setText(this.f732l.replace("%1", "" + i3));
        }
    }

    @Override // f0.i
    public final void d() {
        ListPopupWindow listPopupWindow = this.f730j;
        if (listPopupWindow != null) {
            listPopupWindow.dismiss();
            this.f730j = null;
        }
        AlertDialog alertDialog = this.f727g;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f727g = null;
        }
        FrameLayout frameLayout = this.f729i;
        if (frameLayout != null) {
            ((FSSelect) frameLayout.findViewById(R.id.fss_file_list)).d();
            this.f729i = null;
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 7;
    }

    @Override // f0.i
    public final void m(Context context, Configuration configuration) {
        int i2;
        int i3;
        if (this.f727g == null) {
            return;
        }
        if (configuration.orientation == 2) {
            i2 = R.layout.dlg_select_file_land;
        } else {
            i2 = R.layout.dlg_select_file;
        }
        if (this.f728h != i2) {
            this.f728h = i2;
            View inflate = LayoutInflater.from(context).inflate(this.f728h, (ViewGroup) null, false);
            i.l(this.f729i, inflate);
            FSSelect fSSelect = (FSSelect) this.f729i.findViewById(R.id.fss_file_list);
            fSSelect.d();
            FSSelect fSSelect2 = (FSSelect) inflate.findViewById(R.id.fss_file_list);
            fSSelect2.c();
            ru.zdevs.zarchiver.b bVar = fSSelect.f1583d;
            int i4 = bVar.f1504g;
            ru.zdevs.zarchiver.b bVar2 = fSSelect2.f1583d;
            bVar2.f1504g = i4;
            bVar2.f1506i = bVar.f1506i;
            bVar2.f1505h = bVar.f1505h;
            fSSelect2.setPath(fSSelect.getPath());
            ((CheckBox) inflate.findViewById(R.id.cb_encrypt)).setOnCheckedChangeListener(this);
            ((CheckBox) inflate.findViewById(R.id.cb_level)).setOnCheckedChangeListener(this);
            View findViewById = inflate.findViewById(R.id.sv_bar);
            if (findViewById != null && this.f729i.findViewById(R.id.cb_encrypt).getVisibility() == 0 && this.f729i.findViewById(R.id.cb_level).getVisibility() == 0) {
                findViewById.setVisibility(0);
            }
            ((RelativeLayout) inflate.findViewById(R.id.rl_pwd)).setVisibility(this.f729i.findViewById(R.id.rl_pwd).getVisibility());
            ((Spinner) inflate.findViewById(R.id.spn_level)).setVisibility(this.f729i.findViewById(R.id.spn_level).getVisibility());
            this.f729i.removeAllViews();
            this.f729i.addView(inflate);
            r();
            if (this.f727g.getWindow() != null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.copyFrom(this.f727g.getWindow().getAttributes());
                if (findViewById != null && findViewById.getVisibility() == 0) {
                    i3 = -1;
                } else {
                    i3 = -2;
                }
                layoutParams.width = i3;
                this.f727g.getWindow().setAttributes(layoutParams);
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        i.b bVar = this.f668a;
        if (bVar != null) {
            bVar.a(this);
        }
        d();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        int i2 = 0;
        if (compoundButton.getId() == R.id.cb_encrypt) {
            RelativeLayout relativeLayout = (RelativeLayout) this.f729i.findViewById(R.id.rl_pwd);
            if (!z2) {
                i2 = 8;
            }
            relativeLayout.setVisibility(i2);
        } else if (compoundButton.getId() == R.id.cb_level) {
            Spinner spinner = (Spinner) this.f729i.findViewById(R.id.spn_level);
            if (!z2) {
                i2 = 8;
            }
            spinner.setVisibility(i2);
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        i.b bVar;
        i.c cVar;
        if (i2 == -1 && (cVar = this.f669b) != null) {
            cVar.b(this);
        }
        if (i2 == -2 && (bVar = this.f668a) != null) {
            bVar.a(this);
        }
        d();
    }

    @Override // ru.zdevs.zarchiver.ui.FSSelect.b
    public final void onFileSelect(String str, String str2, int i2) {
        boolean z2;
        int i3 = this.f731k;
        if ((i3 & 2) == 0) {
            return;
        }
        if ((i3 & 8) == 8) {
            String s2 = b.d.s(str2);
            if (s2.equals("gz") || s2.equals("bz2") || s2.equals("xz") || s2.equals("lz4") || s2.equals("zstd") ? str2.indexOf(".tar.") > str2.length() - 10 : !(!s2.equals("apk") && !s2.equals("zip") && !s2.equals("7z") && !s2.equals("tar") && !s2.equals("jar") && !s2.equals("wim"))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        this.f733m = str2;
        i.c cVar = this.f669b;
        if (cVar != null) {
            cVar.b(this);
        }
        d();
    }

    @Override // ru.zdevs.zarchiver.ui.FSSelect.c
    public final void onPathChange(g0.h hVar) {
        if (this.f729i != null) {
            w();
        }
    }

    public final void r() {
        boolean z2;
        FSSelect fSSelect = (FSSelect) this.f729i.findViewById(R.id.fss_file_list);
        int i2 = this.f731k;
        if ((i2 & 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        fSSelect.setMultiSelect(z2);
        fSSelect.setOnPathChangeListener(this);
        fSSelect.setOnItemSelectChanged(this);
        if ((i2 & 1) == 0 && (i2 & 2) == 2) {
            fSSelect.setOnFileClickListener(this);
        }
        onPathChange(fSSelect.getPath());
        ((RelativeLayout) this.f729i.findViewById(R.id.rlNavigation)).setOnClickListener(this);
        this.f729i.findViewById(R.id.iv_view_mode).setOnClickListener(this);
        fSSelect.setEmptyText((TextView) this.f729i.findViewById(R.id.tv_empty_list));
        TextView textView = (TextView) this.f729i.findViewById(R.id.tv_info);
        if ((i2 & 1) == 0) {
            textView.setText((CharSequence) null);
            textView.setHeight(1);
        }
    }

    public final void s(Context context, int i2, boolean z2, boolean z3) {
        int i3;
        int i4;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(i2);
        if (context.getResources().getConfiguration().orientation == 2) {
            i3 = R.layout.dlg_select_file_land;
        } else {
            i3 = R.layout.dlg_select_file;
        }
        this.f728h = i3;
        View inflate = LayoutInflater.from(context).inflate(this.f728h, (ViewGroup) null, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f729i = frameLayout;
        frameLayout.addView(inflate);
        builder.setView(this.f729i);
        ((FSSelect) this.f729i.findViewById(R.id.fss_file_list)).setPath(new g0.h(s0.b.f1881b[0]));
        r();
        View findViewById = inflate.findViewById(R.id.sv_bar);
        this.f736p = false;
        if (z3) {
            if (findViewById != null) {
                findViewById.setVisibility(0);
                this.f736p = true;
            }
            CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cb_encrypt);
            checkBox.setVisibility(0);
            checkBox.setOnCheckedChangeListener(this);
            int i5 = this.f735o;
            if (i5 == 1) {
                ((Spinner) inflate.findViewById(R.id.spn_encrypt)).setVisibility(8);
                TextView textView = (TextView) inflate.findViewById(R.id.tv_enc);
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else if (i5 == 2) {
                CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.cb_level);
                checkBox2.setVisibility(0);
                checkBox2.setOnCheckedChangeListener(this);
                b0.j jVar = new b0.j(context);
                for (String str : context.getResources().getStringArray(R.array.CMP_LIST_LEVELS)) {
                    jVar.f193b.add(str);
                    jVar.f194c.add(Boolean.TRUE);
                }
                Spinner spinner = (Spinner) inflate.findViewById(R.id.spn_level);
                spinner.setAdapter((SpinnerAdapter) jVar);
                int i6 = (((s0.b.f1885f & 983040) >> 16) + 1) / 2;
                if (i6 < spinner.getCount() && jVar.isEnabled(i6)) {
                    spinner.setSelection(i6);
                }
            }
        } else if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        if (z2) {
            i4 = R.string.BTN_OK;
        } else {
            i4 = R.string.BTN_ADD;
        }
        builder.setPositiveButton(i4, this);
        builder.setNegativeButton(R.string.BTN_CANCEL, this);
        builder.setOnCancelListener(this);
        AlertDialog create = builder.create();
        this.f727g = create;
        create.setCanceledOnTouchOutside(false);
        c(0, 0, false);
    }

    public final int t() {
        if (this.f735o != 2 || this.f727g == null) {
            return -1;
        }
        Spinner spinner = (Spinner) this.f729i.findViewById(R.id.spn_level);
        if (spinner.getVisibility() != 0) {
            return -1;
        }
        int selectedItemPosition = spinner.getSelectedItemPosition();
        if (selectedItemPosition > 0) {
            return (selectedItemPosition * 2) - 1;
        }
        return selectedItemPosition;
    }

    public final String u(boolean z2) {
        if (!this.f734n || this.f727g == null || !((CheckBox) this.f729i.findViewById(R.id.cb_encrypt)).isChecked()) {
            return "";
        }
        EditPassword editPassword = (EditPassword) this.f729i.findViewById(R.id.edt_password);
        if (z2) {
            return editPassword.getText().toString().replace("\\", "\\\\");
        }
        return editPassword.getText().toString();
    }

    public final g0.h v() {
        if (this.f727g == null) {
            return null;
        }
        return ((FSSelect) this.f729i.findViewById(R.id.fss_file_list)).getPath();
    }

    public final void w() {
        String str;
        int i2;
        FSSelect fSSelect = (FSSelect) this.f729i.findViewById(R.id.fss_file_list);
        if (fSSelect.getPath().j()) {
            str = fSSelect.getPath().f923c;
        } else {
            str = "";
        }
        int lastIndexOf = str.lastIndexOf(47);
        String str2 = "/";
        if (lastIndexOf >= 0 && str.length() > (i2 = lastIndexOf + 1)) {
            String substring = str.substring(i2);
            if (lastIndexOf > 0) {
                str2 = str.substring(0, lastIndexOf);
            }
            str = substring;
        }
        TextView textView = (TextView) this.f729i.findViewById(R.id.nTitle);
        TextView textView2 = (TextView) this.f729i.findViewById(R.id.nSubtitle);
        if (textView2 != null) {
            try {
                textView2.setText(str2);
            } catch (ArrayIndexOutOfBoundsException unused) {
                textView2.setEllipsize(null);
                textView2.setGravity(8388613);
                textView2.setText(str2);
            }
        }
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void x() {
        AlertDialog alertDialog = this.f727g;
        if (alertDialog == null) {
            return;
        }
        if (i.q(alertDialog) && this.f736p) {
            i.o(this.f727g, true);
        }
        ((FSSelect) this.f729i.findViewById(R.id.fss_file_list)).c();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.iv_view_mode) {
            if (this.f727g == null) {
                return;
            }
            FSSelect fSSelect = (FSSelect) this.f729i.findViewById(R.id.fss_file_list);
            ru.zdevs.zarchiver.b bVar = fSSelect.f1583d;
            e1.a aVar = new e1.a(view.getContext(), bVar.f1504g, bVar.f1506i, bVar.f1505h, 1);
            aVar.a(this.f727g.getWindow(), view);
            aVar.f565g = new a(bVar, fSSelect);
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.f729i.findViewById(R.id.rlNavigation);
        ListPopupWindow listPopupWindow = new ListPopupWindow(view.getContext());
        this.f730j = listPopupWindow;
        listPopupWindow.setAnchorView(relativeLayout);
        this.f730j.setAdapter(new b0.d(view.getContext(), true, false));
        this.f730j.setContentWidth((relativeLayout.getWidth() - relativeLayout.getPaddingLeft()) - relativeLayout.getPaddingRight());
        this.f730j.setOnItemClickListener(new b());
        this.f730j.setOnDismissListener(new c());
        this.f730j.setModal(true);
        this.f730j.show();
    }

    public p(ru.zdevs.zarchiver.d dVar, Context context) {
        this.f673f = dVar;
        this.f731k = 14;
        this.f732l = context.getString(R.string.ADD_SELECTED_FILES);
        this.f734n = false;
        this.f735o = 0;
        s(context, R.string.CMP_TTL_COMPRESS, true, false);
        a();
    }
}
