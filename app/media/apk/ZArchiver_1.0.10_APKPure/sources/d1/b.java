package d1;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsets;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import c0.h;
/* loaded from: classes.dex */
public final class b extends ListView implements AbsListView.OnScrollListener, View.OnTouchListener, c {

    /* renamed from: a  reason: collision with root package name */
    public int f462a;

    /* renamed from: b  reason: collision with root package name */
    public int f463b;

    /* renamed from: c  reason: collision with root package name */
    public int f464c;

    /* renamed from: d  reason: collision with root package name */
    public int f465d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f466e;

    /* renamed from: f  reason: collision with root package name */
    public int f467f;

    /* renamed from: g  reason: collision with root package name */
    public final a f468g;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.setFastScrollAlwaysVisible(false);
        }
    }

    public b(Context context) {
        super(context);
        this.f468g = new a();
        setFitsSystemWindows(true);
        setOnScrollListener(this);
        setOnTouchListener(this);
        this.f462a = 0;
        this.f464c = -1;
        this.f463b = -1;
        this.f467f = 8;
    }

    @Override // d1.c
    public int getClickRawX() {
        return this.f463b;
    }

    @Override // d1.c
    public int getClickRawY() {
        return this.f464c;
    }

    @Override // d1.c
    public int getMaxVisibleItemCount() {
        return this.f467f;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        fitSystemWindows(new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom()));
        return windowInsets;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        this.f463b = -1;
        this.f464c = -1;
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f467f = (getMeasuredHeight() / s0.b.f1890k) + 1;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i2, int i3, int i4) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i2) {
        boolean z2;
        boolean z3 = true;
        if (this.f466e) {
            a aVar = this.f468g;
            if (i2 != 0) {
                setFastScrollAlwaysVisible(true);
                removeCallbacks(aVar);
            } else {
                postDelayed(aVar, 1500L);
            }
        }
        int firstVisiblePosition = getFirstVisiblePosition();
        if (firstVisiblePosition >= this.f465d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 != 1 && i2 != 2) {
            z3 = false;
        } else {
            this.f465d = firstVisiblePosition;
        }
        h hVar = (h) getAdapter();
        if (hVar != null) {
            hVar.k(z3, z2);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.f463b = (int) motionEvent.getRawX();
        this.f464c = (int) motionEvent.getRawY();
        if (motionEvent.getAction() == 0) {
            this.f462a = motionEvent.getButtonState();
        }
        if (this.f462a == 2 && motionEvent.getAction() == 1 && motionEvent.getEventTime() - motionEvent.getDownTime() < ViewConfiguration.getLongPressTimeout()) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            view.performClick();
            if (pointToPosition >= 0 && getOnItemLongClickListener() != null) {
                getOnItemLongClickListener().onItemLongClick(null, null, pointToPosition, -7L);
            }
            this.f462a = 0;
            return true;
        } else if (this.f462a == 4 && motionEvent.getAction() == 1) {
            int pointToPosition2 = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            view.performClick();
            if (pointToPosition2 >= 0 && getOnItemClickListener() != null) {
                getOnItemClickListener().onItemClick(null, null, pointToPosition2, -8L);
            }
            this.f462a = 0;
            return true;
        } else if (motionEvent.getButtonState() == 4) {
            return true;
        } else {
            int buttonState = motionEvent.getButtonState();
            int i2 = this.f462a;
            if (buttonState != i2 || i2 == 0 || i2 == 1) {
                return false;
            }
            return true;
        }
    }

    @Override // android.widget.AbsListView
    public void setFastScrollEnabled(boolean z2) {
        super.setFastScrollEnabled(z2);
        this.f466e = z2;
        setVerticalScrollBarEnabled(!z2);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        if (this.f466e) {
            removeCallbacks(this.f468g);
            setFastScrollAlwaysVisible(false);
        }
        super.setAdapter(listAdapter);
    }
}
