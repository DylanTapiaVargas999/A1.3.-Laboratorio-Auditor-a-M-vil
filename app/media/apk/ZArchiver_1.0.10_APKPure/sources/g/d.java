package g;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.AsyncTask;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageRegionDecoder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZImageViewer;
/* loaded from: classes.dex */
public final class d extends View {

    /* renamed from: q0  reason: collision with root package name */
    public static final List<Integer> f797q0 = Arrays.asList(0, 90, 180, 270, -1);

    /* renamed from: r0  reason: collision with root package name */
    public static final List<Integer> f798r0 = Arrays.asList(1, 2, 3);

    /* renamed from: s0  reason: collision with root package name */
    public static final List<Integer> f799s0 = Arrays.asList(2, 1);

    /* renamed from: t0  reason: collision with root package name */
    public static final List<Integer> f800t0 = Arrays.asList(1, 2, 3);

    /* renamed from: u0  reason: collision with root package name */
    public static final List<Integer> f801u0 = Arrays.asList(2, 1, 3, 4);

    /* renamed from: v0  reason: collision with root package name */
    public static Bitmap.Config f802v0;
    public PointF A;
    public Float B;
    public PointF C;
    public PointF D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public GestureDetector L;
    public GestureDetector M;
    public h.d N;
    public final ReentrantReadWriteLock O;
    public h.b<? extends h.c> P;
    public h.b<? extends h.d> Q;
    public PointF R;
    public float S;
    public final float T;
    public float U;
    public boolean V;
    public PointF W;

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f803a;

    /* renamed from: a0  reason: collision with root package name */
    public PointF f804a0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f805b;

    /* renamed from: b0  reason: collision with root package name */
    public PointF f806b0;

    /* renamed from: c  reason: collision with root package name */
    public boolean f807c;

    /* renamed from: c0  reason: collision with root package name */
    public c f808c0;

    /* renamed from: d  reason: collision with root package name */
    public g.a f809d;

    /* renamed from: d0  reason: collision with root package name */
    public boolean f810d0;

    /* renamed from: e  reason: collision with root package name */
    public int f811e;

    /* renamed from: e0  reason: collision with root package name */
    public boolean f812e0;

    /* renamed from: f  reason: collision with root package name */
    public LinkedHashMap f813f;

    /* renamed from: f0  reason: collision with root package name */
    public g f814f0;

    /* renamed from: g  reason: collision with root package name */
    public int f815g;

    /* renamed from: g0  reason: collision with root package name */
    public View.OnLongClickListener f816g0;

    /* renamed from: h  reason: collision with root package name */
    public float f817h;

    /* renamed from: h0  reason: collision with root package name */
    public final Handler f818h0;

    /* renamed from: i  reason: collision with root package name */
    public float f819i;

    /* renamed from: i0  reason: collision with root package name */
    public Paint f820i0;

    /* renamed from: j  reason: collision with root package name */
    public int f821j;

    /* renamed from: j0  reason: collision with root package name */
    public Paint f822j0;

    /* renamed from: k  reason: collision with root package name */
    public int f823k;

    /* renamed from: k0  reason: collision with root package name */
    public i f824k0;

    /* renamed from: l  reason: collision with root package name */
    public int f825l;

    /* renamed from: l0  reason: collision with root package name */
    public Matrix f826l0;

    /* renamed from: m  reason: collision with root package name */
    public int f827m;

    /* renamed from: m0  reason: collision with root package name */
    public RectF f828m0;

    /* renamed from: n  reason: collision with root package name */
    public int f829n;

    /* renamed from: n0  reason: collision with root package name */
    public final float[] f830n0;

    /* renamed from: o  reason: collision with root package name */
    public Executor f831o;

    /* renamed from: o0  reason: collision with root package name */
    public final float[] f832o0;

    /* renamed from: p  reason: collision with root package name */
    public boolean f833p;

    /* renamed from: p0  reason: collision with root package name */
    public final float f834p0;

    /* renamed from: q  reason: collision with root package name */
    public boolean f835q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f836r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f837s;

    /* renamed from: t  reason: collision with root package name */
    public float f838t;

    /* renamed from: u  reason: collision with root package name */
    public int f839u;

    /* renamed from: v  reason: collision with root package name */
    public int f840v;

    /* renamed from: w  reason: collision with root package name */
    public float f841w;

    /* renamed from: x  reason: collision with root package name */
    public float f842x;

    /* renamed from: y  reason: collision with root package name */
    public PointF f843y;

    /* renamed from: z  reason: collision with root package name */
    public PointF f844z;

    /* loaded from: classes.dex */
    public class a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f845a;

        public a(Context context) {
            this.f845a = context;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            d dVar = d.this;
            if (dVar.f836r && dVar.f810d0 && dVar.f843y != null) {
                dVar.setGestureDetector(this.f845a);
                PointF pointF = null;
                if (dVar.f837s) {
                    dVar.R = new PointF(motionEvent.getX(), motionEvent.getY());
                    PointF pointF2 = dVar.f843y;
                    dVar.f844z = new PointF(pointF2.x, pointF2.y);
                    dVar.f842x = dVar.f841w;
                    dVar.J = true;
                    dVar.H = true;
                    dVar.U = -1.0f;
                    PointF pointF3 = dVar.R;
                    float f2 = pointF3.x;
                    float f3 = pointF3.y;
                    PointF pointF4 = new PointF();
                    PointF pointF5 = dVar.f843y;
                    if (pointF5 != null) {
                        float f4 = f2 - pointF5.x;
                        float f5 = dVar.f841w;
                        pointF4.set(f4 / f5, (f3 - pointF5.y) / f5);
                        pointF = pointF4;
                    }
                    dVar.f804a0 = pointF;
                    dVar.f806b0 = new PointF(motionEvent.getX(), motionEvent.getY());
                    PointF pointF6 = dVar.f804a0;
                    dVar.W = new PointF(pointF6.x, pointF6.y);
                    dVar.V = false;
                    return false;
                }
                PointF pointF7 = new PointF(motionEvent.getX(), motionEvent.getY());
                float f6 = pointF7.x;
                float f7 = pointF7.y;
                PointF pointF8 = new PointF();
                PointF pointF9 = dVar.f843y;
                if (pointF9 != null) {
                    float f8 = f6 - pointF9.x;
                    float f9 = dVar.f841w;
                    pointF8.set(f8 / f9, (f7 - pointF9.y) / f9);
                    pointF = pointF8;
                }
                dVar.i(pointF, new PointF(motionEvent.getX(), motionEvent.getY()));
                return true;
            }
            return onDoubleTapEvent(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            d dVar = d.this;
            if (dVar.f835q && dVar.f810d0 && dVar.f843y != null && motionEvent != null && motionEvent2 != null && ((Math.abs(motionEvent.getX() - motionEvent2.getX()) > 50.0f || Math.abs(motionEvent.getY() - motionEvent2.getY()) > 50.0f) && ((Math.abs(f2) > 500.0f || Math.abs(f3) > 500.0f) && !dVar.H))) {
                PointF pointF = dVar.f843y;
                PointF pointF2 = new PointF((f2 * 0.25f) + pointF.x, (f3 * 0.25f) + pointF.y);
                C0017d c0017d = new C0017d(new PointF(((dVar.getWidth() / 2) - pointF2.x) / dVar.f841w, ((dVar.getHeight() / 2) - pointF2.y) / dVar.f841w));
                if (d.f799s0.contains(1)) {
                    c0017d.f863e = 1;
                    c0017d.f866h = false;
                    c0017d.f864f = 3;
                    c0017d.a();
                    return true;
                }
                throw new IllegalArgumentException("Unknown easing type: 1");
            }
            return super.onFling(motionEvent, motionEvent2, f2, f3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            d.this.performClick();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            d.this.performClick();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public float f848a;

        /* renamed from: b  reason: collision with root package name */
        public float f849b;

        /* renamed from: c  reason: collision with root package name */
        public PointF f850c;

        /* renamed from: d  reason: collision with root package name */
        public PointF f851d;

        /* renamed from: e  reason: collision with root package name */
        public PointF f852e;

        /* renamed from: f  reason: collision with root package name */
        public PointF f853f;

        /* renamed from: g  reason: collision with root package name */
        public long f854g = 500;

        /* renamed from: h  reason: collision with root package name */
        public boolean f855h = true;

        /* renamed from: i  reason: collision with root package name */
        public int f856i = 2;

        /* renamed from: j  reason: collision with root package name */
        public int f857j = 1;

        /* renamed from: k  reason: collision with root package name */
        public long f858k = System.currentTimeMillis();
    }

    /* loaded from: classes.dex */
    public static class e extends AsyncTask<Void, Void, Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<d> f868a;

        /* renamed from: b  reason: collision with root package name */
        public final WeakReference<Context> f869b;

        /* renamed from: c  reason: collision with root package name */
        public final WeakReference<h.b<? extends h.c>> f870c;

        /* renamed from: d  reason: collision with root package name */
        public final g.a f871d;

        /* renamed from: e  reason: collision with root package name */
        public final boolean f872e = false;

        /* renamed from: f  reason: collision with root package name */
        public Bitmap f873f;

        /* renamed from: g  reason: collision with root package name */
        public Exception f874g;

        public e(d dVar, Context context, h.b bVar, g.a aVar) {
            this.f868a = new WeakReference<>(dVar);
            this.f869b = new WeakReference<>(context);
            this.f870c = new WeakReference<>(bVar);
            this.f871d = aVar;
        }

        @Override // android.os.AsyncTask
        public final Integer doInBackground(Void[] voidArr) {
            g.a aVar = this.f871d;
            try {
                Context context = this.f869b.get();
                h.b<? extends h.c> bVar = this.f870c.get();
                d dVar = this.f868a.get();
                if (context != null && bVar != null && dVar != null) {
                    List<Integer> list = d.f797q0;
                    this.f873f = bVar.a().a(context, aVar);
                    return Integer.valueOf(d.d(dVar, context, aVar));
                }
            } catch (Exception e2) {
                this.f874g = e2;
            } catch (OutOfMemoryError e3) {
                this.f874g = new RuntimeException(e3);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Integer num) {
            g gVar;
            Integer num2 = num;
            d dVar = this.f868a.get();
            if (dVar != null) {
                Bitmap bitmap = this.f873f;
                if (bitmap != null && num2 != null) {
                    if (this.f872e) {
                        synchronized (dVar) {
                            if (dVar.f803a == null && !dVar.f812e0) {
                                dVar.f803a = bitmap;
                                dVar.f805b = true;
                                if (dVar.h()) {
                                    dVar.invalidate();
                                    dVar.requestLayout();
                                }
                                return;
                            }
                            bitmap.recycle();
                            return;
                        }
                    }
                    dVar.q(bitmap, num2.intValue());
                    return;
                }
                Exception exc = this.f874g;
                if (exc != null && (gVar = dVar.f814f0) != null && !this.f872e) {
                    ((ZImageViewer) gVar).b(dVar, exc);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class f extends AsyncTask<Void, Void, int[]> {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<d> f875a;

        /* renamed from: b  reason: collision with root package name */
        public final WeakReference<Context> f876b;

        /* renamed from: c  reason: collision with root package name */
        public final WeakReference<h.b<? extends h.d>> f877c;

        /* renamed from: d  reason: collision with root package name */
        public final g.a f878d;

        /* renamed from: e  reason: collision with root package name */
        public h.d f879e;

        public f(d dVar, Context context, h.b<? extends h.d> bVar, g.a aVar) {
            this.f875a = new WeakReference<>(dVar);
            this.f876b = new WeakReference<>(context);
            this.f877c = new WeakReference<>(bVar);
            this.f878d = aVar;
        }

        @Override // android.os.AsyncTask
        public final int[] doInBackground(Void[] voidArr) {
            try {
                Context context = this.f876b.get();
                h.b<? extends h.d> bVar = this.f877c.get();
                d dVar = this.f875a.get();
                if (context != null && bVar != null && dVar != null) {
                    List<Integer> list = d.f797q0;
                    h.d a2 = bVar.a();
                    this.f879e = a2;
                    a2.d(context, this.f878d);
                    return null;
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(int[] iArr) {
            h.d dVar;
            d dVar2 = this.f875a.get();
            if (dVar2 != null && (dVar = this.f879e) != null) {
                synchronized (dVar2) {
                    dVar2.N = dVar;
                    dVar2.setEnabled(true);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface g {
    }

    /* loaded from: classes.dex */
    public interface h {
    }

    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public float f880a;

        /* renamed from: b  reason: collision with root package name */
        public final PointF f881b;

        public i(float f2, PointF pointF) {
            this.f880a = f2;
            this.f881b = pointF;
        }
    }

    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public Rect f882a;

        /* renamed from: b  reason: collision with root package name */
        public int f883b;

        /* renamed from: c  reason: collision with root package name */
        public Bitmap f884c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f885d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f886e;

        /* renamed from: f  reason: collision with root package name */
        public Rect f887f;

        /* renamed from: g  reason: collision with root package name */
        public Rect f888g;
    }

    /* loaded from: classes.dex */
    public static class k extends AsyncTask<Void, Void, Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<d> f889a;

        /* renamed from: b  reason: collision with root package name */
        public final WeakReference<h.d> f890b;

        /* renamed from: c  reason: collision with root package name */
        public final WeakReference<j> f891c;

        /* renamed from: d  reason: collision with root package name */
        public Exception f892d;

        public k(d dVar, h.d dVar2, j jVar) {
            this.f889a = new WeakReference<>(dVar);
            this.f890b = new WeakReference<>(dVar2);
            this.f891c = new WeakReference<>(jVar);
            jVar.f885d = true;
        }

        @Override // android.os.AsyncTask
        public final Bitmap doInBackground(Void[] voidArr) {
            d dVar;
            h.d dVar2;
            j jVar;
            try {
                dVar = this.f889a.get();
                dVar2 = this.f890b.get();
                jVar = this.f891c.get();
            } catch (Exception e2) {
                this.f892d = e2;
            } catch (OutOfMemoryError e3) {
                this.f892d = new RuntimeException(e3);
            }
            if (dVar2 != null && jVar != null && dVar != null) {
                ReentrantReadWriteLock reentrantReadWriteLock = dVar.O;
                if (dVar2.a() && jVar.f886e) {
                    List<Integer> list = d.f797q0;
                    Objects.toString(jVar.f882a);
                    reentrantReadWriteLock.readLock().lock();
                    try {
                        if (dVar2.a()) {
                            d.e(dVar, jVar.f882a, jVar.f888g);
                            Bitmap b2 = dVar2.b(jVar.f883b, jVar.f888g);
                            reentrantReadWriteLock.readLock().unlock();
                            return b2;
                        }
                        jVar.f885d = false;
                        reentrantReadWriteLock.readLock().unlock();
                        return null;
                    } catch (Throwable th) {
                        dVar.O.readLock().unlock();
                        throw th;
                    }
                }
            }
            if (jVar != null) {
                jVar.f885d = false;
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            Bitmap bitmap2;
            Bitmap bitmap3 = bitmap;
            d dVar = this.f889a.get();
            j jVar = this.f891c.get();
            if (dVar != null && jVar != null) {
                if (bitmap3 != null) {
                    jVar.f884c = bitmap3;
                    jVar.f885d = false;
                    synchronized (dVar) {
                        dVar.h();
                        dVar.g();
                        if (dVar.o() && (bitmap2 = dVar.f803a) != null) {
                            if (!dVar.f807c) {
                                bitmap2.recycle();
                            }
                            dVar.f803a = null;
                            dVar.f805b = false;
                            dVar.f807c = false;
                        }
                        dVar.invalidate();
                    }
                    return;
                }
                Exception exc = this.f892d;
                if (exc != null && dVar.f814f0 != null) {
                    ZApp.j("Failed to load tile: " + exc.getMessage());
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class l extends AsyncTask<Void, Void, int[]> {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<d> f893a;

        /* renamed from: b  reason: collision with root package name */
        public final WeakReference<Context> f894b;

        /* renamed from: c  reason: collision with root package name */
        public final WeakReference<h.b<? extends h.d>> f895c;

        /* renamed from: d  reason: collision with root package name */
        public final g.a f896d;

        /* renamed from: e  reason: collision with root package name */
        public h.d f897e;

        /* renamed from: f  reason: collision with root package name */
        public Exception f898f;

        public l(d dVar, Context context, h.b<? extends h.d> bVar, g.a aVar) {
            this.f893a = new WeakReference<>(dVar);
            this.f894b = new WeakReference<>(context);
            this.f895c = new WeakReference<>(bVar);
            this.f896d = aVar;
        }

        @Override // android.os.AsyncTask
        public final int[] doInBackground(Void[] voidArr) {
            g.a aVar = this.f896d;
            try {
                Context context = this.f894b.get();
                h.b<? extends h.d> bVar = this.f895c.get();
                d dVar = this.f893a.get();
                if (context != null && bVar != null && dVar != null) {
                    int d2 = d.d(dVar, context, aVar);
                    h.d a2 = bVar.a();
                    this.f897e = a2;
                    Point d3 = a2.d(context, aVar);
                    return new int[]{d3.x, d3.y, d2};
                }
            } catch (Exception e2) {
                this.f898f = e2;
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(int[] iArr) {
            g gVar;
            int i2;
            int i3;
            int i4;
            int[] iArr2 = iArr;
            d dVar = this.f893a.get();
            if (dVar != null) {
                h.d dVar2 = this.f897e;
                if (dVar2 != null && iArr2 != null && iArr2.length == 3) {
                    int i5 = iArr2[0];
                    int i6 = iArr2[1];
                    int i7 = iArr2[2];
                    synchronized (dVar) {
                        int i8 = dVar.E;
                        if (i8 > 0 && (i4 = dVar.F) > 0 && (i8 != i5 || i4 != i6)) {
                            dVar.t(false);
                            Bitmap bitmap = dVar.f803a;
                            if (bitmap != null) {
                                if (!dVar.f807c) {
                                    bitmap.recycle();
                                }
                                dVar.f803a = null;
                                dVar.f805b = false;
                                dVar.f807c = false;
                            }
                        }
                        dVar.N = dVar2;
                        dVar.E = i5;
                        dVar.F = i6;
                        dVar.G = i7;
                        dVar.h();
                        if (!dVar.g() && (i2 = dVar.f827m) > 0 && i2 != Integer.MAX_VALUE && (i3 = dVar.f829n) > 0 && i3 != Integer.MAX_VALUE && dVar.getWidth() > 0 && dVar.getHeight() > 0) {
                            dVar.m(new Point(dVar.f827m, dVar.f829n));
                        }
                        dVar.invalidate();
                        dVar.requestLayout();
                    }
                    return;
                }
                Exception exc = this.f898f;
                if (exc != null && (gVar = dVar.f814f0) != null) {
                    ((ZImageViewer) gVar).b(dVar, exc);
                }
            }
        }
    }

    public d(Context context) {
        super(context, null);
        this.f815g = 0;
        this.f817h = 2.0f;
        this.f819i = p();
        this.f821j = -1;
        this.f823k = 1;
        this.f825l = 1;
        this.f827m = Integer.MAX_VALUE;
        this.f829n = Integer.MAX_VALUE;
        this.f831o = AsyncTask.THREAD_POOL_EXECUTOR;
        this.f833p = true;
        this.f835q = true;
        this.f836r = true;
        this.f837s = true;
        this.f838t = 1.0f;
        this.f839u = 1;
        this.f840v = 500;
        this.O = new ReentrantReadWriteLock(true);
        this.P = new h.a(SkiaImageDecoder.class);
        this.Q = new h.a(SkiaImageRegionDecoder.class);
        this.f830n0 = new float[8];
        this.f832o0 = new float[8];
        this.f834p0 = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(context);
        this.f818h0 = new Handler(new g.c(this));
        this.T = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
        if (r8 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
        if (r8 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
        r8.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int d(g.d r8, android.content.Context r9, g.a r10) {
        /*
            android.net.Uri r8 = r10.f790a
            r0 = 0
            if (r8 == 0) goto L45
            r8 = 0
            java.lang.String r1 = "orientation"
            java.lang.String[] r4 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3f
            android.content.ContentResolver r2 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3f
            android.net.Uri r3 = r10.f790a     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3f
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r8 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3f
            if (r8 == 0) goto L35
            boolean r9 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3f
            if (r9 == 0) goto L35
            int r9 = r8.getInt(r0)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3f
            java.util.List<java.lang.Integer> r10 = g.d.f797q0     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3f
            boolean r10 = r10.contains(r1)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3f
            if (r10 == 0) goto L35
            r10 = -1
            if (r9 == r10) goto L35
            r0 = r9
        L35:
            if (r8 == 0) goto L92
            goto L41
        L38:
            r9 = move-exception
            if (r8 == 0) goto L3e
            r8.close()
        L3e:
            throw r9
        L3f:
            if (r8 == 0) goto L92
        L41:
            r8.close()
            goto L92
        L45:
            android.os.ParcelFileDescriptor r8 = r10.f792c
            java.lang.String r9 = r10.f791b
            if (r9 != 0) goto L4d
            if (r8 == 0) goto L92
        L4d:
            r1 = 0
            if (r8 == 0) goto L7e
            int r9 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L87
            r10 = 24
            if (r9 >= r10) goto L58
            goto L92
        L58:
            java.io.FileDescriptor r9 = r8.getFileDescriptor()     // Catch: java.lang.Exception -> L61
            int r10 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Exception -> L61
            android.system.Os.lseek(r9, r1, r10)     // Catch: java.lang.Exception -> L61
        L61:
            int r9 = p0.d.f1181b     // Catch: java.lang.Exception -> L87
            java.io.FileDescriptor r9 = r8.getFileDescriptor()     // Catch: java.lang.Exception -> L87
            int r10 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L87
            r3 = 28
            if (r10 >= r3) goto L78
            p0.d r10 = new p0.d     // Catch: java.lang.Exception -> L87
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L87
            r3.<init>(r9)     // Catch: java.lang.Exception -> L87
            r10.<init>(r3)     // Catch: java.lang.Exception -> L87
            goto L83
        L78:
            p0.d r10 = new p0.d     // Catch: java.lang.Exception -> L87
            r10.<init>(r9)     // Catch: java.lang.Exception -> L87
            goto L83
        L7e:
            p0.d r10 = new p0.d     // Catch: java.lang.Exception -> L87
            r10.<init>(r9)     // Catch: java.lang.Exception -> L87
        L83:
            int r0 = p0.e.h(r10)     // Catch: java.lang.Exception -> L87
        L87:
            if (r8 == 0) goto L92
            java.io.FileDescriptor r8 = r8.getFileDescriptor()     // Catch: java.lang.Exception -> L92
            int r9 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Exception -> L92
            android.system.Os.lseek(r8, r1, r9)     // Catch: java.lang.Exception -> L92
        L92:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g.d.d(g.d, android.content.Context, g.a):int");
    }

    public static void e(d dVar, Rect rect, Rect rect2) {
        if (dVar.getRequiredRotation() == 0) {
            rect2.set(rect);
        } else if (dVar.getRequiredRotation() == 90) {
            int i2 = rect.top;
            int i3 = dVar.F;
            rect2.set(i2, i3 - rect.right, rect.bottom, i3 - rect.left);
        } else if (dVar.getRequiredRotation() == 180) {
            int i4 = dVar.E;
            int i5 = dVar.F;
            rect2.set(i4 - rect.right, i5 - rect.bottom, i4 - rect.left, i5 - rect.top);
        } else {
            int i6 = dVar.E;
            rect2.set(i6 - rect.bottom, rect.left, i6 - rect.top, rect.right);
        }
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return f802v0;
    }

    private int getRequiredRotation() {
        int i2 = this.f815g;
        if (i2 == -1) {
            return this.G;
        }
        return i2;
    }

    public static float j(int i2, long j2, float f2, float f3, long j3) {
        float f4;
        if (i2 == 1) {
            float f5 = ((float) j2) / ((float) j3);
            return ((f5 - 2.0f) * (-f3) * f5) + f2;
        } else if (i2 != 2) {
            throw new IllegalStateException("Unexpected easing type: " + i2);
        } else {
            float f6 = ((float) j2) / (((float) j3) / 2.0f);
            if (f6 < 1.0f) {
                f4 = (f3 / 2.0f) * f6 * f6;
            } else {
                float f7 = f6 - 1.0f;
                f4 = (((f7 - 2.0f) * f7) - 1.0f) * ((-f3) / 2.0f);
            }
            return f4 + f2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(Context context) {
        this.L = new GestureDetector(context, new a(context));
        this.M = new GestureDetector(context, new b());
    }

    public static void setPreferredBitmapConfig(Bitmap.Config config) {
        f802v0 = config;
    }

    public static void x(float[] fArr, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[4] = f6;
        fArr[5] = f7;
        fArr[6] = f8;
        fArr[7] = f9;
    }

    public final PointF A(float f2, float f3, float f4) {
        int width = (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2) + getPaddingLeft();
        int height = (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2) + getPaddingTop();
        if (this.f824k0 == null) {
            this.f824k0 = new i(0.0f, new PointF(0.0f, 0.0f));
        }
        i iVar = this.f824k0;
        iVar.f880a = f4;
        iVar.f881b.set(width - (f2 * f4), height - (f3 * f4));
        l(true, this.f824k0);
        return this.f824k0.f881b;
    }

    public final int f(float f2) {
        int min;
        if (this.f821j > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f2 *= this.f821j / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int v2 = (int) (v() * f2);
        int u2 = (int) (u() * f2);
        if (v2 != 0 && u2 != 0) {
            int i2 = 1;
            if (u() <= u2 && v() <= v2) {
                min = 1;
            } else {
                min = Math.min(Math.round(u() / u2), Math.round(v() / v2));
            }
            while (true) {
                int i3 = i2 * 2;
                if (i3 < min) {
                    i2 = i3;
                } else {
                    return i2;
                }
            }
        } else {
            return 32;
        }
    }

    public final boolean g() {
        int sHeight;
        int sWidth;
        boolean o2 = o();
        if (!this.f812e0 && o2) {
            r();
            this.f812e0 = true;
            g gVar = this.f814f0;
            if (gVar != null) {
                ZImageViewer zImageViewer = (ZImageViewer) gVar;
                if (getOrientation() != 0 && getOrientation() != 270) {
                    sWidth = getSHeight();
                    sHeight = getSWidth();
                } else {
                    sHeight = getSHeight();
                    sWidth = getSWidth();
                }
                int measuredWidth = zImageViewer.f1311a.getMeasuredWidth();
                if (sWidth * 3 < measuredWidth) {
                    float f2 = measuredWidth;
                    float f3 = sWidth;
                    setMaxScale((2.0f * f2) / f3);
                    setDoubleTapZoomScale(f2 / f3);
                    setMinimumScaleType(3);
                    setMinScale(f2 / (sWidth * 4));
                    float minScale = getMinScale();
                    PointF center = getCenter();
                    this.f808c0 = null;
                    this.B = Float.valueOf(minScale);
                    this.C = center;
                    this.D = center;
                    invalidate();
                } else {
                    float measuredHeight = (zImageViewer.f1311a.getMeasuredHeight() * 2.0f) / (sWidth + sHeight);
                    setMaxScale(8.0f * measuredHeight);
                    if (sWidth < sHeight) {
                        measuredHeight *= 1.5f;
                    }
                    setDoubleTapZoomScale(measuredHeight);
                    setMinimumScaleType(1);
                }
                FrameLayout frameLayout = (FrameLayout) getTag();
                if (frameLayout != null) {
                    frameLayout.removeViewAt(1);
                }
            }
        }
        return o2;
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    public final PointF getCenter() {
        float width = getWidth() / 2;
        float height = getHeight() / 2;
        PointF pointF = new PointF();
        PointF pointF2 = this.f843y;
        if (pointF2 == null) {
            return null;
        }
        float f2 = width - pointF2.x;
        float f3 = this.f841w;
        pointF.set(f2 / f3, (height - pointF2.y) / f3);
        return pointF;
    }

    public float getMaxScale() {
        return this.f817h;
    }

    public final float getMinScale() {
        return p();
    }

    public final int getOrientation() {
        return this.f815g;
    }

    public final int getSHeight() {
        return this.F;
    }

    public final int getSWidth() {
        return this.E;
    }

    public final float getScale() {
        return this.f841w;
    }

    public final g.b getState() {
        if (this.f843y != null && this.E > 0 && this.F > 0) {
            return new g.b(getScale(), getCenter(), getOrientation());
        }
        return null;
    }

    public final boolean h() {
        boolean z2;
        if (getWidth() > 0 && getHeight() > 0 && this.E > 0 && this.F > 0 && (this.f803a != null || o())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.f810d0 && z2) {
            r();
            this.f810d0 = true;
            g gVar = this.f814f0;
            if (gVar != null) {
                gVar.getClass();
            }
        }
        return z2;
    }

    public final void i(PointF pointF, PointF pointF2) {
        boolean z2;
        if (!this.f835q) {
            PointF pointF3 = this.D;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                pointF.y = pointF3.y;
            } else {
                pointF.x = v() / 2;
                pointF.y = u() / 2;
            }
        }
        float min = Math.min(this.f817h, this.f838t);
        float f2 = this.f841w;
        if (f2 > min * 0.9d && f2 != this.f819i) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            min = p();
        }
        int i2 = this.f839u;
        if (i2 == 3) {
            this.f808c0 = null;
            this.B = Float.valueOf(min);
            this.C = pointF;
            this.D = pointF;
            invalidate();
        } else if (i2 != 2 && z2 && this.f835q) {
            if (i2 == 1) {
                C0017d c0017d = new C0017d(min, pointF, pointF2);
                c0017d.f865g = false;
                c0017d.f862d = this.f840v;
                c0017d.f864f = 4;
                c0017d.a();
            }
        } else {
            C0017d c0017d2 = new C0017d(min, pointF);
            c0017d2.f865g = false;
            c0017d2.f862d = this.f840v;
            c0017d2.f864f = 4;
            c0017d2.a();
        }
        invalidate();
    }

    public final void k(boolean z2) {
        boolean z3;
        if (this.f843y == null) {
            this.f843y = new PointF(0.0f, 0.0f);
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f824k0 == null) {
            this.f824k0 = new i(0.0f, new PointF(0.0f, 0.0f));
        }
        i iVar = this.f824k0;
        iVar.f880a = this.f841w;
        iVar.f881b.set(this.f843y);
        l(z2, this.f824k0);
        i iVar2 = this.f824k0;
        this.f841w = iVar2.f880a;
        this.f843y.set(iVar2.f881b);
        if (z3 && this.f825l != 4) {
            this.f843y.set(A(v() / 2, u() / 2, this.f841w));
        }
    }

    public final void l(boolean z2, i iVar) {
        float paddingLeft;
        float max;
        int max2;
        float max3;
        if (this.f823k == 2 && this.f810d0) {
            z2 = false;
        }
        PointF pointF = iVar.f881b;
        float min = Math.min(this.f817h, Math.max(p(), iVar.f880a));
        float v2 = v() * min;
        float u2 = u() * min;
        if (this.f823k == 3 && this.f810d0) {
            pointF.x = Math.max(pointF.x, (getWidth() / 2) - v2);
            pointF.y = Math.max(pointF.y, (getHeight() / 2) - u2);
        } else if (z2) {
            pointF.x = Math.max(pointF.x, getWidth() - v2);
            pointF.y = Math.max(pointF.y, getHeight() - u2);
        } else {
            pointF.x = Math.max(pointF.x, -v2);
            pointF.y = Math.max(pointF.y, -u2);
        }
        float f2 = 0.5f;
        if (getPaddingLeft() <= 0 && getPaddingRight() <= 0) {
            paddingLeft = 0.5f;
        } else {
            paddingLeft = getPaddingLeft() / (getPaddingRight() + getPaddingLeft());
        }
        if (getPaddingTop() > 0 || getPaddingBottom() > 0) {
            f2 = getPaddingTop() / (getPaddingBottom() + getPaddingTop());
        }
        if (this.f823k == 3 && this.f810d0) {
            max = Math.max(0, getWidth() / 2);
            max2 = Math.max(0, getHeight() / 2);
        } else if (z2) {
            max = Math.max(0.0f, (getWidth() - v2) * paddingLeft);
            max3 = Math.max(0.0f, (getHeight() - u2) * f2);
            pointF.x = Math.min(pointF.x, max);
            pointF.y = Math.min(pointF.y, max3);
            iVar.f880a = min;
        } else {
            max = Math.max(0, getWidth());
            max2 = Math.max(0, getHeight());
        }
        max3 = max2;
        pointF.x = Math.min(pointF.x, max);
        pointF.y = Math.min(pointF.y, max3);
        iVar.f880a = min;
    }

    public final synchronized void m(Point point) {
        i iVar = new i(0.0f, new PointF(0.0f, 0.0f));
        this.f824k0 = iVar;
        l(true, iVar);
        int f2 = f(this.f824k0.f880a);
        this.f811e = f2;
        if (f2 > 1) {
            this.f811e = f2 / 2;
        }
        if (this.f811e == 1 && v() < point.x && u() < point.y) {
            this.N.c();
            this.N = null;
            new e(this, getContext(), this.P, this.f809d).executeOnExecutor(this.f831o, new Void[0]);
        } else {
            n(point);
            for (j jVar : (List) this.f813f.get(Integer.valueOf(this.f811e))) {
                new k(this, this.N, jVar).executeOnExecutor(this.f831o, new Void[0]);
            }
            s(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(Point point) {
        boolean z2;
        int i2;
        int i3;
        this.f813f = new LinkedHashMap();
        int i4 = this.f811e;
        int i5 = 1;
        int i6 = 1;
        int i7 = 1;
        while (true) {
            int v2 = v() / i6;
            int u2 = u() / i7;
            int i8 = v2 / i4;
            int i9 = u2 / i4;
            while (true) {
                if (i8 + i6 + i5 > point.x || (i8 > getWidth() * 1.25d && i4 < this.f811e)) {
                    i6++;
                    v2 = v() / i6;
                    i8 = v2 / i4;
                }
            }
            while (true) {
                if (i9 + i7 + i5 > point.y || (i9 > getHeight() * 1.25d && i4 < this.f811e)) {
                    i7++;
                    u2 = u() / i7;
                    i9 = u2 / i4;
                }
            }
            ArrayList arrayList = new ArrayList(i6 * i7);
            int i10 = 0;
            while (i10 < i6) {
                int i11 = 0;
                while (i11 < i7) {
                    j jVar = new j();
                    jVar.f883b = i4;
                    if (i4 == this.f811e) {
                        z2 = i5;
                    } else {
                        z2 = 0;
                    }
                    jVar.f886e = z2;
                    int i12 = i10 * v2;
                    int i13 = i11 * u2;
                    if (i10 == i6 - 1) {
                        i2 = v();
                    } else {
                        i2 = (i10 + 1) * v2;
                    }
                    if (i11 == i7 - 1) {
                        i3 = u();
                    } else {
                        i3 = (i11 + 1) * u2;
                    }
                    jVar.f882a = new Rect(i12, i13, i2, i3);
                    jVar.f887f = new Rect(0, 0, 0, 0);
                    jVar.f888g = new Rect(jVar.f882a);
                    arrayList.add(jVar);
                    i11++;
                    i5 = 1;
                }
                i10++;
                i5 = 1;
            }
            this.f813f.put(Integer.valueOf(i4), arrayList);
            i5 = 1;
            if (i4 == 1) {
                return;
            }
            i4 /= 2;
        }
    }

    public final boolean o() {
        boolean z2 = true;
        if (this.f803a != null && !this.f805b) {
            return true;
        }
        LinkedHashMap linkedHashMap = this.f813f;
        if (linkedHashMap == null) {
            return false;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Integer) entry.getKey()).intValue() == this.f811e) {
                for (j jVar : (List) entry.getValue()) {
                    if (jVar.f885d || jVar.f884c == null) {
                        z2 = false;
                    }
                }
            }
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0115  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r27) {
        /*
            Method dump skipped, instructions count: 953
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g.d.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        boolean z2;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        boolean z3 = true;
        if (mode != 1073741824) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mode2 == 1073741824) {
            z3 = false;
        }
        if (this.E > 0 && this.F > 0) {
            if (z2 && z3) {
                size = v();
                size2 = u();
            } else if (z3) {
                size2 = (int) ((u() / v()) * size);
            } else if (z2) {
                size = (int) ((v() / u()) * size2);
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        PointF center = getCenter();
        if (this.f810d0 && center != null) {
            this.f808c0 = null;
            this.B = Float.valueOf(this.f841w);
            this.C = center;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0080, code lost:
        if (r5 != 262) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 1330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g.d.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float p() {
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int i2 = this.f825l;
        if (i2 != 2 && i2 != 4) {
            if (i2 == 3) {
                float f2 = this.f819i;
                if (f2 > 0.0f) {
                    return f2;
                }
            }
            return Math.min((getWidth() - paddingRight) / v(), (getHeight() - paddingTop) / u());
        }
        return Math.max((getWidth() - paddingRight) / v(), (getHeight() - paddingTop) / u());
    }

    public final synchronized void q(Bitmap bitmap, int i2) {
        int i3 = this.E;
        if (i3 > 0 && this.F > 0 && (i3 != bitmap.getWidth() || this.F != bitmap.getHeight())) {
            t(false);
        }
        Bitmap bitmap2 = this.f803a;
        if (bitmap2 != null && !this.f807c) {
            bitmap2.recycle();
        }
        if (this.f803a != null && this.f807c) {
            g gVar = this.f814f0;
        }
        this.f805b = false;
        this.f807c = false;
        this.f803a = bitmap;
        this.E = bitmap.getWidth();
        this.F = bitmap.getHeight();
        this.G = i2;
        boolean h2 = h();
        boolean g2 = g();
        if (h2 || g2) {
            invalidate();
            requestLayout();
        }
    }

    public final void r() {
        Float f2;
        if (getWidth() != 0 && getHeight() != 0 && this.E > 0 && this.F > 0) {
            if (this.C != null && (f2 = this.B) != null) {
                this.f841w = f2.floatValue();
                if (this.f843y == null) {
                    this.f843y = new PointF();
                }
                this.f843y.x = (getWidth() / 2) - (this.f841w * this.C.x);
                this.f843y.y = (getHeight() / 2) - (this.f841w * this.C.y);
                this.C = null;
                this.B = null;
                k(true);
                s(true);
            }
            k(false);
        }
    }

    public final void s(boolean z2) {
        float f2;
        float f3;
        float f4;
        boolean z3;
        if (this.N != null && this.f813f != null) {
            int min = Math.min(this.f811e, f(this.f841w));
            for (Map.Entry entry : this.f813f.entrySet()) {
                for (j jVar : (List) entry.getValue()) {
                    int i2 = jVar.f883b;
                    if (i2 < min || (i2 > min && i2 != this.f811e)) {
                        jVar.f886e = false;
                        Bitmap bitmap = jVar.f884c;
                        if (bitmap != null) {
                            bitmap.recycle();
                            jVar.f884c = null;
                        }
                    }
                    int i3 = jVar.f883b;
                    if (i3 == min) {
                        PointF pointF = this.f843y;
                        float f5 = Float.NaN;
                        if (pointF == null) {
                            f2 = Float.NaN;
                        } else {
                            f2 = (0.0f - pointF.x) / this.f841w;
                        }
                        float width = getWidth();
                        PointF pointF2 = this.f843y;
                        if (pointF2 == null) {
                            f3 = Float.NaN;
                        } else {
                            f3 = (width - pointF2.x) / this.f841w;
                        }
                        if (pointF2 == null) {
                            f4 = Float.NaN;
                        } else {
                            f4 = (0.0f - pointF2.y) / this.f841w;
                        }
                        float height = getHeight();
                        PointF pointF3 = this.f843y;
                        if (pointF3 != null) {
                            f5 = (height - pointF3.y) / this.f841w;
                        }
                        Rect rect = jVar.f882a;
                        if (f2 <= rect.right && rect.left <= f3 && f4 <= rect.bottom && rect.top <= f5) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            jVar.f886e = true;
                            if (!jVar.f885d && jVar.f884c == null && z2) {
                                new k(this, this.N, jVar).executeOnExecutor(this.f831o, new Void[0]);
                            }
                        } else if (jVar.f883b != this.f811e) {
                            jVar.f886e = false;
                            Bitmap bitmap2 = jVar.f884c;
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                                jVar.f884c = null;
                            }
                        }
                    } else if (i3 == this.f811e) {
                        jVar.f886e = true;
                    }
                }
            }
        }
    }

    public final void setBitmapDecoderClass(Class<? extends h.c> cls) {
        if (cls != null) {
            this.P = new h.a(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setBitmapDecoderFactory(h.b<? extends h.c> bVar) {
        if (bVar != null) {
            this.P = bVar;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    public final void setDoubleTapZoomDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i2);
    }

    public final void setDoubleTapZoomDuration(int i2) {
        this.f840v = Math.max(0, i2);
    }

    public final void setDoubleTapZoomScale(float f2) {
        this.f838t = f2;
    }

    public final void setDoubleTapZoomStyle(int i2) {
        if (f798r0.contains(Integer.valueOf(i2))) {
            this.f839u = i2;
            return;
        }
        throw new IllegalArgumentException("Invalid zoom style: " + i2);
    }

    public void setEagerLoadingEnabled(boolean z2) {
        this.f833p = z2;
    }

    public void setExecutor(Executor executor) {
        if (executor != null) {
            this.f831o = executor;
            return;
        }
        throw new NullPointerException("Executor must not be null");
    }

    public final void setMaxScale(float f2) {
        this.f817h = f2;
    }

    public void setMaxTileSize(int i2) {
        this.f827m = i2;
        this.f829n = i2;
    }

    public final void setMaximumDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMinScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i2);
    }

    public final void setMinScale(float f2) {
        this.f819i = f2;
    }

    public final void setMinimumDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMaxScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i2);
    }

    public final void setMinimumScaleType(int i2) {
        if (f801u0.contains(Integer.valueOf(i2))) {
            this.f825l = i2;
            if (this.f810d0) {
                k(true);
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid scale type: " + i2);
    }

    public void setMinimumTileDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f821j = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i2);
        if (this.f810d0) {
            t(false);
            invalidate();
        }
    }

    public void setOnImageEventListener(g gVar) {
        this.f814f0 = gVar;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f816g0 = onLongClickListener;
    }

    public void setOnStateChangedListener(h hVar) {
    }

    public final void setOrientation(int i2) {
        if (f797q0.contains(Integer.valueOf(i2))) {
            this.f815g = i2;
            t(false);
            invalidate();
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("Invalid orientation: " + i2);
    }

    public final void setPanEnabled(boolean z2) {
        PointF pointF;
        this.f835q = z2;
        if (!z2 && (pointF = this.f843y) != null) {
            pointF.x = (getWidth() / 2) - (this.f841w * (v() / 2));
            this.f843y.y = (getHeight() / 2) - (this.f841w * (u() / 2));
            if (this.f810d0) {
                s(true);
                invalidate();
            }
        }
    }

    public final void setPanLimit(int i2) {
        if (f800t0.contains(Integer.valueOf(i2))) {
            this.f823k = i2;
            if (this.f810d0) {
                k(true);
                invalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid pan limit: " + i2);
    }

    public final void setQuickScaleEnabled(boolean z2) {
        this.f837s = z2;
    }

    public final void setRegionDecoderClass(Class<? extends h.d> cls) {
        if (cls != null) {
            this.Q = new h.a(cls);
            return;
        }
        throw new IllegalArgumentException("Decoder class cannot be set to null");
    }

    public final void setRegionDecoderFactory(h.b<? extends h.d> bVar) {
        if (bVar != null) {
            this.Q = bVar;
            return;
        }
        throw new IllegalArgumentException("Decoder factory cannot be set to null");
    }

    public final void setTileBackgroundColor(int i2) {
        if (Color.alpha(i2) == 0) {
            this.f822j0 = null;
        } else {
            Paint paint = new Paint();
            this.f822j0 = paint;
            paint.setStyle(Paint.Style.FILL);
            this.f822j0.setColor(i2);
        }
        invalidate();
    }

    public final void setZoomEnabled(boolean z2) {
        this.f836r = z2;
    }

    public final void t(boolean z2) {
        this.f841w = 0.0f;
        this.f842x = 0.0f;
        this.f843y = null;
        this.f844z = null;
        this.A = null;
        this.B = Float.valueOf(0.0f);
        this.C = null;
        this.D = null;
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = 0;
        this.f811e = 0;
        this.R = null;
        this.S = 0.0f;
        this.U = 0.0f;
        this.V = false;
        this.f804a0 = null;
        this.W = null;
        this.f806b0 = null;
        this.f808c0 = null;
        this.f824k0 = null;
        this.f826l0 = null;
        this.f828m0 = null;
        if (z2) {
            g.a aVar = this.f809d;
            if (aVar != null) {
                m0.d.c(aVar.f792c);
                this.f809d = null;
            }
            ReentrantReadWriteLock reentrantReadWriteLock = this.O;
            reentrantReadWriteLock.writeLock().lock();
            try {
                h.d dVar = this.N;
                if (dVar != null) {
                    dVar.c();
                    this.N = null;
                }
                reentrantReadWriteLock.writeLock().unlock();
                Bitmap bitmap = this.f803a;
                if (bitmap != null && !this.f807c) {
                    bitmap.recycle();
                }
                if (this.f803a != null) {
                    boolean z3 = this.f807c;
                }
                this.E = 0;
                this.F = 0;
                this.G = 0;
                this.f810d0 = false;
                this.f812e0 = false;
                this.f803a = null;
                this.f805b = false;
                this.f807c = false;
            } catch (Throwable th) {
                reentrantReadWriteLock.writeLock().unlock();
                throw th;
            }
        }
        LinkedHashMap linkedHashMap = this.f813f;
        if (linkedHashMap != null) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                for (j jVar : (List) entry.getValue()) {
                    jVar.f886e = false;
                    Bitmap bitmap2 = jVar.f884c;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        jVar.f884c = null;
                    }
                }
            }
            this.f813f = null;
        }
        setGestureDetector(getContext());
    }

    public final int u() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation != 90 && requiredRotation != 270) {
            return this.F;
        }
        return this.E;
    }

    public final int v() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation != 90 && requiredRotation != 270) {
            return this.E;
        }
        return this.F;
    }

    public final void w(g.a aVar, boolean z2) {
        AsyncTask lVar;
        if (z2) {
            setEnabled(false);
        } else {
            t(true);
        }
        this.f809d = aVar;
        if (!aVar.f795f) {
            new e(this, getContext(), this.P, aVar).executeOnExecutor(this.f831o, new Void[0]);
            return;
        }
        if (z2) {
            lVar = new f(this, getContext(), this.Q, aVar);
        } else {
            lVar = new l(this, getContext(), this.Q, aVar);
        }
        lVar.executeOnExecutor(this.f831o, new Void[0]);
    }

    public final float y(float f2) {
        PointF pointF = this.f843y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 * this.f841w) + pointF.x;
    }

    public final float z(float f2) {
        PointF pointF = this.f843y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 * this.f841w) + pointF.y;
    }

    /* renamed from: g.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0017d {

        /* renamed from: a  reason: collision with root package name */
        public final float f859a;

        /* renamed from: b  reason: collision with root package name */
        public final PointF f860b;

        /* renamed from: c  reason: collision with root package name */
        public final PointF f861c;

        /* renamed from: d  reason: collision with root package name */
        public long f862d;

        /* renamed from: e  reason: collision with root package name */
        public int f863e;

        /* renamed from: f  reason: collision with root package name */
        public int f864f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f865g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f866h;

        public C0017d(PointF pointF) {
            this.f862d = 500L;
            this.f863e = 2;
            this.f864f = 1;
            this.f865g = true;
            this.f866h = true;
            this.f859a = d.this.f841w;
            this.f860b = pointF;
            this.f861c = null;
        }

        public final void a() {
            d dVar = d.this;
            c cVar = dVar.f808c0;
            int width = (((dVar.getWidth() - dVar.getPaddingRight()) - dVar.getPaddingLeft()) / 2) + dVar.getPaddingLeft();
            int height = (((dVar.getHeight() - dVar.getPaddingBottom()) - dVar.getPaddingTop()) / 2) + dVar.getPaddingTop();
            float min = Math.min(dVar.f817h, Math.max(dVar.p(), this.f859a));
            boolean z2 = this.f866h;
            PointF pointF = this.f860b;
            if (z2) {
                float f2 = pointF.x;
                float f3 = pointF.y;
                PointF pointF2 = new PointF();
                PointF A = dVar.A(f2, f3, min);
                pointF2.set((((((dVar.getWidth() - dVar.getPaddingRight()) - dVar.getPaddingLeft()) / 2) + dVar.getPaddingLeft()) - A.x) / min, (((((dVar.getHeight() - dVar.getPaddingBottom()) - dVar.getPaddingTop()) / 2) + dVar.getPaddingTop()) - A.y) / min);
                pointF = pointF2;
            }
            c cVar2 = new c();
            dVar.f808c0 = cVar2;
            cVar2.f848a = dVar.f841w;
            cVar2.f849b = min;
            cVar2.f858k = System.currentTimeMillis();
            dVar.f808c0.getClass();
            dVar.f808c0.f850c = dVar.getCenter();
            c cVar3 = dVar.f808c0;
            cVar3.f851d = pointF;
            float f4 = pointF.x;
            float f5 = pointF.y;
            PointF pointF3 = new PointF();
            if (dVar.f843y == null) {
                pointF3 = null;
            } else {
                pointF3.set(dVar.y(f4), dVar.z(f5));
            }
            cVar3.f852e = pointF3;
            dVar.f808c0.f853f = new PointF(width, height);
            c cVar4 = dVar.f808c0;
            cVar4.f854g = this.f862d;
            cVar4.f855h = this.f865g;
            cVar4.f856i = this.f863e;
            cVar4.f857j = this.f864f;
            cVar4.f858k = System.currentTimeMillis();
            dVar.f808c0.getClass();
            PointF pointF4 = this.f861c;
            if (pointF4 != null) {
                float f6 = pointF4.x;
                PointF pointF5 = dVar.f808c0.f850c;
                float f7 = f6 - (pointF5.x * min);
                float f8 = pointF4.y - (pointF5.y * min);
                PointF pointF6 = new PointF(f7, f8);
                dVar.l(true, new i(min, pointF6));
                dVar.f808c0.f853f = new PointF((pointF6.x - f7) + pointF4.x, (pointF6.y - f8) + pointF4.y);
            }
            dVar.invalidate();
        }

        public C0017d(float f2, PointF pointF) {
            this.f862d = 500L;
            this.f863e = 2;
            this.f864f = 1;
            this.f865g = true;
            this.f866h = true;
            this.f859a = f2;
            this.f860b = pointF;
            this.f861c = null;
        }

        public C0017d(float f2, PointF pointF, PointF pointF2) {
            this.f862d = 500L;
            this.f863e = 2;
            this.f864f = 1;
            this.f865g = true;
            this.f866h = true;
            this.f859a = f2;
            this.f860b = pointF;
            this.f861c = pointF2;
        }
    }
}
