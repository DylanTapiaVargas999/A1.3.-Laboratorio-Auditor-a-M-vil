package f0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import f0.i;
import g0.e;
import java.util.Locale;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class x extends i implements DialogInterface.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: m  reason: collision with root package name */
    public static final int[] f765m;

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f766n;

    /* renamed from: o  reason: collision with root package name */
    public static final int[] f767o;

    /* renamed from: p  reason: collision with root package name */
    public static final int[][] f768p;

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f769g;

    /* renamed from: h  reason: collision with root package name */
    public final g0.h[] f770h;

    /* renamed from: i  reason: collision with root package name */
    public final String[] f771i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f772j;

    /* renamed from: k  reason: collision with root package name */
    public c f773k;

    /* renamed from: l  reason: collision with root package name */
    public c f774l;

    /* loaded from: classes.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            x.r(x.this);
        }
    }

    /* loaded from: classes.dex */
    public class b implements DialogInterface.OnShowListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            x xVar = x.this;
            AlertDialog alertDialog = xVar.f769g;
            xVar.f772j = true;
            x.r(xVar);
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public int f777a = 0;

        /* renamed from: b  reason: collision with root package name */
        public int f778b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f779c = -1;

        /* renamed from: d  reason: collision with root package name */
        public int f780d = -1;
    }

    static {
        int[] iArr = {R.id.cbUserX, R.id.cbUserW, R.id.cbUserR};
        f765m = iArr;
        int[] iArr2 = {R.id.cbGroupX, R.id.cbGroupW, R.id.cbGroupR};
        f766n = iArr2;
        int[] iArr3 = {R.id.cbOtherX, R.id.cbOtherW, R.id.cbOtherR};
        f767o = iArr3;
        f768p = new int[][]{iArr, iArr2, iArr3};
    }

    public x(ru.zdevs.zarchiver.d dVar, Context context, g0.h hVar, String[] strArr) {
        this.f673f = dVar;
        this.f770h = new g0.h[]{hVar};
        this.f771i = (String[]) strArr.clone();
        u();
        s(context);
        a();
    }

    public static void r(x xVar) {
        if (xVar.f769g != null && xVar.f772j) {
            xVar.f772j = false;
            int[] iArr = f765m;
            for (int i2 = 0; i2 < 3; i2++) {
                ((CheckBox) xVar.f769g.findViewById(iArr[i2])).setChecked(false);
            }
            int[] iArr2 = f766n;
            for (int i3 = 0; i3 < 3; i3++) {
                ((CheckBox) xVar.f769g.findViewById(iArr2[i3])).setChecked(false);
            }
            int[] iArr3 = f767o;
            for (int i4 = 0; i4 < 3; i4++) {
                ((CheckBox) xVar.f769g.findViewById(iArr3[i4])).setChecked(false);
            }
            EditText editText = (EditText) xVar.f769g.findViewById(R.id.etPermissions);
            String obj = editText.getText().toString();
            if (obj.contains("8") || obj.contains("9")) {
                int selectionStart = editText.getSelectionStart();
                obj = obj.replace('8', '7').replace('9', '7');
                editText.setText(obj);
                editText.setSelection(selectionStart, selectionStart);
            }
            try {
                int parseInt = Integer.parseInt(obj);
                for (int i5 = 0; i5 < 3; i5++) {
                    int i6 = parseInt % 10;
                    parseInt /= 10;
                    int i7 = 0;
                    for (int i8 = 1; i8 <= 4; i8 <<= 1) {
                        if ((i6 & i8) == i8) {
                            ((CheckBox) xVar.f769g.findViewById(f768p[2 - i5][i7])).setChecked(true);
                        }
                        i7++;
                    }
                }
                xVar.v();
                xVar.f772j = true;
            } catch (Exception unused) {
                xVar.f772j = true;
            }
        }
    }

    @Override // f0.i
    public final void d() {
        AlertDialog alertDialog = this.f769g;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f769g = null;
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 16;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        if (this.f769g != null && this.f772j) {
            this.f772j = false;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 < 3) {
                    int i4 = 0;
                    for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                        if (((CheckBox) this.f769g.findViewById(f768p[i2][i4])).isChecked()) {
                            i3 += i5;
                        }
                        i4++;
                    }
                    if (i2 != 2) {
                        i3 *= 10;
                    }
                    i2++;
                } else {
                    ((EditText) this.f769g.findViewById(R.id.etPermissions)).setText(String.format(Locale.getDefault(), "%1$03d", Integer.valueOf(i3)));
                    v();
                    this.f772j = true;
                    return;
                }
            }
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        i.b bVar;
        i.c cVar;
        AlertDialog alertDialog = this.f769g;
        if (alertDialog != null) {
            try {
                this.f773k.f778b = Integer.parseInt(((EditText) alertDialog.findViewById(R.id.etPermissions)).getText().toString());
            } catch (Exception unused) {
            }
            try {
                this.f773k.f779c = Integer.parseInt(((EditText) this.f769g.findViewById(R.id.etUid)).getText().toString());
            } catch (Exception unused2) {
            }
            try {
                this.f773k.f780d = Integer.parseInt(((EditText) this.f769g.findViewById(R.id.etGid)).getText().toString());
            } catch (Exception unused3) {
            }
        }
        if (i2 == -1 && (cVar = this.f669b) != null) {
            cVar.b(this);
        }
        if (i2 == -2 && (bVar = this.f668a) != null) {
            bVar.a(this);
        }
        d();
    }

    public final void s(Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.SPD_TTL_PERMISSIONS);
        View inflate = LayoutInflater.from(context).inflate(R.layout.dlg_permissions, (ViewGroup) null, false);
        builder.setView(inflate);
        int[] iArr = f765m;
        for (int i2 = 0; i2 < 3; i2++) {
            ((CheckBox) inflate.findViewById(iArr[i2])).setOnCheckedChangeListener(this);
        }
        int[] iArr2 = f766n;
        for (int i3 = 0; i3 < 3; i3++) {
            ((CheckBox) inflate.findViewById(iArr2[i3])).setOnCheckedChangeListener(this);
        }
        int[] iArr3 = f767o;
        for (int i4 = 0; i4 < 3; i4++) {
            ((CheckBox) inflate.findViewById(iArr3[i4])).setOnCheckedChangeListener(this);
        }
        EditText editText = (EditText) inflate.findViewById(R.id.etPermissions);
        editText.setText(String.format(Locale.getDefault(), "%1$03d", Integer.valueOf(this.f773k.f778b)));
        editText.addTextChangedListener(new a());
        ((EditText) inflate.findViewById(R.id.etUid)).setText(String.format(Locale.getDefault(), "%1$d", Integer.valueOf(this.f773k.f779c)));
        ((EditText) inflate.findViewById(R.id.etGid)).setText(String.format(Locale.getDefault(), "%1$d", Integer.valueOf(this.f773k.f780d)));
        TextView textView = (TextView) inflate.findViewById(R.id.tvFileName);
        String[] strArr = this.f771i;
        if (strArr.length == 1) {
            textView.setText(strArr[0]);
        } else {
            textView.setText(context.getResources().getQuantityString(R.plurals.FINFO_FILE_COUNT, strArr.length, Integer.valueOf(strArr.length)));
        }
        builder.setPositiveButton(R.string.BTN_OK, this);
        builder.setNegativeButton(R.string.BTN_CANCEL, this);
        builder.setCancelable(false);
        AlertDialog create = builder.create();
        this.f769g = create;
        create.setCanceledOnTouchOutside(false);
        this.f769g.setOnShowListener(new b());
    }

    public final c t() {
        c cVar = this.f773k;
        cVar.f777a = 0;
        int i2 = cVar.f778b;
        c cVar2 = this.f774l;
        if (i2 != cVar2.f778b) {
            cVar.f777a = 0 | 1;
        }
        if (cVar.f780d != cVar2.f780d || cVar.f779c != cVar2.f779c) {
            cVar.f777a |= 2;
        }
        return cVar;
    }

    public final void u() {
        g0.h hVar;
        e.b l2;
        this.f773k = new c();
        this.f774l = new c();
        n0.a aVar = null;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            String[] strArr = this.f771i;
            if (i2 >= strArr.length) {
                break;
            }
            g0.h[] hVarArr = this.f770h;
            int i4 = 1;
            if (hVarArr.length > 1) {
                hVar = new g0.h(strArr[i2], hVarArr[i2]);
            } else {
                hVar = new g0.h(strArr[i2], hVarArr[0]);
            }
            if (aVar != null) {
                l2 = i0.c.l(aVar, hVar.toFile());
            } else if (s0.b.i(hVar.f923c)) {
                aVar = n0.a.c(s0.b.f1892m);
                l2 = i0.c.l(aVar, hVar.toFile());
            } else {
                i2++;
            }
            if (l2 != null) {
                int i02 = b.d.i0(-1, l2.f910h);
                c cVar = this.f773k;
                int i5 = cVar.f779c;
                if (i5 == -1 || i5 > i02) {
                    cVar.f779c = i02;
                }
                int i03 = b.d.i0(-1, l2.f909g);
                c cVar2 = this.f773k;
                int i6 = cVar2.f780d;
                if (i6 == -1 || i6 > i03) {
                    cVar2.f780d = i03;
                }
                int i7 = 10;
                for (int i8 = 0; i8 < 3; i8++) {
                    int i9 = (i3 % i7) / i4;
                    int i10 = (l2.f911i % i7) / i4;
                    if (i9 < i10) {
                        i3 = (i3 - (i9 * i4)) + (i10 * i4);
                    }
                    i4 *= 10;
                    i7 *= 10;
                }
            }
            i2++;
        }
        c cVar3 = this.f773k;
        cVar3.f778b = i3;
        c cVar4 = this.f774l;
        cVar4.getClass();
        cVar4.f778b = cVar3.f778b;
        cVar4.f779c = cVar3.f779c;
        cVar4.f780d = cVar3.f780d;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final void v() {
        int i2;
        AlertDialog alertDialog = this.f769g;
        if (alertDialog == null) {
            return;
        }
        try {
            i2 = Integer.parseInt(((EditText) alertDialog.findViewById(R.id.etPermissions)).getText().toString());
        } catch (Exception unused) {
            i2 = 0;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = i2 % 10;
            i2 /= 10;
            if ((i4 & 1) == 1) {
                sb.insert(0, 'x');
            } else {
                sb.insert(0, '-');
            }
            if ((i4 & 2) == 2) {
                sb.insert(0, 'w');
            } else {
                sb.insert(0, '-');
            }
            if ((i4 & 4) == 4) {
                sb.insert(0, 'r');
            } else {
                sb.insert(0, '-');
            }
            sb.insert(0, ' ');
        }
        TextView textView = (TextView) this.f769g.findViewById(R.id.tvPermissionsText);
        if (textView != null) {
            textView.setText(sb.toString());
        }
    }

    public x(ru.zdevs.zarchiver.d dVar, Context context, g0.h[] hVarArr, String[] strArr) {
        this.f673f = dVar;
        this.f770h = (g0.h[]) hVarArr.clone();
        this.f771i = (String[]) strArr.clone();
        u();
        s(context);
        a();
    }
}
