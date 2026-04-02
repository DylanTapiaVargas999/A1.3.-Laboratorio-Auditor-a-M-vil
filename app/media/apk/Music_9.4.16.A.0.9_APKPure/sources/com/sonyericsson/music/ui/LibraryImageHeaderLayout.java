package com.sonyericsson.music.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
/* loaded from: classes.dex */
public class LibraryImageHeaderLayout extends RelativeLayout {
    public LibraryImageHeaderLayout(Context context) {
        super(context);
    }

    public LibraryImageHeaderLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LibraryImageHeaderLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int save = canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight() - getTranslationY());
        super.draw(canvas);
        canvas.restoreToCount(save);
    }
}
