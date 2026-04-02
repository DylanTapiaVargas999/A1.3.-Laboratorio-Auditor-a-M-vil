package com.sonyericsson.music.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
/* loaded from: classes.dex */
public class FastTextView extends AppCompatTextView {
    private boolean mRefreshShader;
    private boolean mSuppressLeftEdge;

    public FastTextView(Context context) {
        super(context);
        this.mRefreshShader = true;
        init();
    }

    public FastTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRefreshShader = true;
        init();
    }

    public FastTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mRefreshShader = true;
        init();
    }

    private void checkSuppressLeftEdge(int i, int i2) {
        boolean z = false;
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            if (getMeasuredWidth() < View.MeasureSpec.getSize(i)) {
                z = true;
            }
        }
        this.mSuppressLeftEdge = z;
    }

    private float getFadingEdgeLength() {
        setHorizontalFadingEdgeEnabled(true);
        float horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        setHorizontalFadingEdgeEnabled(false);
        return horizontalFadingEdgeLength;
    }

    private void init() {
        setInputType(getMaxLines() == 1 ? 524289 : 524288);
    }

    private void refreshShader() {
        LinearGradient linearGradient;
        TextPaint paint = getPaint();
        setHorizontalFadingEdgeEnabled(true);
        float leftFadingEdgeStrength = getLeftFadingEdgeStrength();
        float rightFadingEdgeStrength = getRightFadingEdgeStrength();
        setHorizontalFadingEdgeEnabled(false);
        int defaultColor = getTextColors().withAlpha(255).getDefaultColor();
        if (leftFadingEdgeStrength > 0.0f && !this.mSuppressLeftEdge) {
            float fadingEdgeLength = getFadingEdgeLength() * leftFadingEdgeStrength;
            int scrollX = getScrollX();
            linearGradient = new LinearGradient(scrollX, 0.0f, fadingEdgeLength + scrollX, 0.0f, defaultColor & 16777215, defaultColor, Shader.TileMode.CLAMP);
        } else if (rightFadingEdgeStrength <= 0.0f) {
            paint.setShader(null);
            return;
        } else {
            float fadingEdgeLength2 = getFadingEdgeLength() * rightFadingEdgeStrength;
            int width = getWidth();
            int scrollX2 = (getScrollX() - getPaddingLeft()) - getPaddingRight();
            linearGradient = new LinearGradient((width - fadingEdgeLength2) + scrollX2, 0.0f, width + scrollX2, 0.0f, defaultColor, defaultColor & 16777215, Shader.TileMode.CLAMP);
        }
        paint.setShader(linearGradient);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mRefreshShader) {
            refreshShader();
            this.mRefreshShader = false;
        }
        super.onDraw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        checkSuppressLeftEdge(i, getMeasuredWidth());
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean onPreDraw = super.onPreDraw();
        refreshShader();
        return onPreDraw;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.mRefreshShader = true;
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.mRefreshShader = true;
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.mRefreshShader = true;
    }
}
