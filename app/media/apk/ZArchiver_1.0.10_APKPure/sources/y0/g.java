package y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ru.zdevs.zarchiver.activity.OpenAsDlg;
/* loaded from: classes.dex */
public final class g extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f2148a;

    public g(OpenAsDlg.a aVar) {
        this.f2148a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable = this.f2148a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
