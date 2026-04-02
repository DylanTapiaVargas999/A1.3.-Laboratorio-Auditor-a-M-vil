package ru.zdevs.zarchiver.ui.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.preference.DialogPreference;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListPopupWindow;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import b.d;
import b0.e;
import g0.h;
import java.io.File;
import java.util.Locale;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ui.FSSelect;
import w0.c;
/* loaded from: classes.dex */
public class FileSelectPreference extends DialogPreference implements FSSelect.b, FSSelect.c, View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final int f1793a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1794b;

    /* renamed from: c  reason: collision with root package name */
    public View f1795c;

    /* renamed from: d  reason: collision with root package name */
    public FSSelect f1796d;

    /* renamed from: e  reason: collision with root package name */
    public ListPopupWindow f1797e;

    /* renamed from: f  reason: collision with root package name */
    public int f1798f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1799g;

    /* renamed from: h  reason: collision with root package name */
    public String[] f1800h;

    /* loaded from: classes.dex */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            e eVar;
            if (adapterView == null || (eVar = (e) adapterView.getItemAtPosition(i2)) == null) {
                return;
            }
            FileSelectPreference fileSelectPreference = FileSelectPreference.this;
            fileSelectPreference.f1796d.setPath(new h(eVar.f167c));
            ListPopupWindow listPopupWindow = fileSelectPreference.f1797e;
            if (listPopupWindow != null) {
                listPopupWindow.dismiss();
                fileSelectPreference.f1797e = null;
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements PopupWindow.OnDismissListener {
        public b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            FileSelectPreference.this.f1797e = null;
        }
    }

    public FileSelectPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f103i);
        if (obtainStyledAttributes != null) {
            this.f1793a = obtainStyledAttributes.getInteger(1, 3);
            this.f1794b = obtainStyledAttributes.getString(0);
            obtainStyledAttributes.recycle();
        } else {
            this.f1793a = 3;
            this.f1794b = null;
        }
        int i2 = this.f1793a;
        if (i2 == 3 || i2 == 0) {
            setPositiveButtonText((CharSequence) null);
        }
        String str = this.f1794b;
        if (str != null && str.contains("$SD$")) {
            this.f1794b = this.f1794b.replace("$SD$", c.i().f2054b);
        }
    }

    public final void a(int i2) {
        File file = new File(this.f1800h[i2]);
        if (file.exists()) {
            if (file.isDirectory()) {
                this.f1796d.setPath(new h(file.getAbsolutePath()));
                return;
            } else {
                this.f1796d.setPath(new h(file.getParentFile().getAbsolutePath()));
                return;
            }
        }
        this.f1800h[i2] = c.i().f2054b;
        this.f1796d.setPath(new h(this.f1800h[i2]));
    }

    public final void b(RadioGroup radioGroup, int i2) {
        ((RadioButton) radioGroup.getChildAt(i2)).setText(String.format(Locale.getDefault(), "%d: %s", Integer.valueOf(i2 + 1), this.f1800h[i2]));
    }

    @Override // android.preference.Preference
    public final void onBindView(View view) {
        String persistedString = getPersistedString(this.f1794b);
        if (persistedString != null) {
            setSummary(persistedString.replace(";#;", "\n"));
        }
        super.onBindView(view);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        boolean z3;
        RadioGroup radioGroup = (RadioGroup) this.f1795c.findViewById(R.id.tabSelection);
        if (compoundButton.getId() == R.id.samePath) {
            this.f1799g = z2;
            for (int i2 = 0; i2 < radioGroup.getChildCount(); i2++) {
                RadioButton radioButton = (RadioButton) radioGroup.getChildAt(i2);
                if (this.f1799g) {
                    radioButton.setVisibility(8);
                } else {
                    if (i2 != 0) {
                        b(radioGroup, i2);
                    }
                    if (i2 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    radioButton.setSelected(z3);
                    radioButton.setVisibility(0);
                }
            }
        } else if (z2) {
            for (int i3 = 0; i3 < radioGroup.getChildCount(); i3++) {
                RadioButton radioButton2 = (RadioButton) radioGroup.getChildAt(i3);
                if (radioButton2 == compoundButton) {
                    this.f1798f = i3;
                    a(i3);
                } else {
                    radioButton2.setChecked(false);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.rlNavigation);
        ListPopupWindow listPopupWindow = new ListPopupWindow(view.getContext());
        this.f1797e = listPopupWindow;
        listPopupWindow.setAnchorView(relativeLayout);
        this.f1797e.setAdapter(new b0.d(view.getContext(), true, false));
        this.f1797e.setContentWidth((relativeLayout.getWidth() - relativeLayout.getPaddingLeft()) - relativeLayout.getPaddingRight());
        this.f1797e.setOnItemClickListener(new a());
        this.f1797e.setOnDismissListener(new b());
        this.f1797e.setModal(true);
        this.f1797e.show();
    }

    @Override // android.preference.DialogPreference
    public final View onCreateDialogView() {
        boolean z2;
        int i2;
        super.onCreateDialogView();
        if (this.f1793a == 2 && getSharedPreferences().getBoolean("iTwoTab", false)) {
            this.f1800h = new String[2];
        } else {
            this.f1800h = new String[1];
        }
        this.f1798f = 0;
        this.f1799g = true;
        this.f1800h[0] = getPersistedString(this.f1794b);
        String[] strArr = this.f1800h;
        if (strArr[0] == null) {
            strArr[0] = c.i().f2054b;
        }
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_select_file, (ViewGroup) null, false);
        this.f1795c = inflate;
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.samePath);
        RadioGroup radioGroup = (RadioGroup) this.f1795c.findViewById(R.id.tabSelection);
        String[] strArr2 = this.f1800h;
        if (strArr2.length > 1) {
            if (strArr2[0].contains(";#;")) {
                String[] g2 = u0.h.g(this.f1800h[0]);
                if (g2.length == 2) {
                    String[] strArr3 = this.f1800h;
                    strArr3[0] = g2[0];
                    strArr3[1] = g2[1];
                    this.f1799g = false;
                }
            }
            String[] strArr4 = this.f1800h;
            if (strArr4[1] == null) {
                strArr4[1] = strArr4[0];
            }
            checkBox.setChecked(this.f1799g);
            checkBox.setOnCheckedChangeListener(this);
            for (int i3 = 0; i3 < this.f1800h.length; i3++) {
                RadioButton radioButton = new RadioButton(radioGroup.getContext());
                if (i3 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                radioButton.setChecked(z2);
                if (this.f1799g) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                radioButton.setVisibility(i2);
                radioButton.setOnCheckedChangeListener(this);
                radioGroup.addView(radioButton);
                b(radioGroup, i3);
            }
        } else {
            checkBox.setVisibility(8);
            radioGroup.setVisibility(8);
        }
        ((RelativeLayout) this.f1795c.findViewById(R.id.rlNavigation)).setOnClickListener(this);
        FSSelect fSSelect = (FSSelect) this.f1795c.findViewById(R.id.fs_select);
        this.f1796d = fSSelect;
        fSSelect.setOnFileClickListener(this);
        this.f1796d.setOnPathChangeListener(this);
        this.f1796d.setEmptyText((TextView) this.f1795c.findViewById(R.id.tv_empty_list));
        this.f1796d.c();
        a(this.f1798f);
        return this.f1795c;
    }

    @Override // android.preference.DialogPreference
    public final void onDialogClosed(boolean z2) {
        String[] strArr;
        super.onDialogClosed(z2);
        ListPopupWindow listPopupWindow = this.f1797e;
        String str = null;
        if (listPopupWindow != null) {
            listPopupWindow.dismiss();
            this.f1797e = null;
        }
        this.f1796d.d();
        if (!z2) {
            return;
        }
        String[] strArr2 = this.f1800h;
        if (strArr2.length > 1 && !strArr2[0].equals(strArr2[1]) && !this.f1799g) {
            for (String str2 : this.f1800h) {
                if (str == null) {
                    str = str2;
                } else {
                    str = str + ";#;" + str2;
                }
            }
        } else {
            String[] strArr3 = this.f1800h;
            str = this.f1796d.getPath().r();
            strArr3[0] = str;
        }
        if (shouldPersist()) {
            persistString(str);
        }
        setSummary(str);
        notifyChanged();
    }

    @Override // ru.zdevs.zarchiver.ui.FSSelect.b
    public void onFileSelect(String str, String str2, int i2) {
        String i3 = d.i(str, str2);
        int i4 = this.f1793a;
        if (i4 != 1 && i4 != 2) {
            if (i4 == 0) {
                if (i2 != 9) {
                    return;
                }
                try {
                    Drawable createFromPath = Drawable.createFromPath(i3);
                    if ((createFromPath instanceof BitmapDrawable) && ((BitmapDrawable) createFromPath).getBitmap().getByteCount() > Math.max(d.i0(104857600, u0.b.a("ro.hwui.max_texture_allocation_size")), 104857600) / 3) {
                        ZApp.j("The image is too big!");
                        return;
                    }
                } catch (Exception unused) {
                    ZApp.j("The image is not correct");
                    return;
                }
            }
            this.f1800h[0] = i3;
            if (shouldPersist()) {
                persistString(this.f1800h[0]);
            }
            setSummary(this.f1800h[0]);
            notifyChanged();
            getDialog().dismiss();
        }
    }

    @Override // ru.zdevs.zarchiver.ui.FSSelect.c
    public void onPathChange(h hVar) {
        int i2;
        String r2 = hVar.r();
        this.f1800h[this.f1798f] = r2;
        int lastIndexOf = r2.lastIndexOf(47);
        String str = "/";
        if (lastIndexOf >= 0 && r2.length() > (i2 = lastIndexOf + 1)) {
            String substring = r2.substring(i2);
            if (lastIndexOf > 0) {
                str = r2.substring(0, lastIndexOf);
            }
            r2 = substring;
        }
        TextView textView = (TextView) this.f1795c.findViewById(R.id.nTitle);
        TextView textView2 = (TextView) this.f1795c.findViewById(R.id.nSubtitle);
        if (textView2 != null) {
            try {
                textView2.setText(str);
            } catch (ArrayIndexOutOfBoundsException unused) {
                textView2.setEllipsize(null);
                textView2.setGravity(8388613);
                textView2.setText(str);
            }
        }
        if (textView != null) {
            textView.setText(r2);
        }
        if (this.f1800h.length > 1) {
            RadioGroup radioGroup = (RadioGroup) this.f1795c.findViewById(R.id.tabSelection);
            if (this.f1798f < radioGroup.getChildCount()) {
                b(radioGroup, this.f1798f);
            }
        }
    }
}
