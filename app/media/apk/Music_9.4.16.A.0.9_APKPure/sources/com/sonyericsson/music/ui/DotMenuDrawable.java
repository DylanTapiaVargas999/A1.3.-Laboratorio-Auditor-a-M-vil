package com.sonyericsson.music.ui;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public class DotMenuDrawable extends Drawable {
    private static final float SPACING = 2.0f;
    private final Paint mPaint;
    private final int mRadius;
    private final int mSpacing;

    public DotMenuDrawable(Resources resources, int i) {
        Paint paint = new Paint();
        this.mPaint = paint;
        this.mRadius = resources.getDimensionPixelSize(R.dimen.context_menu_dot_radius);
        this.mSpacing = (int) (resources.getDisplayMetrics().density * SPACING);
        paint.setColor(i);
        paint.setAntiAlias(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        int i2;
        int i3 = this.mRadius;
        float f = i3;
        canvas.drawCircle(f, i3, i3, this.mPaint);
        int i4 = this.mRadius;
        canvas.drawCircle(f, i3 + (i4 * 2) + this.mSpacing, i4, this.mPaint);
        canvas.drawCircle(f, i + (i2 * 2) + this.mSpacing, this.mRadius, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = this.mSpacing;
        return (((this.mRadius * 2) + i) * 3) - i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mRadius * 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }
}
