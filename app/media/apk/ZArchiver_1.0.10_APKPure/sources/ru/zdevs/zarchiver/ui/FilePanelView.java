package ru.zdevs.zarchiver.ui;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LayoutAnimationController;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.SectionIndexer;
import android.widget.TextView;
import c0.h;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public class FilePanelView extends ViewGroup {
    public static final /* synthetic */ int D = 0;
    public final b A;
    public final d B;
    public final e C;

    /* renamed from: a  reason: collision with root package name */
    public int f1596a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1597b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1598c;

    /* renamed from: d  reason: collision with root package name */
    public ConstraintLayout f1599d;

    /* renamed from: e  reason: collision with root package name */
    public View f1600e;

    /* renamed from: f  reason: collision with root package name */
    public final TextView f1601f;

    /* renamed from: g  reason: collision with root package name */
    public View[] f1602g;

    /* renamed from: h  reason: collision with root package name */
    public final AbsListView[] f1603h;

    /* renamed from: i  reason: collision with root package name */
    public LayoutAnimationController f1604i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f1605j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f1606k;

    /* renamed from: l  reason: collision with root package name */
    public Rect f1607l;

    /* renamed from: m  reason: collision with root package name */
    public int f1608m;

    /* renamed from: n  reason: collision with root package name */
    public float f1609n;

    /* renamed from: o  reason: collision with root package name */
    public float f1610o;

    /* renamed from: p  reason: collision with root package name */
    public float f1611p;

    /* renamed from: q  reason: collision with root package name */
    public float f1612q;

    /* renamed from: r  reason: collision with root package name */
    public int f1613r;

    /* renamed from: s  reason: collision with root package name */
    public final DecelerateInterpolator f1614s;

    /* renamed from: t  reason: collision with root package name */
    public AdapterView.OnItemClickListener f1615t;

    /* renamed from: u  reason: collision with root package name */
    public AdapterView.OnItemLongClickListener f1616u;

    /* renamed from: v  reason: collision with root package name */
    public h.a f1617v;

    /* renamed from: w  reason: collision with root package name */
    public g f1618w;

    /* renamed from: x  reason: collision with root package name */
    public f f1619x;

    /* renamed from: y  reason: collision with root package name */
    public h f1620y;

    /* renamed from: z  reason: collision with root package name */
    public int f1621z;

    /* loaded from: classes.dex */
    public class a implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f1622a;

        public a(boolean z2) {
            this.f1622a = z2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            g gVar;
            FilePanelView filePanelView = FilePanelView.this;
            filePanelView.f1599d.setVisibility(8);
            if (this.f1622a && (gVar = filePanelView.f1618w) != null) {
                gVar.h(filePanelView.f1596a);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* loaded from: classes.dex */
    public class b extends Animation {
        public b() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f2, Transformation transformation) {
            int repeatMode = getRepeatMode();
            int i2 = repeatMode + ((int) ((-repeatMode) * f2));
            int i3 = FilePanelView.D;
            FilePanelView.this.f(i2, false);
        }
    }

    /* loaded from: classes.dex */
    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            FilePanelView filePanelView = FilePanelView.this;
            View[] viewArr = filePanelView.f1602g;
            if (viewArr != null) {
                viewArr[0].postDelayed(filePanelView.C, 600L);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* loaded from: classes.dex */
    public class d extends Animation {
        public d() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f2, Transformation transformation) {
            int i2;
            int repeatMode = getRepeatMode();
            FilePanelView filePanelView = FilePanelView.this;
            if (filePanelView.f1596a == 1) {
                i2 = repeatMode + ((int) ((-repeatMode) * f2));
            } else {
                i2 = (-repeatMode) + ((int) (repeatMode * f2));
            }
            filePanelView.i(i2, false);
        }
    }

    /* loaded from: classes.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FilePanelView filePanelView = FilePanelView.this;
            y0.f.a(filePanelView.f1602g[0]);
            y0.f.a(filePanelView.f1602g[1]);
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void f();
    }

    /* loaded from: classes.dex */
    public interface g {
        void h(int i2);
    }

    /* loaded from: classes.dex */
    public interface h {
    }

    public FilePanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1605j = true;
        this.f1606k = true;
        this.f1608m = -1;
        this.A = new b();
        this.B = new d();
        this.C = new e();
        this.f1603h = new AbsListView[2];
        this.f1596a = 0;
        this.f1621z = 256;
        this.f1597b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1598c = y0.c.a(12);
        setWillNotDraw(false);
        this.f1614s = new DecelerateInterpolator(2.0f);
        TextView textView = new TextView(context, attributeSet);
        this.f1601f = textView;
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setGravity(1);
        textView.setTextIsSelectable(false);
        textView.setVisibility(8);
        addView(textView, 0);
        addView(new View(context), 1);
        addView(new View(context), 2);
    }

    private void setListAnimation(AbsListView absListView) {
        if (absListView == null) {
            return;
        }
        if (absListView.getLayoutAnimation() == null) {
            float f2 = 0.0f;
            if (this.f1604i == null) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(100L);
                LayoutAnimationController layoutAnimationController = new LayoutAnimationController(alphaAnimation, 0.1f);
                this.f1604i = layoutAnimationController;
                layoutAnimationController.setInterpolator(new DecelerateInterpolator(2.0f));
            }
            int maxVisibleItemCount = ((d1.c) absListView).getMaxVisibleItemCount();
            if (absListView.getCount() < maxVisibleItemCount) {
                f2 = ((maxVisibleItemCount - absListView.getCount()) * 0.14f) / maxVisibleItemCount;
            }
            this.f1604i.setDelay(f2 + 0.1f);
            absListView.setLayoutAnimation(this.f1604i);
            return;
        }
        absListView.scheduleLayoutAnimation();
    }

    public final void a() {
        c cVar = new c();
        d dVar = this.B;
        dVar.reset();
        int i2 = this.f1596a;
        AbsListView[] absListViewArr = this.f1603h;
        dVar.setRepeatMode(Math.abs(absListViewArr[i2].getLeft()));
        dVar.setDuration(400L);
        dVar.setInterpolator(this.f1614s);
        dVar.setAnimationListener(cVar);
        AbsListView absListView = absListViewArr[0];
        if (absListView != null) {
            absListView.clearAnimation();
            absListViewArr[0].startAnimation(dVar);
        }
    }

    public final c0.h b(int i2) {
        AbsListView absListView = this.f1603h[i2];
        if (absListView != null) {
            return (c0.h) absListView.getAdapter();
        }
        return null;
    }

    public final int c(int i2) {
        AbsListView absListView = this.f1603h[i2];
        if (absListView != null) {
            return absListView.getFirstVisiblePosition();
        }
        return -1;
    }

    public final void d(int i2) {
        int maxVisibleItemCount;
        AbsListView absListView = this.f1603h[this.f1596a];
        if (absListView == null) {
            return;
        }
        int i3 = 0;
        if (i2 != 0 && i2 != 1) {
            maxVisibleItemCount = 0;
        } else {
            maxVisibleItemCount = (((d1.c) absListView).getMaxVisibleItemCount() * i2 * (-1)) + absListView.getFirstVisiblePosition();
        }
        if (i2 != 3 && maxVisibleItemCount <= absListView.getCount()) {
            if (maxVisibleItemCount >= 0) {
                i3 = maxVisibleItemCount;
            }
        } else {
            i3 = absListView.getCount();
        }
        absListView.setSelection(i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = windowInsets.getSystemWindowInsetTop();
        WindowInsets replaceSystemWindowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), 0, windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), 0, windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.f1607l = rect;
        AbsListView[] absListViewArr = this.f1603h;
        AbsListView absListView = absListViewArr[0];
        if (absListView != null) {
            absListView.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        AbsListView absListView2 = absListViewArr[1];
        if (absListView2 != null) {
            Rect rect2 = this.f1607l;
            absListView2.setPadding(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        return replaceSystemWindowInsets;
    }

    public final void e(int i2, boolean z2) {
        View view = this.f1600e;
        view.offsetTopAndBottom(((-view.getMeasuredHeight()) + i2) - this.f1600e.getTop());
        if (z2) {
            invalidate();
        }
    }

    public final void f(int i2, boolean z2) {
        ConstraintLayout constraintLayout = this.f1599d;
        constraintLayout.offsetTopAndBottom(((-constraintLayout.getMeasuredHeight()) + i2) - this.f1599d.getTop());
        if (z2) {
            invalidate();
        }
    }

    public final boolean g(int i2) {
        c0.h b2;
        int listFocusItem = getListFocusItem();
        if (listFocusItem < 0 || (b2 = b(this.f1596a)) == null) {
            return false;
        }
        return b2.j(listFocusItem, i2);
    }

    public Point getClickPoint() {
        int i2;
        int i3;
        int i4 = this.f1596a;
        AbsListView[] absListViewArr = this.f1603h;
        AbsListView absListView = absListViewArr[i4];
        if (absListView != null) {
            i2 = ((d1.c) absListView).getClickRawX();
            i3 = ((d1.c) absListViewArr[this.f1596a]).getClickRawY();
        } else {
            i2 = -1;
            i3 = -1;
        }
        if (i2 != -1 && i3 != -1) {
            return new Point(i2, i3);
        }
        return null;
    }

    public c0.h getListAdapter() {
        return b(this.f1596a);
    }

    public int getListFocusItem() {
        AbsListView absListView = this.f1603h[this.f1596a];
        if (absListView != null) {
            View selectedView = absListView.getSelectedView();
            if (selectedView instanceof ViewGroup) {
                View findViewById = selectedView.findViewById(R.id.icon);
                if (findViewById.getTag() instanceof Integer) {
                    return ((Integer) findViewById.getTag()).intValue();
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public int getListMaxVisibleItemCount() {
        AbsListView absListView = this.f1603h[this.f1596a];
        if (absListView != null) {
            return ((d1.c) absListView).getMaxVisibleItemCount();
        }
        return 0;
    }

    public int getListPosition() {
        return c(this.f1596a);
    }

    public Point getListSize() {
        int i2 = this.f1596a;
        AbsListView[] absListViewArr = this.f1603h;
        if (absListViewArr[i2] != null) {
            return new Point(absListViewArr[this.f1596a].getWidth() - absListViewArr[this.f1596a].getPaddingRight(), absListViewArr[this.f1596a].getHeight());
        }
        return null;
    }

    public final void h(int i2, c0.h hVar, boolean z2, boolean z3) {
        AbsListView[] absListViewArr = this.f1603h;
        if (hVar == null) {
            AbsListView absListView = absListViewArr[i2];
            if (absListView != null) {
                absListView.setAdapter((ListAdapter) null);
                return;
            }
            return;
        }
        AbsListView absListView2 = absListViewArr[i2];
        if (absListView2 != null && (absListView2 instanceof GridView) == hVar.e()) {
            if (z3) {
                setListAnimation(absListViewArr[i2]);
            }
            absListViewArr[i2].setAdapter((ListAdapter) hVar);
            return;
        }
        if (hVar.e()) {
            absListViewArr[i2] = new d1.a(getContext());
        } else {
            absListViewArr[i2] = new d1.b(getContext());
        }
        if (z2) {
            this.f1596a = i2;
        }
        if (z3) {
            setListAnimation(absListViewArr[i2]);
        }
        absListViewArr[i2].setAdapter((ListAdapter) hVar);
        int i3 = i2 + 1;
        removeViewAt(i3);
        addView(absListViewArr[i2], i3, new ViewGroup.LayoutParams(-1, -1));
        y0.e.j(absListViewArr[i2]);
        Rect rect = this.f1607l;
        if (rect != null) {
            absListViewArr[i2].setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        absListViewArr[i2].setClipToPadding(false);
        absListViewArr[i2].setAnimationCacheEnabled(false);
        if (this.f1605j) {
            absListViewArr[i2].setCacheColorHint(0);
        } else {
            absListViewArr[i2].setDrawingCacheEnabled(true);
        }
        if (this.f1606k) {
            absListViewArr[i2].setVerticalScrollBarEnabled(false);
            absListViewArr[i2].setFastScrollEnabled(true);
        }
        absListViewArr[i2].setOnItemLongClickListener(this.f1616u);
        absListViewArr[i2].setOnItemClickListener(this.f1615t);
        setPageChangeEnable(true);
    }

    public final void i(int i2, boolean z2) {
        int measuredWidth;
        int i3;
        int i4;
        AbsListView[] absListViewArr = this.f1603h;
        char c2 = 0;
        AbsListView absListView = absListViewArr[0];
        if (absListView == null || (measuredWidth = absListView.getMeasuredWidth()) <= 0) {
            return;
        }
        AbsListView absListView2 = absListViewArr[0];
        if (absListView2 != null) {
            if (this.f1596a == 0) {
                i4 = 0;
            } else {
                i4 = -1;
            }
            absListView2.offsetLeftAndRight(((i4 * measuredWidth) + i2) - absListView2.getLeft());
        }
        AbsListView absListView3 = absListViewArr[1];
        if (absListView3 != null) {
            if (this.f1596a == 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            absListView3.offsetLeftAndRight(((i3 * measuredWidth) + i2) - absListView3.getLeft());
        }
        if (this.f1602g != null) {
            float abs = (Math.abs(i2) / measuredWidth) / 2.0f;
            if (abs > 0.5f) {
                abs = 0.5f;
            } else if (abs < 0.0f) {
                abs = 0.0f;
            }
            if (this.f1596a == 0) {
                c2 = 1;
            }
            float f2 = 0.5f + abs;
            this.f1602g[c2].setScaleX(f2);
            this.f1602g[c2].setScaleY(f2);
            float f3 = 1.0f - abs;
            this.f1602g[this.f1596a].setScaleX(f3);
            this.f1602g[this.f1596a].setScaleY(f3);
        }
        if (z2) {
            invalidate();
        }
    }

    public final void j(int i2, int i3) {
        AbsListView absListView = this.f1603h[i2];
        if (absListView != null) {
            absListView.setSelectionFromTop(i3, 0);
        }
    }

    public final void k(ru.zdevs.zarchiver.b bVar, p0.g gVar, int i2, int i3) {
        boolean z2;
        boolean z3;
        c0.h b2 = b(bVar.f1499b);
        c0.h b3 = bVar.b(getContext(), b2);
        b3.f334n = this.f1617v;
        boolean z4 = true;
        if (this.f1606k && b3.getCount() > getListMaxVisibleItemCount() && (b3 instanceof SectionIndexer)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (s0.b.l(32) && b.d.K(i3, 128)) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbsListView[] absListViewArr = this.f1603h;
        int i4 = bVar.f1499b;
        if (i2 > 0 && b3 == b2) {
            if (this.f1606k) {
                absListViewArr[i4].setFastScrollEnabled(z2);
            }
            if (z3) {
                setListAnimation(absListViewArr[i4]);
            }
            b3.notifyDataSetChanged();
            if (Math.abs(i2 - getListPosition()) > 1) {
                j(i4, i2);
            }
        } else {
            b3.m(b.d.K(this.f1621z, 256));
            if (gVar != null) {
                b3.f333m = gVar;
            }
            h(i4, b3, false, z3);
            if (this.f1606k) {
                absListViewArr[i4].setFastScrollEnabled(z2);
                if (z2) {
                    b3.notifyDataSetChanged();
                }
            }
            if (i2 > 0) {
                j(i4, i2);
            }
        }
        if (b.d.K(i3, 1024)) {
            this.f1596a = i4;
            a();
        }
        if (i4 != this.f1596a) {
            z4 = false;
        }
        if (z4) {
            setMessage(bVar.e());
        }
        if (gVar != null && gVar.f1203g && z4) {
            b3.n(getListPosition(), getListMaxVisibleItemCount());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        int findPointerIndex;
        int i2 = 0;
        if (!isEnabled()) {
            return false;
        }
        AbsListView absListView = this.f1603h[this.f1596a];
        if (absListView != null && absListView.canScrollList(-1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && (this.f1599d != null || this.f1600e != null)) {
            this.f1621z |= 32;
        } else {
            this.f1621z &= -33;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            if (motionEvent.getPointerId(actionIndex) == this.f1608m) {
                                if (actionIndex == 0) {
                                    i2 = 1;
                                }
                                this.f1608m = motionEvent.getPointerId(i2);
                            }
                        }
                    }
                } else {
                    int i3 = this.f1608m;
                    if (i3 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i3)) < 0) {
                        return false;
                    }
                    if (b.d.L(this.f1621z, 3)) {
                        return true;
                    }
                    float y2 = motionEvent.getY(findPointerIndex) - this.f1610o;
                    float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.f1612q);
                    int i4 = ((Math.abs(y2) / 2.0f) > abs ? 1 : ((Math.abs(y2) / 2.0f) == abs ? 0 : -1));
                    int i5 = this.f1597b;
                    if (i4 > 0) {
                        float f2 = i5;
                        if (y2 > f2 && b.d.K(this.f1621z, 32)) {
                            this.f1609n = this.f1610o + f2;
                            this.f1621z |= 2;
                            f fVar = this.f1619x;
                            if (fVar != null) {
                                fVar.f();
                            }
                        }
                    }
                    if (Math.abs(y2) < abs / 2.0f) {
                        float f3 = i5;
                        if (abs > f3 && Math.abs(y2) < f3 && b.d.K(this.f1621z, 16)) {
                            float f4 = this.f1612q;
                            if (f4 >= motionEvent.getX(findPointerIndex)) {
                                i5 = -i5;
                            }
                            this.f1611p = f4 + i5;
                            this.f1621z |= 1;
                        }
                    }
                }
                return b.d.L(this.f1621z, 3);
            }
            this.f1621z &= -4;
            this.f1608m = -1;
            return false;
        }
        this.f1621z &= -4;
        int pointerId = motionEvent.getPointerId(0);
        this.f1608m = pointerId;
        int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
        if (findPointerIndex2 >= 0) {
            this.f1610o = motionEvent.getY(findPointerIndex2);
            this.f1612q = motionEvent.getX(findPointerIndex2);
        }
        if (this.f1606k && this.f1612q >= getWidth() - this.f1598c) {
            this.f1608m = -1;
            this.f1621z &= -33;
            return false;
        }
        if (b.d.K(this.f1621z, 32)) {
            if (this.f1599d != null) {
                f(0, false);
            }
            if (this.f1600e != null) {
                e(0, false);
            }
        }
        if (b.d.K(this.f1621z, 16)) {
            i(0, false);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6;
        AbsListView[] absListViewArr = this.f1603h;
        if (absListViewArr[0] == null) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingLeft2 = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int paddingTop2 = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        AbsListView absListView = absListViewArr[0];
        int i7 = this.f1596a;
        int i8 = paddingTop + paddingTop2;
        absListView.layout(paddingLeft - (i7 * paddingLeft2), paddingTop, ((1 - i7) * paddingLeft2) + paddingLeft, i8);
        AbsListView absListView2 = absListViewArr[1];
        if (absListView2 != null) {
            int i9 = this.f1596a;
            absListView2.layout(((1 - i9) * paddingLeft2) + paddingLeft, paddingTop, ((2 - i9) * paddingLeft2) + paddingLeft, i8);
        }
        this.f1601f.layout(0, measuredHeight / 2, paddingLeft2, measuredHeight);
        ConstraintLayout constraintLayout = this.f1599d;
        if (constraintLayout != null) {
            int i10 = measuredWidth / 2;
            constraintLayout.layout(i10 - (constraintLayout.getMeasuredWidth() / 2), -this.f1599d.getMeasuredHeight(), (this.f1599d.getMeasuredWidth() / 2) + i10, 0);
            if (absListViewArr[0].getFitsSystemWindows()) {
                ConstraintLayout constraintLayout2 = this.f1599d;
                constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), absListViewArr[0].getPaddingTop(), this.f1599d.getPaddingRight(), 0);
            }
        }
        View view = this.f1600e;
        if (view != null) {
            int i11 = measuredWidth / 2;
            view.layout(i11 - (view.getMeasuredWidth() / 2), -this.f1600e.getMeasuredHeight(), (this.f1600e.getMeasuredWidth() / 2) + i11, 0);
            if (absListViewArr[0].getFitsSystemWindows()) {
                this.f1600e.setPadding(0, absListViewArr[0].getPaddingTop() + y0.c.a(50), 0, 0);
            }
        }
        if (this.f1602g != null) {
            int a2 = y0.c.a(12);
            int i12 = (paddingTop2 - a2) - (a2 / 2);
            Rect rect = this.f1607l;
            if (rect == null) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            int i13 = i12 - i6;
            int i14 = paddingLeft2 / 2;
            int i15 = (a2 * 5) / 4;
            int i16 = a2 / 4;
            int i17 = a2 + i13;
            this.f1602g[0].layout(i14 - i15, i13, i14 - i16, i17);
            this.f1602g[1].layout(i16 + i14, i13, i14 + i15, i17);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        AbsListView[] absListViewArr = this.f1603h;
        if (absListViewArr[0] == null) {
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 0);
        absListViewArr[0].measure(makeMeasureSpec, makeMeasureSpec2);
        AbsListView absListView = absListViewArr[1];
        if (absListView != null) {
            absListView.measure(makeMeasureSpec, makeMeasureSpec2);
        }
        this.f1601f.measure(makeMeasureSpec, makeMeasureSpec3);
        ConstraintLayout constraintLayout = this.f1599d;
        if (constraintLayout != null) {
            constraintLayout.measure(makeMeasureSpec, makeMeasureSpec3);
        }
        View view = this.f1600e;
        if (view != null) {
            view.measure(makeMeasureSpec, makeMeasureSpec3);
        }
        this.f1613r = getMeasuredWidth() / 3;
        int a2 = y0.c.a(72);
        if (this.f1613r > a2) {
            this.f1613r = a2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x01ad, code lost:
        if (r8 >= (r0 + r3)) goto L113;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.FilePanelView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCacheEnabled(boolean z2) {
        this.f1605j = z2;
        AbsListView[] absListViewArr = this.f1603h;
        if (z2) {
            AbsListView absListView = absListViewArr[0];
            if (absListView != null) {
                absListView.setCacheColorHint(0);
            }
            AbsListView absListView2 = absListViewArr[1];
            if (absListView2 != null) {
                absListView2.setCacheColorHint(0);
                return;
            }
            return;
        }
        AbsListView absListView3 = absListViewArr[0];
        if (absListView3 != null) {
            absListView3.setDrawingCacheEnabled(true);
        }
        AbsListView absListView4 = absListViewArr[1];
        if (absListView4 != null) {
            absListView4.setDrawingCacheEnabled(true);
        }
    }

    public void setCircleView(View view) {
        this.f1600e = view;
        view.setVisibility(8);
        addView(this.f1600e);
    }

    public void setExtendView(ConstraintLayout constraintLayout) {
        this.f1599d = constraintLayout;
        constraintLayout.setVisibility(8);
        addView(this.f1599d);
    }

    public void setExtendVisible(boolean z2) {
        int i2;
        float f2;
        ConstraintLayout constraintLayout = this.f1599d;
        if (constraintLayout != null) {
            if (z2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            constraintLayout.setVisibility(i2);
            ConstraintLayout constraintLayout2 = this.f1599d;
            if (z2) {
                f2 = constraintLayout2.getMeasuredHeight();
            } else {
                f2 = 0.0f;
            }
            constraintLayout2.setTranslationY(f2);
            this.f1599d.invalidate();
        }
    }

    public void setFastScrollEnabled(boolean z2) {
        this.f1606k = z2;
        AbsListView[] absListViewArr = this.f1603h;
        AbsListView absListView = absListViewArr[0];
        if (absListView != null) {
            absListView.setFastScrollEnabled(z2);
        }
        AbsListView absListView2 = absListViewArr[1];
        if (absListView2 != null) {
            absListView2.setFastScrollEnabled(z2);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    public void setMessage(int i2) {
        boolean z2;
        AbsListView absListView = this.f1603h[this.f1596a];
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && absListView != null && absListView.getCount() > s0.b.g(1)) {
            z2 = false;
        }
        TextView textView = this.f1601f;
        if (z2) {
            textView.setVisibility(0);
            textView.setText(i2);
            return;
        }
        textView.setVisibility(8);
    }

    public void setOnExtendShowListener(f fVar) {
        this.f1619x = fVar;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1615t = onItemClickListener;
        AbsListView[] absListViewArr = this.f1603h;
        AbsListView absListView = absListViewArr[0];
        if (absListView != null) {
            absListView.setOnItemClickListener(onItemClickListener);
        }
        AbsListView absListView2 = absListViewArr[1];
        if (absListView2 != null) {
            absListView2.setOnItemClickListener(onItemClickListener);
        }
    }

    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.f1616u = onItemLongClickListener;
        AbsListView[] absListViewArr = this.f1603h;
        AbsListView absListView = absListViewArr[0];
        if (absListView != null) {
            absListView.setOnItemLongClickListener(onItemLongClickListener);
        }
        AbsListView absListView2 = absListViewArr[1];
        if (absListView2 != null) {
            absListView2.setOnItemLongClickListener(onItemLongClickListener);
        }
    }

    public void setOnItemSelectChanged(h.a aVar) {
        this.f1617v = aVar;
        AbsListView[] absListViewArr = this.f1603h;
        AbsListView absListView = absListViewArr[0];
        if (absListView != null && absListView.getAdapter() != null) {
            ((c0.h) absListViewArr[0].getAdapter()).f334n = aVar;
        }
        AbsListView absListView2 = absListViewArr[1];
        if (absListView2 != null && absListView2.getAdapter() != null) {
            ((c0.h) absListViewArr[1].getAdapter()).f334n = aVar;
        }
    }

    public void setOnListRefreshListener(g gVar) {
        this.f1618w = gVar;
    }

    public void setOnPageChangedListener(h hVar) {
        this.f1620y = hVar;
    }

    public void setPageChangeEnable(boolean z2) {
        AbsListView[] absListViewArr = this.f1603h;
        if (absListViewArr[0] != null && absListViewArr[1] != null && z2) {
            this.f1621z |= 16;
            if (this.f1602g == null) {
                Context context = getContext();
                Drawable g2 = y0.c.g(context, R.drawable.bg_page_indicator);
                this.f1602g = new View[2];
                for (int i2 = 0; i2 < 2; i2++) {
                    this.f1602g[i2] = new View(context);
                    this.f1602g[i2].setBackgroundDrawable(g2);
                    this.f1602g[i2].setVisibility(8);
                    addView(this.f1602g[i2]);
                }
                invalidate();
            }
        } else if (!z2) {
            this.f1621z &= -17;
        }
    }

    public void setSelectByIcon(boolean z2) {
        if (z2) {
            this.f1621z |= 256;
        } else {
            this.f1621z &= -257;
        }
        AbsListView[] absListViewArr = this.f1603h;
        AbsListView absListView = absListViewArr[0];
        if (absListView != null) {
            ((c0.h) absListView.getAdapter()).m(z2);
        }
        AbsListView absListView2 = absListViewArr[1];
        if (absListView2 != null) {
            ((c0.h) absListView2.getAdapter()).m(z2);
        }
    }
}
