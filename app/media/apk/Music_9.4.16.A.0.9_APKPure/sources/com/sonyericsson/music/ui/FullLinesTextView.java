package com.sonyericsson.music.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
/* loaded from: classes.dex */
public class FullLinesTextView extends AppCompatTextView {
    private boolean mSupressLayout;

    public FullLinesTextView(Context context) {
        super(context);
        this.mSupressLayout = false;
    }

    public FullLinesTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSupressLayout = false;
    }

    public FullLinesTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSupressLayout = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        this.mSupressLayout = true;
        setMaxLines(((View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()) / getLineHeight());
        this.mSupressLayout = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void requestLayout() {
        if (this.mSupressLayout) {
            return;
        }
        super.requestLayout();
    }
}
