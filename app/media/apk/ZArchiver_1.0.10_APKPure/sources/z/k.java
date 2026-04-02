package z;

import android.widget.SearchView;
import ru.zdevs.zarchiver.ZArchiver;
import ru.zdevs.zarchiver.ui.text.ExSearchView;
/* loaded from: classes.dex */
public final class k implements SearchView.OnCloseListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZArchiver f2203a;

    public k(ZArchiver zArchiver) {
        this.f2203a = zArchiver;
    }

    @Override // android.widget.SearchView.OnCloseListener
    public final boolean onClose() {
        int i2;
        ZArchiver zArchiver = this.f2203a;
        ru.zdevs.zarchiver.b c2 = zArchiver.f1292h.c();
        if (c2.i()) {
            zArchiver.Q(c2.f1499b, false, true);
        }
        ExSearchView exSearchView = zArchiver.f1296l;
        if (u0.b.g(zArchiver)) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        exSearchView.setVisibility(i2);
        return false;
    }
}
