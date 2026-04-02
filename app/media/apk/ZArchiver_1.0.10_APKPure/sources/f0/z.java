package f0;

import android.app.AlertDialog;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
/* loaded from: classes.dex */
public final class z implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CheckBox f784a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a0 f785b;

    public z(a0 a0Var, CheckBox checkBox) {
        this.f785b = a0Var;
        this.f784a = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Window window;
        AlertDialog alertDialog = this.f785b.f620g;
        if (alertDialog == null || (window = alertDialog.getWindow()) == null) {
            return;
        }
        if (this.f784a.isChecked()) {
            window.addFlags(128);
        } else {
            window.clearFlags(128);
        }
    }
}
