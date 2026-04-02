package ru.zdevs.zarchiver.ui.text;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import y0.c;
/* loaded from: classes.dex */
public class BtnEditText extends ExEditText {

    /* renamed from: e  reason: collision with root package name */
    public int f1816e;

    /* renamed from: f  reason: collision with root package name */
    public View.OnClickListener f1817f;

    public BtnEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1816e = 0;
        this.f1817f = null;
    }

    public int getButton() {
        return this.f1816e;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i2;
        if (this.f1817f != null && motionEvent.getAction() == 1 && isEnabled() && this.f1816e != 0) {
            Drawable[] compoundDrawables = getCompoundDrawables();
            int x2 = (int) motionEvent.getX();
            if (compoundDrawables[0] != null) {
                i2 = compoundDrawables[0].getBounds().width() + getLeft() + 50;
            } else if (compoundDrawables[2] != null) {
                i2 = (getRight() - compoundDrawables[2].getBounds().width()) - 50;
            } else {
                i2 = 0;
            }
            if (compoundDrawables[0] == null ? x2 >= i2 : x2 <= i2) {
                this.f1817f.onClick(this);
                motionEvent.setAction(3);
                performClick();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setButton(int i2) {
        Drawable drawable;
        this.f1816e = i2;
        if (i2 == 0) {
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        boolean z2 = true;
        setMaxLines(1);
        Context context = getContext();
        int d2 = c.d(context);
        Drawable h2 = c.h(context, this.f1816e);
        if (h2 == null) {
            return;
        }
        Drawable mutate = h2.mutate();
        mutate.setColorFilter(d2, PorterDuff.Mode.SRC_IN);
        if (getResources().getConfiguration().getLayoutDirection() != 1) {
            z2 = false;
        }
        if (z2) {
            drawable = mutate;
        } else {
            drawable = null;
        }
        if (z2) {
            mutate = null;
        }
        setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
    }

    public void setOnBtnClickListener(View.OnClickListener onClickListener) {
        this.f1817f = onClickListener;
    }
}
