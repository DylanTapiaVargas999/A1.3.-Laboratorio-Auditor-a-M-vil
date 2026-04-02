package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
/* loaded from: classes2.dex */
public interface FlowCollector {
    Object emit(Object obj, Continuation continuation);
}
