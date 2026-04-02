package f0;

import android.view.MenuItem;
import android.widget.PopupMenu;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class d implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f644a;

    public d(h hVar) {
        this.f644a = hVar;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        if (menuItem != null && menuItem.getItemId() == R.id.bSolid) {
            h hVar = this.f644a;
            boolean z2 = !hVar.f663s;
            hVar.f663s = z2;
            menuItem.setChecked(z2);
        }
        return false;
    }
}
