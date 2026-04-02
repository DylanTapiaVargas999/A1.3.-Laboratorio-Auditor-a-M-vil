package z0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import f0.v;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class f extends Dialog {

    /* renamed from: a  reason: collision with root package name */
    public final a f2304a;

    /* renamed from: b  reason: collision with root package name */
    public final g f2305b;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public View f2306a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2307b = true;

        /* renamed from: c  reason: collision with root package name */
        public int f2308c = -1;

        /* renamed from: d  reason: collision with root package name */
        public int f2309d = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f2310e = 1;

        /* renamed from: f  reason: collision with root package name */
        public boolean f2311f = false;

        /* renamed from: g  reason: collision with root package name */
        public boolean f2312g = true;

        /* renamed from: h  reason: collision with root package name */
        public g f2313h;
    }

    public f(Context context, int i2, a aVar) {
        super(context, i2);
        this.f2304a = aVar;
        this.f2305b = aVar.f2313h;
    }

    public static int a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point(0, 0);
        defaultDisplay.getSize(point);
        if (point.x >= point.y && (!(context instanceof Activity) || !y0.e.a((Activity) context))) {
            return point.y;
        }
        return -1;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        g gVar = this.f2305b;
        if (gVar != null) {
            ((v) gVar).s(this, 1);
        }
        super.dismiss();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        a aVar = this.f2304a;
        if (aVar != null && aVar.f2306a != null) {
            Window window = getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = aVar.f2310e | 80;
                attributes.windowAnimations = 0;
                attributes.width = -1;
                if (aVar.f2311f) {
                    attributes.flags |= 134217728;
                }
                window.setAttributes(attributes);
            } else {
                Log.e("BottomSheet", "Window came back as null, unable to set defaults");
                aVar.f2311f = false;
            }
            super.onCreate(bundle);
            setCancelable(aVar.f2307b);
            setCanceledOnTouchOutside(aVar.f2307b);
            Context context = getContext();
            int i2 = aVar.f2309d;
            if (i2 <= 0) {
                i2 = context.getResources().getDimensionPixelSize(R.dimen.bottomsheet_width);
            }
            if (i2 <= 0) {
                i2 = a(context);
            }
            setContentView(aVar.f2306a, new ViewGroup.LayoutParams(i2, -1));
            aVar.f2306a.getViewTreeObserver().addOnPreDrawListener(new z0.a(this));
            if (aVar.f2307b) {
                findViewById(R.id.outside).setOnTouchListener(new b(this));
            }
            SlidingUpPanelLayout slidingUpPanelLayout = (SlidingUpPanelLayout) findViewById(R.id.sup_sliding);
            int i3 = aVar.f2308c;
            if (i3 > 0) {
                slidingUpPanelLayout.setAnchorOffset(i3);
            }
            slidingUpPanelLayout.setPanelSlideListener(new c(this));
            if (aVar.f2311f) {
                getWindow().getDecorView().setOnApplyWindowInsetsListener(new d(this, slidingUpPanelLayout));
            }
            if (aVar.f2312g) {
                findViewById(R.id.sup_container).setElevation(12.0f);
            }
            View findViewById = findViewById(16908298);
            if (findViewById != null) {
                slidingUpPanelLayout.setScrollableView(findViewById);
            }
            setOnShowListener(new e(this, slidingUpPanelLayout));
            g gVar = this.f2305b;
            if (gVar != null) {
                ((v) gVar).s(this, 0);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unable to create BottomSheet, missing params");
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            dismiss();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Dialog
    public final void show() {
        Window window;
        super.show();
        if (!this.f2304a.f2312g && (window = getWindow()) != null) {
            window.clearFlags(2);
        }
    }
}
