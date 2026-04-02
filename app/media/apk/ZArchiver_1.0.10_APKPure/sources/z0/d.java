package z0;

import android.view.View;
import android.view.WindowInsets;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class d implements View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SlidingUpPanelLayout f2299a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f2300b;

    public d(f fVar, SlidingUpPanelLayout slidingUpPanelLayout) {
        this.f2300b = fVar;
        this.f2299a = slidingUpPanelLayout;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        if (systemWindowInsetBottom > 0) {
            View findViewById = this.f2300b.findViewById(R.id.sup_container);
            if (findViewById != null) {
                findViewById.setPadding(0, 0, 0, systemWindowInsetBottom);
            }
            this.f2299a.g(systemWindowInsetBottom);
        }
        return windowInsets.consumeSystemWindowInsets();
    }
}
