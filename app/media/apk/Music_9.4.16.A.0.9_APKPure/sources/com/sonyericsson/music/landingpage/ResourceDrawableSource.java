package com.sonyericsson.music.landingpage;

import android.content.Context;
import android.graphics.BitmapFactory;
import com.sonyericsson.music.common.PaletteUtils;
import com.sonyericsson.music.ui.DrawableSource;
/* loaded from: classes.dex */
public class ResourceDrawableSource implements DrawableSource {
    private final int mResId;

    public ResourceDrawableSource(int i) {
        this.mResId = i;
    }

    @Override // com.sonyericsson.music.ui.DrawableSource
    public boolean load(Context context, DrawableSource.OnDrawableListener onDrawableListener) {
        onDrawableListener.onDrawableLoaded(context.getResources().getDrawable(this.mResId), PaletteUtils.normalizeCardViewColor(PaletteUtils.normalizeCardViewColor(PaletteUtils.getBackgroundColor(BitmapFactory.decodeResource(context.getResources(), this.mResId), context))));
        return true;
    }

    @Override // com.sonyericsson.music.ui.DrawableSource
    public void release() {
    }
}
