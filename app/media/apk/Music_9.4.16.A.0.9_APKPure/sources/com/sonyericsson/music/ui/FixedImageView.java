package com.sonyericsson.music.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
/* loaded from: classes.dex */
public class FixedImageView extends AppCompatImageView {
    public FixedImageView(Context context) {
        super(context);
    }

    public FixedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FixedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public void requestLayout() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams.height < 0 || layoutParams.width < 0) {
            super.requestLayout();
        }
    }
}
