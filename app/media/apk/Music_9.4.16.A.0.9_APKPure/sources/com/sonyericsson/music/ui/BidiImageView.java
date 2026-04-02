package com.sonyericsson.music.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
/* loaded from: classes.dex */
public class BidiImageView extends AppCompatImageView {
    public BidiImageView(Context context) {
        super(context);
    }

    public BidiImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BidiImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        boolean z = getLayoutDirection() == 1;
        if (z) {
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
        }
        super.onDraw(canvas);
        if (z) {
            canvas.restore();
        }
    }
}
