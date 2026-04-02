package z0;

import android.view.ViewTreeObserver;
/* loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f2295a;

    public a(f fVar) {
        this.f2295a = fVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        f fVar = this.f2295a;
        y0.f.f(fVar.f2304a.f2306a);
        fVar.f2304a.f2306a.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
