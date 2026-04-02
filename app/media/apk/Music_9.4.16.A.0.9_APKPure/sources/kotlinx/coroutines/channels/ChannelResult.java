package kotlinx.coroutines.channels;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* loaded from: classes2.dex */
public abstract class ChannelResult {
    public static final Companion Companion = new Companion(null);
    private static final Failed failed = new Failed();

    /* loaded from: classes2.dex */
    public static final class Closed extends Failed {
        public final Throwable cause;

        public Closed(Throwable th) {
            this.cause = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof Closed) && Intrinsics.areEqual(this.cause, ((Closed) obj).cause);
        }

        public int hashCode() {
            Throwable th = this.cause;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // kotlinx.coroutines.channels.ChannelResult.Failed
        public String toString() {
            return "Closed(" + this.cause + ')';
        }
    }

    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: closed-JP2dKIU  reason: not valid java name */
        public final Object m577closedJP2dKIU(Throwable th) {
            return ChannelResult.m572constructorimpl(new Closed(th));
        }

        /* renamed from: failure-PtdJZtk  reason: not valid java name */
        public final Object m578failurePtdJZtk() {
            return ChannelResult.m572constructorimpl(ChannelResult.failed);
        }

        /* renamed from: success-JP2dKIU  reason: not valid java name */
        public final Object m579successJP2dKIU(Object obj) {
            return ChannelResult.m572constructorimpl(obj);
        }
    }

    /* loaded from: classes2.dex */
    public static class Failed {
        public String toString() {
            return "Failed";
        }
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static Object m572constructorimpl(Object obj) {
        return obj;
    }

    /* renamed from: exceptionOrNull-impl  reason: not valid java name */
    public static final Throwable m573exceptionOrNullimpl(Object obj) {
        Closed closed = obj instanceof Closed ? (Closed) obj : null;
        if (closed != null) {
            return closed.cause;
        }
        return null;
    }

    /* renamed from: getOrNull-impl  reason: not valid java name */
    public static final Object m574getOrNullimpl(Object obj) {
        if (obj instanceof Failed) {
            return null;
        }
        return obj;
    }

    /* renamed from: isClosed-impl  reason: not valid java name */
    public static final boolean m575isClosedimpl(Object obj) {
        return obj instanceof Closed;
    }

    /* renamed from: isSuccess-impl  reason: not valid java name */
    public static final boolean m576isSuccessimpl(Object obj) {
        return !(obj instanceof Failed);
    }
}
