package com.sonyericsson.music.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.mediarouter.R$attr;
import androidx.mediarouter.R$style;
import androidx.mediarouter.R$styleable;
import androidx.mediarouter.app.MediaRouteActionProvider;
import androidx.mediarouter.app.MediaRouteButton;
/* loaded from: classes.dex */
public class TintedMediaRouteActionProvider extends MediaRouteActionProvider {
    private Drawable mTintedDrawable;

    public TintedMediaRouteActionProvider(Context context) {
        super(context);
    }

    @Override // androidx.mediarouter.app.MediaRouteActionProvider
    public MediaRouteButton onCreateMediaRouteButton() {
        MediaRouteButton onCreateMediaRouteButton = super.onCreateMediaRouteButton();
        try {
            TypedArray obtainStyledAttributes = new ContextThemeWrapper(getContext(), R$style.Theme_MediaRouter).obtainStyledAttributes(null, R$styleable.MediaRouteButton, R$attr.mediaRouteButtonStyle, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.MediaRouteButton_externalRouteEnabledDrawable);
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable wrap = DrawableCompat.wrap(drawable);
                this.mTintedDrawable = wrap;
                onCreateMediaRouteButton.setRemoteIndicatorDrawable(wrap);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return onCreateMediaRouteButton;
    }

    public void setTint(int i) {
        MediaRouteButton mediaRouteButton = getMediaRouteButton();
        Drawable drawable = this.mTintedDrawable;
        if (drawable == null || mediaRouteButton == null) {
            return;
        }
        DrawableCompat.setTint(drawable, i);
        mediaRouteButton.refreshDrawableState();
    }
}
