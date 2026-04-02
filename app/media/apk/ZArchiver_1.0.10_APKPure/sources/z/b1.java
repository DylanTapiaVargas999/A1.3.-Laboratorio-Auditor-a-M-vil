package z;

import android.view.View;
import ru.zdevs.zarchiver.ZSelectFile;
/* loaded from: classes.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZSelectFile f2165a;

    public b1(ZSelectFile zSelectFile) {
        this.f2165a = zSelectFile;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ZSelectFile zSelectFile = this.f2165a;
        c0.h listAdapter = zSelectFile.f1331j.getListAdapter();
        if (listAdapter != null) {
            zSelectFile.z(listAdapter.d());
        }
    }
}
