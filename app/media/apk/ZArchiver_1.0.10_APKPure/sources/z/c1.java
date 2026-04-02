package z;

import android.view.View;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZSelectFile;
import ru.zdevs.zarchiver.ui.ctrl.fab.FloatingActionMenu;
/* loaded from: classes.dex */
public final class c1 implements FloatingActionMenu.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZSelectFile f2172a;

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c1.this.f2172a.f1334m.setMenuState(false);
        }
    }

    public c1(ZSelectFile zSelectFile) {
        this.f2172a = zSelectFile;
    }

    @Override // ru.zdevs.zarchiver.ui.ctrl.fab.FloatingActionMenu.c
    public final void a(boolean z2) {
        View findViewById = this.f2172a.findViewById(R.id.ibActionBg);
        if (z2) {
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(new a());
            return;
        }
        findViewById.setVisibility(8);
        findViewById.setOnClickListener(null);
    }
}
