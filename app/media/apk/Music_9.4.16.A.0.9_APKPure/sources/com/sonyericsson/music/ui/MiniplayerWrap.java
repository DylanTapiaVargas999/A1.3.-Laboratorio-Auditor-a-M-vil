package com.sonyericsson.music.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public class MiniplayerWrap extends ShadowLayout {
    static final int SHADOW_BASE_COLOR = 637534208;

    public MiniplayerWrap(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.sonyericsson.music.ui.ShadowLayout
    public int getBaseColorForGradient() {
        return SHADOW_BASE_COLOR;
    }

    @Override // com.sonyericsson.music.ui.ShadowLayout
    public Rect getBoundsForShadow() {
        return new Rect(0, -getContext().getResources().getDimensionPixelSize(R.dimen.app_bar_shadow_height), getWidth(), 0);
    }

    @Override // com.sonyericsson.music.ui.ShadowLayout
    public int getGradientDirection() {
        return 1;
    }
}
