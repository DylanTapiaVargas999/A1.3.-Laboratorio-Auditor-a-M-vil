package f0;

import android.app.Dialog;
import android.content.DialogInterface;
/* loaded from: classes.dex */
public final class u implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f752a;

    public u(v vVar) {
        this.f752a = vVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        Dialog dialog = this.f752a.f754g;
        if (dialog != null) {
            dialog.cancel();
        }
    }
}
