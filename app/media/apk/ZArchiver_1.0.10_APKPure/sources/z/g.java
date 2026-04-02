package z;

import android.view.View;
import ru.zdevs.zarchiver.ZArchiver;
import ru.zdevs.zarchiver.ui.ctrl.fab.FloatingActionMenu;
/* loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZArchiver f2187a;

    public g(ZArchiver zArchiver) {
        this.f2187a = zArchiver;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ZArchiver zArchiver = this.f2187a;
        FloatingActionMenu floatingActionMenu = zArchiver.f1297m;
        if (floatingActionMenu == null) {
            return;
        }
        if (floatingActionMenu.f1636e <= 2) {
            if (zArchiver.f3b != null) {
                ru.zdevs.zarchiver.d dVar = zArchiver.f1292h;
                if (dVar.f1528a != 0) {
                    if (dVar.f1530c.m(zArchiver, true)) {
                        zArchiver.f3b.finish();
                        return;
                    }
                    return;
                }
            }
            if (floatingActionMenu.getTag() != null) {
                zArchiver.D(((Integer) zArchiver.f1297m.getTag()).intValue());
                return;
            }
            return;
        }
        floatingActionMenu.e(!floatingActionMenu.d(), floatingActionMenu.f1641j);
    }
}
