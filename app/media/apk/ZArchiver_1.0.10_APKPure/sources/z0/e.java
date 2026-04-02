package z0;

import android.content.DialogInterface;
import android.view.View;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class e implements DialogInterface.OnShowListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SlidingUpPanelLayout f2301a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f2302b;

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e.this.f2301a.setPanelState(SlidingUpPanelLayout.e.f391a);
        }
    }

    public e(f fVar, SlidingUpPanelLayout slidingUpPanelLayout) {
        this.f2302b = fVar;
        this.f2301a = slidingUpPanelLayout;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        View findViewById;
        if (this.f2301a.getPanelState() == SlidingUpPanelLayout.e.f393c && (findViewById = this.f2302b.f2304a.f2306a.findViewById(R.id.expand)) != null) {
            findViewById.setVisibility(0);
            findViewById.setClickable(true);
            findViewById.setOnClickListener(new a());
        }
    }
}
