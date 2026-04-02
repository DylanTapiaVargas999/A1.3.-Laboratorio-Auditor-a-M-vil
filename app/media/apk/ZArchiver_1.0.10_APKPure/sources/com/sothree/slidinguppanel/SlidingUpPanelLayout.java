package com.sothree.slidinguppanel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Scroller;
import z0.h;
/* loaded from: classes.dex */
public class SlidingUpPanelLayout extends ViewGroup {
    public static final int[] C = {16842927};
    public int A;
    public Paint B;

    /* renamed from: a  reason: collision with root package name */
    public int f361a;

    /* renamed from: b  reason: collision with root package name */
    public final Paint f362b;

    /* renamed from: c  reason: collision with root package name */
    public int f363c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f364d;

    /* renamed from: e  reason: collision with root package name */
    public View f365e;

    /* renamed from: f  reason: collision with root package name */
    public int f366f;

    /* renamed from: g  reason: collision with root package name */
    public View f367g;

    /* renamed from: h  reason: collision with root package name */
    public final b.d f368h;

    /* renamed from: i  reason: collision with root package name */
    public View f369i;

    /* renamed from: j  reason: collision with root package name */
    public View f370j;

    /* renamed from: k  reason: collision with root package name */
    public e f371k;

    /* renamed from: l  reason: collision with root package name */
    public e f372l;

    /* renamed from: m  reason: collision with root package name */
    public float f373m;

    /* renamed from: n  reason: collision with root package name */
    public int f374n;

    /* renamed from: o  reason: collision with root package name */
    public float f375o;

    /* renamed from: p  reason: collision with root package name */
    public int f376p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f377q;

    /* renamed from: r  reason: collision with root package name */
    public float f378r;

    /* renamed from: s  reason: collision with root package name */
    public float f379s;

    /* renamed from: t  reason: collision with root package name */
    public float f380t;

    /* renamed from: u  reason: collision with root package name */
    public float f381u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f382v;

    /* renamed from: w  reason: collision with root package name */
    public d f383w;

    /* renamed from: x  reason: collision with root package name */
    public final h f384x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f385y;

    /* renamed from: z  reason: collision with root package name */
    public final Rect f386z;

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            e eVar;
            SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
            if (slidingUpPanelLayout.isEnabled() && !slidingUpPanelLayout.e()) {
                e eVar2 = slidingUpPanelLayout.f371k;
                e eVar3 = e.f391a;
                if (eVar2 != eVar3 && eVar2 != (eVar = e.f393c)) {
                    if (slidingUpPanelLayout.f375o < 1.0f) {
                        slidingUpPanelLayout.setPanelState(eVar);
                        return;
                    } else {
                        slidingUpPanelLayout.setPanelState(eVar3);
                        return;
                    }
                }
                slidingUpPanelLayout.setPanelState(e.f392b);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends h.c {
        public b() {
        }

        @Override // z0.h.c
        public final int a(int i2) {
            int[] iArr = SlidingUpPanelLayout.C;
            SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
            int c2 = slidingUpPanelLayout.c(0.0f);
            int c3 = slidingUpPanelLayout.c(1.0f);
            if (slidingUpPanelLayout.f364d) {
                return Math.min(Math.max(i2, c3), c2);
            }
            return Math.min(Math.max(i2, c2), c3);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a();

        void b(e eVar);
    }

    /* loaded from: classes.dex */
    public enum e {
        f391a,
        f392b,
        f393c,
        f394d,
        f395e;

        e() {
        }
    }

    public SlidingUpPanelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f361a = -1728053248;
        this.f362b = new Paint();
        this.f363c = -1;
        this.f366f = -1;
        this.f368h = new b.d();
        e eVar = e.f392b;
        this.f371k = eVar;
        this.f372l = eVar;
        this.f375o = 1.0f;
        this.f376p = -1;
        this.f382v = false;
        this.f385y = true;
        this.f386z = new Rect();
        this.A = -1;
        if (isInEditMode()) {
            this.f384x = null;
            return;
        }
        int i2 = 400;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C);
            if (obtainStyledAttributes != null) {
                setGravity(obtainStyledAttributes.getInt(0, 0));
                obtainStyledAttributes.recycle();
            }
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, b.d.f106l);
            if (obtainStyledAttributes2 != null) {
                this.f363c = obtainStyledAttributes2.getDimensionPixelSize(4, -1);
                i2 = obtainStyledAttributes2.getInt(3, 400);
                this.f361a = obtainStyledAttributes2.getColor(2, -1728053248);
                this.f366f = obtainStyledAttributes2.getResourceId(1, -1);
                this.f376p = obtainStyledAttributes2.getDimensionPixelSize(0, -1);
                obtainStyledAttributes2.recycle();
            }
        }
        float f2 = context.getResources().getDisplayMetrics().density;
        if (this.f363c == -1) {
            this.f363c = (int) ((68.0f * f2) + 0.5f);
        }
        setWillNotDraw(false);
        h hVar = new h(getContext(), this, new b());
        hVar.f2316b = (int) (hVar.f2316b * 3.3333333f);
        this.f384x = hVar;
        hVar.f2327m = i2 * f2;
    }

    public static void b(SlidingUpPanelLayout slidingUpPanelLayout, int i2) {
        int height;
        e eVar = slidingUpPanelLayout.f371k;
        e eVar2 = e.f395e;
        if (eVar != eVar2) {
            slidingUpPanelLayout.f372l = eVar;
        }
        slidingUpPanelLayout.setPanelStateInternal(eVar2);
        slidingUpPanelLayout.f373m = slidingUpPanelLayout.d(i2);
        d dVar = slidingUpPanelLayout.f383w;
        if (dVar != null) {
            dVar.a();
        }
        c cVar = (c) slidingUpPanelLayout.f370j.getLayoutParams();
        int height2 = ((slidingUpPanelLayout.getHeight() - slidingUpPanelLayout.getPaddingBottom()) - slidingUpPanelLayout.getPaddingTop()) - slidingUpPanelLayout.f363c;
        if (slidingUpPanelLayout.f373m <= 0.0f) {
            if (slidingUpPanelLayout.f364d) {
                height = i2 - slidingUpPanelLayout.getPaddingBottom();
            } else {
                height = ((slidingUpPanelLayout.getHeight() - slidingUpPanelLayout.getPaddingBottom()) - slidingUpPanelLayout.f369i.getMeasuredHeight()) - i2;
            }
            ((ViewGroup.MarginLayoutParams) cVar).height = height;
            if (height == height2) {
                ((ViewGroup.MarginLayoutParams) cVar).height = -1;
            }
            slidingUpPanelLayout.f370j.requestLayout();
        } else if (((ViewGroup.MarginLayoutParams) cVar).height != -1) {
            ((ViewGroup.MarginLayoutParams) cVar).height = -1;
            slidingUpPanelLayout.f370j.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPanelStateInternal(e eVar) {
        if (this.f371k == eVar) {
            return;
        }
        this.f371k = eVar;
        d dVar = this.f383w;
        if (dVar != null) {
            dVar.b(eVar);
        }
        sendAccessibilityEvent(32);
    }

    public final int c(float f2) {
        int i2;
        View view = this.f369i;
        if (view != null) {
            i2 = view.getMeasuredHeight();
        } else {
            i2 = 0;
        }
        int i3 = (int) (f2 * this.f374n);
        if (this.f364d) {
            return ((getMeasuredHeight() - getPaddingBottom()) - this.f363c) - i3;
        }
        return (getPaddingTop() - i2) + this.f363c + i3;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        h hVar = this.f384x;
        if (hVar != null) {
            boolean z2 = false;
            if (hVar.f2315a == 2) {
                Scroller scroller = hVar.f2329o;
                boolean computeScrollOffset = scroller.computeScrollOffset();
                int currX = scroller.getCurrX();
                int currY = scroller.getCurrY();
                int left = currX - hVar.f2331q.getLeft();
                int top = currY - hVar.f2331q.getTop();
                if (left != 0) {
                    hVar.f2331q.offsetLeftAndRight(left);
                }
                if (top != 0) {
                    hVar.f2331q.offsetTopAndBottom(top);
                }
                if (left != 0 || top != 0) {
                    SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
                    b(slidingUpPanelLayout, currY);
                    slidingUpPanelLayout.invalidate();
                }
                if (computeScrollOffset && currX == scroller.getFinalX() && currY == scroller.getFinalY()) {
                    scroller.abortAnimation();
                    computeScrollOffset = false;
                }
                if (!computeScrollOffset) {
                    hVar.f2333s.post(hVar.f2334t);
                }
            }
            if (hVar.f2315a == 2) {
                z2 = true;
            }
            if (z2) {
                if (!isEnabled()) {
                    hVar.a();
                } else {
                    postInvalidateOnAnimation();
                }
            }
        }
    }

    public final float d(int i2) {
        float f2;
        int i3;
        int c2 = c(0.0f);
        if (this.f364d) {
            f2 = c2 - i2;
            i3 = this.f374n;
        } else {
            f2 = i2 - c2;
            i3 = this.f374n;
        }
        return f2 / i3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.B != null) {
            canvas.drawRect(0.0f, getHeight() - this.A, getWidth(), getHeight(), this.B);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sothree.slidinguppanel.SlidingUpPanelLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        boolean drawChild;
        int save = canvas.save();
        View view2 = this.f369i;
        if (view2 != null && view2 != view) {
            Rect rect = this.f386z;
            canvas.getClipBounds(rect);
            if (this.f364d) {
                rect.bottom = Math.min(rect.bottom, this.f369i.getTop());
            } else {
                rect.top = Math.max(rect.top, this.f369i.getBottom());
            }
            canvas.clipRect(rect);
            drawChild = super.drawChild(canvas, view, j2);
            int i2 = this.f361a;
            if (i2 != 0) {
                float f2 = this.f373m;
                if (f2 > 0.0f) {
                    int i3 = (i2 & 16777215) | (((int) ((((-16777216) & i2) >>> 24) * f2)) << 24);
                    Paint paint = this.f362b;
                    paint.setColor(i3);
                    canvas.drawRect(rect, paint);
                }
            }
        } else {
            drawChild = super.drawChild(canvas, view, j2);
        }
        canvas.restoreToCount(save);
        return drawChild;
    }

    public final boolean e() {
        return this.f369i == null || this.f371k == e.f394d;
    }

    public final boolean f(View view, int i2, int i3) {
        int i4;
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        int i5 = iArr2[0] + i2;
        int i6 = iArr2[1] + i3;
        int i7 = iArr[0];
        if (i5 < i7 || i5 >= view.getWidth() + i7 || i6 < (i4 = iArr[1]) || i6 >= view.getHeight() + i4) {
            return false;
        }
        return true;
    }

    public final void g(int i2) {
        this.A = i2;
        if (i2 > 0) {
            Paint paint = new Paint();
            this.B = paint;
            paint.setColor(1711276032);
            return;
        }
        this.B = null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new c(layoutParams);
    }

    public int getPanelHeight() {
        return this.f363c;
    }

    public e getPanelState() {
        return this.f371k;
    }

    public final void h(float f2) {
        if (isEnabled() && this.f369i != null) {
            int c2 = c(f2);
            View view = this.f369i;
            int left = view.getLeft();
            h hVar = this.f384x;
            hVar.f2331q = view;
            hVar.f2317c = -1;
            boolean i2 = hVar.i(left, c2, 0, 0);
            if (!i2 && hVar.f2315a == 0 && hVar.f2331q != null) {
                hVar.f2331q = null;
            }
            if (i2) {
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getVisibility() == 4) {
                        childAt.setVisibility(0);
                    }
                }
                postInvalidateOnAnimation();
            }
        }
    }

    public final void i() {
        int i2;
        int i3;
        int i4;
        int i5;
        int max;
        boolean z2;
        if (getChildCount() == 0) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        View view = this.f369i;
        int i6 = 0;
        if (view != null) {
            Drawable background = view.getBackground();
            if (background != null && background.getOpacity() == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                i2 = this.f369i.getLeft();
                i3 = this.f369i.getRight();
                i4 = this.f369i.getTop();
                i5 = this.f369i.getBottom();
                View childAt = getChildAt(0);
                max = Math.max(paddingLeft, childAt.getLeft());
                int max2 = Math.max(paddingTop, childAt.getTop());
                int min = Math.min(width, childAt.getRight());
                int min2 = Math.min(height, childAt.getBottom());
                if (max >= i2 && max2 >= i4 && min <= i3 && min2 <= i5) {
                    i6 = 4;
                }
                childAt.setVisibility(i6);
            }
        }
        i2 = 0;
        i3 = 0;
        i4 = 0;
        i5 = 0;
        View childAt2 = getChildAt(0);
        max = Math.max(paddingLeft, childAt2.getLeft());
        int max22 = Math.max(paddingTop, childAt2.getTop());
        int min3 = Math.min(width, childAt2.getRight());
        int min22 = Math.min(height, childAt2.getBottom());
        if (max >= i2) {
            i6 = 4;
        }
        childAt2.setVisibility(i6);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f385y = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f385y = true;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i2 = this.f366f;
        if (i2 != -1) {
            setDragView(findViewById(i2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
        if (r0 != 3) goto L10;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sothree.slidinguppanel.SlidingUpPanelLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f385y) {
            int ordinal = this.f371k.ordinal();
            if (ordinal != 0) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        this.f373m = 0.0f;
                    } else {
                        int c2 = c(0.0f);
                        if (this.f364d) {
                            i7 = this.f363c;
                        } else {
                            i7 = -this.f363c;
                        }
                        this.f373m = d(c2 + i7);
                    }
                } else {
                    this.f373m = this.f375o;
                }
            } else {
                this.f373m = 1.0f;
            }
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            c cVar = (c) childAt.getLayoutParams();
            if (childAt.getVisibility() != 8 || (i8 != 0 && !this.f385y)) {
                int measuredHeight = childAt.getMeasuredHeight();
                if (childAt == this.f369i) {
                    i6 = c(this.f373m);
                } else {
                    i6 = paddingTop;
                }
                if (!this.f364d && childAt == this.f370j) {
                    i6 = c(this.f373m) + this.f369i.getMeasuredHeight();
                }
                int i9 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin + paddingLeft;
                childAt.layout(i9, i6, childAt.getMeasuredWidth() + i9, measuredHeight + i6);
            }
        }
        if (this.f385y) {
            i();
        }
        this.f385y = false;
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int makeMeasureSpec;
        int makeMeasureSpec2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
        }
        if (mode2 != 1073741824 && mode2 != Integer.MIN_VALUE) {
            throw new IllegalStateException("Height must have an exact value or MATCH_PARENT");
        }
        int childCount = getChildCount();
        if (childCount == 2) {
            this.f370j = getChildAt(0);
            View childAt = getChildAt(1);
            this.f369i = childAt;
            if (this.f365e == null) {
                setDragView(childAt);
            }
            int visibility = this.f369i.getVisibility();
            e eVar = e.f394d;
            if (visibility != 0) {
                this.f371k = eVar;
            }
            int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt2 = getChildAt(i6);
                c cVar = (c) childAt2.getLayoutParams();
                if (childAt2.getVisibility() != 8 || i6 != 0) {
                    if (childAt2 == this.f370j) {
                        if (this.f371k != eVar) {
                            i4 = paddingTop - this.f363c;
                        } else {
                            i4 = paddingTop;
                        }
                        i5 = paddingLeft - (((ViewGroup.MarginLayoutParams) cVar).leftMargin + ((ViewGroup.MarginLayoutParams) cVar).rightMargin);
                    } else {
                        if (childAt2 == this.f369i) {
                            i4 = paddingTop - ((ViewGroup.MarginLayoutParams) cVar).topMargin;
                        } else {
                            i4 = paddingTop;
                        }
                        i5 = paddingLeft;
                    }
                    int i7 = ((ViewGroup.MarginLayoutParams) cVar).width;
                    if (i7 == -2) {
                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
                    } else if (i7 == -1) {
                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                    } else {
                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                    }
                    int i8 = ((ViewGroup.MarginLayoutParams) cVar).height;
                    if (i8 == -2) {
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
                    } else {
                        float f2 = cVar.f390a;
                        if (f2 > 0.0f && f2 < 1.0f) {
                            i4 = (int) (i4 * f2);
                        } else if (i8 != -1) {
                            i4 = i8;
                        }
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                    }
                    childAt2.measure(makeMeasureSpec, makeMeasureSpec2);
                    View view = this.f369i;
                    if (childAt2 == view) {
                        this.f374n = view.getMeasuredHeight() - this.f363c;
                    }
                }
            }
            int i9 = this.f376p;
            e eVar2 = e.f391a;
            e eVar3 = e.f392b;
            if (i9 > 0) {
                float measuredHeight = (i9 * 1.0f) / this.f365e.getMeasuredHeight();
                this.f375o = measuredHeight;
                if (measuredHeight > 1.0f) {
                    this.f375o = 1.0f;
                }
                if (this.f371k == eVar3) {
                    float f3 = this.f375o;
                    if (f3 < 1.0f) {
                        this.f371k = e.f393c;
                        this.f373m = f3;
                    } else {
                        this.f371k = eVar2;
                        this.f373m = 1.0f;
                    }
                }
                this.f376p = 0;
            } else if (i9 < 0 && this.f371k == eVar3) {
                this.f371k = eVar2;
                this.f376p = 0;
            }
            setMeasuredDimension(size, size2);
            return;
        }
        throw new IllegalStateException("Sliding up panel layout must have exactly 2 children!");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            e eVar = (e) bundle.getSerializable("sliding_state");
            this.f371k = eVar;
            if (eVar == null) {
                eVar = e.f392b;
            }
            this.f371k = eVar;
            parcelable = bundle.getParcelable("superState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        e eVar = this.f371k;
        if (eVar == e.f395e) {
            eVar = this.f372l;
        }
        bundle.putSerializable("sliding_state", eVar);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i3 != i5) {
            this.f385y = true;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && !e()) {
            try {
                this.f384x.j(motionEvent);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAnchorOffset(int i2) {
        this.f376p = i2;
        if (!this.f385y) {
            requestLayout();
        }
    }

    public void setCoveredFadeColor(int i2) {
        this.f361a = i2;
        if (!this.f385y) {
            requestLayout();
        }
    }

    public void setDragView(View view) {
        View view2 = this.f365e;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        this.f365e = view;
        if (view != null) {
            view.setClickable(true);
            this.f365e.setFocusable(false);
            this.f365e.setFocusableInTouchMode(false);
            this.f365e.setOnClickListener(new a());
        }
    }

    public void setGravity(int i2) {
        boolean z2;
        if (i2 != 48 && i2 != 80) {
            throw new IllegalArgumentException("gravity must be set to either top or bottom");
        }
        if (i2 == 80) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f364d = z2;
        if (!this.f385y) {
            requestLayout();
        }
    }

    public void setPanelHeight(int i2) {
        if (getPanelHeight() == i2) {
            return;
        }
        this.f363c = i2;
        if (!this.f385y) {
            requestLayout();
        }
        if (getPanelState() == e.f392b) {
            h(0.0f);
            invalidate();
        }
    }

    public void setPanelSlideListener(d dVar) {
        this.f383w = dVar;
    }

    public void setPanelState(e eVar) {
        e eVar2;
        e eVar3;
        int i2;
        h hVar = this.f384x;
        if (hVar.f2315a == 2) {
            Log.d("SlidingUpPanelLayout", "View is settling. Aborting animation.");
            hVar.a();
        }
        if (eVar != null && eVar != (eVar2 = e.f395e)) {
            if (isEnabled()) {
                boolean z2 = this.f385y;
                if ((z2 || this.f369i != null) && eVar != (eVar3 = this.f371k) && eVar3 != eVar2) {
                    if (z2) {
                        setPanelStateInternal(eVar);
                        return;
                    }
                    if (eVar3 == e.f394d) {
                        this.f369i.setVisibility(0);
                        requestLayout();
                    }
                    int ordinal = eVar.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                if (ordinal == 3) {
                                    int c2 = c(0.0f);
                                    if (this.f364d) {
                                        i2 = this.f363c;
                                    } else {
                                        i2 = -this.f363c;
                                    }
                                    h(d(c2 + i2));
                                    return;
                                }
                                return;
                            }
                            h(this.f375o);
                            return;
                        }
                        h(0.0f);
                        return;
                    }
                    h(1.0f);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Panel state cannot be null or DRAGGING.");
    }

    public void setScrollableView(View view) {
        this.f367g = view;
    }

    /* loaded from: classes.dex */
    public static class c extends ViewGroup.MarginLayoutParams {

        /* renamed from: b  reason: collision with root package name */
        public static final int[] f389b = {16843137};

        /* renamed from: a  reason: collision with root package name */
        public final float f390a;

        public c() {
            super(-1, -1);
            this.f390a = 0.0f;
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f390a = 0.0f;
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f390a = 0.0f;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f390a = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f389b);
            if (obtainStyledAttributes != null) {
                this.f390a = obtainStyledAttributes.getFloat(0, 0.0f);
                obtainStyledAttributes.recycle();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public void setDragView(int i2) {
        this.f366f = i2;
        setDragView(findViewById(i2));
    }
}
