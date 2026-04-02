package a1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class a extends ImageButton {

    /* renamed from: l  reason: collision with root package name */
    public static final int f18l;

    /* renamed from: m  reason: collision with root package name */
    public static final int f19m;

    /* renamed from: n  reason: collision with root package name */
    public static final int f20n;

    /* renamed from: o  reason: collision with root package name */
    public static final PorterDuffXfermode f21o;

    /* renamed from: a  reason: collision with root package name */
    public int f22a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f23b;

    /* renamed from: c  reason: collision with root package name */
    public int f24c;

    /* renamed from: d  reason: collision with root package name */
    public int f25d;

    /* renamed from: e  reason: collision with root package name */
    public int f26e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f27f;

    /* renamed from: g  reason: collision with root package name */
    public final int f28g;

    /* renamed from: h  reason: collision with root package name */
    public Animation f29h;

    /* renamed from: i  reason: collision with root package name */
    public Animation f30i;

    /* renamed from: j  reason: collision with root package name */
    public View.OnClickListener f31j;

    /* renamed from: k  reason: collision with root package name */
    public Drawable f32k;

    /* renamed from: a1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0000a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    /* loaded from: classes.dex */
    public class b extends ShapeDrawable {

        /* renamed from: a  reason: collision with root package name */
        public final int f33a;

        /* renamed from: b  reason: collision with root package name */
        public final int f34b;

        public b(OvalShape ovalShape) {
            super(ovalShape);
            int i2;
            int i3 = 0;
            if (a.this.f23b) {
                i2 = Math.abs(a.f18l) + a.f20n;
            } else {
                i2 = 0;
            }
            this.f33a = i2;
            if (a.this.f23b) {
                i3 = Math.abs(a.f19m) + a.f20n;
            }
            this.f34b = i3;
        }

        @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            a aVar = a.this;
            int c2 = aVar.c();
            int i2 = this.f33a;
            int b2 = aVar.b();
            int i3 = this.f34b;
            setBounds(i2, i3, c2 - i2, b2 - i3);
            super.draw(canvas);
        }
    }

    /* loaded from: classes.dex */
    public class c extends Drawable {

        /* renamed from: a  reason: collision with root package name */
        public final Paint f36a;

        /* renamed from: b  reason: collision with root package name */
        public final Paint f37b;

        /* renamed from: c  reason: collision with root package name */
        public int f38c;

        public c() {
            Paint paint = new Paint(1);
            this.f36a = paint;
            Paint paint2 = new Paint(1);
            this.f37b = paint2;
            a.this.setLayerType(1, null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(a.this.f24c);
            paint2.setXfermode(a.f21o);
            if (!a.this.isInEditMode()) {
                paint.setShadowLayer(a.f20n, a.f18l, a.f19m, 1711276032);
            }
            this.f38c = a.this.getCircleSize() / 2;
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            a aVar = a.this;
            canvas.drawCircle(aVar.getMeasuredWidth() / 2, aVar.getMeasuredHeight() / 2, this.f38c, this.f36a);
            canvas.drawCircle(aVar.getMeasuredWidth() / 2, aVar.getMeasuredHeight() / 2, this.f38c, this.f37b);
        }

        @Override // android.graphics.drawable.Drawable
        public final int getOpacity() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public final void setAlpha(int i2) {
        }

        @Override // android.graphics.drawable.Drawable
        public final void setColorFilter(ColorFilter colorFilter) {
        }
    }

    static {
        int a2 = y0.c.a(1);
        f18l = a2;
        f19m = a2 * 3;
        f20n = a2 * 4;
        f21o = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    }

    public a(Context context, boolean z2) {
        super(context, null, 0);
        this.f28g = y0.c.a(24);
        this.f23b = z2;
        this.f24c = y0.c.c(context, R.attr.colorPrimary);
        this.f25d = y0.c.c(context, R.attr.colorPrimaryLight);
        this.f26e = -1711276033;
        this.f22a = 0;
        this.f29h = AnimationUtils.loadAnimation(context, R.anim.fab_scale_up);
        this.f30i = AnimationUtils.loadAnimation(context, R.anim.fab_scale_down);
        g();
        setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCircleSize() {
        return getResources().getDimensionPixelSize(this.f22a == 0 ? R.dimen.floating_action_button_size : R.dimen.floating_action_button_size_small);
    }

    private int getShadowX() {
        return Math.abs(f18l) + f20n;
    }

    private int getShadowY() {
        return Math.abs(f19m) + f20n;
    }

    public final int b() {
        int i2;
        int circleSize = getCircleSize();
        if (this.f23b) {
            i2 = getShadowY() * 2;
        } else {
            i2 = 0;
        }
        return circleSize + i2;
    }

    public final int c() {
        int i2;
        int circleSize = getCircleSize();
        if (this.f23b) {
            i2 = getShadowX() * 2;
        } else {
            i2 = 0;
        }
        return circleSize + i2;
    }

    public final b d(int i2) {
        b bVar = new b(new OvalShape());
        bVar.getPaint().setColor(i2);
        return bVar;
    }

    public final Drawable e() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, d(-5592406));
        stateListDrawable.addState(new int[]{16842919}, d(this.f25d));
        stateListDrawable.addState(new int[0], d(this.f24c));
        if (!s0.b.k(1536)) {
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{this.f26e}), stateListDrawable, null);
            setOutlineProvider(new C0000a());
            setClipToOutline(true);
            this.f32k = rippleDrawable;
            return rippleDrawable;
        }
        this.f32k = stateListDrawable;
        return stateListDrawable;
    }

    public final void f(boolean z2, boolean z3) {
        boolean z4;
        Animation animation;
        int i2 = 0;
        if (getVisibility() == 4) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4 == z2) {
            if (z3) {
                this.f30i.cancel();
                this.f29h.cancel();
                if (z2) {
                    animation = this.f29h;
                } else {
                    animation = this.f30i;
                }
                startAnimation(animation);
            }
            if (!z2) {
                i2 = 4;
            }
            setVisibility(i2);
        }
    }

    public final void g() {
        LayerDrawable layerDrawable;
        int i2;
        int i3;
        int i4;
        Drawable iconDrawable = getIconDrawable();
        int i5 = 0;
        boolean z2 = this.f23b;
        if (z2) {
            layerDrawable = new LayerDrawable(new Drawable[]{new c(), e(), iconDrawable});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{e(), iconDrawable});
        }
        if (iconDrawable != null) {
            i2 = Math.max(iconDrawable.getIntrinsicWidth(), iconDrawable.getIntrinsicHeight());
        } else {
            i2 = -1;
        }
        int circleSize = getCircleSize();
        if (i2 <= 0) {
            i2 = this.f28g;
        }
        int i6 = (circleSize - i2) / 2;
        int i7 = f20n;
        if (z2) {
            i3 = Math.abs(f18l) + i7;
        } else {
            i3 = 0;
        }
        if (z2) {
            i5 = Math.abs(f19m) + i7;
        }
        if (z2) {
            i4 = 2;
        } else {
            i4 = 1;
        }
        int i8 = i3 + i6;
        int i9 = i5 + i6;
        layerDrawable.setLayerInset(i4, i8, i9, i8, i9);
        setBackground(layerDrawable);
    }

    public Drawable getIconDrawable() {
        Drawable drawable = this.f27f;
        if (drawable != null) {
            return drawable;
        }
        return new ColorDrawable(0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(c(), b());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f31j != null && isEnabled()) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    Drawable drawable = this.f32k;
                    if (drawable instanceof StateListDrawable) {
                        ((StateListDrawable) drawable).setState(new int[]{16842910});
                    } else {
                        RippleDrawable rippleDrawable = (RippleDrawable) drawable;
                        rippleDrawable.setState(new int[]{16842910});
                        rippleDrawable.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
                        rippleDrawable.setVisible(true, true);
                    }
                }
            } else {
                Drawable drawable2 = this.f32k;
                if (drawable2 instanceof StateListDrawable) {
                    ((StateListDrawable) drawable2).setState(new int[]{16842910, 16842919});
                } else {
                    RippleDrawable rippleDrawable2 = (RippleDrawable) drawable2;
                    rippleDrawable2.setState(new int[]{16842910, 16842919});
                    rippleDrawable2.setHotspot(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
                    rippleDrawable2.setVisible(true, true);
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f27f != drawable) {
            this.f27f = drawable;
            g();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        Resources.Theme newTheme = getResources().newTheme();
        newTheme.applyStyle(2131558401, true);
        Drawable i3 = y0.c.i(getResources(), newTheme, i2);
        if (this.f27f != i3) {
            this.f27f = i3;
            g();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f31j = onClickListener;
    }
}
