package z0;

import android.view.MotionEvent;
import android.view.View;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class b implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f2296a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f2297b;

    public b(f fVar) {
        this.f2297b = fVar;
        this.f2296a = fVar.findViewById(R.id.sup_container);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.f2296a.getTop()) {
            this.f2297b.dismiss();
            return false;
        }
        return false;
    }
}
