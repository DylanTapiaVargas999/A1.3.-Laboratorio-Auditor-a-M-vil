package com.sonyericsson.music.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
/* loaded from: classes.dex */
public class EllipsizedTextView extends AppCompatTextView {
    private boolean mBlockRequestLayout;

    public EllipsizedTextView(Context context) {
        this(context, null);
    }

    public EllipsizedTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBlockRequestLayout = false;
        init();
    }

    public EllipsizedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBlockRequestLayout = false;
        init();
    }

    private CharSequence ellipsizeText(CharSequence charSequence) {
        int measuredWidth = getMeasuredWidth();
        return (charSequence == null || measuredWidth <= 0) ? charSequence : TextUtils.ellipsize(charSequence, getPaint(), measuredWidth, getEllipsize());
    }

    private void init() {
        if (getEllipsize() == TextUtils.TruncateAt.MARQUEE) {
            throw new IllegalArgumentException("ellipsize must be START or END");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setText(getText());
    }

    @Override // android.view.View
    public void requestLayout() {
        if (this.mBlockRequestLayout) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.mBlockRequestLayout = true;
        super.setText(ellipsizeText(charSequence), bufferType);
        this.mBlockRequestLayout = false;
    }
}
