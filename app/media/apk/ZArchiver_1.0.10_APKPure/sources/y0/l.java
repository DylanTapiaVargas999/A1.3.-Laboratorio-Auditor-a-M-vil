package y0;

import android.animation.AnimatorListenerAdapter;
import android.view.View;
/* loaded from: classes.dex */
public final class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f2155a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AnimatorListenerAdapter f2156b;

    public l(View view, k kVar) {
        this.f2155a = view;
        this.f2156b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2155a.animate().alpha(0.0f).setDuration(300L).setListener(this.f2156b);
    }
}
