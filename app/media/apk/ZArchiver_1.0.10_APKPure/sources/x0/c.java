package x0;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.Toast;
import b.d;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public final class c extends Toast {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f2105b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Toast f2106a;

    public c(Context context, Toast toast) {
        super(context);
        this.f2106a = toast;
    }

    public static void a(View view, b bVar) {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                Field t2 = d.t(View.class, "mContext");
                if (t2 != null) {
                    t2.set(view, bVar);
                    t2.setAccessible(true);
                    t2.set(view, bVar);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // android.widget.Toast
    public final int getDuration() {
        return this.f2106a.getDuration();
    }

    @Override // android.widget.Toast
    public final int getGravity() {
        return this.f2106a.getGravity();
    }

    @Override // android.widget.Toast
    public final float getHorizontalMargin() {
        return this.f2106a.getHorizontalMargin();
    }

    @Override // android.widget.Toast
    public final float getVerticalMargin() {
        return this.f2106a.getVerticalMargin();
    }

    @Override // android.widget.Toast
    public final View getView() {
        return this.f2106a.getView();
    }

    @Override // android.widget.Toast
    public final int getXOffset() {
        return this.f2106a.getXOffset();
    }

    @Override // android.widget.Toast
    public final int getYOffset() {
        return this.f2106a.getYOffset();
    }

    @Override // android.widget.Toast
    public final void setDuration(int i2) {
        this.f2106a.setDuration(i2);
    }

    @Override // android.widget.Toast
    public final void setGravity(int i2, int i3, int i4) {
        this.f2106a.setGravity(i2, i3, i4);
    }

    @Override // android.widget.Toast
    public final void setMargin(float f2, float f3) {
        this.f2106a.setMargin(f2, f3);
    }

    @Override // android.widget.Toast
    public final void setText(int i2) {
        this.f2106a.setText(i2);
    }

    @Override // android.widget.Toast
    public final void setView(View view) {
        this.f2106a.setView(view);
        a(view, new b(view.getContext(), this));
    }

    @Override // android.widget.Toast
    public final void show() {
        this.f2106a.show();
    }

    @Override // android.widget.Toast
    public final void setText(CharSequence charSequence) {
        this.f2106a.setText(charSequence);
    }
}
