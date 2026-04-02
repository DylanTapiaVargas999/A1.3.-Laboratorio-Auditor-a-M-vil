package androidx.core.view;

import android.view.MotionEvent;
/* loaded from: classes.dex */
public abstract class MotionEventCompat {
    public static int getActionMasked(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    public static boolean isFromSource(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }
}
