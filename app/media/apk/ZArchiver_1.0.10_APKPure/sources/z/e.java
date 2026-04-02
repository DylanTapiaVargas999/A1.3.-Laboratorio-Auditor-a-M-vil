package z;

import android.view.View;
import android.widget.AdapterView;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class e implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZArchiver f2183a;

    public e(ZArchiver zArchiver) {
        this.f2183a = zArchiver;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        ZArchiver.u(this.f2183a, adapterView, i2);
    }
}
