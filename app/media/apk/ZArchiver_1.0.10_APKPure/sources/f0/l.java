package f0;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.Button;
/* loaded from: classes.dex */
public final class l implements DialogInterface.OnShowListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f682a;

    public l(m mVar) {
        this.f682a = mVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        m mVar = this.f682a;
        AlertDialog alertDialog = mVar.f683g;
        Button button = ((AlertDialog) dialogInterface).getButton(-1);
        if (button != null) {
            button.setOnClickListener(mVar);
        }
    }
}
