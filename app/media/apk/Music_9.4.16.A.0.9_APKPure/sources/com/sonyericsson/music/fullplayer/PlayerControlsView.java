package com.sonyericsson.music.fullplayer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public class PlayerControlsView extends ViewGroup {
    private static final int WRAP = -2;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        float weight;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.weight = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlayerControlsLayout_Layout);
            this.weight = obtainStyledAttributes.getFloat(R.styleable.PlayerControlsLayout_Layout_layout_weight, 0.0f);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.weight = 0.0f;
        }
    }

    public PlayerControlsView(Context context) {
        super(context, null);
    }

    public PlayerControlsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerControlsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private static LayoutParams lp(View view) {
        return (LayoutParams) view.getLayoutParams();
    }

    private static int mh(View view) {
        return view.getMeasuredHeight();
    }

    private static int mhMargins(View view) {
        LayoutParams lp = lp(view);
        return view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) lp).topMargin + ((ViewGroup.MarginLayoutParams) lp).bottomMargin;
    }

    private static int mw(View view) {
        return view.getMeasuredWidth();
    }

    private static int mwMargins(View view) {
        LayoutParams lp = lp(view);
        return view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) lp).leftMargin + ((ViewGroup.MarginLayoutParams) lp).rightMargin;
    }

    private void placeChild(View view, int i, int i2) {
        LayoutParams lp = lp(view);
        int i3 = ((ViewGroup.MarginLayoutParams) lp).leftMargin;
        view.layout(i + i3, ((ViewGroup.MarginLayoutParams) lp).topMargin + i2, i + i3 + mw(view), i2 + ((ViewGroup.MarginLayoutParams) lp).topMargin + mh(view));
    }

    protected boolean checkLayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            i5 += mwMargins(getChildAt(i6));
        }
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int i7 = width - i5;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            int i9 = paddingLeft + ((int) (lp(childAt).weight * i7));
            placeChild(childAt, i9, getPaddingTop() + ((height - mhMargins(childAt)) / 2));
            paddingLeft = i9 + mwMargins(childAt);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            measureChildWithMargins(childAt, i, i3, i2, 0);
            i3 += mwMargins(childAt);
            i4 = Math.max(i4, mhMargins(childAt));
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            i3 = size;
        }
        setMeasuredDimension(i3 + getPaddingLeft() + getPaddingRight(), View.resolveSize(i4 + getPaddingTop() + getPaddingBottom(), i2));
    }
}
