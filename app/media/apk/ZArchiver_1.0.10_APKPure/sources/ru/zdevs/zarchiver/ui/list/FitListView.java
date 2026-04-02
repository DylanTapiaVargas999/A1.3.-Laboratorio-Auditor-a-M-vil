package ru.zdevs.zarchiver.ui.list;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.WindowInsets;
import android.widget.ListView;
/* loaded from: classes.dex */
public class FitListView extends ListView {
    public FitListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setFitsSystemWindows(true);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        boolean z2;
        int i2;
        int i3 = 0;
        if (getLeft() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            i2 = windowInsets.getSystemWindowInsetLeft();
        } else {
            i2 = 0;
        }
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if (!z2) {
            i3 = windowInsets.getSystemWindowInsetRight();
        }
        fitSystemWindows(new Rect(i2, systemWindowInsetTop, i3, windowInsets.getSystemWindowInsetBottom()));
        return windowInsets;
    }
}
