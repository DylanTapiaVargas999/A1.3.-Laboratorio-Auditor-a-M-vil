package com.sonyericsson.music.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public class ToolbarWrap extends ShadowLayout {
    public ToolbarWrap(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.sonyericsson.music.ui.ShadowLayout
    public Rect getBoundsForShadow() {
        return new Rect(0, getHeight(), getWidth(), getHeight() + getContext().getResources().getDimensionPixelSize(R.dimen.app_bar_shadow_height));
    }

    @Override // com.sonyericsson.music.ui.ShadowLayout
    public int getGradientDirection() {
        return 2;
    }
}
