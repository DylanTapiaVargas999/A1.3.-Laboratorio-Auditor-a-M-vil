package a0;

import android.view.View;
import android.widget.AdapterView;
import ru.zdevs.zarchiver.activity.OpenAsDlg;
/* loaded from: classes.dex */
public final class f implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OpenAsDlg f14a;

    public f(OpenAsDlg openAsDlg) {
        this.f14a = openAsDlg;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        OpenAsDlg openAsDlg = this.f14a;
        if (openAsDlg.f1441c == null) {
            openAsDlg.f1440b = i2;
        }
        if (openAsDlg.f1440b == i2) {
            openAsDlg.f1443e.onClick(null);
            return;
        }
        openAsDlg.f1440b = i2;
        openAsDlg.b(true);
    }
}
