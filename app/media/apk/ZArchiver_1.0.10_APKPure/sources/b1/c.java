package b1;

import android.animation.ValueAnimator;
/* loaded from: classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f204a;

    public c(d dVar) {
        this.f204a = dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        d dVar = this.f204a;
        float f2 = dVar.f207c;
        dVar.f209e = (valueAnimator.getAnimatedFraction() * (dVar.f211g - f2)) + f2;
        float f3 = dVar.f208d;
        dVar.f210f = (valueAnimator.getAnimatedFraction() * (dVar.f212h - f3)) + f3;
        dVar.f205a.show(dVar.f209e, dVar.f210f);
    }
}
