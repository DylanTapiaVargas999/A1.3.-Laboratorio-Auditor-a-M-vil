package ru.zdevs.zarchiver.ui.editor;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewConfiguration;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f1755a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1756b;

    /* renamed from: c  reason: collision with root package name */
    public final Drawable f1757c;

    /* renamed from: d  reason: collision with root package name */
    public final Drawable f1758d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1759e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1760f;

    /* renamed from: g  reason: collision with root package name */
    public final Drawable f1761g;

    /* renamed from: h  reason: collision with root package name */
    public final Drawable f1762h;

    /* renamed from: i  reason: collision with root package name */
    public final int f1763i;

    /* renamed from: j  reason: collision with root package name */
    public final int f1764j;

    /* renamed from: k  reason: collision with root package name */
    public final Rect f1765k;

    /* renamed from: l  reason: collision with root package name */
    public int f1766l;

    /* renamed from: m  reason: collision with root package name */
    public int f1767m;

    /* renamed from: n  reason: collision with root package name */
    public float f1768n;

    /* renamed from: o  reason: collision with root package name */
    public final ValueAnimator f1769o;

    /* renamed from: p  reason: collision with root package name */
    public final a f1770p;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar = d.this;
            dVar.f1767m = 0;
            ValueAnimator valueAnimator = dVar.f1769o;
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
            } else {
                valueAnimator.start();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        int a();

        int computeHorizontalScrollOffset();

        int computeHorizontalScrollRange();

        int computeVerticalScrollOffset();

        int computeVerticalScrollRange();
    }

    public d(View view) {
        a aVar = new a();
        this.f1770p = aVar;
        this.f1755a = view;
        Context context = view.getContext();
        this.f1756b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1757c = y0.c.g(context, R.drawable.fast_track_x);
        Drawable g2 = y0.c.g(context, R.drawable.fast_thumb_x);
        this.f1758d = g2;
        this.f1759e = g2.getIntrinsicWidth();
        this.f1760f = g2.getIntrinsicHeight();
        this.f1761g = y0.c.g(context, R.drawable.fast_track_y);
        Drawable g3 = y0.c.g(context, R.drawable.fast_thumb_y);
        this.f1762h = g3;
        int intrinsicWidth = g3.getIntrinsicWidth();
        this.f1763i = intrinsicWidth;
        this.f1764j = g3.getIntrinsicHeight();
        this.f1765k = new Rect();
        this.f1767m = 1;
        this.f1766l = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, intrinsicWidth);
        this.f1769o = ofInt;
        ofInt.setDuration(250L);
        ofInt.addUpdateListener(this);
        view.removeCallbacks(aVar);
        view.postDelayed(aVar, 1500L);
    }

    public final void a(int i2) {
        a aVar = this.f1770p;
        View view = this.f1755a;
        if (i2 == 2) {
            view.removeCallbacks(aVar);
        }
        int i3 = this.f1767m;
        this.f1767m = i2;
        if (i2 == 1) {
            if (i3 == 0) {
                this.f1769o.reverse();
                return;
            }
            view.removeCallbacks(aVar);
            view.postDelayed(aVar, 1500L);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f1766l = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.f1755a.invalidate();
    }
}
