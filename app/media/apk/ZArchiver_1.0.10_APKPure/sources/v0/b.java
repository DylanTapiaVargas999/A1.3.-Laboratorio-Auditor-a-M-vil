package v0;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.FutureTask;
import v0.a;
/* loaded from: classes.dex */
public final class b extends FutureTask<a.b> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f2011a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Callable callable) {
        super(callable);
        this.f2011a = cVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        try {
            c cVar = this.f2011a;
            a.b bVar = get();
            a aVar = cVar.f2013a;
            if (aVar != null && bVar != null) {
                aVar.b(bVar, false);
            }
        } catch (CancellationException | Exception unused) {
        }
    }
}
