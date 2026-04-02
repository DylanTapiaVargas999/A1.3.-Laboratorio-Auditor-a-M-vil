package kotlinx.coroutines;

import kotlinx.coroutines.internal.Segment;
/* loaded from: classes2.dex */
public interface Waiter {
    void invokeOnCancellation(Segment segment, int i);
}
