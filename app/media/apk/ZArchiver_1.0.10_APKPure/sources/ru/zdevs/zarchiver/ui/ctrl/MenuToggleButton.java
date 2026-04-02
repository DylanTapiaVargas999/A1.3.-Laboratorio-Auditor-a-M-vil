package ru.zdevs.zarchiver.ui.ctrl;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.Checkable;
import android.widget.ImageView;
import b.d;
import ru.zdevs.zarchiver.R;
import s0.b;
import y0.c;
/* loaded from: classes.dex */
public class MenuToggleButton extends ImageView implements Checkable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1628a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1629b;

    /* renamed from: c  reason: collision with root package name */
    public final Paint f1630c;

    public MenuToggleButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1629b = c.a(5);
        Paint paint = new Paint();
        this.f1630c = paint;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f104j);
            setImageDrawable(c.h(getContext(), obtainStyledAttributes.getResourceId(0, 0)));
            obtainStyledAttributes.recycle();
        }
        if (!b.k(1536)) {
            setBackgroundDrawable(c.g(context, R.drawable.bg_selectable_button));
        }
        paint.setColor(c.c(getContext(), R.attr.colorPrimary));
        setClickable(true);
        int dimension = (int) getResources().getDimension(R.dimen.menu_item_toggle_padding);
        setPadding(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f1628a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        if (this.f1628a) {
            int i2 = this.f1629b;
            canvas.drawRect(i2, measuredHeight - i2, measuredWidth - i2, measuredHeight, this.f1630c);
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        boolean performClick = super.performClick();
        if (!performClick) {
            playSoundEffect(0);
        }
        return performClick;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        this.f1628a = z2;
        invalidate();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f1628a);
    }
}
