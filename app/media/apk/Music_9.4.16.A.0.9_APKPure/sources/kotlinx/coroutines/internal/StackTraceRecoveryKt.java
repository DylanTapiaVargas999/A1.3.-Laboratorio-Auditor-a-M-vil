package kotlinx.coroutines.internal;

import _COROUTINE.ArtificialStackFrames;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
/* loaded from: classes2.dex */
public abstract class StackTraceRecoveryKt {
    private static final StackTraceElement ARTIFICIAL_FRAME = new ArtificialStackFrames().coroutineBoundary();
    private static final String baseContinuationImplClassName;
    private static final String stackTraceRecoveryClassName;

    static {
        Object m538constructorimpl;
        Object m538constructorimpl2;
        try {
            Result.Companion companion = Result.Companion;
            m538constructorimpl = Result.m538constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m538constructorimpl = Result.m538constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m539exceptionOrNullimpl(m538constructorimpl) != null) {
            m538constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        baseContinuationImplClassName = (String) m538constructorimpl;
        try {
            m538constructorimpl2 = Result.m538constructorimpl(StackTraceRecoveryKt.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            m538constructorimpl2 = Result.m538constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m539exceptionOrNullimpl(m538constructorimpl2) != null) {
            m538constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        stackTraceRecoveryClassName = (String) m538constructorimpl2;
    }

    public static final Throwable recoverStackTrace(Throwable th) {
        return th;
    }
}
