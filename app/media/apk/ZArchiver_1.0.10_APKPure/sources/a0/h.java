package a0;

import android.view.MotionEvent;
import android.view.View;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.activity.OpenAsDlg;
/* loaded from: classes.dex */
public final class h implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f16a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OpenAsDlg f17b;

    public h(OpenAsDlg openAsDlg) {
        this.f17b = openAsDlg;
        this.f16a = openAsDlg.findViewById(R.id.sup_container);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.f16a.getTop()) {
            int i2 = OpenAsDlg.f1438f;
            this.f17b.a(true);
            return false;
        }
        return false;
    }
}
