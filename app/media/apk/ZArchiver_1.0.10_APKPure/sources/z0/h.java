package z0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: u  reason: collision with root package name */
    public static final a f2314u = new a();

    /* renamed from: a  reason: collision with root package name */
    public int f2315a;

    /* renamed from: b  reason: collision with root package name */
    public int f2316b;

    /* renamed from: d  reason: collision with root package name */
    public float[] f2318d;

    /* renamed from: e  reason: collision with root package name */
    public float[] f2319e;

    /* renamed from: f  reason: collision with root package name */
    public float[] f2320f;

    /* renamed from: g  reason: collision with root package name */
    public float[] f2321g;

    /* renamed from: h  reason: collision with root package name */
    public int[] f2322h;

    /* renamed from: i  reason: collision with root package name */
    public int[] f2323i;

    /* renamed from: j  reason: collision with root package name */
    public int[] f2324j;

    /* renamed from: k  reason: collision with root package name */
    public VelocityTracker f2325k;

    /* renamed from: l  reason: collision with root package name */
    public final float f2326l;

    /* renamed from: m  reason: collision with root package name */
    public float f2327m;

    /* renamed from: n  reason: collision with root package name */
    public final int f2328n;

    /* renamed from: o  reason: collision with root package name */
    public final Scroller f2329o;

    /* renamed from: p  reason: collision with root package name */
    public final c f2330p;

    /* renamed from: q  reason: collision with root package name */
    public View f2331q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f2332r;

    /* renamed from: s  reason: collision with root package name */
    public final ViewGroup f2333s;

    /* renamed from: c  reason: collision with root package name */
    public int f2317c = -1;

    /* renamed from: t  reason: collision with root package name */
    public final b f2334t = new b();

    /* loaded from: classes.dex */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h.this.o(0);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {
        public abstract int a(int i2);
    }

    public h(Context context, ViewGroup viewGroup, SlidingUpPanelLayout.b bVar) {
        if (viewGroup != null) {
            this.f2333s = viewGroup;
            this.f2330p = bVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f2328n = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f2316b = viewConfiguration.getScaledTouchSlop();
            this.f2326l = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f2327m = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f2329o = new Scroller(context, f2314u);
            return;
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    public final void a() {
        b();
        if (this.f2315a == 2) {
            Scroller scroller = this.f2329o;
            scroller.getCurrX();
            scroller.getCurrY();
            scroller.abortAnimation();
            scroller.getCurrX();
            int currY = scroller.getCurrY();
            SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
            SlidingUpPanelLayout.b(slidingUpPanelLayout, currY);
            slidingUpPanelLayout.invalidate();
        }
        o(0);
    }

    public final void b() {
        this.f2317c = -1;
        float[] fArr = this.f2318d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f2319e, 0.0f);
            Arrays.fill(this.f2320f, 0.0f);
            Arrays.fill(this.f2321g, 0.0f);
            Arrays.fill(this.f2322h, 0);
            Arrays.fill(this.f2323i, 0);
            Arrays.fill(this.f2324j, 0);
        }
        VelocityTracker velocityTracker = this.f2325k;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2325k = null;
        }
    }

    public final boolean c(float f2, float f3, int i2, int i3) {
        float abs = Math.abs(f2);
        float abs2 = Math.abs(f3);
        if ((this.f2322h[i2] & i3) != i3 || (0 & i3) == 0 || (this.f2324j[i2] & i3) == i3 || (this.f2323i[i2] & i3) == i3) {
            return false;
        }
        int i4 = this.f2316b;
        if (abs <= i4 && abs2 <= i4) {
            return false;
        }
        if (abs < abs2 * 0.5f) {
            this.f2330p.getClass();
        }
        if ((this.f2323i[i2] & i3) != 0 || abs <= this.f2316b) {
            return false;
        }
        return true;
    }

    public final boolean d(View view, float f2) {
        boolean z2;
        if (view == null) {
            return false;
        }
        c cVar = this.f2330p;
        cVar.getClass();
        if (SlidingUpPanelLayout.this.f374n > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || Math.abs(f2) <= this.f2316b) {
            return false;
        }
        return true;
    }

    public final void e(int i2) {
        float[] fArr = this.f2318d;
        if (fArr == null) {
            return;
        }
        fArr[i2] = 0.0f;
        this.f2319e[i2] = 0.0f;
        this.f2320f[i2] = 0.0f;
        this.f2321g[i2] = 0.0f;
        this.f2322h[i2] = 0;
        this.f2323i[i2] = 0;
        this.f2324j[i2] = 0;
    }

    public final int f(int i2, int i3, int i4) {
        int width;
        int abs;
        if (i2 == 0) {
            return 0;
        }
        float width2 = this.f2333s.getWidth() / 2;
        float sin = (((float) Math.sin((float) ((Math.min(1.0f, Math.abs(i2) / width) - 0.5f) * 0.4712389167638204d))) * width2) + width2;
        int abs2 = Math.abs(i3);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(sin / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i2) / i4) + 1.0f) * 256.0f);
        }
        return Math.min(abs, 600);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(float r9) {
        /*
            r8 = this;
            r0 = 1
            r8.f2332r = r0
            android.view.View r1 = r8.f2331q
            z0.h$c r2 = r8.f2330p
            com.sothree.slidinguppanel.SlidingUpPanelLayout$b r2 = (com.sothree.slidinguppanel.SlidingUpPanelLayout.b) r2
            com.sothree.slidinguppanel.SlidingUpPanelLayout r2 = com.sothree.slidinguppanel.SlidingUpPanelLayout.this
            boolean r3 = r2.f364d
            if (r3 == 0) goto L10
            float r9 = -r9
        L10:
            r3 = 0
            int r4 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r4 <= 0) goto L22
            float r5 = r2.f373m
            float r6 = r2.f375o
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 > 0) goto L22
            int r9 = r2.c(r6)
            goto L74
        L22:
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r4 <= 0) goto L33
            float r4 = r2.f373m
            float r6 = r2.f375o
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L33
            int r9 = r2.c(r5)
            goto L74
        L33:
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 >= 0) goto L44
            float r4 = r2.f373m
            float r6 = r2.f375o
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L44
            int r9 = r2.c(r6)
            goto L74
        L44:
            if (r9 >= 0) goto L53
            float r9 = r2.f373m
            float r4 = r2.f375o
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 >= 0) goto L53
            int r9 = r2.c(r3)
            goto L74
        L53:
            float r9 = r2.f373m
            float r4 = r2.f375o
            float r6 = r4 + r5
            r7 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 / r7
            int r6 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r6 < 0) goto L65
            int r9 = r2.c(r5)
            goto L74
        L65:
            float r5 = r4 / r7
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r9 < 0) goto L70
            int r9 = r2.c(r4)
            goto L74
        L70:
            int r9 = r2.c(r3)
        L74:
            z0.h r3 = r2.f384x
            if (r3 == 0) goto L9e
            int r1 = r1.getLeft()
            boolean r4 = r3.f2332r
            if (r4 == 0) goto L96
            android.view.VelocityTracker r4 = r3.f2325k
            int r5 = r3.f2317c
            float r4 = r4.getXVelocity(r5)
            int r4 = (int) r4
            android.view.VelocityTracker r5 = r3.f2325k
            int r6 = r3.f2317c
            float r5 = r5.getYVelocity(r6)
            int r5 = (int) r5
            r3.i(r1, r9, r4, r5)
            goto L9e
        L96:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased"
            r9.<init>(r0)
            throw r9
        L9e:
            r2.invalidate()
            r9 = 0
            r8.f2332r = r9
            int r1 = r8.f2315a
            if (r1 != r0) goto Lab
            r8.o(r9)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.h.g(float):void");
    }

    public final View h(int i2, int i3) {
        ViewGroup viewGroup = this.f2333s;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f2330p.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i2 >= childAt.getLeft() && i2 < childAt.getRight() && i3 >= childAt.getTop() && i3 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean i(int i2, int i3, int i4, int i5) {
        float f2;
        float f3;
        float f4;
        float f5;
        c cVar;
        int left = this.f2331q.getLeft();
        int top = this.f2331q.getTop();
        int i6 = i2 - left;
        int i7 = i3 - top;
        Scroller scroller = this.f2329o;
        if (i6 == 0 && i7 == 0) {
            scroller.abortAnimation();
            o(0);
            return false;
        }
        int i8 = (int) this.f2327m;
        int i9 = (int) this.f2326l;
        int abs = Math.abs(i4);
        if (abs < i8) {
            i4 = 0;
        } else if (abs > i9) {
            if (i4 > 0) {
                i4 = i9;
            } else {
                i4 = -i9;
            }
        }
        int i10 = (int) this.f2327m;
        int abs2 = Math.abs(i5);
        if (abs2 < i10) {
            i5 = 0;
        } else if (abs2 > i9) {
            if (i5 > 0) {
                i5 = i9;
            } else {
                i5 = -i9;
            }
        }
        int abs3 = Math.abs(i6);
        int abs4 = Math.abs(i7);
        int abs5 = Math.abs(i4);
        int abs6 = Math.abs(i5);
        int i11 = abs5 + abs6;
        int i12 = abs3 + abs4;
        if (i4 != 0) {
            f2 = abs5;
            f3 = i11;
        } else {
            f2 = abs3;
            f3 = i12;
        }
        float f6 = f2 / f3;
        if (i5 != 0) {
            f4 = abs6;
            f5 = i11;
        } else {
            f4 = abs4;
            f5 = i12;
        }
        float f7 = f4 / f5;
        this.f2330p.getClass();
        scroller.startScroll(left, top, i6, i7, (int) ((f(i7, i5, SlidingUpPanelLayout.this.f374n) * f7) + (f(i6, i4, 0) * f6)));
        o(2);
        return true;
    }

    public final void j(MotionEvent motionEvent) {
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f2325k == null) {
            this.f2325k = VelocityTracker.obtain();
        }
        this.f2325k.addMovement(motionEvent);
        int i3 = 0;
        c cVar = this.f2330p;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.f2315a == 1 && pointerId == this.f2317c) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i3 < pointerCount) {
                                            int pointerId2 = motionEvent.getPointerId(i3);
                                            if (pointerId2 != this.f2317c) {
                                                View h2 = h((int) motionEvent.getX(i3), (int) motionEvent.getY(i3));
                                                View view = this.f2331q;
                                                if (h2 == view && p(view, pointerId2)) {
                                                    i2 = this.f2317c;
                                                    break;
                                                }
                                            }
                                            i3++;
                                        } else {
                                            i2 = -1;
                                            break;
                                        }
                                    }
                                    if (i2 == -1) {
                                        k();
                                    }
                                }
                                e(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x2 = motionEvent.getX(actionIndex);
                        float y2 = motionEvent.getY(actionIndex);
                        m(x2, y2, pointerId3);
                        if (this.f2315a == 0) {
                            p(h((int) x2, (int) y2), pointerId3);
                            if ((this.f2322h[pointerId3] & 0) != 0) {
                                cVar.getClass();
                                return;
                            }
                            return;
                        }
                        int i4 = (int) x2;
                        int i5 = (int) y2;
                        View view2 = this.f2331q;
                        if (view2 != null && i4 >= view2.getLeft() && i4 < view2.getRight() && i5 >= view2.getTop() && i5 < view2.getBottom()) {
                            i3 = 1;
                        }
                        if (i3 != 0) {
                            p(this.f2331q, pointerId3);
                            return;
                        }
                        return;
                    }
                    if (this.f2315a == 1) {
                        g(0.0f);
                    }
                    b();
                    return;
                } else if (this.f2315a == 1) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f2317c);
                    float x3 = motionEvent.getX(findPointerIndex);
                    float y3 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f2320f;
                    int i6 = this.f2317c;
                    int i7 = (int) (x3 - fArr[i6]);
                    int i8 = (int) (y3 - this.f2321g[i6]);
                    this.f2331q.getLeft();
                    int top = this.f2331q.getTop() + i8;
                    int left = this.f2331q.getLeft();
                    int top2 = this.f2331q.getTop();
                    if (i7 != 0) {
                        cVar.getClass();
                        this.f2331q.offsetLeftAndRight(0 - left);
                    }
                    if (i8 != 0) {
                        top = cVar.a(top);
                        this.f2331q.offsetTopAndBottom(top - top2);
                    }
                    if (i7 != 0 || i8 != 0) {
                        SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
                        SlidingUpPanelLayout.b(slidingUpPanelLayout, top);
                        slidingUpPanelLayout.invalidate();
                    }
                    n(motionEvent);
                    return;
                } else {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (i3 < pointerCount2) {
                        int pointerId4 = motionEvent.getPointerId(i3);
                        float x4 = motionEvent.getX(i3);
                        float y4 = motionEvent.getY(i3);
                        float f2 = y4 - this.f2319e[pointerId4];
                        l(x4 - this.f2318d[pointerId4], f2, pointerId4);
                        if (this.f2315a != 1) {
                            View h3 = h((int) x4, (int) y4);
                            if (d(h3, f2) && p(h3, pointerId4)) {
                                break;
                            }
                            i3++;
                        } else {
                            break;
                        }
                    }
                    n(motionEvent);
                    return;
                }
            }
            if (this.f2315a == 1) {
                k();
            }
            b();
            return;
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View h4 = h((int) x5, (int) y5);
        m(x5, y5, pointerId5);
        p(h4, pointerId5);
        if ((this.f2322h[pointerId5] & 0) != 0) {
            cVar.getClass();
        }
    }

    public final void k() {
        VelocityTracker velocityTracker = this.f2325k;
        float f2 = this.f2326l;
        velocityTracker.computeCurrentVelocity(1000, f2);
        float xVelocity = this.f2325k.getXVelocity(this.f2317c);
        float f3 = this.f2327m;
        float abs = Math.abs(xVelocity);
        if (abs >= f3) {
            int i2 = (abs > f2 ? 1 : (abs == f2 ? 0 : -1));
        }
        float yVelocity = this.f2325k.getYVelocity(this.f2317c);
        float f4 = this.f2327m;
        float abs2 = Math.abs(yVelocity);
        if (abs2 < f4) {
            yVelocity = 0.0f;
        } else if (abs2 > f2) {
            if (yVelocity <= 0.0f) {
                f2 = -f2;
            }
            yVelocity = f2;
        }
        g(yVelocity);
    }

    public final void l(float f2, float f3, int i2) {
        boolean c2 = c(f2, f3, i2, 1);
        if (c(f3, f2, i2, 4)) {
            c2 |= true;
        }
        if (c(f2, f3, i2, 2)) {
            c2 |= true;
        }
        if (c(f3, f2, i2, 8)) {
            c2 |= true;
        }
        if (c2) {
            int[] iArr = this.f2323i;
            iArr[i2] = iArr[i2] | c2;
            this.f2330p.getClass();
        }
    }

    public final void m(float f2, float f3, int i2) {
        float[] fArr = this.f2318d;
        int i3 = 0;
        if (fArr == null || fArr.length <= i2) {
            int i4 = i2 + 1;
            float[] fArr2 = new float[i4];
            float[] fArr3 = new float[i4];
            float[] fArr4 = new float[i4];
            float[] fArr5 = new float[i4];
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int[] iArr3 = new int[i4];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f2319e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f2320f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f2321g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f2322h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f2323i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f2324j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f2318d = fArr2;
            this.f2319e = fArr3;
            this.f2320f = fArr4;
            this.f2321g = fArr5;
            this.f2322h = iArr;
            this.f2323i = iArr2;
            this.f2324j = iArr3;
        }
        float[] fArr9 = this.f2318d;
        this.f2320f[i2] = f2;
        fArr9[i2] = f2;
        float[] fArr10 = this.f2319e;
        this.f2321g[i2] = f3;
        fArr10[i2] = f3;
        int[] iArr7 = this.f2322h;
        int i5 = (int) f2;
        int i6 = (int) f3;
        ViewGroup viewGroup = this.f2333s;
        int left = viewGroup.getLeft();
        int i7 = this.f2328n;
        if (i5 < left + i7) {
            i3 = 1;
        }
        if (i6 < viewGroup.getTop() + i7) {
            i3 |= 4;
        }
        if (i5 > viewGroup.getRight() - i7) {
            i3 |= 2;
        }
        if (i6 > viewGroup.getBottom() - i7) {
            i3 |= 8;
        }
        iArr7[i2] = i3;
    }

    public final void n(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            int pointerId = motionEvent.getPointerId(i2);
            float x2 = motionEvent.getX(i2);
            float y2 = motionEvent.getY(i2);
            this.f2320f[pointerId] = x2;
            this.f2321g[pointerId] = y2;
        }
    }

    public final void o(int i2) {
        this.f2333s.removeCallbacks(this.f2334t);
        if (this.f2315a != i2) {
            this.f2315a = i2;
            SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
            h hVar = slidingUpPanelLayout.f384x;
            if (hVar != null && hVar.f2315a == 0) {
                float d2 = slidingUpPanelLayout.d(slidingUpPanelLayout.f369i.getTop());
                slidingUpPanelLayout.f373m = d2;
                if (d2 == 1.0f) {
                    slidingUpPanelLayout.i();
                    slidingUpPanelLayout.setPanelStateInternal(SlidingUpPanelLayout.e.f391a);
                } else if (d2 == 0.0f) {
                    slidingUpPanelLayout.setPanelStateInternal(SlidingUpPanelLayout.e.f392b);
                } else if (d2 < 0.0f) {
                    slidingUpPanelLayout.setPanelStateInternal(SlidingUpPanelLayout.e.f394d);
                    slidingUpPanelLayout.f369i.setVisibility(4);
                } else {
                    slidingUpPanelLayout.i();
                    slidingUpPanelLayout.setPanelStateInternal(SlidingUpPanelLayout.e.f393c);
                }
            }
            if (this.f2315a == 0) {
                this.f2331q = null;
            }
        }
    }

    public final boolean p(View view, int i2) {
        boolean z2;
        if (view == this.f2331q && this.f2317c == i2) {
            return true;
        }
        if (view != null) {
            SlidingUpPanelLayout.b bVar = (SlidingUpPanelLayout.b) this.f2330p;
            SlidingUpPanelLayout slidingUpPanelLayout = SlidingUpPanelLayout.this;
            if (!slidingUpPanelLayout.f377q && view == slidingUpPanelLayout.f369i) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                this.f2317c = i2;
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = this.f2333s;
                if (parent == viewGroup) {
                    this.f2331q = view;
                    this.f2317c = i2;
                    SlidingUpPanelLayout slidingUpPanelLayout2 = SlidingUpPanelLayout.this;
                    int childCount = slidingUpPanelLayout2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = slidingUpPanelLayout2.getChildAt(i3);
                        if (childAt.getVisibility() == 4) {
                            childAt.setVisibility(0);
                        }
                    }
                    o(1);
                    return true;
                }
                throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
            }
        }
        return false;
    }
}
