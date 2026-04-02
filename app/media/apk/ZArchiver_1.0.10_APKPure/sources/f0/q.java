package f0;

import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.widget.PopupMenu;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class q implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f741a;

    public q(s sVar) {
        this.f741a = sVar;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        s sVar = this.f741a;
        String a2 = w0.g.a(sVar.f744g.getContext());
        if (menuItem.getItemId() == R.id.bForceSelect) {
            sVar.f746i = sVar.f745h;
            if (a2 != null) {
                ZApp.j(a2);
            }
            sVar.onClick(sVar.f744g, -1);
            return true;
        } else if (a2 != null) {
            Context context = sVar.f744g.getContext();
            u0.a.a(context, null, a2 + "\nOS SECURITY_PATCH:" + Build.VERSION.SECURITY_PATCH);
            return true;
        } else {
            return true;
        }
    }
}
