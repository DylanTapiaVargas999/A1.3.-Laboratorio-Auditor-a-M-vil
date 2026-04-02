package y0;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.widget.PopupMenu;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class a extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    public final a0.c f2126a;

    /* renamed from: b  reason: collision with root package name */
    public final ActionMode.Callback f2127b;

    /* renamed from: c  reason: collision with root package name */
    public final PopupMenu f2128c;

    /* renamed from: d  reason: collision with root package name */
    public final Drawable f2129d;

    public a(a0.c cVar, ActionMode.Callback callback) {
        this.f2126a = cVar;
        this.f2127b = callback;
        PopupMenu popupMenu = new PopupMenu(cVar, cVar.findViewById(R.id.bMenu));
        this.f2128c = popupMenu;
        int c2 = c.c(cVar, R.attr.colorSelectHighlight);
        View findViewById = cVar.findViewById(R.id.rlTitle);
        this.f2129d = findViewById.getBackground();
        findViewById.setBackgroundDrawable(new ColorDrawable(c2));
        callback.onCreateActionMode(this, popupMenu.getMenu());
    }

    @Override // android.view.ActionMode
    public final void finish() {
        a0.c cVar = this.f2126a;
        View findViewById = cVar.findViewById(R.id.rlTitle);
        if (findViewById != null) {
            findViewById.setBackgroundDrawable(this.f2129d);
        }
        cVar.m(false);
        this.f2127b.onDestroyActionMode(this);
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return null;
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return this.f2128c.getMenu();
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return null;
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return null;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return null;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i2) {
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i2) {
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
    }
}
