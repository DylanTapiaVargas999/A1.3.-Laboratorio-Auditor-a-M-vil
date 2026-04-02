package ru.zdevs.zarchiver.ui.layout;

import android.content.Context;
import android.view.MotionEvent;
/* loaded from: classes.dex */
public final class b extends f.b {
    public b(Context context) {
        super(context);
    }

    @Override // f.b, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // f.b, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }
}
