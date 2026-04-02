package z0;

import android.view.View;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import f0.v;
import ru.zdevs.zarchiver.R;
import y0.k;
import y0.l;
/* loaded from: classes.dex */
public final class c implements SlidingUpPanelLayout.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f2298a;

    public c(f fVar) {
        this.f2298a = fVar;
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.d
    public final void a() {
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.d
    public final void b(SlidingUpPanelLayout.e eVar) {
        SlidingUpPanelLayout.e eVar2 = SlidingUpPanelLayout.e.f392b;
        f fVar = this.f2298a;
        if (eVar == eVar2) {
            fVar.dismiss();
        } else if (eVar == SlidingUpPanelLayout.e.f391a) {
            View findViewById = fVar.findViewById(R.id.expand);
            if (findViewById != null) {
                findViewById.animate().rotation(180.0f).setDuration(300L).withEndAction(new l(findViewById, new k(findViewById)));
            }
            g gVar = fVar.f2305b;
            if (gVar != null) {
                ((v) gVar).s(fVar, 3);
            }
        } else if (eVar == SlidingUpPanelLayout.e.f393c) {
            View findViewById2 = fVar.findViewById(R.id.expand);
            if (findViewById2 != null) {
                y0.f.b(findViewById2);
            }
            g gVar2 = fVar.f2305b;
            if (gVar2 != null) {
                ((v) gVar2).s(fVar, 2);
            }
        }
    }
}
