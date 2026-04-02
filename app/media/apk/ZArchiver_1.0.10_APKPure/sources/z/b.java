package z;

import android.view.View;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZArchiver f2164a;

    public b(ZArchiver zArchiver) {
        this.f2164a = zArchiver;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ZArchiver zArchiver = this.f2164a;
        zArchiver.f1296l.setVisibility(0);
        ru.zdevs.zarchiver.b c2 = zArchiver.f1292h.c();
        if (!c2.i()) {
            zArchiver.P(c2.f1499b, "", null, true);
        }
    }
}
