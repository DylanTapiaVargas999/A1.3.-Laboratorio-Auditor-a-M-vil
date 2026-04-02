package ru.zdevs.zarchiver.ui.text;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import b.d;
import ru.zdevs.zarchiver.R;
import y0.c;
/* loaded from: classes.dex */
public class EditPassword extends ExEditText {

    /* renamed from: e  reason: collision with root package name */
    public Drawable f1818e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f1819f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1820g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1821h;

    public EditPassword(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setMaxLines(1);
        this.f1819f = c.h(getContext(), R.drawable.ic_visibility_off);
        this.f1818e = c.h(getContext(), R.drawable.ic_visibility);
        int d2 = c.d(getContext());
        this.f1819f.setColorFilter(d2, PorterDuff.Mode.SRC_IN);
        this.f1818e.setColorFilter(d2, PorterDuff.Mode.SRC_IN);
        this.f1821h = getResources().getConfiguration().getLayoutDirection() == 1;
        if (!d.K(getInputType(), 128)) {
            setInputType(128);
        }
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (this.f1820g) {
            setTransformationMethod(null);
        } else {
            setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        try {
            setSelection(selectionStart, selectionEnd);
        } catch (Exception unused) {
        }
        a();
        if (Build.VERSION.SDK_INT >= 26) {
            setAutofillHints(new String[]{"password"});
        }
    }

    public final void a() {
        Drawable drawable;
        Drawable drawable2;
        if (this.f1820g) {
            drawable = this.f1819f;
        } else {
            drawable = this.f1818e;
        }
        boolean z2 = this.f1821h;
        if (z2) {
            drawable2 = drawable;
        } else {
            drawable2 = null;
        }
        if (z2) {
            drawable = null;
        }
        setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int right;
        if (motionEvent.getAction() == 1 && isEnabled()) {
            Rect bounds = this.f1818e.getBounds();
            int x2 = (int) motionEvent.getX();
            if (this.f1821h) {
                right = bounds.width() + getLeft() + 50;
            } else {
                right = (getRight() - bounds.width()) - 50;
            }
            if (!this.f1821h ? x2 >= right : x2 <= right) {
                this.f1820g = !this.f1820g;
                int selectionStart = getSelectionStart();
                int selectionEnd = getSelectionEnd();
                if (this.f1820g) {
                    setTransformationMethod(null);
                } else {
                    setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                try {
                    setSelection(selectionStart, selectionEnd);
                } catch (Exception unused) {
                }
                a();
                motionEvent.setAction(3);
                performClick();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        if (z2) {
            a();
        } else {
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }
}
