package ru.zdevs.zarchiver.ui.layout;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.RelativeLayout;
import ru.zdevs.zarchiver.R;
import y0.c;
/* loaded from: classes.dex */
class CheckableRelativeLayout extends RelativeLayout implements Checkable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1774a;

    public CheckableRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1774a = false;
        int c2 = c.c(getContext(), R.attr.colorPrimary);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.setExitFadeDuration(400);
        stateListDrawable.setAlpha(45);
        stateListDrawable.addState(new int[]{16842912}, new ColorDrawable(c2));
        stateListDrawable.addState(new int[0], new ColorDrawable(0));
        setBackground(stateListDrawable);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f1774a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        if (this.f1774a) {
            int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 1);
            View.mergeDrawableStates(onCreateDrawableState, new int[]{16842912});
            return onCreateDrawableState;
        }
        return super.onCreateDrawableState(i2);
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean z2) {
        this.f1774a = z2;
        refreshDrawableState();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f1774a);
    }
}
