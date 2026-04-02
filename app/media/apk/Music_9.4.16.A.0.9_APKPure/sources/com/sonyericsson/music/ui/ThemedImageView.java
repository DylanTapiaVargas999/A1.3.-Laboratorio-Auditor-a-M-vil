package com.sonyericsson.music.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.ImageViewCompat;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.UIUtils;
/* loaded from: classes.dex */
public class ThemedImageView extends AppCompatImageView {
    private static final int DARK_THEME_COLOR = -1275068417;
    private static final int LIGHT_THEME_COLOR = -1979711488;
    private boolean mOverrideThemedImage;

    public ThemedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.ThemedImageView, 0, 0);
        try {
            this.mOverrideThemedImage = obtainStyledAttributes.getBoolean(R.styleable.ThemedImageView_overrideThemedImage, false);
            obtainStyledAttributes.recycle();
            setDarkThemeEnabled(UIUtils.isUseDarkTheme(context));
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        setDarkThemeEnabled(UIUtils.isUseDarkTheme(getContext()));
    }

    @Override // android.widget.ImageView, android.view.View
    public int getBaseline() {
        return getMeasuredHeight();
    }

    public void overrideThemedImage(boolean z) {
        this.mOverrideThemedImage = z;
    }

    public void setDarkThemeEnabled(boolean z) {
        ColorStateList colorStateList;
        if (this.mOverrideThemedImage) {
            colorStateList = null;
        } else {
            colorStateList = ColorStateList.valueOf(z ? DARK_THEME_COLOR : LIGHT_THEME_COLOR);
        }
        ImageViewCompat.setImageTintList(this, colorStateList);
    }

    public void setImageDrawable(Drawable drawable, boolean z) {
        overrideThemedImage(z);
        setImageDrawable(drawable);
    }
}
