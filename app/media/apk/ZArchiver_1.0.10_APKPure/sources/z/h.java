package z;

import android.view.View;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZArchiver f2190a;

    public h(ZArchiver zArchiver) {
        this.f2190a = zArchiver;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getTag() != null) {
            this.f2190a.D(((Integer) view.getTag()).intValue());
        }
    }
}
