package com.sonyericsson.music.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.AppCompatTextView;
/* loaded from: classes.dex */
public class VerticalTextView extends AppCompatTextView {
    private static final int CLOCKWISE = 90;
    private static final int COUNTER_CLOCKWISE = -90;
    private final boolean mTopDownGravity;

    public VerticalTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int gravity = getGravity();
        boolean isVertical = Gravity.isVertical(gravity);
        int i = gravity & 7;
        boolean z = true;
        boolean z2 = i == 80;
        if (isVertical && z2) {
            z = false;
        }
        this.mTopDownGravity = z;
        if (z) {
            return;
        }
        setGravity(i | 48);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        TextPaint paint = getPaint();
        paint.drawableState = getDrawableState();
        paint.setColor(getCurrentTextColor());
        canvas.save();
        canvas.translate(this.mTopDownGravity ? getWidth() : 0.0f, this.mTopDownGravity ? 0.0f : getHeight());
        canvas.rotate(this.mTopDownGravity ? 90.0f : -90.0f);
        canvas.translate(getCompoundPaddingLeft(), getExtendedPaddingTop());
        getLayout().draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i2, i);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }
}
