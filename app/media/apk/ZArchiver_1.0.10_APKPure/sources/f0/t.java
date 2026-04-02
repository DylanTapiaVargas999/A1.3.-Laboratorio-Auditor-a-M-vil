package f0;

import android.widget.PopupWindow;
/* loaded from: classes.dex */
public final class t implements PopupWindow.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f751a;

    public t(v vVar) {
        this.f751a = vVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f751a.d();
    }
}
