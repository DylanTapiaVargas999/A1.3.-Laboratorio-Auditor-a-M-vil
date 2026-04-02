package a0;

import android.view.View;
import android.view.ViewTreeObserver;
/* loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f13a;

    public e(View view) {
        this.f13a = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f13a;
        y0.f.f(view);
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
