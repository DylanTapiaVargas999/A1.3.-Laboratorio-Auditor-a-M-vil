package z;

import android.view.View;
import android.widget.AdapterView;
import ru.zdevs.zarchiver.ZSelectFile;
/* loaded from: classes.dex */
public final class a1 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZSelectFile f2163a;

    public a1(ZSelectFile zSelectFile) {
        this.f2163a = zSelectFile;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (adapterView == null) {
            return;
        }
        g0.h hVar = new g0.h(((b0.e) adapterView.getItemAtPosition(i2)).f167c);
        int i3 = ZSelectFile.f1326n;
        this.f2163a.y(null, hVar, false);
    }
}
