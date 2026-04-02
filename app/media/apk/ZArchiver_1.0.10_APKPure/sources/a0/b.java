package a0;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.activity.AboutDlg;
/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AboutDlg f1a;

    public b(AboutDlg aboutDlg) {
        this.f1a = aboutDlg;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent intent = new Intent("android.intent.action.VIEW");
        AboutDlg aboutDlg = this.f1a;
        intent.setData(Uri.parse(aboutDlg.getString(R.string.ABT_PRIVATE_POLICY_URL)));
        g1.h.d(aboutDlg, intent);
    }
}
