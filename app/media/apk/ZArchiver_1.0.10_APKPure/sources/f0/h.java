package f0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.preference.PreferenceManager;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import f0.i;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ui.FSSelect;
import ru.zdevs.zarchiver.ui.text.BtnEditText;
import ru.zdevs.zarchiver.ui.text.EditPassword;
/* loaded from: classes.dex */
public final class h extends i implements DialogInterface.OnCancelListener, DialogInterface.OnClickListener, View.OnClickListener, CompoundButton.OnCheckedChangeListener, i.c {

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f651g;

    /* renamed from: h  reason: collision with root package name */
    public int f652h;

    /* renamed from: i  reason: collision with root package name */
    public final ScrollView f653i;

    /* renamed from: j  reason: collision with root package name */
    public y0.d f654j;

    /* renamed from: k  reason: collision with root package name */
    public final String f655k;

    /* renamed from: l  reason: collision with root package name */
    public int f656l;

    /* renamed from: m  reason: collision with root package name */
    public final b0.j f657m;

    /* renamed from: n  reason: collision with root package name */
    public final b0.j f658n;

    /* renamed from: o  reason: collision with root package name */
    public String f659o;

    /* renamed from: p  reason: collision with root package name */
    public int f660p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f661q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f662r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f663s;

    /* renamed from: t  reason: collision with root package name */
    public String f664t;

    /* renamed from: u  reason: collision with root package name */
    public final int f665u;

    /* renamed from: v  reason: collision with root package name */
    public String f666v;

    /* renamed from: w  reason: collision with root package name */
    public String f667w;

    public h(int i2, Context context, String str, ru.zdevs.zarchiver.d dVar) {
        int i3;
        String str2;
        this.f673f = dVar;
        this.f655k = str;
        if (b.d.K(i2, 1)) {
            this.f655k = str + ".eXt";
        }
        if (b.d.K(i2, 16) && !this.f655k.startsWith("/") && s0.b.f1880a == null) {
            this.f655k = s0.b.f1881b[dVar.f1532e] + "/" + this.f655k;
        }
        this.f663s = s0.b.f(2);
        int i4 = 0;
        this.f656l = 0;
        this.f660p = -1;
        this.f665u = i2;
        this.f667w = "";
        this.f666v = "";
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        y0.e.g(builder, R.string.CMP_TTL_COMPRESS, R.menu.menu_compression, new d(this)).findItem(R.id.bSolid).setChecked(this.f663s);
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration.orientation == 2 && (configuration.screenLayout & 15) < 3) {
            i3 = R.layout.dlg_compress_land;
        } else {
            i3 = R.layout.dlg_compress;
        }
        this.f652h = i3;
        View inflate = LayoutInflater.from(context).inflate(this.f652h, (ViewGroup) null, false);
        ScrollView scrollView = new ScrollView(context);
        this.f653i = scrollView;
        scrollView.addView(inflate);
        builder.setView(scrollView);
        BtnEditText btnEditText = (BtnEditText) inflate.findViewById(R.id.edt_name);
        btnEditText.setInputType(262145);
        btnEditText.setText(this.f655k);
        btnEditText.setOnBtnClickListener(this);
        ((Button) inflate.findViewById(R.id.btn_path)).setOnClickListener(this);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cb_deletefile);
        if (b.d.K(i2, 4)) {
            checkBox.setEnabled(false);
            checkBox.setChecked(false);
        }
        Spinner spinner = (Spinner) inflate.findViewById(R.id.spn_level);
        b0.j jVar = new b0.j(context);
        this.f657m = jVar;
        for (String str3 : context.getResources().getStringArray(R.array.CMP_LIST_LEVELS)) {
            jVar.f193b.add(str3);
            jVar.f194c.add(Boolean.TRUE);
        }
        spinner.setAdapter((SpinnerAdapter) jVar);
        Spinner spinner2 = (Spinner) inflate.findViewById(R.id.spn_encrypt);
        EditPassword editPassword = (EditPassword) inflate.findViewById(R.id.edt_password);
        editPassword.setHint(R.string.CMP_ENTER_PASSWORD);
        editPassword.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1024)});
        Spinner spinner3 = (Spinner) inflate.findViewById(R.id.spn_format);
        if (b.d.K(i2, 2) && !b.d.K(i2, 1)) {
            String str4 = this.f655k;
            int lastIndexOf = str4.lastIndexOf(46);
            if (lastIndexOf > 0) {
                str2 = u0.h.i(str4.substring(lastIndexOf));
            } else {
                str2 = null;
            }
            if (".tar".equals(str2)) {
                ArrayAdapter<CharSequence> createFromResource = ArrayAdapter.createFromResource(context, R.array.CMP_LIST_FORMATS_TAR, 17367048);
                createFromResource.setDropDownViewResource(17367049);
                spinner3.setAdapter((SpinnerAdapter) createFromResource);
            }
        } else {
            ArrayAdapter<CharSequence> createFromResource2 = ArrayAdapter.createFromResource(context, R.array.CMP_LIST_FORMATS_ANY, 17367048);
            createFromResource2.setDropDownViewResource(17367049);
            spinner3.setAdapter((SpinnerAdapter) createFromResource2);
        }
        this.f658n = new b0.j(context);
        r(context, null);
        ((Spinner) inflate.findViewById(R.id.spn_split)).setOnItemSelectedListener(new e(this));
        CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.cb_separate);
        checkBox2.setOnCheckedChangeListener(this);
        checkBox2.setEnabled(!b.d.K(i2, 2));
        checkBox.setChecked(false);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String string = defaultSharedPreferences.getString("sCompressDefType", "7z");
        int i5 = defaultSharedPreferences.getInt("iCompressDefLevel", 3);
        int i6 = defaultSharedPreferences.getInt("iCompressDefEncrypt", 0);
        int count = spinner3.getCount();
        while (true) {
            if (i4 >= count) {
                break;
            } else if (string.equals(spinner3.getItemAtPosition(i4).toString())) {
                spinner3.setSelection(i4);
                u(context, i4);
                break;
            } else {
                i4++;
            }
        }
        if (i5 < spinner.getCount() && i5 >= 0) {
            spinner.setSelection(i5);
        }
        if (i6 < spinner2.getCount() && i6 >= 0) {
            spinner2.setSelection(i6);
        }
        spinner3.setOnItemSelectedListener(new f(this));
        builder.setPositiveButton(R.string.BTN_OK, this);
        builder.setNegativeButton(R.string.BTN_CANCEL, this);
        builder.setOnCancelListener(this);
        this.f651g = builder.create();
        a();
    }

    public static String t(String str) {
        String i2 = u0.h.i(str);
        char c2 = 65535;
        switch (i2.hashCode()) {
            case -493966318:
                if (i2.equals("tar.zstd")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3189082:
                if (i2.equals("gzip")) {
                    c2 = 1;
                    break;
                }
                break;
            case 3748713:
                if (i2.equals("zstd")) {
                    c2 = 2;
                    break;
                }
                break;
            case 94243987:
                if (i2.equals("bzip2")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return ".tar.zst";
            case 1:
                return ".gz";
            case 2:
                return ".zst";
            case 3:
                return ".bz2";
            default:
                return ".".concat(i2);
        }
    }

    @Override // f0.i.c
    public final boolean b(i iVar) {
        g0.h v2;
        if (this.f651g == null) {
            return false;
        }
        if (iVar.k() == 7) {
            p pVar = (p) iVar;
            ScrollView scrollView = this.f653i;
            EditText editText = (EditText) scrollView.findViewById(R.id.edt_name);
            if (editText == null || (v2 = pVar.v()) == null) {
                return false;
            }
            String str = pVar.f733m;
            if (str == null) {
                String obj = editText.getText().toString();
                String str2 = v2.r() + '/' + b.d.y(obj);
                editText.setText(str2);
                editText.setSelection(str2.length());
                return true;
            }
            String str3 = v2.r() + '/' + str;
            this.f664t = str3;
            editText.setText(str3);
            Spinner spinner = (Spinner) scrollView.findViewById(R.id.spn_format);
            String s2 = b.d.s(str);
            int count = spinner.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                if (spinner.getItemAtPosition(i2) != null && s2.equals(spinner.getItemAtPosition(i2).toString())) {
                    spinner.setSelection(i2);
                    return true;
                }
            }
            return true;
        }
        return true;
    }

    @Override // f0.i
    public final void d() {
        AlertDialog alertDialog = this.f651g;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f651g = null;
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 5;
    }

    @Override // f0.i
    public final void m(Context context, Configuration configuration) {
        int i2;
        if (configuration.orientation == 2 && (configuration.screenLayout & 15) < 3) {
            i2 = R.layout.dlg_compress_land;
        } else {
            i2 = R.layout.dlg_compress;
        }
        if (this.f652h == i2) {
            return;
        }
        this.f652h = i2;
        View inflate = LayoutInflater.from(context).inflate(this.f652h, (ViewGroup) null, false);
        ScrollView scrollView = this.f653i;
        i.l(scrollView, inflate);
        ((CheckBox) inflate.findViewById(R.id.cb_separate)).setOnCheckedChangeListener(this);
        ((Button) inflate.findViewById(R.id.btn_path)).setOnClickListener(this);
        ((BtnEditText) inflate.findViewById(R.id.edt_name)).setOnBtnClickListener(this);
        scrollView.removeAllViews();
        scrollView.addView(inflate);
        y0.d dVar = this.f654j;
        if (dVar != null) {
            dVar.a();
            this.f654j = null;
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        i.b bVar = this.f668a;
        if (bVar != null) {
            bVar.a(this);
        }
        this.f651g = null;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        int lastIndexOf;
        ScrollView scrollView = this.f653i;
        BtnEditText btnEditText = (BtnEditText) scrollView.findViewById(R.id.edt_name);
        Spinner spinner = (Spinner) scrollView.findViewById(R.id.spn_format);
        String str = this.f655k;
        if (z2) {
            String str2 = "<name>";
            if (str.lastIndexOf(47) >= 0) {
                str2 = str.substring(0, lastIndexOf + 1) + "<name>";
            }
            btnEditText.setText(str2);
            btnEditText.setButton(R.drawable.l_help);
        } else {
            btnEditText.setText(str);
            btnEditText.setButton(0);
        }
        this.f660p = -1;
        u(null, spinner.getSelectedItemPosition());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.content.DialogInterface r28, int r29) {
        /*
            Method dump skipped, instructions count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.h.onClick(android.content.DialogInterface, int):void");
    }

    public final void r(Context context, String str) {
        b0.j jVar = this.f658n;
        jVar.f193b.clear();
        jVar.f194c.clear();
        jVar.a(context.getResources().getString(R.string.CMP_SPLIT_NO));
        jVar.a("5" + u0.h.f1990b);
        jVar.a("10" + u0.h.f1990b);
        jVar.a("24" + u0.h.f1990b);
        jVar.a("50" + u0.h.f1990b);
        jVar.a("100" + u0.h.f1990b);
        this.f656l = jVar.getCount();
        jVar.a(context.getResources().getString(R.string.CMP_SPLIT_OVER_SIZE));
        if (str != null) {
            jVar.a(str);
        }
        Spinner spinner = (Spinner) this.f653i.findViewById(R.id.spn_split);
        spinner.setAdapter((SpinnerAdapter) jVar);
        if (str != null) {
            spinner.setSelection(jVar.getCount() - 1);
        } else {
            spinner.setSelection(0);
        }
    }

    public final boolean s() {
        return this.f661q && !b.d.K(this.f665u, 4);
    }

    public final void u(Context context, int i2) {
        Context context2;
        String Z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i3;
        if (this.f660p == i2) {
            return;
        }
        if (context == null) {
            AlertDialog alertDialog = this.f651g;
            if (alertDialog != null) {
                context2 = alertDialog.getContext();
            } else {
                context2 = ZApp.f1281c;
            }
        } else {
            context2 = context;
        }
        EditText editText = (EditText) this.f653i.findViewById(R.id.edt_name);
        Spinner spinner = (Spinner) this.f653i.findViewById(R.id.spn_format);
        Spinner spinner2 = (Spinner) this.f653i.findViewById(R.id.spn_encrypt);
        EditPassword editPassword = (EditPassword) this.f653i.findViewById(R.id.edt_password);
        Spinner spinner3 = (Spinner) this.f653i.findViewById(R.id.spn_split);
        Spinner spinner4 = (Spinner) this.f653i.findViewById(R.id.spn_level);
        if (this.f660p >= 0) {
            String obj = editText.getText().toString();
            String t2 = t(spinner.getItemAtPosition(this.f660p).toString());
            if (obj.endsWith(t2)) {
                Z = obj.substring(0, obj.length() - t2.length());
            } else {
                Z = b.d.Z(editText.getText().toString());
            }
        } else {
            Z = b.d.Z(editText.getText().toString());
        }
        if (Z.equals(this.f655k)) {
            Z = b.d.Z(Z);
        }
        String obj2 = spinner.getItemAtPosition(i2).toString();
        String t3 = t(obj2);
        String i4 = u0.h.i(obj2);
        if (!i4.equals("xz") && !i4.equals("bzip2") && !i4.equals("gzip") && !i4.equals("lz4") && !i4.equals("zstd")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            if (b.d.Z(this.f655k).equals(Z)) {
                str = this.f655k + t3;
            } else {
                str = Z + t3;
            }
        } else {
            str = Z + t3;
        }
        editText.setText(str);
        if (i2 <= 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        spinner2.setEnabled(z3);
        if (i2 <= 1) {
            if (i2 == 0) {
                i3 = R.array.CMP_LIST_ENCRYPT_7Z;
            } else {
                i3 = R.array.CMP_LIST_ENCRYPT_ZIP;
            }
            ArrayAdapter<CharSequence> createFromResource = ArrayAdapter.createFromResource(context2, i3, 17367048);
            createFromResource.setDropDownViewResource(17367049);
            spinner2.setAdapter((SpinnerAdapter) createFromResource);
        }
        if (i2 <= 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        editPassword.setEnabled(z4);
        if (i2 <= 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        spinner3.setEnabled(z5);
        if (i2 != 2) {
            z6 = true;
        } else {
            z6 = false;
        }
        spinner4.setEnabled(z6);
        b0.j jVar = this.f657m;
        int i5 = 3;
        if (jVar != null) {
            ArrayList arrayList = jVar.f194c;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.set(i6, Boolean.TRUE);
            }
            String i7 = u0.h.i(obj2);
            if (i7.equals("lz4")) {
                z7 = false;
                jVar.b(0);
            } else {
                z7 = false;
            }
            if (!i7.equals("xz") && !i7.equals("tar.xz")) {
                z8 = z7;
            } else {
                z8 = true;
            }
            if ((z8 || i7.equals("7z")) && !s0.b.f(1)) {
                int f2 = d0.b.f(z8);
                if (f2 < 9) {
                    jVar.b(5);
                }
                if (f2 < 7) {
                    jVar.b(4);
                }
                if (f2 < 5) {
                    jVar.b(3);
                }
                if (f2 < 3) {
                    jVar.b(2);
                }
            }
        }
        try {
            if (i2 == 0) {
                i5 = (s0.b.f1885f & 61440) >> 12;
            } else if (i2 == 1) {
                i5 = (s0.b.f1885f & 983040) >> 16;
            }
            spinner4.setSelection((i5 + 1) / 2);
        } catch (Exception unused) {
        }
        this.f660p = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f651g == null || view == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.btn_path) {
            p pVar = new p(this.f673f, this.f651g.getContext());
            boolean j2 = s0.b.j();
            if (pVar.f727g != null) {
                ((FSSelect) pVar.f729i.findViewById(R.id.fss_file_list)).setRootSupport(j2);
            }
            pVar.f670c = this.f670c;
            pVar.f669b = this;
            pVar.x();
        } else if (id == R.id.edt_name) {
            try {
                Context context = this.f651g.getContext();
                y0.d dVar = new y0.d(context, view, 80, context.getString(R.string.HELP_ARCHIVE_NAME), 0, 0);
                this.f654j = dVar;
                dVar.f2142f.showAtLocation(view, 80, 0, 0);
                dVar.f2141e.getViewTreeObserver().addOnPreDrawListener(dVar);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
