package kotlinx.coroutines.internal;

import kotlin.jvm.internal.Intrinsics;
/* loaded from: classes2.dex */
public abstract class SegmentOrClosed {
    /* renamed from: constructor-impl  reason: not valid java name */
    public static Object m588constructorimpl(Object obj) {
        return obj;
    }

    /* renamed from: getSegment-impl  reason: not valid java name */
    public static final Segment m589getSegmentimpl(Object obj) {
        if (obj != ConcurrentLinkedListKt.CLOSED) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
            return (Segment) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    /* renamed from: isClosed-impl  reason: not valid java name */
    public static final boolean m590isClosedimpl(Object obj) {
        return obj == ConcurrentLinkedListKt.CLOSED;
    }
}
