package f;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Scroller;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import ru.zdevs.zarchiver.ZImageViewer;
/* loaded from: classes.dex */
public class b extends ViewGroup {
    public static final int[] S = {16842931};
    public static final a T = new a();
    public static final animation.InterpolatorC0013b U = new animation.InterpolatorC0013b();
    public int A;
    public float B;
    public float C;
    public float D;
    public float E;
    public int F;
    public VelocityTracker G;
    public int H;
    public int I;
    public int J;
    public int K;
    public EdgeEffect L;
    public EdgeEffect M;
    public boolean N;
    public boolean O;
    public int P;
    public final c Q;
    public int R;

    /* renamed from: a  reason: collision with root package name */
    public int f573a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<e> f574b;

    /* renamed from: c  reason: collision with root package name */
    public final e f575c;

    /* renamed from: d  reason: collision with root package name */
    public final Rect f576d;

    /* renamed from: e  reason: collision with root package name */
    public f.a f577e;

    /* renamed from: f  reason: collision with root package name */
    public int f578f;

    /* renamed from: g  reason: collision with root package name */
    public int f579g;

    /* renamed from: h  reason: collision with root package name */
    public Parcelable f580h;

    /* renamed from: i  reason: collision with root package name */
    public Scroller f581i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f582j;

    /* renamed from: k  reason: collision with root package name */
    public i f583k;

    /* renamed from: l  reason: collision with root package name */
    public int f584l;

    /* renamed from: m  reason: collision with root package name */
    public Drawable f585m;

    /* renamed from: n  reason: collision with root package name */
    public int f586n;

    /* renamed from: o  reason: collision with root package name */
    public int f587o;

    /* renamed from: p  reason: collision with root package name */
    public float f588p;

    /* renamed from: q  reason: collision with root package name */
    public float f589q;

    /* renamed from: r  reason: collision with root package name */
    public int f590r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f591s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f592t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f593u;

    /* renamed from: v  reason: collision with root package name */
    public int f594v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f595w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f596x;

    /* renamed from: y  reason: collision with root package name */
    public int f597y;

    /* renamed from: z  reason: collision with root package name */
    public int f598z;

    /* loaded from: classes.dex */
    public class a implements Comparator<e> {
        @Override // java.util.Comparator
        public final int compare(e eVar, e eVar2) {
            return eVar.f601b - eVar2.f601b;
        }
    }

    /* renamed from: f.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class animation.InterpolatorC0013b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            bVar.setScrollState(0);
            bVar.o();
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface d {
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public FrameLayout f600a;

        /* renamed from: b  reason: collision with root package name */
        public int f601b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f602c;

        /* renamed from: d  reason: collision with root package name */
        public float f603d;

        /* renamed from: e  reason: collision with root package name */
        public float f604e;
    }

    /* loaded from: classes.dex */
    public class g extends View.AccessibilityDelegate {
        public g() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
            if (r0.b() > 1) goto L5;
         */
        @Override // android.view.View.AccessibilityDelegate
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onInitializeAccessibilityEvent(android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
            /*
                r2 = this;
                super.onInitializeAccessibilityEvent(r3, r4)
                java.lang.Class<f.b> r3 = f.b.class
                java.lang.String r3 = r3.getName()
                r4.setClassName(r3)
                f.b r3 = f.b.this
                f.a r0 = r3.f577e
                if (r0 == 0) goto L1a
                int r0 = r0.b()
                r1 = 1
                if (r0 <= r1) goto L1a
                goto L1b
            L1a:
                r1 = 0
            L1b:
                r4.setScrollable(r1)
                int r0 = r4.getEventType()
                r1 = 4096(0x1000, float:5.74E-42)
                if (r0 != r1) goto L3b
                f.a r0 = r3.f577e
                if (r0 == 0) goto L3b
                int r0 = r0.b()
                r4.setItemCount(r0)
                int r0 = r3.f578f
                r4.setFromIndex(r0)
                int r3 = r3.f578f
                r4.setToIndex(r3)
            L3b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: f.b.g.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            boolean z2;
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(b.class.getName());
            b bVar = b.this;
            f.a aVar = bVar.f577e;
            if (aVar != null && aVar.b() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            accessibilityNodeInfo.setScrollable(z2);
            if (bVar.canScrollHorizontally(1)) {
                accessibilityNodeInfo.addAction(4096);
            }
            if (bVar.canScrollHorizontally(-1)) {
                accessibilityNodeInfo.addAction(8192);
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
            if (super.performAccessibilityAction(view, i2, bundle)) {
                return true;
            }
            b bVar = b.this;
            if (i2 != 4096) {
                if (i2 != 8192 || !bVar.canScrollHorizontally(-1)) {
                    return false;
                }
                bVar.setCurrentItem(bVar.f578f - 1);
                return true;
            } else if (!bVar.canScrollHorizontally(1)) {
                return false;
            } else {
                bVar.setCurrentItem(bVar.f578f + 1);
                return true;
            }
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        void a();

        void b();

        void c();
    }

    /* loaded from: classes.dex */
    public class i extends DataSetObserver {
        public i() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            b.this.e();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            b.this.e();
        }
    }

    /* loaded from: classes.dex */
    public static class j extends AbsSavedState {
        public static final Parcelable.Creator<j> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        public int f611a;

        /* renamed from: b  reason: collision with root package name */
        public Parcelable f612b;

        /* loaded from: classes.dex */
        public class a implements Parcelable.ClassLoaderCreator<j> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final j createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new j(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i2) {
                return new j[i2];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new j(parcel, null);
            }
        }

        public j(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f611a + "}";
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f611a);
            parcel.writeParcelable(this.f612b, i2);
        }

        public j(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? j.class.getClassLoader() : classLoader;
            this.f611a = parcel.readInt();
            this.f612b = parcel.readParcelable(classLoader);
        }
    }

    public b(Context context) {
        super(context);
        this.f574b = new ArrayList<>();
        this.f575c = new e();
        this.f576d = new Rect();
        this.f579g = -1;
        this.f580h = null;
        this.f588p = -3.4028235E38f;
        this.f589q = Float.MAX_VALUE;
        this.f594v = 1;
        this.F = -1;
        this.N = true;
        this.Q = new c();
        this.R = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.f581i = new Scroller(context2, U);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f2 = context2.getResources().getDisplayMetrics().density;
        this.A = viewConfiguration.getScaledPagingTouchSlop();
        this.H = (int) (400.0f * f2);
        this.I = viewConfiguration.getScaledMaximumFlingVelocity();
        this.L = new EdgeEffect(context2);
        this.M = new EdgeEffect(context2);
        this.J = (int) (25.0f * f2);
        this.K = (int) (2.0f * f2);
        this.f597y = (int) (f2 * 16.0f);
        setAccessibilityDelegate(new g());
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        setOnApplyWindowInsetsListener(new f.c(this));
    }

    public static boolean c(View view, boolean z2, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && c(childAt, true, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z2 && view.canScrollHorizontally(-i2)) {
            return true;
        }
        return false;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z2) {
        if (this.f592t != z2) {
            this.f592t = z2;
        }
    }

    public final e a(int i2, int i3) {
        e eVar = new e();
        eVar.f601b = i2;
        ZImageViewer.e eVar2 = (ZImageViewer.e) this.f577e;
        eVar2.getClass();
        Context context = eVar2.f1322a;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ProgressBar progressBar = new ProgressBar(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        progressBar.setLayoutParams(layoutParams);
        progressBar.setIndeterminate(true);
        g.d dVar = new g.d(context);
        dVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ZImageViewer zImageViewer = ZImageViewer.this;
        dVar.setOnClickListener(zImageViewer);
        dVar.setOnImageEventListener(zImageViewer);
        dVar.setOrientation(-1);
        dVar.setTag(frameLayout);
        if (eVar2.f1323b.c()) {
            dVar.w(eVar2.e(i2), false);
        }
        frameLayout.addView(dVar);
        frameLayout.addView(progressBar);
        addView(frameLayout);
        eVar.f600a = frameLayout;
        this.f577e.getClass();
        eVar.f603d = 1.0f;
        ArrayList<e> arrayList = this.f574b;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.add(i3, eVar);
        } else {
            arrayList.add(eVar);
        }
        return eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        e g2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (g2 = g(childAt)) != null && g2.f601b == this.f578f) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i3 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
            return;
        }
        arrayList.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        e g2;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (g2 = g(childAt)) != null && g2.f601b == this.f578f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        boolean z2;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = new f();
        }
        f fVar = (f) layoutParams;
        boolean z3 = fVar.f605a;
        if (view.getClass().getAnnotation(d.class) != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = z3 | z2;
        fVar.f605a = z4;
        if (this.f591s) {
            if (!z4) {
                fVar.f608d = true;
                addViewInLayout(view, i2, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i2, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(int r8) {
        /*
            r7 = this;
            android.view.View r0 = r7.findFocus()
            r1 = 1
            r2 = 0
            if (r0 != r7) goto L9
            goto L63
        L9:
            if (r0 == 0) goto L64
            android.view.ViewParent r3 = r0.getParent()
        Lf:
            boolean r4 = r3 instanceof android.view.ViewGroup
            if (r4 == 0) goto L1c
            if (r3 != r7) goto L17
            r3 = r1
            goto L1d
        L17:
            android.view.ViewParent r3 = r3.getParent()
            goto Lf
        L1c:
            r3 = r2
        L1d:
            if (r3 != 0) goto L64
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getSimpleName()
            r3.append(r4)
            android.view.ViewParent r0 = r0.getParent()
        L33:
            boolean r4 = r0 instanceof android.view.ViewGroup
            if (r4 == 0) goto L4c
            java.lang.String r4 = " => "
            r3.append(r4)
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getSimpleName()
            r3.append(r4)
            android.view.ViewParent r0 = r0.getParent()
            goto L33
        L4c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.<init>(r4)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "ViewPager"
            android.util.Log.e(r3, r0)
        L63:
            r0 = 0
        L64:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r7, r0, r8)
            r4 = 66
            r5 = 17
            if (r3 == 0) goto Lb5
            if (r3 == r0) goto Lb5
            android.graphics.Rect r6 = r7.f576d
            if (r8 != r5) goto L99
            android.graphics.Rect r4 = r7.f(r6, r3)
            int r4 = r4.left
            android.graphics.Rect r5 = r7.f(r6, r0)
            int r5 = r5.left
            if (r0 == 0) goto L93
            if (r4 < r5) goto L93
            int r0 = r7.f578f
            if (r0 <= 0) goto Lcf
            int r0 = r0 - r1
            r7.f593u = r2
            r7.t(r0, r2, r1, r2)
            goto Ld0
        L93:
            boolean r0 = r3.requestFocus()
        L97:
            r2 = r0
            goto Ld1
        L99:
            if (r8 != r4) goto Ld1
            android.graphics.Rect r1 = r7.f(r6, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r7.f(r6, r0)
            int r2 = r2.left
            if (r0 == 0) goto Lb0
            if (r1 > r2) goto Lb0
            boolean r0 = r7.l()
            goto L97
        Lb0:
            boolean r0 = r3.requestFocus()
            goto L97
        Lb5:
            if (r8 == r5) goto Lc4
            if (r8 != r1) goto Lba
            goto Lc4
        Lba:
            if (r8 == r4) goto Lbf
            r0 = 2
            if (r8 != r0) goto Ld1
        Lbf:
            boolean r2 = r7.l()
            goto Ld1
        Lc4:
            int r0 = r7.f578f
            if (r0 <= 0) goto Lcf
            int r0 = r0 - r1
            r7.f593u = r2
            r7.t(r0, r2, r1, r2)
            goto Ld0
        Lcf:
            r1 = r2
        Ld0:
            r2 = r1
        Ld1:
            if (r2 == 0) goto Lda
            int r8 = android.view.SoundEffectConstants.getContantForFocusDirection(r8)
            r7.playSoundEffect(r8)
        Lda:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.b(int):boolean");
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        if (this.f577e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i2 < 0) {
            if (scrollX <= ((int) (clientWidth * this.f588p))) {
                return false;
            }
            return true;
        } else if (i2 <= 0 || scrollX >= ((int) (clientWidth * this.f589q))) {
            return false;
        } else {
            return true;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.f582j = true;
        if (!this.f581i.isFinished() && this.f581i.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f581i.getCurrX();
            int currY = this.f581i.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!m(currX)) {
                    this.f581i.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            super.postInvalidateOnAnimation();
            return;
        }
        d(true);
    }

    public final void d(boolean z2) {
        boolean z3;
        if (this.R == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            setScrollingCacheEnabled(false);
            if (!this.f581i.isFinished()) {
                this.f581i.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f581i.getCurrX();
                int currY = this.f581i.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m(currX);
                    }
                }
            }
        }
        this.f593u = false;
        int i2 = 0;
        while (true) {
            ArrayList<e> arrayList = this.f574b;
            if (i2 >= arrayList.size()) {
                break;
            }
            e eVar = arrayList.get(i2);
            if (eVar.f602c) {
                eVar.f602c = false;
                z3 = true;
            }
            i2++;
        }
        if (z3) {
            c cVar = this.Q;
            if (z2) {
                super.postOnAnimation(cVar);
            } else {
                cVar.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) {
        /*
            r5 = this;
            boolean r0 = super.dispatchKeyEvent(r6)
            r1 = 1
            if (r0 != 0) goto L66
            int r0 = r6.getAction()
            r2 = 0
            if (r0 != 0) goto L61
            int r0 = r6.getKeyCode()
            r3 = 21
            r4 = 2
            if (r0 == r3) goto L48
            r3 = 22
            if (r0 == r3) goto L36
            r3 = 61
            if (r0 == r3) goto L20
            goto L61
        L20:
            boolean r0 = r6.hasNoModifiers()
            if (r0 == 0) goto L2b
            boolean r6 = r5.b(r4)
            goto L62
        L2b:
            boolean r6 = r6.hasModifiers(r1)
            if (r6 == 0) goto L61
            boolean r6 = r5.b(r1)
            goto L62
        L36:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L41
            boolean r6 = r5.l()
            goto L62
        L41:
            r6 = 66
            boolean r6 = r5.b(r6)
            goto L62
        L48:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L5a
            int r6 = r5.f578f
            if (r6 <= 0) goto L61
            int r6 = r6 - r1
            r5.f593u = r2
            r5.t(r6, r2, r1, r2)
            r6 = r1
            goto L62
        L5a:
            r6 = 17
            boolean r6 = r5.b(r6)
            goto L62
        L61:
            r6 = r2
        L62:
            if (r6 == 0) goto L65
            goto L66
        L65:
            r1 = r2
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e g2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (g2 = g(childAt)) != null && g2.f601b == this.f578f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        f.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z2 = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (aVar = this.f577e) == null || aVar.b() <= 1)) {
            this.L.finish();
            this.M.finish();
        } else {
            if (!this.L.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f588p * width);
                this.L.setSize(height, width);
                z2 = false | this.L.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.M.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f589q + 1.0f)) * width2);
                this.M.setSize(height2, width2);
                z2 |= this.M.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z2) {
            super.postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f585m;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public final void e() {
        boolean z2;
        int b2 = this.f577e.b();
        this.f573a = b2;
        ArrayList<e> arrayList = this.f574b;
        if (arrayList.size() < (this.f594v * 2) + 1 && arrayList.size() < b2) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i2 = this.f578f;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            f.a aVar = this.f577e;
            FrameLayout frameLayout = arrayList.get(i3).f600a;
            aVar.getClass();
        }
        Collections.sort(arrayList, T);
        if (z2) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                f fVar = (f) getChildAt(i4).getLayoutParams();
                if (!fVar.f605a) {
                    fVar.f607c = 0.0f;
                }
            }
            t(i2, 0, false, true);
            requestLayout();
        }
    }

    public final Rect f(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final e g(View view) {
        boolean z2;
        int i2 = 0;
        while (true) {
            ArrayList<e> arrayList = this.f574b;
            if (i2 < arrayList.size()) {
                e eVar = arrayList.get(i2);
                f.a aVar = this.f577e;
                FrameLayout frameLayout = eVar.f600a;
                ((ZImageViewer.e) aVar).getClass();
                if (view == frameLayout) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return eVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new f();
    }

    public f.a getAdapter() {
        return this.f577e;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i2, int i3) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f578f;
    }

    public int getOffscreenPageLimit() {
        return this.f594v;
    }

    public int getPageMargin() {
        return this.f584l;
    }

    public final e h() {
        float f2;
        float f3;
        e eVar;
        int i2;
        int clientWidth = getClientWidth();
        float f4 = 0.0f;
        if (clientWidth > 0) {
            f2 = getScrollX() / clientWidth;
        } else {
            f2 = 0.0f;
        }
        if (clientWidth > 0) {
            f3 = this.f584l / clientWidth;
        } else {
            f3 = 0.0f;
        }
        int i3 = 0;
        boolean z2 = true;
        e eVar2 = null;
        int i4 = -1;
        float f5 = 0.0f;
        while (true) {
            ArrayList<e> arrayList = this.f574b;
            if (i3 < arrayList.size()) {
                e eVar3 = arrayList.get(i3);
                if (!z2 && eVar3.f601b != (i2 = i4 + 1)) {
                    e eVar4 = this.f575c;
                    eVar4.f604e = f4 + f5 + f3;
                    eVar4.f601b = i2;
                    this.f577e.getClass();
                    eVar4.f603d = 1.0f;
                    i3--;
                    eVar = eVar4;
                } else {
                    eVar = eVar3;
                }
                f4 = eVar.f604e;
                float f6 = eVar.f603d + f4 + f3;
                if (!z2 && f2 < f4) {
                    return eVar2;
                }
                if (f2 < f6 || i3 == arrayList.size() - 1) {
                    break;
                }
                int i5 = eVar.f601b;
                float f7 = eVar.f603d;
                i3++;
                z2 = false;
                e eVar5 = eVar;
                i4 = i5;
                f5 = f7;
                eVar2 = eVar5;
            } else {
                return eVar2;
            }
        }
        return eVar;
    }

    public final e i(int i2) {
        int i3 = 0;
        while (true) {
            ArrayList<e> arrayList = this.f574b;
            if (i3 < arrayList.size()) {
                e eVar = arrayList.get(i3);
                if (eVar.f601b == i2) {
                    return eVar;
                }
                i3++;
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(int r9, float r10, int r11) {
        /*
            r8 = this;
            int r9 = r8.P
            r10 = 1
            if (r9 <= 0) goto L6a
            int r9 = r8.getScrollX()
            int r11 = r8.getPaddingLeft()
            int r0 = r8.getPaddingRight()
            int r1 = r8.getWidth()
            int r2 = r8.getChildCount()
            r3 = 0
        L1a:
            if (r3 >= r2) goto L6a
            android.view.View r4 = r8.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            f.b$f r5 = (f.b.f) r5
            boolean r6 = r5.f605a
            if (r6 != 0) goto L2b
            goto L67
        L2b:
            int r5 = r5.f606b
            r5 = r5 & 7
            if (r5 == r10) goto L4c
            r6 = 3
            if (r5 == r6) goto L46
            r6 = 5
            if (r5 == r6) goto L39
            r5 = r11
            goto L5b
        L39:
            int r5 = r1 - r0
            int r6 = r4.getMeasuredWidth()
            int r5 = r5 - r6
            int r6 = r4.getMeasuredWidth()
            int r0 = r0 + r6
            goto L58
        L46:
            int r5 = r4.getWidth()
            int r5 = r5 + r11
            goto L5b
        L4c:
            int r5 = r4.getMeasuredWidth()
            int r5 = r1 - r5
            int r5 = r5 / 2
            int r5 = java.lang.Math.max(r5, r11)
        L58:
            r7 = r5
            r5 = r11
            r11 = r7
        L5b:
            int r11 = r11 + r9
            int r6 = r4.getLeft()
            int r11 = r11 - r6
            if (r11 == 0) goto L66
            r4.offsetLeftAndRight(r11)
        L66:
            r11 = r5
        L67:
            int r3 = r3 + 1
            goto L1a
        L6a:
            r8.O = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.j(int, float, int):void");
    }

    public final void k(MotionEvent motionEvent) {
        int i2;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.F) {
            if (actionIndex == 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            this.B = motionEvent.getX(i2);
            this.F = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.G;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean l() {
        f.a aVar = this.f577e;
        if (aVar == null || this.f578f >= aVar.b() - 1) {
            return false;
        }
        this.f593u = false;
        t(this.f578f + 1, 0, true, false);
        return true;
    }

    public final boolean m(int i2) {
        if (this.f574b.size() == 0) {
            if (this.N) {
                return false;
            }
            this.O = false;
            j(0, 0.0f, 0);
            if (this.O) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        e h2 = h();
        int clientWidth = getClientWidth();
        int i3 = this.f584l;
        int i4 = clientWidth + i3;
        float f2 = clientWidth;
        int i5 = h2.f601b;
        float f3 = ((i2 / f2) - h2.f604e) / (h2.f603d + (i3 / f2));
        this.O = false;
        j(i5, f3, (int) (i4 * f3));
        if (this.O) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final boolean n(float f2) {
        boolean z2;
        boolean z3;
        float f3 = this.B - f2;
        this.B = f2;
        float scrollX = getScrollX() + f3;
        float clientWidth = getClientWidth();
        float f4 = this.f588p * clientWidth;
        float f5 = this.f589q * clientWidth;
        ArrayList<e> arrayList = this.f574b;
        boolean z4 = false;
        e eVar = arrayList.get(0);
        e eVar2 = arrayList.get(arrayList.size() - 1);
        if (eVar.f601b != 0) {
            f4 = eVar.f604e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (eVar2.f601b != this.f577e.b() - 1) {
            f5 = eVar2.f604e * clientWidth;
            z3 = false;
        } else {
            z3 = true;
        }
        if (scrollX < f4) {
            if (z2) {
                this.L.onPull(Math.abs(f4 - scrollX) / clientWidth);
                z4 = true;
            }
            scrollX = f4;
        } else if (scrollX > f5) {
            if (z3) {
                this.M.onPull(Math.abs(scrollX - f5) / clientWidth);
                z4 = true;
            }
            scrollX = f5;
        }
        int i2 = (int) scrollX;
        this.B = (scrollX - i2) + this.B;
        scrollTo(i2, getScrollY());
        m(i2);
        return z4;
    }

    public final void o() {
        p(this.f578f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.Q);
        Scroller scroller = this.f581i;
        if (scroller != null && !scroller.isFinished()) {
            this.f581i.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        int i2;
        float f2;
        ArrayList<e> arrayList;
        float f3;
        super.onDraw(canvas);
        if (this.f584l > 0 && this.f585m != null) {
            ArrayList<e> arrayList2 = this.f574b;
            if (arrayList2.size() > 0 && this.f577e != null) {
                int scrollX = getScrollX();
                float width2 = getWidth();
                float f4 = this.f584l / width2;
                int i3 = 0;
                e eVar = arrayList2.get(0);
                float f5 = eVar.f604e;
                int size = arrayList2.size();
                int i4 = eVar.f601b;
                int i5 = arrayList2.get(size - 1).f601b;
                while (i4 < i5) {
                    while (true) {
                        i2 = eVar.f601b;
                        if (i4 <= i2 || i3 >= size) {
                            break;
                        }
                        i3++;
                        eVar = arrayList2.get(i3);
                    }
                    if (i4 == i2) {
                        float f6 = eVar.f604e;
                        float f7 = eVar.f603d;
                        f2 = (f6 + f7) * width2;
                        f5 = f6 + f7 + f4;
                    } else {
                        this.f577e.getClass();
                        f2 = (f5 + 1.0f) * width2;
                        f5 = 1.0f + f4 + f5;
                    }
                    if (this.f584l + f2 > scrollX) {
                        arrayList = arrayList2;
                        f3 = f4;
                        this.f585m.setBounds(Math.round(f2), this.f586n, Math.round(this.f584l + f2), this.f587o);
                        this.f585m.draw(canvas);
                    } else {
                        arrayList = arrayList2;
                        f3 = f4;
                    }
                    if (f2 <= scrollX + width) {
                        i4++;
                        arrayList2 = arrayList;
                        f4 = f3;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f2;
        boolean z2;
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.f595w) {
                    return true;
                }
                if (this.f596x) {
                    return false;
                }
            }
            if (action != 0) {
                if (action != 2) {
                    if (action == 6) {
                        k(motionEvent);
                    }
                } else {
                    int i2 = this.F;
                    if (i2 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i2);
                        float x2 = motionEvent.getX(findPointerIndex);
                        float f3 = x2 - this.B;
                        float abs = Math.abs(f3);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.E);
                        int i3 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
                        if (i3 != 0) {
                            float f4 = this.B;
                            if ((f4 < this.f598z && i3 > 0) || (f4 > getWidth() - this.f598z && f3 < 0.0f)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2 && c(this, false, (int) f3, (int) x2, (int) y2)) {
                                this.B = x2;
                                this.C = y2;
                                this.f596x = true;
                                return false;
                            }
                        }
                        float f5 = this.A;
                        if (abs > f5 && abs * 0.5f > abs2) {
                            this.f595w = true;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            setScrollState(1);
                            if (i3 > 0) {
                                f2 = this.D + this.A;
                            } else {
                                f2 = this.D - this.A;
                            }
                            this.B = f2;
                            this.C = y2;
                            setScrollingCacheEnabled(true);
                        } else if (abs2 > f5) {
                            this.f596x = true;
                        }
                        if (this.f595w && n(x2)) {
                            super.postInvalidateOnAnimation();
                        }
                    }
                }
            } else {
                float x3 = motionEvent.getX();
                this.D = x3;
                this.B = x3;
                float y3 = motionEvent.getY();
                this.E = y3;
                this.C = y3;
                this.F = motionEvent.getPointerId(0);
                this.f596x = false;
                this.f582j = true;
                this.f581i.computeScrollOffset();
                if (this.R == 2 && Math.abs(this.f581i.getFinalX() - this.f581i.getCurrX()) > this.K) {
                    this.f581i.abortAnimation();
                    this.f593u = false;
                    o();
                    this.f595w = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                } else {
                    d(false);
                    this.f595w = false;
                }
            }
            if (this.G == null) {
                this.G = VelocityTracker.obtain();
            }
            this.G.addMovement(motionEvent);
            return this.f595w;
        }
        r();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        f fVar;
        f fVar2;
        boolean z2;
        int i4;
        setMeasuredDimension(View.getDefaultSize(0, i2), View.getDefaultSize(0, i3));
        int measuredWidth = getMeasuredWidth();
        this.f598z = Math.min(measuredWidth / 10, this.f597y);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            boolean z3 = true;
            int i6 = 1073741824;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8 && (fVar2 = (f) childAt.getLayoutParams()) != null && fVar2.f605a) {
                int i7 = fVar2.f606b;
                int i8 = i7 & 7;
                int i9 = i7 & 112;
                if (i9 != 48 && i9 != 80) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (i8 != 3 && i8 != 5) {
                    z3 = false;
                }
                int i10 = Integer.MIN_VALUE;
                if (z2) {
                    i4 = Integer.MIN_VALUE;
                    i10 = 1073741824;
                } else if (z3) {
                    i4 = 1073741824;
                } else {
                    i4 = Integer.MIN_VALUE;
                }
                int i11 = ((ViewGroup.LayoutParams) fVar2).width;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = paddingLeft;
                    }
                    i10 = 1073741824;
                } else {
                    i11 = paddingLeft;
                }
                int i12 = ((ViewGroup.LayoutParams) fVar2).height;
                if (i12 != -2) {
                    if (i12 == -1) {
                        i12 = measuredHeight;
                    }
                } else {
                    i12 = measuredHeight;
                    i6 = i4;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, i10), View.MeasureSpec.makeMeasureSpec(i12, i6));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z3) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i5++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f590r = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f591s = true;
        o();
        this.f591s = false;
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8 && ((fVar = (f) childAt2.getLayoutParams()) == null || !fVar.f605a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * fVar.f607c), 1073741824), this.f590r);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        int i5;
        e g2;
        int childCount = getChildCount();
        if ((i2 & 2) != 0) {
            i4 = childCount;
            i3 = 0;
            i5 = 1;
        } else {
            i3 = childCount - 1;
            i4 = -1;
            i5 = -1;
        }
        while (i3 != i4) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (g2 = g(childAt)) != null && g2.f601b == this.f578f && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i3 += i5;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j jVar = (j) parcelable;
        super.onRestoreInstanceState(jVar.getSuperState());
        if (this.f577e != null) {
            t(jVar.f611a, 0, false, true);
            return;
        }
        this.f579g = jVar.f611a;
        this.f580h = jVar.f612b;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        j jVar = new j(super.onSaveInstanceState());
        jVar.f611a = this.f578f;
        f.a aVar = this.f577e;
        if (aVar != null) {
            aVar.getClass();
            jVar.f612b = null;
        }
        return jVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            int i6 = this.f584l;
            q(i2, i4, i6, i6);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        f.a aVar;
        float f2;
        float f3;
        boolean z2 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f577e) == null || aVar.b() == 0) {
            return false;
        }
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                k(motionEvent);
                                this.B = motionEvent.getX(motionEvent.findPointerIndex(this.F));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.B = motionEvent.getX(actionIndex);
                            this.F = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (this.f595w) {
                        s(this.f578f, 0, true, false);
                        z2 = r();
                    }
                } else {
                    if (!this.f595w) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.F);
                        if (findPointerIndex == -1) {
                            z2 = r();
                        } else {
                            float x2 = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x2 - this.B);
                            float y2 = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y2 - this.C);
                            if (abs > this.A && abs > abs2) {
                                this.f595w = true;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                                float f4 = this.D;
                                if (x2 - f4 > 0.0f) {
                                    f3 = f4 + this.A;
                                } else {
                                    f3 = f4 - this.A;
                                }
                                this.B = f3;
                                this.C = y2;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.f595w) {
                        z2 = false | n(motionEvent.getX(motionEvent.findPointerIndex(this.F)));
                    }
                }
            } else if (this.f595w) {
                VelocityTracker velocityTracker = this.G;
                velocityTracker.computeCurrentVelocity(1000, this.I);
                int xVelocity = (int) velocityTracker.getXVelocity(this.F);
                this.f593u = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                e h2 = h();
                float f5 = clientWidth;
                int i2 = h2.f601b;
                float f6 = ((scrollX / f5) - h2.f604e) / (h2.f603d + (this.f584l / f5));
                if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.F)) - this.D)) > this.J && Math.abs(xVelocity) > this.H) {
                    if (xVelocity <= 0) {
                        i2++;
                    }
                } else {
                    if (i2 >= this.f578f) {
                        f2 = 0.4f;
                    } else {
                        f2 = 0.6f;
                    }
                    i2 += (int) (f6 + f2);
                }
                ArrayList<e> arrayList = this.f574b;
                if (arrayList.size() > 0) {
                    i2 = Math.max(arrayList.get(0).f601b, Math.min(i2, arrayList.get(arrayList.size() - 1).f601b));
                }
                t(i2, xVelocity, true, true);
                z2 = r();
            }
        } else {
            this.f581i.abortAnimation();
            this.f593u = false;
            o();
            float x3 = motionEvent.getX();
            this.D = x3;
            this.B = x3;
            float y3 = motionEvent.getY();
            this.E = y3;
            this.C = y3;
            this.F = motionEvent.getPointerId(0);
        }
        if (z2) {
            super.postInvalidateOnAnimation();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x02fc, code lost:
        if (r4 == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
        if (r8 == r9) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x039b A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(int r18) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.p(int):void");
    }

    @Override // android.view.View
    public final void postInvalidateOnAnimation() {
        super.postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public final void postOnAnimation(Runnable runnable) {
        super.postOnAnimation(runnable);
    }

    public final void q(int i2, int i3, int i4, int i5) {
        float f2;
        if (i3 > 0 && !this.f574b.isEmpty()) {
            if (!this.f581i.isFinished()) {
                this.f581i.setFinalX(getCurrentItem() * getClientWidth());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)) * (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)), getScrollY());
            return;
        }
        e i6 = i(this.f578f);
        if (i6 != null) {
            f2 = Math.min(i6.f604e, this.f589q);
        } else {
            f2 = 0.0f;
        }
        int paddingLeft = (int) (f2 * ((i2 - getPaddingLeft()) - getPaddingRight()));
        if (paddingLeft != getScrollX()) {
            d(false);
            scrollTo(paddingLeft, getScrollY());
        }
    }

    public final boolean r() {
        this.F = -1;
        this.f595w = false;
        this.f596x = false;
        VelocityTracker velocityTracker = this.G;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.G = null;
        }
        this.L.onRelease();
        this.M.onRelease();
        if (!this.L.isFinished() && !this.M.isFinished()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f591s) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s(int i2, int i3, boolean z2, boolean z3) {
        int i4;
        boolean z4;
        int scrollX;
        int abs;
        e i5 = i(i2);
        if (i5 != null) {
            i4 = (int) (Math.max(this.f588p, Math.min(i5.f604e, this.f589q)) * getClientWidth());
        } else {
            i4 = 0;
        }
        if (z2) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            Scroller scroller = this.f581i;
            if (scroller != null && !scroller.isFinished()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                if (this.f582j) {
                    scrollX = this.f581i.getCurrX();
                } else {
                    scrollX = this.f581i.getStartX();
                }
                this.f581i.abortAnimation();
                setScrollingCacheEnabled(false);
            } else {
                scrollX = getScrollX();
            }
            int i6 = scrollX;
            int scrollY = getScrollY();
            int i7 = i4 - i6;
            int i8 = 0 - scrollY;
            if (i7 == 0 && i8 == 0) {
                d(false);
                o();
                setScrollState(0);
                return;
            }
            setScrollingCacheEnabled(true);
            setScrollState(2);
            int clientWidth = getClientWidth();
            int i9 = clientWidth / 2;
            float f2 = clientWidth;
            float f3 = i9;
            float sin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i7) * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f3) + f3;
            int abs2 = Math.abs(i3);
            if (abs2 > 0) {
                abs = Math.round(Math.abs(sin / abs2) * 1000.0f) * 4;
            } else {
                this.f577e.getClass();
                abs = (int) (((Math.abs(i7) / ((f2 * 1.0f) + this.f584l)) + 1.0f) * 100.0f);
            }
            int min = Math.min(abs, 600);
            this.f582j = false;
            this.f581i.startScroll(i6, scrollY, i7, i8, min);
            super.postInvalidateOnAnimation();
            return;
        }
        d(false);
        scrollTo(i4, 0);
        m(i4);
    }

    public void setAdapter(f.a aVar) {
        ArrayList<e> arrayList;
        f.a aVar2 = this.f577e;
        if (aVar2 != null) {
            synchronized (aVar2) {
            }
            this.f577e.getClass();
            int i2 = 0;
            while (true) {
                arrayList = this.f574b;
                if (i2 >= arrayList.size()) {
                    break;
                }
                e eVar = arrayList.get(i2);
                f.a aVar3 = this.f577e;
                int i3 = eVar.f601b;
                aVar3.a(this, eVar.f600a);
                i2++;
            }
            this.f577e.getClass();
            arrayList.clear();
            int i4 = 0;
            while (i4 < getChildCount()) {
                if (!((f) getChildAt(i4).getLayoutParams()).f605a) {
                    removeViewAt(i4);
                    i4--;
                }
                i4++;
            }
            this.f578f = 0;
            scrollTo(0, 0);
        }
        this.f577e = aVar;
        this.f573a = 0;
        if (aVar != null) {
            if (this.f583k == null) {
                this.f583k = new i();
            }
            this.f577e.c();
            this.f593u = false;
            boolean z2 = this.N;
            this.N = true;
            this.f573a = this.f577e.b();
            if (this.f579g >= 0) {
                this.f577e.getClass();
                t(this.f579g, 0, false, true);
                this.f579g = -1;
                this.f580h = null;
            } else if (!z2) {
                o();
            } else {
                requestLayout();
            }
        }
    }

    public void setCurrentItem(int i2) {
        this.f593u = false;
        t(i2, 0, !this.N, false);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.f594v) {
            this.f594v = i2;
            o();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(h hVar) {
    }

    public void setPageMargin(int i2) {
        int i3 = this.f584l;
        this.f584l = i2;
        int width = getWidth();
        q(width, width, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z2;
        this.f585m = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        if (drawable == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        setWillNotDraw(z2);
        invalidate();
    }

    public void setScrollState(int i2) {
        if (this.R == i2) {
            return;
        }
        this.R = i2;
    }

    public final void t(int i2, int i3, boolean z2, boolean z3) {
        f.a aVar = this.f577e;
        boolean z4 = false;
        if (aVar != null && aVar.b() > 0) {
            ArrayList<e> arrayList = this.f574b;
            if (!z3 && this.f578f == i2 && arrayList.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 >= this.f577e.b()) {
                i2 = this.f577e.b() - 1;
            }
            int i4 = this.f594v;
            int i5 = this.f578f;
            if (i2 > i5 + i4 || i2 < i5 - i4) {
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    arrayList.get(i6).f602c = true;
                }
            }
            if (this.f578f != i2) {
                z4 = true;
            }
            if (this.N) {
                this.f578f = i2;
                requestLayout();
                return;
            }
            p(i2);
            s(i2, i3, z2, z4);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f585m;
    }

    /* loaded from: classes.dex */
    public static class f extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f605a;

        /* renamed from: b  reason: collision with root package name */
        public final int f606b;

        /* renamed from: c  reason: collision with root package name */
        public float f607c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f608d;

        public f() {
            super(-1, -1);
            this.f607c = 0.0f;
        }

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f607c = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.S);
            this.f606b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }
}
