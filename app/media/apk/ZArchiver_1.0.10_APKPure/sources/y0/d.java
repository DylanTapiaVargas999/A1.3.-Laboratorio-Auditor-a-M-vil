package y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class d implements View.OnTouchListener, ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f2137a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2138b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2139c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2140d;

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f2141e;

    /* renamed from: f  reason: collision with root package name */
    public final PopupWindow f2142f;

    /* renamed from: g  reason: collision with root package name */
    public float f2143g;

    /* renamed from: h  reason: collision with root package name */
    public float f2144h;

    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            d.this.f2142f.dismiss();
        }
    }

    public d(Context context, View view, int i2, String str, int i3, int i4) {
        Activity activity;
        int i5;
        int i6;
        this.f2137a = view;
        this.f2138b = i2;
        this.f2139c = i3;
        this.f2140d = i4;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f2141e = linearLayout;
        linearLayout.setOnTouchListener(this);
        int c2 = c.c(context, R.attr.colorPrimaryDark);
        int a2 = c.a(8);
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            if (context instanceof ContextWrapper) {
                Context baseContext = ((ContextWrapper) context).getBaseContext();
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                }
            }
            activity = null;
        }
        if (activity != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            i5 = displayMetrics.widthPixels;
            i6 = displayMetrics.heightPixels;
        } else {
            i5 = Integer.MAX_VALUE;
            i6 = Integer.MAX_VALUE;
        }
        TextView textView = new TextView(context);
        textView.setTextAppearance(16973894);
        textView.setPadding(a2, a2, a2, a2);
        textView.setTextColor(c.e(c2));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setBackgroundColor(c2);
        if (i6 != Integer.MAX_VALUE || i5 != Integer.MAX_VALUE) {
            textView.setMaxWidth((Math.min(i5, i6) * 2) / 3);
        }
        textView.setText(str);
        ImageView imageView = new ImageView(context);
        imageView.setColorFilter(new PorterDuffColorFilter(c2, PorterDuff.Mode.MULTIPLY));
        imageView.setImageResource(R.drawable.ic_arrow_down);
        if (i2 != 48) {
            if (i2 == 80) {
                linearLayout.setOrientation(1);
                imageView.setRotation(180.0f);
                linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
                linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
            } else {
                throw new Exception("Unsupported gravity");
            }
        } else {
            linearLayout.setOrientation(1);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
        }
        PopupWindow popupWindow = new PopupWindow(linearLayout, -1, -1);
        this.f2142f = popupWindow;
        popupWindow.setOutsideTouchable(true);
    }

    public final void a() {
        if (this.f2142f.isShowing()) {
            LinearLayout linearLayout = this.f2141e;
            linearLayout.setPivotX(this.f2143g);
            linearLayout.setPivotY(this.f2144h);
            linearLayout.animate().setDuration(300L).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new a());
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        Activity activity;
        TextView textView;
        View view;
        int i2;
        float f2;
        LinearLayout linearLayout = this.f2141e;
        linearLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        Context context = linearLayout.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            if (context instanceof ContextWrapper) {
                Context baseContext = ((ContextWrapper) context).getBaseContext();
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                }
            }
            activity = null;
        }
        if (activity == null) {
            return false;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i3 = displayMetrics.widthPixels;
        int[] iArr = new int[2];
        linearLayout.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        View view2 = this.f2137a;
        view2.getLocationOnScreen(iArr2);
        int i4 = iArr2[1] - iArr[1];
        int i5 = iArr2[0] - iArr[0];
        int width = view2.getWidth();
        int height = view2.getHeight();
        int i6 = this.f2138b;
        if (i6 != 3 && i6 != 80) {
            view = linearLayout.getChildAt(1);
            textView = (TextView) linearLayout.getChildAt(0);
        } else {
            View childAt = linearLayout.getChildAt(0);
            textView = (TextView) linearLayout.getChildAt(1);
            view = childAt;
        }
        int width2 = textView.getWidth();
        int height2 = textView.getHeight();
        int width3 = view.getWidth();
        int height3 = view.getHeight();
        int a2 = c.a(20);
        if (i6 == 48 || i6 == 80) {
            int max = Math.max(width2, width3);
            int i7 = height2 + height3;
            int i8 = this.f2140d;
            if (i6 == 48) {
                i2 = (i4 - i7) + i8;
            } else {
                i2 = (height + i4) - i8;
            }
            int i9 = (width / 2) + i5;
            int i10 = i9 - (max / 2);
            if (i10 + max > i3) {
                i10 = (i3 - max) - (a2 * 2);
            }
            int max2 = Math.max(0, i10) + a2;
            linearLayout.setPadding(max2, i2, a2, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.leftMargin = ((i9 - max2) - (view.getWidth() / 2)) - this.f2139c;
            view.setLayoutParams(marginLayoutParams);
            this.f2143g = i9;
            if (i6 == 48) {
                f2 = i4;
            } else {
                f2 = i2;
            }
            this.f2144h = f2;
        }
        linearLayout.setAlpha(0.0f);
        linearLayout.setPivotX(this.f2143g);
        linearLayout.setPivotY(this.f2144h);
        linearLayout.setScaleX(0.0f);
        linearLayout.setScaleY(0.0f);
        linearLayout.animate().setDuration(300L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f);
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        a();
        return false;
    }
}
