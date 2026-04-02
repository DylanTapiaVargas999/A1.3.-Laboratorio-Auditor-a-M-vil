package d1;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsets;
import android.widget.AbsListView;
import android.widget.GridView;
import android.widget.ListAdapter;
import c0.h;
/* loaded from: classes.dex */
public final class a extends GridView implements AbsListView.OnScrollListener, View.OnTouchListener, c {

    /* renamed from: a  reason: collision with root package name */
    public int f454a;

    /* renamed from: b  reason: collision with root package name */
    public int f455b;

    /* renamed from: c  reason: collision with root package name */
    public int f456c;

    /* renamed from: d  reason: collision with root package name */
    public int f457d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f458e;

    /* renamed from: f  reason: collision with root package name */
    public int f459f;

    /* renamed from: g  reason: collision with root package name */
    public final RunnableC0010a f460g;

    /* renamed from: d1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0010a implements Runnable {
        public RunnableC0010a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.setFastScrollAlwaysVisible(false);
        }
    }

    public a(Context context) {
        super(context);
        this.f460g = new RunnableC0010a();
        setOnScrollListener(this);
        setOnTouchListener(this);
        setVerticalSpacing(5);
        setHorizontalSpacing(5);
        setStretchMode(2);
        setGravity(17);
        this.f454a = 0;
        this.f456c = -1;
        this.f455b = -1;
        this.f459f = 8;
        setColumnWidth((int) (s0.b.f1890k * 1.6f * 1.1d));
        setNumColumns(-1);
    }

    @Override // d1.c
    public int getClickRawX() {
        return this.f455b;
    }

    @Override // d1.c
    public int getClickRawY() {
        return this.f456c;
    }

    @Override // d1.c
    public int getMaxVisibleItemCount() {
        return this.f459f;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        fitSystemWindows(new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom()));
        return windowInsets;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        this.f455b = -1;
        this.f456c = -1;
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth() * getMeasuredHeight();
        int i4 = s0.b.f1890k;
        this.f459f = (((measuredWidth / i4) / i4) * 2) / 3;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i2, int i3, int i4) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i2) {
        boolean z2;
        boolean z3 = true;
        if (this.f458e) {
            RunnableC0010a runnableC0010a = this.f460g;
            if (i2 != 0) {
                setFastScrollAlwaysVisible(true);
                removeCallbacks(runnableC0010a);
            } else {
                postDelayed(runnableC0010a, 1500L);
            }
        }
        int firstVisiblePosition = getFirstVisiblePosition();
        if (firstVisiblePosition >= this.f457d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 != 1 && i2 != 2) {
            z3 = false;
        } else {
            this.f457d = firstVisiblePosition;
        }
        h hVar = (h) getAdapter();
        if (hVar != null) {
            hVar.k(z3, z2);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.f455b = (int) motionEvent.getRawX();
        this.f456c = (int) motionEvent.getRawY();
        if (motionEvent.getAction() == 0) {
            this.f454a = motionEvent.getButtonState();
        }
        if (this.f454a == 2 && motionEvent.getAction() == 1 && motionEvent.getEventTime() - motionEvent.getDownTime() < ViewConfiguration.getLongPressTimeout()) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            view.performClick();
            if (pointToPosition >= 0 && getOnItemLongClickListener() != null) {
                getOnItemLongClickListener().onItemLongClick(null, null, pointToPosition, -7L);
            }
            this.f454a = 0;
            return true;
        } else if (this.f454a == 4 && motionEvent.getAction() == 1) {
            int pointToPosition2 = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            view.performClick();
            if (pointToPosition2 >= 0 && getOnItemClickListener() != null) {
                getOnItemClickListener().onItemClick(null, null, pointToPosition2, -8L);
            }
            this.f454a = 0;
            return true;
        } else if (motionEvent.getButtonState() == 4) {
            return true;
        } else {
            int buttonState = motionEvent.getButtonState();
            int i2 = this.f454a;
            if (buttonState != i2 || i2 == 0 || i2 == 1) {
                return false;
            }
            return true;
        }
    }

    @Override // android.widget.AbsListView
    public void setFastScrollEnabled(boolean z2) {
        super.setFastScrollEnabled(z2);
        this.f458e = z2;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        if (this.f458e) {
            removeCallbacks(this.f460g);
            setFastScrollAlwaysVisible(false);
        }
        super.setAdapter(listAdapter);
    }
}
