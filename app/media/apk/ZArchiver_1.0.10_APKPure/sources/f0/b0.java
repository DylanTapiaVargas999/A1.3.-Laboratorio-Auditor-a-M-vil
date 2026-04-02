package f0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import f0.i;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class b0 extends i implements DialogInterface.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f635g;

    public b0(ru.zdevs.zarchiver.d dVar, Context context) {
        this.f673f = dVar;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.RTW_TTL_WARNING);
        builder.setView(LayoutInflater.from(context).inflate(R.layout.dlg_root_wrn, (ViewGroup) null, false));
        builder.setPositiveButton(R.string.BTN_OK, this);
        builder.setNegativeButton(R.string.BTN_CANCEL, this);
        builder.setCancelable(false);
        AlertDialog create = builder.create();
        this.f635g = create;
        create.setCanceledOnTouchOutside(false);
        a();
    }

    @Override // f0.i
    public final void d() {
        AlertDialog alertDialog = this.f635g;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f635g = null;
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 15;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        CheckBox checkBox;
        i.b bVar;
        i.c cVar;
        if (i2 == -1 && (cVar = this.f669b) != null) {
            cVar.b(this);
        }
        if (i2 == -2 && (bVar = this.f668a) != null) {
            bVar.a(this);
        }
        AlertDialog alertDialog = this.f635g;
        if (alertDialog != null && (checkBox = (CheckBox) alertDialog.findViewById(R.id.cbDontShow)) != null && checkBox.isChecked()) {
            s0.b.o(this.f635g.getContext(), 32);
        }
        d();
    }
}
