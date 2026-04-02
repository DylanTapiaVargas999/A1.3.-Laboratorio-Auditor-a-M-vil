package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
/* loaded from: classes2.dex */
public interface Deferred extends Job {
    Object await(Continuation continuation);

    Object getCompleted();
}
