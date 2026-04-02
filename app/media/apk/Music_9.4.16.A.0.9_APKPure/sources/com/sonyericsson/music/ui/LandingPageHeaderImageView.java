package com.sonyericsson.music.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.sonyericsson.music.landingpage.DrawableSourceView;
/* loaded from: classes.dex */
public class LandingPageHeaderImageView extends DrawableSourceView {
    public LandingPageHeaderImageView(Context context) {
        super(context);
    }

    public LandingPageHeaderImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LandingPageHeaderImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (getContext().getResources().getConfiguration().orientation == 1) {
            i2 = i;
        }
        super.onMeasure(i, i2);
    }
}
