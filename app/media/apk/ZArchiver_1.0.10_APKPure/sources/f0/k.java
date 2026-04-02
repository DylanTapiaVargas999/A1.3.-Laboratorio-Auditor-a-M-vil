package f0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import f0.i;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ui.text.EditPassword;
/* loaded from: classes.dex */
public final class k extends i implements DialogInterface.OnCancelListener, DialogInterface.OnClickListener, View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f679g;

    /* renamed from: h  reason: collision with root package name */
    public y0.d f680h;

    /* renamed from: i  reason: collision with root package name */
    public String f681i;

    public k(ru.zdevs.zarchiver.d dVar, Context context) {
        boolean z2;
        this.f673f = dVar;
        this.f680h = null;
        this.f681i = "";
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.PWD_TTL_PASSWORD);
        View inflate = LayoutInflater.from(context).inflate(R.layout.dlg_enter_pwd, (ViewGroup) null, false);
        builder.setView(inflate);
        EditPassword editPassword = (EditPassword) inflate.findViewById(R.id.edt_text);
        editPassword.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1024)});
        if (editPassword.requestFocus() && ((InputMethodManager) editPassword.getContext().getSystemService("input_method")).showSoftInput(editPassword, 1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        editPassword.f1823a = true ^ z2;
        builder.setPositiveButton(R.string.BTN_OK, this);
        builder.setNegativeButton(R.string.BTN_CANCEL, this);
        builder.setNeutralButton("help", (DialogInterface.OnClickListener) null);
        builder.setOnCancelListener(this);
        AlertDialog create = builder.create();
        this.f679g = create;
        create.setCanceledOnTouchOutside(false);
        this.f679g.setOnShowListener(new j(this, context));
        a();
    }

    @Override // f0.i
    public final void d() {
        AlertDialog alertDialog = this.f679g;
        if (alertDialog != null) {
            EditText editText = (EditText) alertDialog.findViewById(R.id.edt_text);
            if (editText != null) {
                this.f681i = editText.getText().toString();
            }
            this.f679g.dismiss();
            this.f679g = null;
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 12;
    }

    @Override // f0.i
    public final void m(Context context, Configuration configuration) {
        y0.d dVar = this.f680h;
        if (dVar != null) {
            dVar.a();
            this.f680h = null;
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

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        i.b bVar;
        i.c cVar;
        EditText editText;
        AlertDialog alertDialog = this.f679g;
        if (alertDialog != null && (editText = (EditText) alertDialog.findViewById(R.id.edt_text)) != null) {
            this.f681i = editText.getText().toString();
        }
        if (i2 == -1 && (cVar = this.f669b) != null) {
            cVar.b(this);
        } else if (i2 == -2 && (bVar = this.f668a) != null) {
            bVar.a(this);
        }
        d();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }
}
