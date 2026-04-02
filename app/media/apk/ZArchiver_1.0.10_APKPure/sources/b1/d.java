package b1;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.Magnifier;
import ru.zdevs.zarchiver.ui.editor.EditableView;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final Magnifier f205a;

    /* renamed from: b  reason: collision with root package name */
    public final ValueAnimator f206b;

    /* renamed from: c  reason: collision with root package name */
    public float f207c;

    /* renamed from: d  reason: collision with root package name */
    public float f208d;

    /* renamed from: e  reason: collision with root package name */
    public float f209e;

    /* renamed from: f  reason: collision with root package name */
    public float f210f;

    /* renamed from: g  reason: collision with root package name */
    public float f211g;

    /* renamed from: h  reason: collision with root package name */
    public float f212h;

    public d(EditableView editableView, int i2) {
        Magnifier.Builder builder = new Magnifier.Builder(editableView);
        float f2 = i2;
        this.f205a = builder.setSize((int) (f2 * 5.5f), (int) (f2 * 1.5f)).setElevation(0.0f).setInitialZoom(1.5f).setClippingEnabled(true).setCornerRadius(3.0f).setDefaultSourceToMagnifierOffset(0, (-i2) - (i2 / 2)).setSourceBounds(1, 0, 1, 0).build();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f206b = ofFloat;
        ofFloat.setDuration(100L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new c(this));
    }

    public final void a() {
        this.f205a.dismiss();
        this.f206b.cancel();
    }

    public final void b(float f2, float f3) {
        int i2 = (f3 > this.f212h ? 1 : (f3 == this.f212h ? 0 : -1));
        ValueAnimator valueAnimator = this.f206b;
        if (i2 != 0) {
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
                this.f207c = this.f209e;
                this.f208d = this.f210f;
            } else {
                this.f207c = this.f211g;
                this.f208d = this.f212h;
            }
            valueAnimator.start();
        } else if (!valueAnimator.isRunning()) {
            this.f205a.show(f2, f3);
        }
        this.f211g = f2;
        this.f212h = f3;
    }

    public final void c() {
        this.f205a.update();
    }
}
