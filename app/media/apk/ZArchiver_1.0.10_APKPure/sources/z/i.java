package z;

import android.view.View;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZArchiver;
import ru.zdevs.zarchiver.ui.ctrl.fab.FloatingActionMenu;
/* loaded from: classes.dex */
public final class i implements FloatingActionMenu.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZArchiver f2197a;

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            i.this.f2197a.f1297m.setMenuState(false);
        }
    }

    public i(ZArchiver zArchiver) {
        this.f2197a = zArchiver;
    }

    @Override // ru.zdevs.zarchiver.ui.ctrl.fab.FloatingActionMenu.c
    public final void a(boolean z2) {
        View findViewById = this.f2197a.findViewById(R.id.ibActionBg);
        if (z2) {
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(new a());
            return;
        }
        findViewById.setVisibility(8);
        findViewById.setOnClickListener(null);
    }
}
